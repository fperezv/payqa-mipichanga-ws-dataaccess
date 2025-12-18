package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.InformationModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.InformationModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.InformationJpaRepository
import pe.com.mipichanga.dataaccess.service.InformationService

@Service
open class DefaultInformationService(
    private val informationRepository: InformationJpaRepository
) : InformationService {

    override fun listAll(): Data<InformationModel> =
        Data.of(
            InformationModelMapper.inverseMap(
                informationRepository.findAll()
            )
        )

    override fun findByCode(code: String): InformationModel =
        with(informationRepository.findById(code)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "Information with code $code cannot be found")
            return InformationModelMapper.inverseMap(get())
        }

    override fun register(information: InformationModel): InformationModel =
        InformationModelMapper.inverseMap(
            informationRepository.saveAndFlush(
                InformationModelMapper.map(information)
            )
        )

    override fun update(information: InformationModel): InformationModel {
        if (!informationRepository.existsById(information.code))
            throw DataException(DataErrorEnum.NOT_FOUND, "Information with code ${information.code} cannot be found")
        return InformationModelMapper.inverseMap(
            informationRepository.saveAndFlush(
                InformationModelMapper.map(information)
            )
        )
    }

}