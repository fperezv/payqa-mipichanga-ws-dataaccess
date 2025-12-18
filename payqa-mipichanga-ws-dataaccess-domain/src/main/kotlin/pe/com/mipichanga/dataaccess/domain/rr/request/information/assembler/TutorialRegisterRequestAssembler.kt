package pe.com.mipichanga.dataaccess.domain.rr.request.information.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import pe.com.mipichanga.dataaccess.domain.rr.request.information.TutorialRegisterRequest

object TutorialRegisterRequestAssembler {

    @JvmStatic
    fun toFiles(request: TutorialRegisterRequest): Array<String> {
        ValidationException.checkNotNull(request.files, TutorialRegisterRequest.Fields.files)
        return request.files!!
    }

}