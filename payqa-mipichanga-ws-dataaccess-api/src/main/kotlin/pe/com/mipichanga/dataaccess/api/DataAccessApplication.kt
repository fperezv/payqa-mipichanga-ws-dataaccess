package pe.com.mipichanga.dataaccess.api

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.context.annotation.ComponentScan
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.scheduling.annotation.EnableAsync

@EntityScan(basePackages = ["pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.entities"])
@EnableJpaRepositories(basePackages = ["pe.com.mipichanga.dataaccess.infrastructure.persistence.jpa.repositories"])
@ComponentScan(
    basePackages = [
        "pe.com.mipichanga.dataaccess",
        "dev.payqa.scaffolding.apicrud.design.rest",
        "dev.payqa.scaffolding.apicrud.communication.aws",
        "dev.payqa.scaffolding.apicrud.communication.file"
    ]
)
@EnableJpaAuditing
@EnableAsync
@SpringBootApplication(scanBasePackages = ["pe.com.mipichanga.dataaccess"])
open class DataAccessApplication

fun main(args: Array<String>) {
    SpringApplication.run(DataAccessApplication::class.java, *args)
}