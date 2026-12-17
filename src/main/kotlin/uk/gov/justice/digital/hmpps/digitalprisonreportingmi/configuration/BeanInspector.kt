package uk.gov.justice.digital.hmpps.digitalprisonreportingmi.configuration

import org.slf4j.LoggerFactory
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.ApplicationContext
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import uk.gov.justice.digital.hmpps.digitalprisonreportinglib.data.RedshiftDataApiRepository

@Component
class BeanInspector(
  private val context: ApplicationContext,
) {
  companion object {
    private val log = LoggerFactory.getLogger(this::class.java)
  }

  @EventListener(ApplicationReadyEvent::class)
  fun inspect() {
    println("Subclass beans:")
    context.getBeansOfType(uk.gov.justice.digital.hmpps.digitalprisonreportingmi.RedshiftDataApiRepository::class.java)
      .forEach { (name, bean) ->
        println("$name -> ${bean.javaClass.name}")
      }

    println("Parent beans:")
    context.getBeansOfType(RedshiftDataApiRepository::class.java)
      .forEach { (name, bean) ->
        println("$name -> ${bean.javaClass.name}")
      }
  }
}
