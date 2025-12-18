package pe.com.mipichanga.dataaccess.api.facade.internal

import dev.payqa.scaffolding.apicrud.communication.file.common.Thumbnail
import dev.payqa.scaffolding.apicrud.communication.file.expositor.PhotoExpositor
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import dev.payqa.scaffolding.apicrud.design.models.Data
import org.springframework.util.StreamUtils
import pe.com.mipichanga.dataaccess.api.facade.InformationFacade
import pe.com.mipichanga.dataaccess.domain.models.*
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.TutorialRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.assembler.InformationRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.information.assembler.InformationUpdateRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.request.information.assembler.TutorialRegisterRequestAssembler
import pe.com.mipichanga.dataaccess.domain.rr.response.information.AppInformation
import pe.com.mipichanga.dataaccess.infrastructure.communication.enums.Folder
import pe.com.mipichanga.dataaccess.infrastructure.persistence.properties.ValuesProperties
import pe.com.mipichanga.dataaccess.service.ContentService
import pe.com.mipichanga.dataaccess.service.InformationService
import pe.com.mipichanga.dataaccess.service.TutorialService

@Service
open class DefaultInformationFacade(
    private val informationService: InformationService,
    private val tutorialService: TutorialService,
    private val contentService: ContentService,
    private val photoExpositor: PhotoExpositor,
    private val values: ValuesProperties
) : InformationFacade {

    companion object {
        private val log = LoggerFactory.getLogger(InformationFacade::class.java.simpleName)
    }

    override fun findByCode(code: String): InformationModel {
        log.info("Method findByCode in InformationFacade. [code=$code]")
        val information = informationService.findByCode(code)
        log.info("Method findByCede in InformationFacade. [information=$information]")
        return information
    }

    override fun app(): AppInformation {
        log.info("Method app in InformationFacade.")

        val data: Data<InformationModel> = informationService.listAll()

        val information = AppInformation(
            terms = data.items.first { it.code == values.informationTermsCode }.description!!,
            politic = data.items.first { it.code == values.informationPoliticCode }.description!!,
            cancel = data.items.first { it.code == values.informationCancelCode }.description!!,
            contact = data.items.first { it.code == values.informationContactCode }.description!!,
            affiliate = data.items.first { it.code == values.informationAffiliateCode }.description!!
        )

        log.info("Method app in InformationFacade. [information=$information]")

        return information
    }

    override fun tutorial(base64: Boolean): Data<TutorialModel> {
        log.info("Method tutorial in InformationFacade")
        val data = tutorialService.listAll()
            .items.map {
                it.content!!.path = if (base64) photoExpositor.toBase64(
                    Folder.TUTORIAL.key,
                    it.content!!.path,
                    Thumbnail(MOBILE_WIDTH, MOBILE_HEIGHT, 1.0)
                ) else it.content!!.path
                it
            }

        log.info("Method tutorial in InformationFacade. [data=$data]")
        return Data.of(data)
    }

    override fun tutorialByName(filename: String): ByteArray {
        log.info("[tutorialByName] init. [filename=$filename]")
        val fileStream = photoExpositor.toStream(
            Folder.TUTORIAL.key,
            filename,
            Thumbnail(MOBILE_WIDTH, MOBILE_HEIGHT, 1.0)
        )
        return StreamUtils.copyToByteArray(fileStream)
    }

    @Transactional
    override fun updateTutorial(request: TutorialRegisterRequest): Data<TutorialModel> {
        log.info("Method updateTutorial in InformationFacade. [request=$request]")

        // Reset tutorial
        tutorialService.reset()

        // Register new tutorial
        TutorialRegisterRequestAssembler.toFiles(request).forEachIndexed { index, multipartFile ->
            val uploadedFileName = photoExpositor.fromBase64(
                Folder.TUTORIAL.key,
                multipartFile,
                "tutorial-$index.png",
                Thumbnail(MOBILE_WIDTH, MOBILE_HEIGHT, 1.0)
            )

            log.debug("[updateTutorial] file uploaded [$uploadedFileName]")

            val content = contentService.register(
                ContentModel(path = uploadedFileName)
            )

            log.debug("[updateTutorial] content registered [$content]")

            tutorialService.register(
                TutorialModel(
                    content = content,
                    position = index
                )
            )
        }

        // Retrieving updated tutorial
        val data = Data.of(
            tutorialService.listAll()
                .items.map {
                    it.content!!.path = photoExpositor.toBase64(Folder.TUTORIAL.key, it.content!!.path)
                    it
                }
        )

        log.info("Method updateTutorial in InformationFacade. [data=$data]")

        return data
    }

    override fun register(request: InformationRegisterRequest): InformationModel {
        log.info("Method register in InformationFacade. [request=$request]")
        val information = informationService.register(
            InformationRegisterRequestAssembler.toModel(request)
        )
        log.info("Method register in InformationFacade. [information=$information]")
        return information
    }

    override fun update(request: InformationUpdateRequest): InformationModel {
        log.info("Method update in InformationFacade. [request=$request]")
        val information = informationService.update(
            InformationUpdateRequestAssembler.toModel(request)
        )
        log.info("Method update in InformationFacade. [information=$information]")
        return information
    }

}