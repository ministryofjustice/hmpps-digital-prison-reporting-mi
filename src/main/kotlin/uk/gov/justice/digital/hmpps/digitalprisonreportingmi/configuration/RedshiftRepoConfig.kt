package uk.gov.justice.digital.hmpps.digitalprisonreportingmi.configuration

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import software.amazon.awssdk.services.redshiftdata.RedshiftDataClient
import uk.gov.justice.digital.hmpps.digitalprisonreportinglib.config.RedshiftContextAwareExecutor
import uk.gov.justice.digital.hmpps.digitalprisonreportinglib.data.IdentifiedHelper
import uk.gov.justice.digital.hmpps.digitalprisonreportinglib.data.RedShiftSummaryTableHelper
import uk.gov.justice.digital.hmpps.digitalprisonreportinglib.service.TableIdGenerator

@Configuration
class RedshiftRepoConfig {
  @Bean
  @Primary
  @ConditionalOnProperty(
    name = ["dpr.lib.redshiftdataapi.enabled"],
    havingValue = "true",
  )
  fun overriddenRepository(
    redshiftDataClient: RedshiftDataClient,
    tableIdGenerator: TableIdGenerator,
    identifiedHelper: IdentifiedHelper,
    redShiftSummaryTableHelper: RedShiftSummaryTableHelper,
    redshiftContextAwareExecutor: RedshiftContextAwareExecutor,
    @Value("\${dpr.lib.redshiftdataapi.database:db}") database: String,
    @Value("\${dpr.lib.redshiftdataapi.clusterid:clusterId}") clusterId: String,
    @Value("\${dpr.lib.redshiftdataapi.secretarn:arn}") secretArn: String,
  ): uk.gov.justice.digital.hmpps.digitalprisonreportinglib.data.RedshiftDataApiRepository = uk.gov.justice.digital.hmpps.digitalprisonreportingmi.RedshiftDataApiRepository(
    redshiftDataClient,
    tableIdGenerator,
    identifiedHelper,
    redShiftSummaryTableHelper,
    redshiftContextAwareExecutor,
    database,
    clusterId,
    secretArn,
  )
}
