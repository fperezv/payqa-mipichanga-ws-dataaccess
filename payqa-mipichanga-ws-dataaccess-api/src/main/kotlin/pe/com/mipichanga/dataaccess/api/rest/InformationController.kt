package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.InformationFacade
import pe.com.mipichanga.dataaccess.domain.models.InformationModel
import pe.com.mipichanga.dataaccess.domain.models.TutorialModel
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.InformationUpdateRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.information.TutorialRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.response.information.AppInformation

@RestController
@RequestMapping("/api-information")
open class InformationController(
    private val informationFacade: InformationFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(InformationController::class.java.simpleName)
    }

    @GetMapping("/{code}")
    fun findByCode(@PathVariable code: String): ResponseEntity<InformationModel> {
        log.info("Method findByCode in InformationController. [code=$code]")
        val information = informationFacade.findByCode(code)
        log.info("Method findByCode in InformationController. [response=$information]")
        return ResponseEntity.ok(information)
    }

    @GetMapping("/app")
    fun app(): ResponseEntity<AppInformation> {
        log.info("Method app in InformationController.")
        val information = informationFacade.app()
        log.info("Method app in InformationController. [response=$information]")
        return ResponseEntity.ok(information)
    }

    @GetMapping("/tutorial")
    fun tutorial(
        @RequestParam(required = false) base64: Boolean = false
    ): ResponseEntity<Data<TutorialModel>> {
        log.info("Method tutorial in InformationController")
        val data = informationFacade.tutorial(base64)
        log.info("Method tutorial in InformationController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @GetMapping("/tutorial/{filename}")
    fun tutorialByName(@PathVariable filename: String) : ResponseEntity<ByteArray> {
        log.info("[tutorialByName] init. [filename=$filename]")
        val image = informationFacade.tutorialByName(filename)
        log.info("[tutorialByName] end. [response=$image]")
        return ResponseEntity.ok()
            .contentType(MediaType.IMAGE_PNG)
            .body(image)
    }

    @PutMapping("/tutorial")
    fun updateTutorial(@RequestBody request: TutorialRegisterRequest): ResponseEntity<Data<TutorialModel>> {
        log.info("Method tutorial in InformationController. [request=$request]")
        val data = informationFacade.updateTutorial(request)
        log.info("Method tutorial in InformationController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @PostMapping
    fun register(
        @RequestBody request: InformationRegisterRequest
    ): ResponseEntity<InformationModel> {
        log.info("Method register in InformationController. [request=$request]")
        val information = informationFacade.register(request)
        log.info("Method register in InformationController. [response=$information]")
        return ResponseEntity.ok(information)
    }

    @PutMapping
    fun update(
        @RequestBody request: InformationUpdateRequest
    ): ResponseEntity<InformationModel> {
        log.info("Method update in InformationController. [request=$request]")
        val information = informationFacade.update(request)
        log.info("Method update in InformationController. [response=$information]")
        return ResponseEntity.ok(information)
    }

}