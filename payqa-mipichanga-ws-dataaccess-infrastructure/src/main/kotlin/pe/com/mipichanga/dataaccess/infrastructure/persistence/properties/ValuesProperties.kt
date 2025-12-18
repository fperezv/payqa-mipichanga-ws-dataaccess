package pe.com.mipichanga.dataaccess.infrastructure.persistence.properties

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.PropertySource
import org.springframework.stereotype.Component

@PropertySource("classpath:values.properties")
@Component
open class ValuesProperties(

    @Value("\${information.termsCode}")
    val informationTermsCode: String,

    @Value("\${information.politicCode}")
    val informationPoliticCode: String,

    @Value("\${information.cancelCode}")
    val informationCancelCode: String,

    @Value("\${information.contactCode}")
    val informationContactCode: String,

    @Value("\${information.affiliateCode}")
    val informationAffiliateCode: String

) {
}