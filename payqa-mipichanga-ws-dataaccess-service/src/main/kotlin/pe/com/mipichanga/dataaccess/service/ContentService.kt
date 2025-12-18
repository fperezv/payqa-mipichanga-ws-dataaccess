package pe.com.mipichanga.dataaccess.service

import pe.com.mipichanga.dataaccess.domain.models.ContentModel
import java.math.BigInteger

interface ContentService {

    fun findById(id: BigInteger): ContentModel

    fun register(content: ContentModel): ContentModel

}