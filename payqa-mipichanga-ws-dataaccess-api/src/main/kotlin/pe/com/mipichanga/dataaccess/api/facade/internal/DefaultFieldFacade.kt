package pe.com.mipichanga.dataaccess.api.facade.internal

import dev.payqa.scaffolding.apicrud.communication.aws.client.AwsSqsClient
import dev.payqa.scaffolding.apicrud.communication.file.common.Thumbnail
import dev.payqa.scaffolding.apicrud.communication.file.expositor.PhotoExpositor
import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.apicrud.design.exceptions.ApiException
import dev.payqa.scaffolding.apicrud.design.exceptions.ContentException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.utils.common.DateUtils
import dev.payqa.scaffolding.utils.common.enums.DateFormat
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import pe.com.mipichanga.dataaccess.api.facade.FieldFacade
import pe.com.mipichanga.dataaccess.domain.models.*
import pe.com.mipichanga.dataaccess.domain.models.queue.ScheduleMessage
import pe.com.mipichanga.dataaccess.domain.rr.request.field.*
import pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler.FieldAvailableRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler.FieldRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler.FieldUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.field.assembler.SubDivisionRequestAssembler
import pe.com.mipichanga.dataaccess.infrastructure.communication.enums.AwsQueue
import pe.com.mipichanga.dataaccess.infrastructure.communication.enums.Folder
import pe.com.mipichanga.dataaccess.service.*
import software.amazon.awssdk.services.sqs.model.Message
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName
import java.math.BigDecimal
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.Callable
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.concurrent.TimeUnit

