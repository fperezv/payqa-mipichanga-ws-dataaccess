package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import pe.com.mipichanga.dataaccess.domain.models.DistrictModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.DistrictModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.DistrictJpaRepository
import pe.com.mipichanga.dataaccess.service.DistrictService

@Service
open class DefaultDistrictService(
    private val districtRepository: DistrictJpaRepository
) : DistrictService {

    override fun paginate(request: PaginateRequest<DistrictModel>): Page<DistrictModel> {
        val page = districtRepository.findAll(request.forRepository(DistrictModel::class.java))
        return Page.of(
            page.totalElements,
            page.content.map { DistrictModelMapper.inverseMap(it) }
        )
    }

    override fun listAll(): Data<DistrictModel> =
        Data.of(
            DistrictModelMapper.inverseMap(
                districtRepository.findAll()
            )
        )

    override fun findById(id: Int): DistrictModel =
        with(districtRepository.findById(id)) {
            if (!isPresent)
                throw DataException(DataErrorEnum.NOT_FOUND, "District with id $id cannot be found")
            DistrictModelMapper.inverseMap(get())
        }

    override fun register(district: DistrictModel): DistrictModel =
        DistrictModelMapper.inverseMap(
            districtRepository.saveAndFlush(
                DistrictModelMapper.map(district)
            )
        )

    override fun update(district: DistrictModel): DistrictModel {
        if (!districtRepository.existsById(district.id))
            throw DataException(DataErrorEnum.NOT_FOUND, "District with id ${district.id} cannot be found")
        return DistrictModelMapper.inverseMap(
            districtRepository.saveAndFlush(
                DistrictModelMapper.map(district)
            )
        )
    }

    override fun delete(id: Int) {
        if (!districtRepository.existsById(id))
            throw DataException(DataErrorEnum.NOT_FOUND, "District with id $id cannot be found")
        districtRepository.deleteById(id)
    }

}