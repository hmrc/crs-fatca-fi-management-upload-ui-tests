package uk.gov.hmrc.ui.pages.provideContactDetailsPages

import uk.gov.hmrc.ui.pages.BasePage

object ContactDetailsNeededPage extends BasePage {
  override val pageUrl: String = changeContactBaseUrl + "/provide-contact/contact-details-needed"

  def navigateToContactDetailsNeededPage()
    : Unit = { //TODO: Remove this method after migrated user flow is fully implemented
    driver.navigate().to(pageUrl)
    onPage(pageUrl)
  }
}
