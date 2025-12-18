package pe.com.mipichanga.dataaccess.api.config

import dev.payqa.scaffolding.apicrud.communication.aws.client.AwsSqsClient
import dev.payqa.scaffolding.apicrud.communication.file.connector.FileServerConnector
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import software.amazon.awssdk.regions.Region

@Configuration
open class BeanConfiguration(
    @Value("\${file.server.path}") private val fileServerPath: String
) {

    @Bean
    fun fileServerConnector(): FileServerConnector = FileServerConnector(fileServerPath)

    @Bean
    fun awsSqsClient(): AwsSqsClient = AwsSqsClient(Region.US_EAST_1)

}