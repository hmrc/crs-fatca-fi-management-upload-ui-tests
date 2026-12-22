/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.specs

import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.pages.provideContactDetailsPages.*
import uk.gov.hmrc.ui.specs.tags.*

class MigratedUserSpec extends BaseSpec {

  Feature("Migrated user journey") {

    Scenario("Change contact details for migrated user", FiManagementTests) {
      Given("The user logs in as Organisation user")
      AuthLoginPage.loginAsMigratedUser()
      When("The user provides contact details")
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
      And("The user submits the contact details")
      CheckAnswersPage.submitById()
      Then("Contact details updated page is displayed")
      ContactDetailsUpdatedPage.clickOnLink(ContactDetailsUpdatedPage.manageYourCrsAndFatcaReportsLink)
      ContactDetailsNeededPage.onPage()
    }
  }
}
