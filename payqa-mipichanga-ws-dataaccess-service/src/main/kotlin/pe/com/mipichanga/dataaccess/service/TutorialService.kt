package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.TutorialModel

interface TutorialService {

    fun listAll(): Data<TutorialModel>

    fun register(tutorialItem: TutorialModel): TutorialModel

    fun reset()

}