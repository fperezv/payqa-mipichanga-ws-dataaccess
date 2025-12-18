package pe.com.mipichanga.dataaccess.api.rest

import dev.payqa.scaffolding.apicrud.design.models.Data
import dev.payqa.scaffolding.apicrud.design.models.Page
import dev.payqa.scaffolding.apicrud.design.rest.rr.request.PaginateRequest
import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityNoContent
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.dataaccess.api.facade.NotificationFacade
import pe.com.mipichanga.dataaccess.domain.models.NotificationModel
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationRegisterRequest
import pe.com.mipichanga.dataaccess.domain.rr.request.notification.NotificationUpdateRequest

@RestController
@RequestMapping("/api-notification")
open class NotificationController(
    private val notificationFacade: NotificationFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(NotificationController::class.java.simpleName)
    }

    @PostMapping("/paginate")
    fun paginate(@RequestBody request: PaginateRequest<NotificationModel>): ResponseEntity<Page<NotificationModel>> {
        log.info("Method paginate in NotificationController. [request=$request]")
        val page = notificationFacade.paginate(request)
        log.info("Method paginate in NotificationController. [response=$page]")
        return ResponseEntity.ok(page)
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<NotificationModel> {
        log.info("Method findById in NotificationController. [id=$id]")
        val notification = notificationFacade.findById(id)
        log.info("Method findById in NotificationController. [response=$notification]")
        return ResponseEntity.ok(notification)
    }

    @GetMapping("/customer/{id}")
    fun listByCustomer(
        @PathVariable("id") customerId: Int
    ): ResponseEntity<Data<NotificationModel>> {
        log.info("Method listByCustomer in NotificationController. [customerId=$customerId]")
        val data = notificationFacade.listByCustomer(customerId)
        log.info("Method listByCustomer in NotificationController. [response=$data]")
        return ResponseEntity.ok(data)
    }

    @PostMapping
    fun register(@RequestBody request: NotificationRegisterRequest): ResponseEntity<NotificationModel> {
        log.info("Method register in NotificationController. [request=$request]")
        val notification = notificationFacade.register(request)
        log.info("Method register in NotificationController. [response=$notification]")
        return ResponseEntity.ok(notification)
    }

    @PutMapping
    fun update(@RequestBody request: NotificationUpdateRequest): ResponseEntity<NotificationModel> {
        log.info("Method register in NotificationController. [request=$request]")
        val notification = notificationFacade.update(request)
        log.info("Method register in NotificationController. [response=$notification]")
        return ResponseEntity.ok(notification)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): ResponseEntityNoContent {
        log.info("Method delete in NotificationController. [id=$id]")
        notificationFacade.delete(id)
        log.info("Method delete in NotificationController. [OK]")
        return ResponseEntityNoContent.build()
    }

}