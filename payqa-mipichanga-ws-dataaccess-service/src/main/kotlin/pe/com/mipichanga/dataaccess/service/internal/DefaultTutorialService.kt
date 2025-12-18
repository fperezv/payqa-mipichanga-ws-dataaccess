package pe.com.mipichanga.dataaccess.service.internal

import org.springframework.stereotype.Service
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.TutorialModel
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.mapper.TutorialModelMapper
import pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories.TutorialJpaRepository
import pe.com.mipichanga.dataaccess.service.TutorialService

@Service
open class DefaultTutorialService(
    private val tutorialRepository: TutorialJpaRepository
) : TutorialService {

    override fun listAll(): Data<TutorialModel> =
        Data.of(
            TutorialModelMapper.inverseMap(
                tutorialRepository.findAllOrderByPosition()
            )
        )

    override fun register(tutorialItem: TutorialModel): TutorialModel =
        with(tutorialRepository.findByPosition(tutorialItem.position)) {
            if (isPresent)
                throw DataException(
                    DataErrorEnum.INVALID_OPERATION,
                    "Already exists a tutorial item with position ${tutorialItem.position}"
                )
            TutorialModelMapper.inverseMap(
                tutorialRepository.saveAndFlush(
                    TutorialModelMapper.map(tutorialItem)
                )
            )
        }


    override fun reset() = tutorialRepository.reset()

}