package pe.com.mipichanga.dataaccess.api.facade

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.InformationModel
import pe.com.mipichanga.dataaccess.domain.models.TutorialModel
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.TutorialRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.response.information.AppInformation

interface InformationFacade {

    fun findByCode(code: String): InformationModel

    fun app(): AppInformation

    fun tutorial(base64: Boolean): Data<TutorialModel>

    fun tutorialByName(filename: String): ByteArray

    fun updateTutorial(request: TutorialRegisterRequest): Data<TutorialModel>

    fun register(request: InformationRegisterRequest): InformationModel

    fun update(request: InformationUpdateRequest): InformationModel

}