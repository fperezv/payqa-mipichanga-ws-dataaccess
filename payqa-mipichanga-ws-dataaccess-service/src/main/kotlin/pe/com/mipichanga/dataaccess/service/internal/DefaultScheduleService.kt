package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.ScheduleModel
import pe.com.mipichanga.dataaccess.domain.rr.response.schedule.Hours
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.ScheduleModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.ScheduleJpaRepository
import pe.com.mipichanga.dataaccess.service.ScheduleService
import java.math.BigInteger

@Service
open class DefaultScheduleService(
    private val scheduleRepository: ScheduleJpaRepository
) : ScheduleService {

    override fun listByField(fieldId: Int, date: String): Data<ScheduleModel> =
        Data.of(
            ScheduleModelMapper.inverseMap(
                scheduleRepository.findAllByFieldIdAndDate(fieldId, date)
            )
        )

    override fun listByField(fieldId: Int, startDate: String, endDate: String): Data<ScheduleModel> =
        Data.of(
            ScheduleModelMapper.inverseMap(
                scheduleRepository.findAllByFieldIdAndDateBetween(fieldId, startDate, endDate)
            )
        )

    override fun listLockedByField(fieldId: Int, startDate: String, endDate: String): Data<ScheduleModel> =
        Data.of(
            ScheduleModelMapper.inverseMap(
                scheduleRepository.findAllByFieldIdAndLockedAndDateBetween(fieldId, true, startDate, endDate)
            )
        )

    override fun listAvailableHours(date: String, hour: String): Hours =
        Hours.of(scheduleRepository.findAllAvailableHours(date, hour))

    override fun listAvailableHoursByField(date: String, hour: String, fieldId: Int): Hours =
        Hours.of(scheduleRepository.findAllAvailableHoursByField(date, hour, fieldId))

    override fun listNotDeletableHoursByFieldAndRange(fieldId: Int, hours: List<String>): Hours =
        Hours.of(
            scheduleRepository.findAllByFieldIdAndReserveIdNotNullAndStartHourNotIn(fieldId, hours)
                .map { it.startHour!! }
        )

    override fun findByKey(fieldId: Int, date: String, startHour: String, endHour: String): ScheduleModel =
        with(scheduleRepository.findByFieldIdAndDateAndStartHourAndEndHour(fieldId, date, startHour, endHour)) {
            if (!isPresent)
                throw DataException(
                    DataErrorEnum.NOT_FOUND,
                    "Schedule item with fieldId=$fieldId, date=$date, startHour=$startHour, endHour=$endHour cannot be found"
                )
            ScheduleModelMapper.inverseMap(get())
        }

    override fun register(schedule: ScheduleModel): ScheduleModel =
        ScheduleModelMapper.inverseMap(
            scheduleRepository.saveAndFlush(
                ScheduleModelMapper.map(schedule)
            )
        )

    override fun toggle(fieldId: Int, date: String, startHour: String, endHour: String) {
        when (scheduleRepository.toggle(fieldId, date, startHour, endHour)) {
            0 -> throw DataException(DataErrorEnum.NOT_FOUND, "Horario no encontrado")
            1 -> Unit
            else -> throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "An error has been occurred while toggle schedule, please check log"
            )
        }
    }

    override fun deleteByField(fieldId: Int) = scheduleRepository.deleteAllByFieldId(fieldId)

    override fun delete(id: BigInteger) {
        if (scheduleRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "Schedule with id $id cannot be found")
        scheduleRepository.deleteById(id)
    }

}