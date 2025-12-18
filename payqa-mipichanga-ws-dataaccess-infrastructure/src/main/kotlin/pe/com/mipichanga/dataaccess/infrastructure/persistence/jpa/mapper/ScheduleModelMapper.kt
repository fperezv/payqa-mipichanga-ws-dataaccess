package pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.dataaccess.domain.models.ScheduleModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities.ScheduleEntity

object ScheduleModelMapper : ModelMapper<ScheduleModel, ScheduleEntity>() {

    override fun inverseMap(input: ScheduleEntity): ScheduleModel =
        with(input) {
            ScheduleModel(
                id = id,
                field = if (field == null) null else FieldModelMapper.inverseMap(field!!),
                date = date,
                startHour = startHour,
                endHour = endHour,
                locked = locked,
                reserveId = reserveId,
                divisionsAvailable = divisionsAvailable,
                createDate = createDate
            )
        }

    override fun map(input: ScheduleModel): ScheduleEntity =
        with(input) {
            ScheduleEntity(
                id = id,
                field = if (field == null) null else FieldModelMapper.map(field!!),
                date = date,
                startHour = startHour,
                endHour = endHour,
                locked = locked,
                divisionsAvailable = divisionsAvailable,
                createDate = createDate
            )
        }

}