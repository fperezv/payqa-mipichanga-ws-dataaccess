package pe.com.mipichanga.dataaccess.service

import dev.payqa.scaffolding.apicrud.design.models.Data
import pe.com.mipichanga.dataaccess.domain.models.InformationModel

interface InformationService {

    fun listAll(): Data<InformationModel>

    fun findByCode(code: String): InformationModel

    fun register(information: InformationModel): InformationModel

    fun update(information: InformationModel): InformationModel

}