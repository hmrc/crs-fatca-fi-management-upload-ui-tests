/*
 * Copyright 2023 HM Revenue & Customs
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

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait}
import org.openqa.selenium.{By, WebDriver}
import org.scalactic.Prettifier.default
import org.scalatest.Assertion
import org.scalatest.matchers.should.Matchers
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.conf.TestConfiguration
import uk.gov.hmrc.ui.driver.BrowserDriver
import uk.gov.hmrc.ui.utils.IdGenerators

import java.time.Duration

trait BasePage extends BrowserDriver with Matchers with PageObject with IdGenerators {

  case class PageNotFoundException(message: String) extends Exception(message)

  val pageUrl: String
  val baseUrl: String                    = TestConfiguration.url("crs-fatca-fi-management-frontend") + ""
  val changeContactBaseUrl: String       = TestConfiguration.url("crs-fatca-registration-frontend") + ""
  val baseUrlForFileUpload: String       = TestConfiguration.url("crs-fatca-reporting-frontend") + "/report"
  val baseUrlForManualSubmission: String = TestConfiguration.url("crs-fatca-manual-submission-frontend")

  val submitButtonId: By   = By.id("submit")
  val yesRadioButtonId: By = By.id("value")
  val noRadioButtonId: By  = By.id("value-no")
  val headerTagName: By    = By.tagName("h1")
  val bannerTitleID: By    = By.id("govuk-notification-banner-title")
  val bannerSuccessID: By  = By.cssSelector(".govuk-panel__title")
  val valueInput: By       = By.id("value")

  private def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(2))
    .pollingEvery(Duration.ofMillis(200))

  def onPage(url: String = this.pageUrl): Unit = fluentWait.until(ExpectedConditions.urlToBe(url))

  def clickOnByXpath(xpath: By): Unit =
    driver.findElement(xpath).click()

  def checkH1(h1: String): Assertion =
    driver.findElement(headerTagName).getText should include(h1)

  def checkBannerText(): String = {
    val bannerElement = driver.findElement(bannerSuccessID)
    val bannerText    = bannerElement.getText
    bannerText
  }

  def submitById(): Unit = {
    onPage()
    click(submitButtonId)
  }

  def select(option: String, pageUrl: String = this.pageUrl): Unit = {
    onPage(pageUrl)

    val radioId = option.trim.toLowerCase match {
      case "yes" => yesRadioButtonId
      case "no"  => noRadioButtonId
      case other => throw new IllegalArgumentException(s"Invalid option: '$other'. Use 'Yes' or 'No'.")
    }

    click(radioId)
    click(submitButtonId)
  }

  def fillValueAndContinue(value: String): Unit = {
    fillFields((valueInput, value))
    click(submitButtonId)
  }

  def fillFields(fieldData: (By, String)*): Unit = {
    onPage()
    fieldData.foreach { case (locator, value) => sendKeys(locator, value) }
  }

  def clickOnLink(link: By): Unit = {
    onPage()
    click(link)
  }
}
