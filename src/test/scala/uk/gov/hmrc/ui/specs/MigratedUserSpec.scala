package uk.gov.hmrc.ui.specs

import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.pages.provideContactDetailsPages.*
import uk.gov.hmrc.ui.specs.tags.*

class MigratedUserSpec extends BaseSpec {

  Feature("Migrated user journey") {

    Scenario("Change contact details for migrated user", FiManagementTests) {
      Given("The user logs in as Auto Matched user")
      AuthLoginPage.loginAsOrganisationUser()
      Then("The user continues provide contact details journey")
      ContactDetailsNeededPage.navigateToContactDetailsNeededPage()
      ContactDetailsNeededPage.submitById()
      ReviewContactDetailsPage.select("No")
      NamePage.fillValueAndContinue("Tax team")
      EmailPage.fillValueAndContinue("tax.team@hmrc.com")
      HavePhonePage.select("Yes")
      PhonePage.fillValueAndContinue("07960185745")
      HaveSecondContactPage.select("Yes")
      SecondContactNamePage.fillValueAndContinue("Tax team2")
      SecondContactEmailPage.fillValueAndContinue("tax.team2@hmrc.com")
      SecondContactHavePhonePage.select("Yes")
      SecondContactPhonePage.fillValueAndContinue("07960185746")
      FiManagementFEDefaultPage.checkPage()
    }
  }
}
