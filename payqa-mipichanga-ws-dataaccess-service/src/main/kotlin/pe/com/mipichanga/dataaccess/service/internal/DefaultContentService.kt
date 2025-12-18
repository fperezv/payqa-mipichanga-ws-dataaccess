package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import pe.com.mipichanga.dataaccess.domain.models.ContentModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.ContentModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.ContentJpaRepository
import pe.com.mipichanga.dataaccess.service.ContentService
import java.math.BigInteger

@Service
open class DefaultContentService(
    private val contentRepository: ContentJpaRepository
) : ContentService {

    override fun findById(id: BigInteger): ContentModel =
        ContentModelMapper.inverseMap(
            with(contentRepository.findById(id)) {
                if (!isPresent)
                    throw DataException(DataErrorEnum.NOT_FOUND, "")
                get()
            }
        )

    override fun register(content: ContentModel): ContentModel =
        ContentModelMapper.inverseMap(
            contentRepository.saveAndFlush(
                ContentModelMapper.map(content)
            )
        )

}