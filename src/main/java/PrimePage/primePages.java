package PrimePage;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;
import postProperty.DbPropertyValidation;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;
import utils.CaptchaLogin;
import utils.ConfigReader;
import utils.CookieUtils;

public class primePages extends TestBase {
	private ScrollUtils scrollUtils;
	WebDriverWait wait;
	private CaptchaLogin captchaUtils;

	public primePages(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.scrollUtils = new ScrollUtils(driver, 10);
		this.captchaUtils = new CaptchaLogin(driver);
	}

	By MbPrime = By.xpath("//a[contains(text(),'MB Prime')]");
	By prime = By.xpath("//div[contains(@class,'mb-srp__card')]//*[contains(text(),'MB PRIME')]");
	By rentTab = By.id("tabRENT");
	By plotTab = By.id("tabPLOT");
	By commercialTab = By.id("tabCOMM");
	By joinNow = By.xpath("//a[contains(text(),'Join Now')]");
	By primeLandingBanner = By.id("continue-body");
	By verifyPrime = By.xpath("//div[contains(text(),'MB ')]");
	By selectPackagePro = By.xpath("//div[contains(text(),'Pro ')]");
	By continueCTA = By.id("continue-body");
	By RequestACallback = By.xpath("//a[contains(text(),'Request a Callback')]");
	By contactFormPopup = By.xpath("//div[contains(@class,'mb-form__container')]");
	By continueCTAOnGrid = By.xpath("//a[contains(text(),'Continue')]");
	By clickOnFree = By.xpath("(//div[contains(text(),'Free')])[2]");
	By gotoBasic = By.xpath("(//div[contains(text(),'Basic ')])");
	By clickOnContinueToBasicCTA = By.xpath("(//span[contains(text(),'Basic')])");
	By username = By.id("user-name");
	By useremail = By.id("user-email");
	By userMobile = By.id("user-mobile");
	By clickOnontinue = By.xpath("(//a[contains(text(),'Continue')])[2]");
	By howerOnLogin = By.xpath("//a[contains(text(),'Login')]");
	By clickOnLogin = By.xpath("//a[contains(text(),'Login/Sign Up')]");
	By clickOnAgent = By.xpath("(//label[@class='filter__component__item__label'])[2]");
	By mobilenumber = By.xpath("(//input[@class='m-login__input'])[1]");
	By pswd = By.xpath("(//input[@class='m-login__input'])[2]");
	By loginButton = By.xpath("(//div[@class='m-login__fieldset'])[8]");
	By verifyPrimeAfterLogin = By.xpath("(//span[contains(text(),'Prime')])[2]");
	By clickCross = By.xpath("//div[@class='onmodal__cross']");
	By clickOnKnowMore = By.xpath("//a[contains(text(),'Know more')]");
	By closePopUp = By.xpath("//div[contains(@class,'hi-popup__close')]");
	By clickOnNetbanking = By.id("50000027");
	By clickOnBOBBank = By.id("296");
	By proceedToPayCTA = By.id("1982");
	By clickOnCancel = By.id("CUSTOM_CANCEL");
	By paymentFail = By.xpath("//div[@class='payment-fail__title']");
	By orderId = By.xpath("//span[@class='order-id']");
	By MbLogo = By.xpath("//a[@class='mb-header__main__logo__link']");
	By mbprimeLogo = By.xpath(
			"//a[@class='mb-header__main__logo__link mbprime-logo'] | //a[@class='mb-header__main__logo__link'] | //a[@data-testid='header-logo-link']");
	By searchCTA = By.xpath("//div[@class='mb-search__btn']");
	By shortList = By.xpath("//span[contains(text(),'Shortlist')]");
	By clickOnShortlistProperties = By.xpath("//a[contains(text(),'View Your Shortlisted Properties')]");
	By Allrequest = By.xpath("//li[contains(text(),'All Requests ')]");
	By Contacted = By.xpath("//li[contains(text(),'Contacted ')]");
	By shortlisted = By.xpath("//li[contains(text(),'Shortlisted')]");
	By nextArrow = By.xpath("//div[contains(@class,'swiper-button-next')]");
	By requestPropertyCTA = By
			.xpath("//div[contains(@class,'swiper-slide-active')]//div[contains(text(),'Request Property Visit')]");
	By reload = By.id("reload-button");
	By lastScreen = By
			.xpath("//div[contains(@class,'swiper-slide-active')]//div[contains(text(),\"You're all caught up!\")]");
	By backArrow = By.xpath("//div[@class='cards-heading__back']");
	By ApprovedCards = By.xpath("//div[@class='my-aty_byr-crd_top']");
	By fifthCard = By.xpath("(//div[@class='mb-srp__card__container'])[5]");
	By tenthCard = By.xpath("(//div[@class='mb-srp__card__container'])[10]");
	By fifttenthCard = By.xpath("(//div[@class='mb-srp__card__container'])[15]");
	By ExclusiveOwnerPoperty = By.xpath("//div[contains(text(),'Exclusive properties Directly by Owners')]");
	By lockedCard = By.xpath("(//div[contains(@class,'mb-srp__owner-collection__card')])[1]");
	By mbPrime = By.xpath("//a[contains(@class, 'prime-user')]/span");
	By postedby = By.xpath("//div[contains(text(),'Posted By')]");
	By selectOwner = By.xpath("//label[@for='inputListings_inputListings_I']");
	// By Done = By.xpath("(//div[@class='filter__component__cta-done'])[6]");
	By Done = By.xpath("(//div[contains(@class,'filter__component__cta-done') and text()='Done'])[6]");
	By contactOwner = By.xpath("//span[contains(text(),'Contact Owner')]");
	By skip = By.xpath("//div[contains(text(),'Skip')]");
	By verifyoneContactText = By.xpath("//div[contains(text(),'1 Contact will be used from your Prime Account')]");
	By pendingFilter = By.id("filter-tab-Pending");
	By unlockNoWithPrime = By.xpath("//span[contains(text(),'Unlock No. with Prime ')]");
	By callNow = By.xpath("//div[contains(text(),'Call Now')]");
	By secondCallNow = By.xpath("//a[contains(text(),'Call Now')]");
	By verifyPhoneNumber = By.xpath("//div[@class='paypopup__number']");
	By allRequest = By.id("m-tab-AllRequests");
	By notNow = By.xpath("//div[@class='view-ph-confirm-new_ctasolid']");
	By iwillWait = By.xpath("//a[contains(concat(' ', normalize-space(@class), ' '), ' paypopupnew__cta ')][1]");
	By accepted = By.id("filter-tab-Accepted");
	By bookSiteVisit = By.xpath("//a[contains(text(),'Book Site Visit')]");
	By text = By.xpath("//div[contains(text(),'Select your proposed time slot')]");
	By verifyPrimeOnOwner = By.xpath("//span[contains(text(),'MB PRIME')]");
	By clickOnCity = By.xpath("//div[@class='mb-search__tag-t']");
	By clickOnCityName = By.xpath("//div[@class='mb-search__tag-t']");
	By removeCity = By.xpath("//div[@class='mb-search__tag-close']");
	By enterBangalore = By.id("keyword");
	By selectBangalore = By.xpath("//div[@class='mb-search__auto-suggest__item']");
	By primeGridClose = By.xpath("//a[@class='prim-grid-pop__closeLink']");
	By inactivityPopup = By.xpath("//a[@class='prim-grid-pop__closeLink']");
	By getStarted = By.xpath("//button[contains(text(),'Get Started')]");
	By next = By.xpath("//div[@class='swiper-button-next']");
	By previous = By.xpath("//div[@class='swiper-button-prev']");
	By verifyName = By.xpath("//div[@class='prime-pack__testimonial__name']");
	By chatbot = By.xpath("//a[@class='preview_icon sb_new_chat']");
	By Pg = By.id("tabPG");
	By verifyPendingCard = By.xpath("//div[@class='my-aty_byr-crd_top']");
	By clickOnPhoto = By.xpath("//a[@class='view-photo']");
	By checkMarketValue = By.xpath("//div[contains(text(),'Check Market Value')]");
	By declineTab = By.id("filter-tab-Denied");
	By clickOnSimilarProperties = By.xpath("//a[contains(text(),'View Similar Properties')]");
	By callOwnerNow = By.xpath("//div[@class='slotcard__callowner ']");
	By viewAllPhoneNumber = By.xpath("//a[contains(text(),'View All Phone Numbers')]");
	By upgradeToPrime = By.xpath("//a[contains(text(),'Upgrade to Prime')]");
	By requestAccepted = By.xpath("//span[contains(text(),'REQUEST ACCEPTED')]");
	By contactDetails = By.xpath("//span[contains(text(),'CONTACT DETAILS - REQUESTED')]");
	By declineTag = By.xpath("//span[contains(text(),'REQUEST DECLINED')]");
	By verifyMbPrime = By.xpath("//li[@class='bdr link-mb-prime show-prime-default']");
	By verifyMbprimeOnGrid = By.xpath("//div[@class='prime-pack__intro__head']");
	By clickOnDate = By.xpath("(//div[contains(@class,'slot__avl__date__radio')])[2]//label");
	By clickOnTime = By.xpath("(//div[contains(@class,'slot__avl__time__radio')])[1]//label");
	By confirmNowCTA = By.xpath("//span[contains(text(),'Confirm Now')]");
	By clickOnNo = By.xpath("//span[@class='bro_sec_cfws']");
	By callNowClick = By.xpath("//span[contains(text(),'Call Now')]");

