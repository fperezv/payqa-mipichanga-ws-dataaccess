package pe.com.mipichanga.dataaccess.domain.rr.request.notification

data class NotificationRegisterRequest(

    var description: String? = null,
    var active: Boolean? = false,
    var publicationDate: Long? = null

) {

    object Fields {
        const val description = "description"
        const val active = "active"
        const val publicationDate = "publicationDate"
    }

}