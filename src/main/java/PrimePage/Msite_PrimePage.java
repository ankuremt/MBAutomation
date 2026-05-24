package PrimePage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;
import utils.ConfigReader;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;

public class Msite_PrimePage extends TestBase {

	WebDriver driver;
	WebDriverWait wait;
	private ScrollUtils scrollUtils;
	primePages prime;
	private String orderNumber;

	public Msite_PrimePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
		prime = new primePages(driver);
	}

	By hamburger = By.xpath("//span[@class='mb-header__hamburger']");
	By verifyPrime = By.xpath("//div[contains(text(),'Pay Zero Commission | Save Time & Money')]");
	By clickOnRent = By.xpath("//div[contains(text(),'Rent')]");
	By clickOnCommercial = By.xpath("//div[contains(text(),'Commercial')]");
	By goToHomePage = By.xpath("//a[@class='mb-header__logo']");
	By selectPackagePro = By.xpath(
			"//div[@class='prime-pack__upgrade__item js-package package-gold package-domestic selected'] | //div[contains(@class,'package-gold')]");
	By continuePro = By.id("continue-body");
	By getStarted = By.xpath("//button[contains(text(),'Get Started')]");
	By next = By.xpath("//span[@class='swiper-pagination-bullet swiper-pagination-bullet-active']");
	By verifyName = By.xpath("//div[@class='prime-pack__testimonial__name']");
	By clickOnFree = By.xpath("//div[@class='package-domestic__upgrade__price']");
	By continueCTA = By.id("js-btn-pack-name");
	By Pg = By.xpath("//div[contains(text(),'PG')]");
	By clickOnContinueToBasicCTA = By.xpath("//span[contains(text(),'Basic')]");
	By clickOnOtherBank = By.xpath("//article[contains(text(),'Other Banks')]");
	By clickOnBOBBank = By.id("200");
	By proceedToPayCTA = By.id("50000160");
	By clickOnCancel = By.id("CUSTOM_CANCEL");
	By paymentFail = By.xpath("//div[@class='payment-fail__title']");
	By orderId = By.xpath("//span[@class='order-id']");
	By shortlist = By.xpath("//*[contains(text(),'Shortlist')]");
	By Allrequest = By.xpath("//li[contains(text(),'All Requests ')]");
	By Contacted = By.xpath("//li[contains(text(),'Contacted ')]");
	By shortListed = By.xpath("//li[contains(text(),'Shortlisted')]");
	By bookSiteVisit = By.xpath("//a[contains(text(),'Book Site Visit')]");
	By text = By.xpath("//div[contains(text(),'Select your proposed time slot')]");
	By accepted = By.id("filter-tab-Accepted");
	By closePopUp = By.xpath("//div[contains(@class,'hi-popup__close')]");
	By searchCTA = By.xpath("//div[@class='mb-search__btn']");
	By reload = By.id("reload-button");
	By viewProperty = By.xpath("//div[@class='search-filter__btn-wrap']");
	By selectOwner = By.id("smarttopOwner");
	By contactOwner = By.xpath("//span[contains(text(),'Contact Owner')]");
	By skip = By.xpath("//div[contains(text(),'Skip')]");
	By verifyoneContactText = By.xpath("//div[contains(text(),'1 Contact will be used from your Prime Account')]");
	By pendingFilter = By.id("filter-tab-Pending");
	By unlockNoWithPrime = By.xpath("//span[contains(text(),'Unlock No. with Prime ')]");
	By callNow = By.xpath("//div[contains(text(),'Call Now')]");
	By secondCallNow = By.xpath("//a[contains(text(),'Call Now')]");
	By verifyPhoneNumber = By.xpath("//div[@class='paypopup__number']");
	By notNow = By.xpath("//div[@class='view-ph-confirm-new_ctasolid']");
	By verifyPrimeOnOwner = By.xpath("//span[contains(text(),'MB PRIME')]");
	By chatbot = By.xpath("//a[contains(text(),'Chat with Us')]");
	By checkMarketValue = By.xpath("//div[contains(text(),'Check Market Value')]");
	// By propertyPrice = By.xpath("//div[contains(@class,'m-srp-card__price')]");
	By siteVisitCTA = By.xpath("//span[contains(text(),'Book Site Visit')]");
	By propertyCards = By.xpath("//div[contains(@class,'my-aty_byr-crd')]");

	By propertyPrice = By.xpath(".//div[contains(text(),'₹')]");

	public boolean verifyPrimeBuy() {
		scrollUtils.scrollToElement(hamburger);
		wait.until(ExpectedConditions.visibilityOfElementLocated(hamburger)).click();
		return wait.until(ExpectedConditions.visibilityOfElementLocated(hamburger)).isDisplayed();
	}

	public boolean clickOnPrimeBuy() throws InterruptedException {
		scrollUtils.scrollToElement(hamburger);
		wait.until(ExpectedConditions.visibilityOfElementLocated(hamburger)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPrime)).click();
		TabSwitch.switchToChildTabs();
		return driver.getCurrentUrl().contains("mbprime");
	}

	public boolean primeUrl() throws InterruptedException {
		driver.get("https://www.magicbricks.com/mbprime/primePackages?ptype=undefined&category=B&cityCnd=null&nri=N");
		TabSwitch.setMainWindowHandle();
		return driver.getCurrentUrl().contains("mbprime");

	}

	public boolean clickOnPrimeRent() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnRent)).click();
		scrollUtils.scrollToElement(hamburger);
		wait.until(ExpectedConditions.visibilityOfElementLocated(hamburger)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPrime)).click();
		TabSwitch.switchToChildTabs();
		return driver.getCurrentUrl().contains("mbprime");
	}

	public boolean clickOnPrimeCommercial() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnCommercial)).click();
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(hamburger));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPrime)).click();
		TabSwitch.switchToChildTabs();
		return driver.getCurrentUrl().contains("mbprime");
	}

	public boolean checkRadioButton() {
		scrollUtils.scrollToElementCenter(selectPackagePro);
		WebElement proPackage = wait.until(ExpectedConditions.visibilityOfElementLocated(selectPackagePro));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", proPackage);
		String updatedText = wait.until(ExpectedConditions.visibilityOfElementLocated(continuePro)).getText();
		logger.info(updatedText);
		return updatedText.contains("Pro");
	}

	public boolean getStartedCTA() {
		scrollUtils.scrollToElement(getStarted);
		wait.until(ExpectedConditions.elementToBeClickable(getStarted)).click();
		WebElement started = wait.until(ExpectedConditions.elementToBeClickable(getStarted));
		return started.isDisplayed();
	}

	public boolean previousNext() {
		scrollUtils.scrollToElement(next);
		wait.until(ExpectedConditions.elementToBeClickable(next)).click();
		wait.until(ExpectedConditions.elementToBeClickable(next)).click();
		WebElement name = wait.until(ExpectedConditions.elementToBeClickable(verifyName));
		return name.isDisplayed();
	}

	public boolean freeCheckRadioButton() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnFree)).click();
		String updatedText = wait.until(ExpectedConditions.visibilityOfElementLocated(continueCTA)).getText();
		logger.info(updatedText);
		return updatedText.contains("Free");
	}

	public boolean verifyPrimeNotAvailableForPG() {
		scrollUtils.scrollToElement(Pg);
		wait.until(ExpectedConditions.visibilityOfElementLocated(Pg)).click();
		scrollUtils.scrollToElement(hamburger);
		wait.until(ExpectedConditions.visibilityOfElementLocated(hamburger)).click();
		List<WebElement> prime = driver.findElements(verifyPrime);
		return prime.isEmpty();
	}

	public boolean continueWithBasicClick() {
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnContinueToBasicCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		scrollUtils.scrollToElement(clickOnOtherBank);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnOtherBank)).click();

		scrollUtils.scrollToElement(clickOnBOBBank);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBOBBank)).click();
		scrollUtils.scrollToElement(proceedToPayCTA);
		wait.until(ExpectedConditions.elementToBeClickable(proceedToPayCTA)).click();
		scrollUtils.scrollToElement(clickOnCancel);

		while (driver.findElements(paymentFail).isEmpty()) {
			wait.until(ExpectedConditions.elementToBeClickable(clickOnCancel)).click();
			wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(paymentFail),
					ExpectedConditions.elementToBeClickable(clickOnCancel)));
		}

		WebElement prime = wait.until(ExpectedConditions.visibilityOfElementLocated(paymentFail));

		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
			shortWait.until(ExpectedConditions.visibilityOfElementLocated(orderId));
		} catch (Exception e) {
			driver.navigate().refresh();
			wait.until(ExpectedConditions.visibilityOfElementLocated(orderId));
		}
		orderNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(orderId)).getText();
		System.out.println("Order ID is : " + orderNumber);
		return prime.isDisplayed();
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public boolean diffRequest() {
		scrollUtils.scrollToElement(shortlist);
		for (int i = 0; i < 3; i++) {
			wait.until(ExpectedConditions.elementToBeClickable(shortlist)).click();
			try {
				By continueToSite = By.xpath("//button[contains(text(),'Continue to site')]");
				wait.until(ExpectedConditions.elementToBeClickable(continueToSite)).click();
			} catch (Exception e) {

			}
			if (!driver.getPageSource().contains("ERR_TOO_MANY_REDIRECTS")) {
				break;
			}
			driver.navigate().refresh();
		}
		WebElement request1 = wait.until(ExpectedConditions.visibilityOfElementLocated(Allrequest));
		WebElement request2 = wait.until(ExpectedConditions.visibilityOfElementLocated(Contacted));
		WebElement request3 = wait.until(ExpectedConditions.visibilityOfElementLocated(shortListed));
		return request1.isDisplayed() && request2.isDisplayed() && request3.isDisplayed();
	}

	public boolean validateBookSiteVisit() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(accepted)).click();
		List<WebElement> bookVisit = driver.findElements(bookSiteVisit);
		if (bookVisit.isEmpty() || !bookVisit.get(0).isDisplayed()) {
			System.out.println("Book Site visit CTA is not available");
			return false;
		}
		WebElement book = wait.until(ExpectedConditions.visibilityOf(bookVisit.get(0)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", book);
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", book);
		Thread.sleep(3000);
		WebElement unlockNo = wait.until(ExpectedConditions.elementToBeClickable(text));
		return unlockNo.isDisplayed();
	}

	public boolean verifyOverlayScreen() {
		return driver.getCurrentUrl().contains("primedashboard");
	}

	public boolean selectOwnerAndContact() {
		TestUtil.waitForPageToLoad(driver);
		scrollUtils.scrollToElement(selectOwner);
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(selectOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);
		WebElement owner = wait.until(ExpectedConditions.visibilityOfElementLocated(contactOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", owner);

		WebElement skips = wait.until(ExpectedConditions.visibilityOfElementLocated(skip));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", skips);

		WebElement text = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyoneContactText));
		return text.isDisplayed();

	}

	public void clickOnSearch() {
		if (driver.findElements(closePopUp).size() > 0 && driver.findElement(closePopUp).isDisplayed()) {
			wait.until(ExpectedConditions.elementToBeClickable(closePopUp)).click();
		}
		scrollUtils.scrollToElement(searchCTA);
		WebElement CTA = wait.until(ExpectedConditions.visibilityOfElementLocated(searchCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", CTA);
		wait.until(ExpectedConditions.visibilityOfElementLocated(viewProperty)).click();
		driver.get(ConfigReader.getProperty("SRPURL"));
		if (driver.findElements(reload).size() > 0 && driver.findElement(reload).isDisplayed()) {
			wait.until(ExpectedConditions.elementToBeClickable(reload)).click();
		}
	}

	public boolean verifyPendingrequests() throws InterruptedException {

		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		List<WebElement> unlockButtons = driver.findElements(unlockNoWithPrime);
		if (unlockButtons.isEmpty() || !unlockButtons.get(0).isDisplayed()) {
			System.out.println("Unlock No CTA is not available");

			return false;
		}
		WebElement unlock = wait.until(ExpectedConditions.visibilityOf(unlockButtons.get(0)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", unlock);
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", unlock);
		Thread.sleep(3000);
		WebElement firstCallNow = wait.until(ExpectedConditions.visibilityOfElementLocated(callNow));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", firstCallNow);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstCallNow);
		WebElement secondCall = wait.until(ExpectedConditions.visibilityOfElementLocated(secondCallNow));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", secondCall);

		WebElement phoneNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPhoneNumber));
		return phoneNumber.isDisplayed();
	}

	public boolean verifyPendingNotNow() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfElementLocated(pendingFilter));
		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		List<WebElement> unlockButtons = driver.findElements(unlockNoWithPrime);
		if (unlockButtons.isEmpty() || !unlockButtons.get(0).isDisplayed()) {
			System.out.println("Unlock No CTA is not available");

			return false;
		}
		WebElement unlock = wait.until(ExpectedConditions.visibilityOf(unlockButtons.get(0)));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", unlock);
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", unlock);
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(notNow)).click();
		WebElement unlockNo = wait.until(ExpectedConditions.elementToBeClickable(unlockNoWithPrime));
		return unlockNo.isDisplayed();
	}

	public boolean selectOwner() {
		TestUtil.waitForPageToLoad(driver);
		scrollUtils.scrollToElement(selectOwner);
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(selectOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);

		WebElement unlockNo = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPrimeOnOwner));
		return unlockNo.isDisplayed();

	}

	public boolean chatbotIcon() throws InterruptedException {
		WebElement bot = wait.until(ExpectedConditions.elementToBeClickable(chatbot));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", bot);
		Thread.sleep(5000);

		if (driver.findElements(By.xpath("//*[contains(text(),'Magicbricks')]")).size() > 0) {
			return true;
		}
		driver.switchTo().defaultContent();

		return false;
	}

	public boolean verifyPropworth() {
		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		scrollUtils.scrollToElement(checkMarketValue);
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(checkMarketValue));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);
		wait.until(driver -> driver.getWindowHandles().size() > 0);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		return driver.getCurrentUrl().contains("property-estimation");

	}

	public void clickOnSearchAndVerify() {
		scrollUtils.scrollToElement(searchCTA);
		WebElement CTA = wait.until(ExpectedConditions.visibilityOfElementLocated(searchCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", CTA);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='auto-suggest__tag-text']"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='auto-suggest__tag-close']")))
				.click();
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//input[@class='auto-suggest__input topCityLocality']")))
				.sendKeys("Bangalore");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='auto-suggest__drop-down__item']")))
				.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='search-filter__done']"))).click();
		scrollUtils.scrollUntilVisible(viewProperty);
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(viewProperty));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);

	}

	public boolean validateBookSiteVisits() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(accepted)).click();
		Thread.sleep(5000);
		List<WebElement> cards = driver.findElements(By.xpath("//div[contains(@class,'my-aty_byr-crd')]"));
		if (cards.isEmpty()) {
			System.out.println("No cards found");
			return false;
		}
		for (WebElement card : cards) {
			try {
				String priceText = card.findElement(By.xpath(".//*[contains(text(),'₹')]")).getText().replace("₹", "")
						.replace(",", "").trim();
				double value = 0;
				if (priceText.contains("Lac")) {
					value = Double.parseDouble(priceText.replace("Lac", "").trim());
				} else if (priceText.contains("Cr")) {
					value = Double.parseDouble(priceText.replace("Cr", "").trim()) * 100;
				}
				if (value > 80) {
					WebElement book = card.findElement(By.xpath(".//a[contains(text(),'Book Site Visit')]"));
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", book);
					Thread.sleep(2000);
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", book);
					return true;
				}
			} catch (Exception e) {
			}
		}
		return false;
	}

}
