package pe.com.mipichanga.dataaccess.domain.rr.request.notification

data class NotificationUpdateRequest(

    var id: Int? = null,
    var description: String? = null,
    var active: Boolean? = false,
    var publicationDate: Long? = null

) {

    object Fields {
        const val id = "id"
        const val description = "description"
        const val active = "active"
        const val publicationDate = "publicationDate"
    }

}