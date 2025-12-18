package pe.com.mipichanga.dataaccess.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import java.util.*

const val MOBILE_WIDTH = 450
const val MOBILE_HEIGHT = 850

data class TutorialModel(

    var id: Int? = null,
    var content: ContentModel? = null,
    var position: Int = 0,
    var createDate: Date? = null

) : Model()