@Service
open class DefaultFieldFacade(
    private val fieldService: FieldService,
    private val scheduleService: ScheduleService,
    private val fieldExtraService: FieldExtraService,
    private val subDivisionService: SubDivisionService,
    private val divisionService: DivisionService,
    private val photoExpositor: PhotoExpositor,
    private val awsSqsClient: AwsSqsClient
) : FieldFacade {

    companion object {
        private val log = LoggerFactory.getLogger(FieldFacade::class.java.simpleName)
    }

    override fun paginate(request: PaginateRequest<FieldModel>): Page<FieldModel> {
        log.info("Method paginate in FieldFacade. [request=$request]")

        val page = fieldService.paginate(request)
        page.items.forEach { it.photo = this.getThumbnail(it.photo, Thumbnail(MOBILE_IMAGE_SIZE, 1.0)) }

        log.info("Method paginate in FieldFacade. [page=$page]")

        return page
    }

    override fun listAvailable(request: FieldAvailableRequest): Data<FieldModel> {
        log.info("Method listAvailable in FieldFacade. [request=$request]")

        val date = FieldAvailableRequestAssembler.toDate(request)
        val hours = FieldAvailableRequestAssembler.toHours(request)

        val executor = Executors.newFixedThreadPool(hours.size)
        val executions = mutableListOf<Future<Data<FieldModel>>>()

        val fields = mutableListOf<FieldModel>()

        // ASYNC
        try {
            hours.forEach { hour ->
                val onlyHour = hour.split(":")[0].toInt()
                executions.add(
                    executor.submit(
                        Callable { fieldService.listAvailable(date, onlyHour) }
                    )
                )
            }

            executions.forEach { future ->
                fields.addAll(future.get(5, TimeUnit.SECONDS).items)
            }
        } catch (exception: Exception) {
            log.error("[listAvailable] exception while thread execution", exception)
        }

        val data = Data.of(fields.distinctBy { it.id })
        data.items.forEach { it.photo = this.getThumbnail(it.photo, Thumbnail(MOBILE_IMAGE_SIZE, 1.0)) }

        log.info("Method listAvailable in FieldFacade. [data=$data]")

        return data
    }

    override fun listAvailable(date: String): Data<FieldModel> {
        log.info("[listAvailable] init. [date=$date]")

        val timestamp = SimpleDateFormat("yyyyMMdd").parse(date)

        log.info("[listAvailable] date to check availability. [$timestamp]")

        val data = fieldService.listAvailable(
            DateUtils.getOnlyDate(timestamp),
            DateUtils.getOnlyTime(timestamp)
        )

        log.info("Method listAvailable in FieldFacade. [data=$data]")

        return data
    }

    override fun listByLocation(locationId: Int, onlyActive: Boolean): Data<FieldModel> {
        log.info("[listByLocation] init. [locationId=$locationId, onlyActive=$onlyActive]")
        val data = fieldService.listByLocation(locationId, onlyActive)
        log.info("[listByLocation] end. [data=$data]")
        return data
    }

    override fun listSubDivisionAvailable(id: Int, request: FieldAvailableRequest): Data<FieldModel> {
        log.info("[listSubDivisionAvailable] init. [id=$id, request=$request]")

        val date = FieldAvailableRequestAssembler.toDate(request)
        val hours = FieldAvailableRequestAssembler.toHours(request)

        val executor = Executors.newFixedThreadPool(hours.size)
        val executions = mutableListOf<Future<Data<FieldModel>>>()

        val fields = mutableListOf<FieldModel>()

        // ASYNC
        try {
            hours.forEach { hour ->
                val onlyHour = hour.split(":")[0].toInt()
                executions.add(
                    executor.submit(
                        Callable { fieldService.listSubDivisionAvailable(id, date, onlyHour) }
                    )
                )
            }

            executions.forEach { future ->
                fields.addAll(future.get(5, TimeUnit.SECONDS).items)
            }
        } catch (exception: Exception) {
            log.error("[listSubDivisionAvailable] exception while thread execution", exception)
        }

        val data = Data.of(fields.distinctBy { it.id })
        data.items.forEach { it.photo = this.getThumbnail(it.photo, Thumbnail(MOBILE_IMAGE_SIZE, 1.0)) }

        log.info("[listSubDivisionAvailable] end. [data=$data]")

        return data
    }

    override fun listFavoriteByCustomer(customerId: Int): Data<FieldModel> {
        log.info("Method listFavorite in FieldFacade. [customerId=$customerId]")

        val data = fieldService.listFavoriteByCustomer(customerId)

        log.info("Method listFavorite in FieldFacade. [data=$data]")

        return data
    }

    override fun findById(id: Int): FieldModel {
        log.info("Method findById in FieldFacade. [id=$id]")

        val field = fieldService.findById(id)
        field.schedule = scheduleService.listByField(field.id, DateUtils.format(Date(), DateFormat.ENGLISH_DATE)).items
        field.photo = this.getThumbnail(field.photo, Thumbnail(WEB_IMAGE_SIZE, 1.0))
        field.subDivisions = subDivisionService.listByField(field.id).items

        log.info("Method findById in FieldFacade. [field=$field]")

        return field
    }

    override fun findById(id: Int, customerId: Int): FieldModel {
        log.info("Method findById in FieldFacade. [id=$id, customerId=$customerId]")

        return with(fieldService.findById(id)) {
            schedule = scheduleService.listByField(id, DateUtils.format(Date(), DateFormat.ENGLISH_DATE)).items
            photo = this@DefaultFieldFacade.getThumbnail(photo, Thumbnail(MOBILE_IMAGE_SIZE, 1.0))
            favorite = fieldService.isFavorite(id, customerId)
            subDivisions = subDivisionService.listByField(id).items

            log.debug("Method findById in FieldFacade. [field=$this]")

            this
        }
    }

    override fun availability(id: Int, hours: Array<Int>): FieldModel {
        log.info("[availability] init. [id=$id, hours=$hours]")

        return with(fieldService.findById(id)) {
            if (!fieldService.isAvailable(id, hours = hours)) {
                throw ValidationException(
                    "La cancha posee reservas por programar en el horario que ha removido, " +
                            "por favor verifique que no posea reservas de hoy en adelante."
                )
            }
            log.debug("[availability] [field=$this]")
            this
        }
    }

    @Transactional
    override fun register(request: FieldRegisterRequest): FieldModel {
        log.info("[paginate] init. [request=$request]")

        val field = fieldService.register(
            FieldRegisterRequestAssembler.toModel(request)
        )

        request.photo?.let {
            val photoName = photoExpositor.fromBase64(
                Folder.FIELDS.key,
                it,
                field.id.toString(),
                Thumbnail(WEB_IMAGE_SIZE, 1.0),
                Thumbnail(MOBILE_IMAGE_SIZE, 1.0)
            )
            fieldService.updatePhoto(field.id, photoName)
        }

        this.registerSchedule(request.schedule, field.id)
        this.registerExtras(request.extras, field.id)

        log.info("[paginate] end. [field=$field]")

        return field
    }

    @Transactional
    override fun registerSubDivision(request: SubDivisionRequest): SubDivisionModel {
        log.info("[registerSubDivision] init. [request=$request]")

        // Found field to register sub division
        val fieldFound = fieldService.findById(SubDivisionRequestAssembler.toFieldId(request))

        // Register header for sub division
        val subDivision = subDivisionService.register(
            SubDivisionRequestAssembler.toModel(request)
        )

        val divisions = SubDivisionRequestAssembler.toDivisionIds(request)
            .map { divisionId -> divisionService.findById(divisionId) }
        val subDivisionDetails = SubDivisionRequestAssembler.toDivisionIds(request).map { divisionId ->
            val totalPeople = divisions.sumBy { it.quantity }
            val detailDivision = divisions.first { it.id == divisionId }
            SubDivisionDetailModel(
                division = detailDivision,
                subDivision = subDivision,
                percentage = BigDecimal(totalPeople.toDouble() * 100 / detailDivision.quantity.toDouble())
            )
        }

        // Register detail for sub division and copying to new object
        val finalSubDivision = subDivision.copy(
            detail = subDivisionDetails.map { subDivisionDetail ->
                val subField = this.registerSubField(fieldFound, subDivisionDetail.division!!.id)
                subDivisionService.registerDetail(
                    subDivisionDetail.copy(
                        fieldId = subField.id
                    )
                )
            }.toMutableList()
        )

        log.info("[registerSubDivision] end. [subDivision=${finalSubDivision}]")

        return finalSubDivision
    }

    override fun enqueueDelete(id: Int) {
        awsSqsClient.sendMessage(
            AwsQueue.FIELD.awsName,
            Message.builder()
                .body(id.toString())
                .messageAttributes(
                    mutableMapOf(
                        MessageSystemAttributeName.MESSAGE_DEDUPLICATION_ID.toString() to
                                MessageAttributeValue.builder().stringValue(id.toString()).build(),
                        MessageSystemAttributeName.MESSAGE_GROUP_ID.toString() to
                                MessageAttributeValue.builder().stringValue(FieldModel::class.java.name).build()
                    )
                )
                .build()
        )
    }

    @Transactional
    override fun update(request: FieldUpdateRequest): FieldModel {
        log.info("Method update in FieldFacade. [request=$request]")

        val fieldToUpdate = FieldUpdateRequestAssembler.toModel(request)

        if (request.photoModified) {
            request.photo?.let {
                fieldService.updatePhoto(
                    fieldToUpdate.id,
                    photoExpositor.fromBase64(
                        Folder.FIELDS.key,
                        it,
                        fieldToUpdate.id.toString(),
                        Thumbnail(WEB_IMAGE_SIZE, 1.0),
                        Thumbnail(MOBILE_IMAGE_SIZE, 1.0)
                    )
                )
            }
        }

        val field = fieldService.update(fieldToUpdate)

        // Reset schedule
        if (request.scheduleModified) {
            scheduleService.deleteByField(field.id)
            this.registerSchedule(request.schedule, field.id)
            // fieldService.updateFlag(field.id)
        }

        // Reset extras
        fieldExtraService.deleteByField(field.id)
        this.registerExtras(request.extras, field.id)

        log.info("Method update in FieldFacade. [field=$field]")

        return field

    }

    override fun delete(id: Int) {
        log.info("Method delete in FieldFacade. [id=$id]")
        fieldService.delete(id)
    }

    private fun registerSchedule(schedule: List<ScheduleItemRequest>?, fieldId: Int) =
        schedule?.let {
            awsSqsClient.sendMessage(
                AwsQueue.SCHEDULE.awsName,
                ScheduleMessage(it, fieldId).build()
            )
        }

    private fun registerExtras(extras: List<ExtraItemRequest>?, fieldId: Int) =
        extras?.forEach { fieldExtraRequest ->
            fieldExtraService.register(
                FieldExtraModel(
                    fieldId = fieldId,
                    name = fieldExtraRequest.name!!,
                    value = fieldExtraRequest.value,
                    quantity = fieldExtraRequest.quantity
                )
            )
        }

    private fun registerSubField(mainField: FieldModel, divisionId: Int): FieldModel =
        with(
            fieldService.register(
                mainField.copy(
                    id = 0,
                    division = DivisionModel(id = divisionId),
                    mainFieldId = mainField.id
                )
            )
        ) {
            awsSqsClient.sendMessage(
                AwsQueue.SCHEDULE.awsName,
                ScheduleMessage(
                    fieldId = id,
                    subField = true
                ).build()
            )
            /*
            scheduleService.listByField(
                mainField.id,
                DateUtils.format(Date(), DateFormat.ENGLISH_DATE)
            ).items.forEach { scheduleItem ->
                scheduleService.register(
                    ScheduleModel(
                        date = scheduleItem.date,
                        startHour = scheduleItem.startHour,
                        endHour = scheduleItem.endHour,
                        field = FieldModel(id = this.id)
                    )
                )
            }
            */
            mainField.extras?.forEach { extra ->
                fieldExtraService.register(
                    FieldExtraModel(
                        fieldId = this.id,
                        name = extra.name,
                        value = extra.value,
                        quantity = extra.quantity
                    )
                )
            }
            this
        }

    private fun getThumbnail(filename: String?, thumbnail: Thumbnail): String? =
        filename?.let {
            try {
                photoExpositor.toBase64(Folder.FIELDS.key, it, thumbnail)
            } catch (exception: ApiException) {
                null
            }
        }

}