	// methods
	public boolean visibiltyOfPrimeBanner() {
		scrollUtils.scrollToElement(MbPrime);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(MbPrime)).isDisplayed();

	}

	public boolean visibiltyOfPrimeBannerOnSRP() {
		WebElement primeLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(mbPrime));
		return primeLogo.isDisplayed();
	}

	public boolean primeVerificationOnBuy() throws InterruptedException {
		scrollUtils.scrollToElement(MbPrime);
		WebElement primeBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(MbPrime));
		Actions act = new Actions(driver);
		act.moveToElement(primeBanner).perform();
		WebElement joinBtn = wait.until(ExpectedConditions.elementToBeClickable(joinNow));
		act.moveToElement(joinBtn).click().perform();
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		return driver.getCurrentUrl().contains("primePackages");
	}

	// 8826350580

	public boolean primeVerificationOnRent() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(rentTab)).click();
		scrollUtils.scrollToElement(MbPrime);
		WebElement primeBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(MbPrime));
		Actions act = new Actions(driver);
		act.moveToElement(primeBanner).perform();
		WebElement joinBtn = wait.until(ExpectedConditions.elementToBeClickable(joinNow));
		act.moveToElement(joinBtn).click().perform();
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		return driver.getCurrentUrl().contains("primePackages");

	}

	public void clickOnRent() {
		wait.until(ExpectedConditions.elementToBeClickable(rentTab)).click();

	}

	public boolean primeVerificationOnPlot() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(plotTab)).click();
		scrollUtils.scrollToElement(MbPrime);
		WebElement primeBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(MbPrime));
		Actions act = new Actions(driver);
		act.moveToElement(primeBanner).perform();
		WebElement joinBtn = wait.until(ExpectedConditions.elementToBeClickable(joinNow));
		act.moveToElement(joinBtn).click().perform();
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		return driver.getCurrentUrl().contains("primePackages");
	}

	public boolean primeVerificationOnCommercial() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(commercialTab)).click();
		scrollUtils.scrollToElement(MbPrime);
		WebElement primeBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(MbPrime));
		Actions act = new Actions(driver);
		act.moveToElement(primeBanner).perform();
		WebElement joinBtn = wait.until(ExpectedConditions.elementToBeClickable(joinNow));
		act.moveToElement(joinBtn).click().perform();
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		return driver.getCurrentUrl().contains("primePackages");
	}

	public boolean verifyPrimeNotAvailableForPG() {
		scrollUtils.scrollToElement(Pg);
		WebElement pgTab = wait.until(ExpectedConditions.visibilityOfElementLocated(Pg));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", pgTab);
		List<WebElement> prime = driver.findElements(MbPrime);
		return prime.isEmpty();
	}

	public boolean verifyPrimeNotAvailableForPg() {
		scrollUtils.scrollToElement(Pg);
		WebElement pgTab = wait.until(ExpectedConditions.visibilityOfElementLocated(Pg));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", pgTab);
		List<WebElement> prim = driver.findElements(prime);
		return prim.isEmpty();
	}

	public boolean checkRadioButton() {
		wait.until(ExpectedConditions.elementToBeClickable(selectPackagePro)).click();
		String updatedText = wait.until(ExpectedConditions.visibilityOfElementLocated(continueCTA)).getText();
		logger.info(updatedText);
		return updatedText.contains("Pro");

	}

	public boolean requestCallBackCTA() {
		wait.until(ExpectedConditions.elementToBeClickable(RequestACallback)).click();
		boolean isPopupVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(contactFormPopup))
				.isDisplayed();
		boolean isContinueVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(continueCTA))
				.isDisplayed();

		return isPopupVisible && isContinueVisible;
	}

	public boolean freeCheckRadioButton() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnFree)).click();
		String updatedText = wait.until(ExpectedConditions.visibilityOfElementLocated(continueCTA)).getText();
		logger.info(updatedText);
		return updatedText.contains("Free");

	}

	public boolean BasicPackage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(gotoBasic));
		String updatedText = wait.until(ExpectedConditions.visibilityOfElementLocated(continueCTA)).getText();
		logger.info(updatedText);
		return updatedText.contains("Basic");
	}

	public void verifyContactform(String userName, String mobile, String email) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnContinueToBasicCTA)).click();
		wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys(userName);
		wait.until(ExpectedConditions.elementToBeClickable(useremail)).sendKeys(email);
		wait.until(ExpectedConditions.elementToBeClickable(userMobile)).sendKeys(mobile);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnontinue)).click();
	}

	public boolean verifyPrimeAfterLogin() {
		WebElement prime = wait.until(ExpectedConditions.elementToBeClickable(verifyPrimeAfterLogin));
		return prime.isDisplayed();
	}

	public boolean verifyPGIPage() throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.tagName("body")), 0, 0).perform();
		if (driver.findElements(closePopUp).size() > 0) {
			wait.until(ExpectedConditions.elementToBeClickable(closePopUp)).click();
		}
		scrollUtils.scrollToElement(clickOnKnowMore);
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnKnowMore));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		return driver.getCurrentUrl().contains("payments.juspay.in");
	}

	public boolean continueWithBasicClick() {
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnContinueToBasicCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		scrollUtils.scrollToElement(clickOnNetbanking);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnNetbanking)).click();
		scrollUtils.scrollToElement(clickOnBOBBank);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBOBBank)).click();
		scrollUtils.scrollToElement(proceedToPayCTA);
		wait.until(ExpectedConditions.elementToBeClickable(proceedToPayCTA)).click();
		scrollUtils.scrollToElement(clickOnCancel);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnCancel)).click();

		WebElement prime = wait.until(ExpectedConditions.elementToBeClickable(paymentFail));

		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
			shortWait.until(ExpectedConditions.visibilityOfElementLocated(orderId));
		} catch (Exception e) {
			driver.navigate().refresh();
			wait.until(ExpectedConditions.visibilityOfElementLocated(orderId));
		}
		String orderNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(orderId)).getText();
		System.out.println("Order ID is : " + orderNumber);
		return prime.isDisplayed();
	}

	public boolean continueWithBasicClickDB() {
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnContinueToBasicCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		scrollUtils.scrollToElement(clickOnNetbanking);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnNetbanking)).click();
		scrollUtils.scrollToElement(clickOnBOBBank);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBOBBank)).click();
		scrollUtils.scrollToElement(proceedToPayCTA);
		wait.until(ExpectedConditions.elementToBeClickable(proceedToPayCTA)).click();
		scrollUtils.scrollToElement(clickOnCancel);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnCancel)).click();

		WebElement prime = wait.until(ExpectedConditions.elementToBeClickable(paymentFail));

		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
			shortWait.until(ExpectedConditions.visibilityOfElementLocated(orderId));
		} catch (Exception e) {
			driver.navigate().refresh();
			wait.until(ExpectedConditions.visibilityOfElementLocated(orderId));
		}
		String orderNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(orderId)).getText();
		System.out.println("Order ID is : " + orderNumber);
		DbPropertyValidation dbValidation = new DbPropertyValidation();
		dbValidation.validatePaymentFailureDB(orderNumber);
		return prime.isDisplayed();
	}

	public void moveCursor() {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.tagName("body")), 0, 0).perform();
	}

	public boolean primeVerificationOnBuyLatestTab() throws InterruptedException {
		WebElement primeBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(MbPrime));
		Actions act = new Actions(driver);
		act.moveToElement(primeBanner).perform();
		WebElement joinBtn = wait.until(ExpectedConditions.elementToBeClickable(joinNow));
		act.moveToElement(joinBtn).click().perform();
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		TestUtil.waitForPageToLoad(driver);
		return driver.getCurrentUrl().contains("primePackages");
	}

	public void gotoHomePage() {
		TestUtil.waitForPageToLoad(driver);
		WebElement mb = wait.until(ExpectedConditions.elementToBeClickable(mbprimeLogo));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", mb);

	}

	public void clickOnSearch() {
		if (driver.findElements(closePopUp).size() > 0 && driver.findElement(closePopUp).isDisplayed()) {
			wait.until(ExpectedConditions.elementToBeClickable(closePopUp)).click();
		}
		scrollUtils.scrollToElement(searchCTA);
		WebElement CTA = wait.until(ExpectedConditions.visibilityOfElementLocated(searchCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", CTA);
		if (driver.findElements(reload).size() > 0 && driver.findElement(reload).isDisplayed()) {
			wait.until(ExpectedConditions.elementToBeClickable(reload)).click();
		}
	}

	public void shortlist() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(shortList));
		WebElement list = wait.until(ExpectedConditions.visibilityOfElementLocated(shortList));
		Actions shortlist = new Actions(driver);
		shortlist.moveToElement(list).perform();
		scrollUtils.scrollToElement(clickOnShortlistProperties);
		WebElement shortlistCTA = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnShortlistProperties));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", shortlistCTA);
	}

	public boolean diffRequest() {
		try {
			By continueToSite = By.xpath("//button[contains(text(),'Continue to site')]");
			wait.until(ExpectedConditions.elementToBeClickable(continueToSite)).click();
		} catch (Exception e) {
		}
		if (driver.getPageSource().contains("ERR_TOO_MANY_REDIRECTS")) {
			driver.navigate().refresh();
		}
		WebElement request1 = wait.until(ExpectedConditions.elementToBeClickable(Allrequest));
		WebElement request2 = wait.until(ExpectedConditions.elementToBeClickable(Contacted));
		WebElement request3 = wait.until(ExpectedConditions.elementToBeClickable(shortList));
		return request1.isDisplayed() && request2.isDisplayed() && request3.isDisplayed();
	}

	public boolean verifyAllRequest() {
		wait.until(ExpectedConditions.elementToBeClickable(Allrequest)).click();
		while (true) {
			if (driver.findElements(requestPropertyCTA).size() > 0) {
				boolean isVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(requestPropertyCTA))
						.isDisplayed();
				if (isVisible) {
					System.out.println("Request Property CTA is available");
					return true;
				}
			}
			if (driver.findElements(lastScreen).size() > 0) {
				System.out.println("Request Property CTA is not available");
				return false;
			}
			wait.until(ExpectedConditions.elementToBeClickable(nextArrow)).click();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {

			}
		}
	}

	public boolean verifyOverlayScreen() {
		WebElement card = wait.until(ExpectedConditions.visibilityOfElementLocated(ApprovedCards));
		return driver.getCurrentUrl().contains("primedashboard") | card.isDisplayed();
	}

	public boolean primeGridOnSRP() throws Exception {
		Actions actions = new Actions(driver);
		for (int i = 0; i < 35; i++) {
			actions.sendKeys(Keys.PAGE_DOWN).perform();
			Thread.sleep(3000);
			actions.moveByOffset(10, 10).perform();
			Thread.sleep(1000);
			String pageSource = driver.getPageSource();
			System.out.println("Scroll Count : " + i);
			if (pageSource.contains("Exclusive properties Directly by Owners")) {
				System.out.println("Prime Grid Section Found");
				WebElement clickableCard = wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@class='mb-srp__owner-collection__card__lock']")));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
						clickableCard);

				Thread.sleep(2000);

				clickableCard.click();

				Thread.sleep(8000);

				ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

				if (tabs.size() > 1) {
					driver.switchTo().window(tabs.get(1));
				}

				TestUtil.waitForPageToLoad(driver);

				return driver.getCurrentUrl().contains("mbprime");
			}
		}

		return false;
	}

	public boolean verifyMbPrimeLogo() {
		if (driver.findElements(closePopUp).size() > 0) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(closePopUp));
			wait.until(ExpectedConditions.elementToBeClickable(closePopUp)).click();
		}
		if (driver.findElements(reload).size() > 0) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(reload));
			wait.until(ExpectedConditions.elementToBeClickable(reload)).click();
		}
		WebElement mbprime = wait.until(ExpectedConditions.visibilityOfElementLocated(mbPrime));
		return mbprime.isDisplayed();
	}

	public boolean selectOwnerAndContact() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(postedby));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);
		Thread.sleep(2000);
		((JavascriptExecutor) driver)
				.executeScript("document.querySelector(\"label[for='inputListings_inputListings_I']\").click();");
		Thread.sleep(1000);
		((JavascriptExecutor) driver).executeScript("document.body.click();");

		WebElement owner = wait.until(ExpectedConditions.visibilityOfElementLocated(contactOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", owner);

		WebElement skips = wait.until(ExpectedConditions.visibilityOfElementLocated(skip));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", skips);

		WebElement text = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyoneContactText));
		return text.isDisplayed();
	}

	public boolean selectOwnerAndContactRent() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(postedby));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);
		Thread.sleep(2000);
		((JavascriptExecutor) driver)
				.executeScript("document.querySelector(\"label[for='inputListings_inputListings_I']\").click();");
		Thread.sleep(1000);
		((JavascriptExecutor) driver).executeScript("document.body.click();");

		WebElement owner = wait.until(ExpectedConditions.visibilityOfElementLocated(contactOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", owner);

		((JavascriptExecutor) driver).executeScript("document.body.click();");

		WebElement okay = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Okay, I Understand')]")));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", okay);

		WebElement skips = wait.until(ExpectedConditions.visibilityOfElementLocated(skip));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", skips);

		WebElement sk = wait.until(ExpectedConditions.visibilityOfElementLocated(callNowClick));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", sk);

		wait.until(driver -> driver.getWindowHandles().size() > 1);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}

		return driver.getCurrentUrl().contains("primedashboard");
	}

	public void selectOwnerAndContactPrime() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(postedby));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);
		Thread.sleep(3000);
		((JavascriptExecutor) driver)
				.executeScript("document.querySelector(\"label[for='inputListings_inputListings_I']\").click();");
		Thread.sleep(1000);
		((JavascriptExecutor) driver).executeScript("document.body.click();");
		WebElement owner = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Unlock with Prime')]")));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", owner);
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

	public boolean checkForPending() {
		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		List<WebElement> cards = driver.findElements(verifyPendingCard);
		if (cards.isEmpty() || !cards.get(0).isDisplayed()) {
			System.out.println("cards is not available");
			return false;
		}
		WebElement cardss = wait.until(ExpectedConditions.elementToBeClickable(cards.get(0)));
		return cardss.isDisplayed();
	}

	public boolean verifyPendingNotNow() throws InterruptedException {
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

	public boolean iwillwait() throws InterruptedException {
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
		WebElement iwill = wait.until(ExpectedConditions.visibilityOfElementLocated(iwillWait));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", iwill);
		WebElement unlockNo = wait.until(ExpectedConditions.elementToBeClickable(unlockNoWithPrime));
		return unlockNo.isDisplayed();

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

	public boolean selectOwner() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(postedby));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);
		Thread.sleep(2000);
		((JavascriptExecutor) driver)
				.executeScript("document.querySelector(\"label[for='inputListings_inputListings_I']\").click();");
		Thread.sleep(1000);
		((JavascriptExecutor) driver).executeScript("document.body.click();");
		WebElement unlockNo = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPrimeOnOwner));
		return unlockNo.isDisplayed();
	}

	public void changeCity() throws InterruptedException {
		WebElement posted = wait.until(ExpectedConditions.elementToBeClickable(clickOnCity));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", posted);
		Thread.sleep(2000);

		WebElement click = wait.until(ExpectedConditions.elementToBeClickable(clickOnCityName));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", click);

		WebElement remove = wait.until(ExpectedConditions.elementToBeClickable(removeCity));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", remove);
		Thread.sleep(2000);
		scrollUtils.scrollToElement(enterBangalore);
		wait.until(ExpectedConditions.elementToBeClickable(enterBangalore)).sendKeys("bangalore");

		WebElement selectBan = wait.until(ExpectedConditions.elementToBeClickable(selectBangalore));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectBan);

		if (driver.findElements(reload).size() > 0) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(closePopUp));
			wait.until(ExpectedConditions.elementToBeClickable(closePopUp)).click();
		}

	}

	public void waitForPopUp() {
		WebDriverWait popupWait = new WebDriverWait(driver, Duration.ofSeconds(25));
		popupWait.until(ExpectedConditions.visibilityOfElementLocated(inactivityPopup));
		System.out.println("Inactivity popup displayed");
		WebElement close = popupWait.until(ExpectedConditions.elementToBeClickable(inactivityPopup));
		close.click();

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
		wait.until(ExpectedConditions.elementToBeClickable(previous)).click();
		wait.until(ExpectedConditions.elementToBeClickable(previous)).click();
		WebElement name = wait.until(ExpectedConditions.elementToBeClickable(verifyName));
		return name.isDisplayed();
	}

	public boolean chatbotIcon() throws InterruptedException {
		WebElement bot = wait.until(ExpectedConditions.elementToBeClickable(chatbot));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", bot);
		Thread.sleep(5000);
		List<WebElement> frames = driver.findElements(By.tagName("iframe"));
		for (WebElement frame : frames) {
			driver.switchTo().frame(frame);
			if (driver.findElements(By.xpath("//*[contains(text(),'Magicbricks')]")).size() > 0) {
				return true;
			}
			driver.switchTo().defaultContent();
		}
		return false;
	}

	public boolean verifyPendingCardCount() {
		WebElement pending = wait.until(ExpectedConditions.visibilityOfElementLocated(pendingFilter));
		String pendingText = pending.getText();
		int expectedCount = Integer.parseInt(pendingText.replaceAll("[^0-9]", ""));
		List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(verifyPendingCard));
		int actualCount = cards.size();
		System.out.println("Expected Pending Count : " + expectedCount);
		System.out.println("Actual Card Count : " + actualCount);
		return expectedCount == actualCount;
	}

	public boolean verifyPhotosFromAccepted() {
		wait.until(ExpectedConditions.elementToBeClickable(accepted)).click();
		scrollUtils.scrollToElement(clickOnPhoto);
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnPhoto));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		return driver.getCurrentUrl().contains("propertyDetails");
	}

	public boolean verifyPropworth() {
		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		scrollUtils.scrollToElement(checkMarketValue);
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(checkMarketValue));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		return driver.getCurrentUrl().contains("property-estimation");

	}

	public boolean verifyDeclineToSrp() {
		wait.until(ExpectedConditions.elementToBeClickable(declineTab)).click();
		scrollUtils.scrollToElement(clickOnSimilarProperties);
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnSimilarProperties));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);

		return driver.getCurrentUrl().contains("mbsrp");

	}

	public void nextAndPrevious() {
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(next));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);
		wait.until(ExpectedConditions.elementToBeClickable(next)).click();
		wait.until(ExpectedConditions.elementToBeClickable(next)).click();
		wait.until(ExpectedConditions.elementToBeClickable(previous)).click();
		wait.until(ExpectedConditions.elementToBeClickable(previous)).click();
	}

	public boolean callOwnerNowCTA() {
		while (true) {
			if (driver.findElements(callOwnerNow).size() > 0) {
				boolean isVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(callOwnerNow))
						.isDisplayed();
				if (isVisible) {
					wait.until(ExpectedConditions.visibilityOfElementLocated(callOwnerNow)).click();
					System.out.println("Call Owner now CTA is available");
					return true;
				}
			}
			if (driver.findElements(lastScreen).size() > 0) {
				System.out.println("Call owner now CTA is not available");
				return false;
			}
			wait.until(ExpectedConditions.elementToBeClickable(nextArrow)).click();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {

			}
			return driver.getCurrentUrl().contains("primedashboard");

		}

	}

	public boolean viewAllPhoneNoCTA() {
		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		scrollUtils.scrollToElement(viewAllPhoneNumber);
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(viewAllPhoneNumber));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);
		return driver.getCurrentUrl().contains("primedashboard");
	}

	public boolean primeGridCTA() {
		wait.until(ExpectedConditions.elementToBeClickable(accepted)).click();
		scrollUtils.scrollToElement(upgradeToPrime);
		WebElement photo = wait.until(ExpectedConditions.visibilityOfElementLocated(upgradeToPrime));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", photo);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", photo);
		return driver.getCurrentUrl().contains("primedashboard");
	}

	public boolean verifyRequest() {
		wait.until(ExpectedConditions.elementToBeClickable(accepted)).click();
		WebElement accept = wait.until(ExpectedConditions.visibilityOfElementLocated(requestAccepted));
		return accept.isDisplayed();

	}

	public boolean verifyContactTagPending() {
		wait.until(ExpectedConditions.elementToBeClickable(pendingFilter)).click();
		WebElement accept = wait.until(ExpectedConditions.visibilityOfElementLocated(contactDetails));
		return accept.isDisplayed();
	}

	public boolean verifydeclineTag() {
		wait.until(ExpectedConditions.elementToBeClickable(declineTab)).click();
		WebElement accept = wait.until(ExpectedConditions.visibilityOfElementLocated(declineTag));
		return accept.isDisplayed();
	}

	public boolean verifyMbPrimeOnMMB() {
		scrollUtils.scrollToElement(verifyMbPrime);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(verifyMbPrime)).isDisplayed();

	}

	public boolean primeVerificationOnGrid() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyMbPrime)).click();
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		TestUtil.waitForPageToLoad(driver);
		WebElement MMBGrid = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyMbprimeOnGrid));
		return MMBGrid.isDisplayed();
	}

	public boolean primeVerificationOnSRP() {
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		for (String tab : driver.getWindowHandles()) {
			driver.switchTo().window(tab);
		}
		TestUtil.waitForPageToLoad(driver);
		WebElement MMBGrid = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyMbprimeOnGrid));
		return MMBGrid.isDisplayed();
	}

	public void selectDateAndTime() {
		WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnDate));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", date);

		WebElement time = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnTime));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", time);

		WebElement confirm = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmNowCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirm);
	}

}
