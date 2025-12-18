package pe.com.mipichanga.dataaccess.domain.rr.request.information

data class TutorialRegisterRequest(

    var files: Array<String>? = emptyArray()

) {

    object Fields {
        const val files = "files"
    }

}