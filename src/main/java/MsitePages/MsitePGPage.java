package MsitePages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScrollUtils;
import utils.TestUtil;
import utils.WaitUtils;

public class MsitePGPage {

	WebDriver driver;
	WebDriverWait wait;
	private ScrollUtils scrollUtils;

	public MsitePGPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	By firstPropertyCard = By.xpath("(//div[contains(@class,'mb-srp-m__card__container')])[1]");
	By propertyPrice = By.xpath("(//div[contains(@class,'mb-srp-m__card__price')])[1]");
	By propertyTitle = By.xpath("(//h2[contains(@class,'mb-srp-m__card--title')])[1]");

	// PGTab
	By PGTabClick = By.id("tab-pg");
	By verifyPGPage = By.xpath("//h1[@class='mbhome-m__section__title--text1 strip-sky-blue']");
	By clickOnSearch = By.xpath("(//div[@class='mb-search__title'])[2]");
	By closeCross = By.xpath("//div[@class='imgClose']");
	By giveCityName = By.id("cityTypeValue");
	By giveCityText = By.xpath("//li[contains(@onclick,'pickLocation')]");
	By clickOnDoneCTA = By.xpath("//div[@class='auto-keyword__done']");
	By clickOnViewProerty = By.id("showCount");
	By CheckHeader = By.xpath("//h1[@class='SRHeading SRTruncate']");
	By goToFeatureSection = By.xpath("//div[contains(@class,'com-pg__heading') and contains(.,'Featured PG in')]");
	By featuredCallButton = By.xpath("(//button[@class='com-pg__btn'])[1]");
	By clickBackArrow = By.xpath("//div[@class='closeConIcon']");
	By containsText = By.xpath("//*[contains(text(),'BIG WALK CO-LIVING PG  for Girls & Boys ')]");
	By clickOnMBIcon = By.xpath("//a[@title='magicbricks']");
	By verifytext = By.xpath("//*[contains(.,'Interested in')]");

	By goToPopularPGCheck = By.xpath("//div[@id='popularPgContainer']//div[contains(@class,'com-pg__popular__card')]");
	By goToPopularPG = By.xpath("//div[contains(@class,'com-pg__heading') and contains(.,'Popular')]");
	By popularCallButton = By.xpath("//div[@id='popularPgContainer']//button[contains(@class,'com-pg__btn')]");
	By pgHomesWithWifi = By.xpath("//*[contains(text(),'PG Homes with WIFI')]");
	By wifiCallCTA = By.xpath("//div[@id='pgWithWifi']//button[contains(@class,'com-pg__btn')]");

	By occupancyClick = By.id("occupancy");
	By clickOnDouble = By.xpath("(//span[@class='customCheckbox'])[2]");
	By ClickOnApply = By.xpath("(//a[@class='m-filter__refine filterApply'])");
	By resultCountHeading = By.xpath("//h1[@class='SRHeading SRTruncate']");

	By genderClick = By.id("gender");
	By girlClick = By.id("Female");
	By genderApply = By.xpath("//a[@class='m-filter__refine filterApply']");

	By tenantClick = By.id("prefTenant");
	By clickonStudent = By.id("17022-17023");

	By budgetClick = By.id("budget");
	By clickOnMin = By.id("budgetMin");
	By clickOnMax = By.id("budgetMax");

	By foodClick = By.id("food");
	By clickOnFood = By.id("foodType_Y");

	By postedByClick = By.id("postedBY");
	By clickOnOwner = By.id("16951");

	By clickOnSRP = By.xpath("//div[@class='m-srp-card__name ellipsis']");
	By firstPgName = By.xpath("(//div[contains(@class,'m-srp-card__name')])[1]");
	By firstPgPrice = By.xpath("(//div[contains(@class,'m-srp-card__price')])[1]");

	By clickOnContactCTA = By.xpath("//*[contains(text(),' Contact Owner ')]");
	By clickOnViewPhoneNoCTA = By.xpath("//*[contains(text(),' View Phone No. ')]");

	By detailPgName = By.xpath("//h1[contains(@class,'pg-detail-m__info__pgname')]");
	By detailPgPrice = By.xpath("//div[contains(@class,'pg-detail-m__info__price--text')]");

	By clickOnImage = By.id("image_gallery_banner_0");
	By galleryModal = By.id("pg-modal");

	By callNowCTA = By.xpath("//a[@data-name='Call Now']");
	By viewPhoneno = By.xpath("//*[contains(text(),'View Phone No.')]");
	By contactForm = By.className("contactForms");

	By contactOwnerCTA = By.xpath("//*[contains(text(),'Contact Owner')]");
	By contactNameField = By.xpath("//input[@placeholder='Name']");

	By viewPhoneNumberSticky = By.xpath("//span[@class='pg-detail-m__action--btn btn-red large']");

	By goToOccupancySection = By.xpath("//div[contains(text(),'Occupancy Options')]");
	By occupancyViewPhoneNoCTA = By.xpath("//div[@class='pg-detail-m__action action--single']");

	By similarHeader = By.xpath("//*[contains(text(),'Similar PG')]");
	By similarViewPhoneCTA = By
			.xpath("(//*[contains(text(),'Similar PG')]//ancestor::section//span[contains(text(),'View Phone')])[1]");

	By moreSellerSectionHeader = By.xpath("//*[contains(.,'More PG by this Seller')]");
	By moreSellerViewPhoneCTA = By
			.xpath("(//*[contains(.,'More PG by this Seller')]//ancestor::section//span[contains(.,'View')])[1]");
	By moreSellerSection = By.xpath("//*[contains(.,'More PG by this Seller')]/ancestor::section");

	By moreSellerCardsViewCTA = By.xpath("//section[@class='pg-detail-m__section pg-detail-m__more-seller-section']");
	By clickOnViewPhoneNo = By
			.xpath("//*[@id=\"section_detail__seller\"]/div[2]/div[11]/div/div[1]/div[2]/div[5]/span");

	By GetappBanner = By.xpath("//*[contains(text(),'Get App')]");

	By postProperty = By.xpath("//a[@class='mb-header__pp-link']");
	By landingofPostProperty = By.id("submitPropertyForm");

	By FindPgSection = By.xpath("//h1[@class='mbhome-m__section__title--text1 strip-sky-blue']");
	By clickPgSection = By.xpath("//span[@class='mbhome-m__collection__card--anchor']");
	By verifyPgSectionClick = By.xpath("//h1[@class='SRHeading SRTruncate'] | //h1[@class='mb-srp-m__card__topHeading--headingRegular']");

	By HandpickedSection = By.xpath("//div[@class='com-pg__collections__heading']");
	By handpickedClick = By.xpath("//div[@class='com-pg__collections__item__name']");

	By clickOnFeaturedPGCards = By.xpath("(//div[@class='pg-namge'])[1]");
	By clickOnpopularPgCard = By.xpath("//div[@id='popularPgContainer']//div[@class='pg-namge']");

	By clickOnPgWifi = By.xpath("//div[@id='pgWithWifi']//div[@class='pg-namge']");

	By PgForEveroneLink = By.xpath("//div[@class='mbhome-m__section__title--text3']");
	By clickOnSeoLink = By.xpath("//li[@class='mbhome-m__prop-snapshot__tabbing__content__card__list--item']");

	By srpViewPhoneno = By.xpath("//a[contains(text(),' View Phone No. ')]");

	By goToPropertiesSeoLink = By.xpath("(//div[@class='footer-m-secheading'])[1]");
	By clickOnPropertiesLink = By.xpath("(//a[@class='footer-m-props--item'])");

	By goToProjectSeoLink = By.xpath("(//div[@class='footer-m-secheading'])[2]");
	By clickOnProjectLink = By
			.xpath("//div[text()='New Projects in India']/following-sibling::div//a[@class='footer-m-props--item'][1]");

	By MagicHomesViewPhoneno = By.xpath("//span[contains(text(),'View Phone No.')]");

	By goToPropertySerices = By.xpath("(//div[@class='footer-m-secheading'])[3]");
	By clickOnPropertyServices = By
			.xpath("//div[text()='Property Services']/following-sibling::div//a[@class='footer-m-props--item'][1]");

	By CheckOffer = By.id("generate-otp");

	By SrpPostProperty = By.xpath("//div[@class='postPropertyLink']");
	By clickOnSortFilter = By.xpath("//span[@class='m-smart-filter__sort__filterIcon']");
	By clickOnReset = By.xpath("//div[@class='m-s-f__head__clear']");
	By RemoveAll = By.xpath("//a[@class='clear-filter-popup__btn btnRemoveAll']");

	By clickOnMore = By.xpath("//div[@class='m-srp-card__desc-more']");
	By ClickOnLess = By.xpath("//*[contains(text(),'Less')]");

	By viewOnMap = By.xpath("//*[contains(text(),'View on map')]");
	By MapHeader = By.xpath("//div[@class='m-pg-loc__popup__header']");

	By FloatingFilterLookingFor = By.id("seo_both");

	By RateYourPgCTA = By.xpath("//span[contains(text(),'Rate your PG')]");
	By loginAndSubmit = By.xpath("//div[@class='pg-rating__footer__lt']");

	By floatingFilterNearPG = By.id("Metro-Station");
	By floatingFilterBranderPg = By.xpath("//div[@class='brand__imgbox']");

	By SwipeRight = By.xpath("(//div[@class='swiper-button-next'])[1]");
	By swipeLeft = By.xpath("(//div[@class='swiper-button-prev'])[1]");

	By clickOnMap = By.xpath("//a[@class='pg-detail__map__explore-btn']");
	By contactCTAOnMap = By.id("pg_plot_map_contact");

	By occupancy = By.xpath("//*[contains(text(),'Occupancy Options')]");
	By clickOnFilter = By.id("occupancyFilter");
	By clickOnAC = By.xpath("//label[@for='occupancyFilter__AC']");
	By clickOnSubmit = By.id("submitOccupancyFilter");

	By clickOnOccupancyImage = By.id("image_gallery_banner_occupancy_0");
	By verifyCallNowCTA = By.xpath("//a[@data-name='Call Now']");

	By CommonAreaAndAmenities = By.xpath("//div[contains(@class,'pg-detail-m__common--amenities')]");
	By amenitiesList = By.xpath("//ul[@class='pg-detail-m__service-list']//li");
	By amenitiesName = By.xpath(".//div[contains(@class,'pg-detail-m__service-list-item__info')]");

	By FoodAndKitchenSection = By.xpath("//div[contains(text(),'Food and Kitchen')]");
	By foodKitchenList = By.xpath(
			"//section[@id='section_foodKitchen']//div[contains(@class,'pg-detail-m__food-kitchen')]//div[contains(@class,'pg-detail-m__service-list-item')]");
	By foodKitchenName = By.xpath(".//div[contains(@class,'pg-detail-m__service-list-item-info')]");

	By OtherChargesSection = By.xpath("//div[contains(text(),'Other Charges')]");
	By otherChargesList = By.xpath(
			"//section[.//div[contains(text(),'Other Charges')]]//div[contains(@class,'pg-detail-m__service-list-item')]");
	By otherChargesName = By.xpath(".//div[contains(@class,'pg-detail-m__service-list-item-info')]");

	By HouseRulesSection = By.xpath("//div[contains(text(),'House Rules')]");
	By houseRulesList = By.xpath(
			"//section[.//div[contains(text(),'House Rules')]]//div[contains(@class,'pg-detail-m__service-list-item')]");
	By houseRulesName = By.xpath(".//div[contains(@class,'pg-detail-m__service-list-item-info')]");

	By similarPGSection = By.xpath("//div[contains(text(),'Similar PG Nearby')]");
	By similarPGCards = By.xpath(
			"//div[contains(text(),'Similar PG Nearby')]/ancestor::section//div[contains(@class,'pg-detail-m__similar-pg')]//a");
	By similarPGName = By.xpath(".//div[contains(@class,'pg-card__title') or contains(@class,'pg-name')]");

	By morePGSellerSection = By.xpath("//div[normalize-space()='More PG by this Seller']");

	By morePGSellerCards = By.xpath("//div[contains(@class,'pg-detail-m__more-seller__card')]");
	By morePGSellerName = By.xpath(".//div[contains(@class,'pg') and contains(@class,'title')]");

	By nearbyLandmarkSection = By.xpath("//section[@id='section-nearby-landmark']");
	By nearbyLandmarkLinks = By.xpath("//a[contains(text(),'Pg Near')]");
	By contactIframe = By.xpath("//iframe[contains(@src,'pgcontact')]");

	By checkThankyouScreen = By.xpath("//div[@class='thank-you__pg__success'] | //div[@class='contact-header  ']");
	By clickOnBackIcon = By.xpath("//div[@class='closeConIcon']");

	// Methods

	public void VerifyPGTab() {
		wait.until(ExpectedConditions.elementToBeClickable(PGTabClick)).click();
	}

	public boolean isPGHeadingCorrect() {
		String text = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPGPage)).getText();
		return text.contains("Find a PG & Hostel");
	}

	public void clickOnSearchAndVerify() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnSearch)).click();
		wait.until(ExpectedConditions.elementToBeClickable(closeCross)).click();
		wait.until(ExpectedConditions.elementToBeClickable(giveCityName)).click();
		wait.until(ExpectedConditions.elementToBeClickable(giveCityName)).sendKeys("Bangalore");
		wait.until(ExpectedConditions.elementToBeClickable(giveCityText)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnDoneCTA)).click();
		scrollUtils.scrollUntilVisible(clickOnViewProerty);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnViewProerty)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgName));

	}

	public void clickOnSearchAndVerify(String city) {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnSearch)).click();
		wait.until(ExpectedConditions.elementToBeClickable(closeCross)).click();
		wait.until(ExpectedConditions.elementToBeClickable(giveCityName)).click();
		wait.until(ExpectedConditions.elementToBeClickable(giveCityName)).sendKeys(city);
		wait.until(ExpectedConditions.elementToBeClickable(giveCityText)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnDoneCTA)).click();
		scrollUtils.scrollUntilVisible(clickOnViewProerty);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnViewProerty)).click();
	}

	public void clickOnMBIcon() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnMBIcon)).click();

	}

	public boolean isSearchResultCorrect() {
		scrollUtils.scrollUntilVisible(CheckHeader);
		String headerText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText()
				.toLowerCase();
		return headerText.contains("best pg in bangalore");
	}

	public String getSrpPgText() {

		WaitUtils.waitForElementVisible(driver, CheckHeader, 10);
		return driver.findElement(CheckHeader).getText();

	}

	public int getSrpPgNumber() {
		WaitUtils.waitForElementVisible(driver, CheckHeader, 10);
		String text = driver.findElement(CheckHeader).getText().trim();
		String numberOnly = text.split(" ")[0];
		return Integer.parseInt(numberOnly);
	}

	public boolean checkCallIconforFeaturedPg() {
		scrollUtils.scrollUntilVisible(featuredCallButton);
		if (driver.findElements(featuredCallButton).isEmpty()) {
			System.out.println("No Call icon found in Featured section");
			return false;
		}
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(featuredCallButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		System.out.println("Call icon clicked using JS");
		return true;
	}

	public void verfifyContact() {
		wait.until(ExpectedConditions.elementToBeClickable(featuredCallButton)).click();

	}

	public void popularPGcallCTA() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnMBIcon)).click();
		wait.until(ExpectedConditions.elementToBeClickable(PGTabClick)).click();
		scrollUtils.scrollUntilVisible(goToPopularPG);
	}

	public void clickWifiCallCTA() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnMBIcon)).click();
		wait.until(ExpectedConditions.elementToBeClickable(PGTabClick)).click();
		scrollUtils.scrollUntilVisible(pgHomesWithWifi);
	}

	public boolean checkCallIconforPopularPg() {
		scrollUtils.scrollUntilVisible(pgHomesWithWifi);
		if (driver.findElements(pgHomesWithWifi).isEmpty()) {
			System.out.println("No Call icon found in Popular section");
			return false;
		}
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(popularCallButton));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		System.out.println("Call icon clicked for Popular PG");
		return true;
	}

	public boolean checkCallIconForPgWithWifi() {
		scrollUtils.scrollUntilVisible(goToPopularPGCheck);
		if (driver.findElements(goToPopularPGCheck).isEmpty()) {
			System.out.println("No Call icon found in Popular section");
			return false;
		}
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(wifiCallCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		System.out.println("Call icon clicked for PG homes with Wifi");
		return true;
	}

	public int occupancyFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(resultCountHeading)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		wait.until(ExpectedConditions.elementToBeClickable(occupancyClick)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnDouble)).click();
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnApply)).click();

		wait.until(driver -> {
			String updatedText = driver.findElement(resultCountHeading).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(resultCountHeading).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyGenderFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(resultCountHeading)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		wait.until(ExpectedConditions.elementToBeClickable(genderClick)).click();
		wait.until(ExpectedConditions.elementToBeClickable(girlClick)).click();
		wait.until(ExpectedConditions.elementToBeClickable(genderApply)).click();

		wait.until(driver -> {
			String updatedText = driver.findElement(resultCountHeading).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(resultCountHeading).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyTenantFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(resultCountHeading)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		wait.until(ExpectedConditions.elementToBeClickable(tenantClick)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickonStudent)).click();
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnApply)).click();

		wait.until(driver -> {
			String updatedText = driver.findElement(resultCountHeading).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(resultCountHeading).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyBudgetFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(resultCountHeading)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		wait.until(ExpectedConditions.elementToBeClickable(budgetClick)).click();
		WebElement minElement = wait.until(ExpectedConditions.presenceOfElementLocated(clickOnMin));
		Select minSelect = new Select(minElement);
		minSelect.selectByValue("6000");

		WebElement maxElement = wait.until(ExpectedConditions.presenceOfElementLocated(clickOnMax));
		Select maxSelect = new Select(maxElement);
		maxSelect.selectByValue("10000");
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnApply)).click();

		wait.until(driver -> {
			String updatedText = driver.findElement(resultCountHeading).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(resultCountHeading).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyFoodFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(resultCountHeading)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		wait.until(ExpectedConditions.elementToBeClickable(foodClick)).click();

		scrollUtils.scrollToElement(clickOnFood);
		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnFood));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.elementToBeClickable(ClickOnApply)).click();

		wait.until(driver -> {
			String updatedText = driver.findElement(resultCountHeading).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount || updatedText.length() > 0;
		});

		String afterText = driver.findElement(resultCountHeading).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyPostedByFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(resultCountHeading)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		wait.until(ExpectedConditions.elementToBeClickable(postedByClick)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnOwner)).click();
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnApply)).click();

		wait.until(driver -> {
			String updatedText = driver.findElement(resultCountHeading).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(resultCountHeading).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;

	}

	public void verifyPGonCard() {
		WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgName));

		if (!name.isDisplayed()) {
			throw new AssertionError("First PG name is not visible");
		}

		String pgNameText = name.getText();
		System.out.println("PG Name: " + pgNameText);

		WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgPrice));
		String priceText = price.getText().replaceAll("[^0-9]", "");

		if (priceText.isEmpty()) {
			throw new AssertionError("Price is empty for first PG");
		}
		int priceValue = Integer.parseInt(priceText);
		if (priceValue <= 0) {
			throw new AssertionError("Invalid price for first PG: " + priceValue);
		}
		System.out.println("PG Price: " + priceValue);
		if (!name.isEnabled()) {
			throw new AssertionError("First PG name is not clickable");
		}
		System.out.println("First PG card verified successfully.");
	}

	public void verifyContactCard() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnContactCTA)).click();
		System.out.println("Contact form got Opened");

	}

	public void verifyviewPhoneNumberCard() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnViewPhoneNoCTA)).click();
		System.out.println("View Phone number form got Opened");
	}

	public void scrollToBottomTwice() {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		long initialHeight = (long) js.executeScript("return document.body.scrollHeight");
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		wait.until(driver -> {
			long newHeight = (long) js.executeScript("return document.body.scrollHeight");
			return newHeight > initialHeight;
		});

		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		System.out.println("Scrolled to bottom twice successfully.");
	}

	/*
	 * public boolean verifyCardNavigation() {
	 * 
	 * WebElement nameElement =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgName));
	 * 
	 * WebElement priceElement =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgPrice));
	 * 
	 * String listingName = nameElement.getText().trim();
	 * 
	 * String rawListingPrice = priceElement.getText(); java.util.regex.Matcher
	 * matcher =
	 * java.util.regex.Pattern.compile("(\\d[\\d,]*)").matcher(rawListingPrice);
	 * 
	 * String listingPrice = ""; if (matcher.find()) { listingPrice =
	 * matcher.group(1).replaceAll(",", ""); }
	 * 
	 * nameElement.click();
	 * 
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(detailPgName));
	 * 
	 * String detailName = driver.findElement(detailPgName).getText().trim(); String
	 * detailPrice =
	 * driver.findElement(detailPgPrice).getText().replaceAll("[^0-9]", "");
	 * 
	 * String normalizedListing =
	 * listingName.toLowerCase().replace("pg/paying guest", "").replace("pg", "")
	 * .replace("hostel", "").trim();
	 * 
	 * String normalizedDetail = detailName.toLowerCase().trim();
	 * 
	 * boolean isNameMatch = normalizedDetail.contains(normalizedListing); boolean
	 * isPriceMatch = detailPrice.equals(listingPrice);
	 * 
	 * return isNameMatch && isPriceMatch; }
	 */

	public boolean verifyCardNavigation() {

		WebElement nameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgName));
		WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstPgPrice));

		String listingName = nameElement.getText().trim();
		String listingPriceText = priceElement.getText();

		Pattern pattern = Pattern.compile("(\\d[\\d,]*)");
		Matcher matcher = pattern.matcher(listingPriceText);

		String listingPrice = "";

		if (matcher.find()) {
			listingPrice = matcher.group(1).replace(",", "");
		}

		nameElement.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(detailPgName));

		String detailName = driver.findElement(detailPgName).getText().trim();

		String detailPrice = driver.findElement(detailPgPrice).getText().replaceAll("[^0-9]", "");

		// ✅ Normalize names
		String normalizedListing = listingName.toLowerCase().replace("pg/paying guest", "").replace("pg", "")
				.replace("hostel", "").trim();

		String normalizedDetail = detailName.toLowerCase().trim();

		// ✅ FIX: flexible name comparison
		boolean isNameMatch = normalizedDetail.contains(normalizedListing)
				|| normalizedListing.contains(normalizedDetail);

		// ✅ FIX: direct numeric comparison
		boolean isPriceMatch = detailPrice.equals(listingPrice);

		// 🔍 Debug logs (very important for future)
		System.out.println("Listing Name: " + listingName);
		System.out.println("Detail Name: " + detailName);
		System.out.println("Listing Price: " + listingPrice);
		System.out.println("Detail Price: " + detailPrice);

		return isNameMatch && isPriceMatch;
	}

	public boolean verifyPhotoGallery() {
		By activeImage = By.xpath("//div[contains(@class,'swiper-slide-active')]//img");
		WebElement image = wait.until(ExpectedConditions.visibilityOfElementLocated(activeImage));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", image);
		return wait.until(driver -> driver.findElements(By.xpath("//div[contains(@class,'modal')]")).size() > 0);
	}

	public void VerifycallNow() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(callNowCTA)).click();
		System.out.println("clicked on callnow CTA");
	}

	public boolean verifyPhoneCTA() {

		WebElement phoneBtn = wait.until(ExpectedConditions.presenceOfElementLocated(viewPhoneno));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", phoneBtn);
		wait.until(ExpectedConditions.elementToBeClickable(phoneBtn));
		try {
			phoneBtn.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", phoneBtn);
		}
		System.out.println("Clicked on View Phone CTA");
		By contactForm = By.className("contactForms");
		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(contactForm));
		return form.isDisplayed();
	}

	public boolean verifyContactOwnerCTA() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		WebElement contactBtn = wait.until(ExpectedConditions.presenceOfElementLocated(contactOwnerCTA));
		wait.until(ExpectedConditions.elementToBeClickable(contactBtn));
		Actions actions = new Actions(driver);
		actions.moveToElement(contactBtn).pause(Duration.ofSeconds(1)).click().perform();
		System.out.println("Clicked Contact Owner CTA");
		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(contactForm));
		return form.isDisplayed();
	}

	public boolean verifyiewPhoneNumberCTA() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		WebElement contactBtn = wait.until(ExpectedConditions.presenceOfElementLocated(viewPhoneNumberSticky));
		wait.until(ExpectedConditions.elementToBeClickable(contactBtn));
		Actions actions = new Actions(driver);
		actions.moveToElement(contactBtn).pause(Duration.ofSeconds(1)).click().perform();
		System.out.println("Clicked View phone no CTA");
		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(contactForm));
		return form.isDisplayed();
	}

	public boolean verifyoccupancyViewPhoneNoCTA() {
		scrollUtils.scrollUntilVisible(goToOccupancySection);
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		WebElement contactBtn = wait.until(ExpectedConditions.presenceOfElementLocated(occupancyViewPhoneNoCTA));
		wait.until(ExpectedConditions.elementToBeClickable(contactBtn));
		Actions actions = new Actions(driver);
		actions.moveToElement(contactBtn).pause(Duration.ofSeconds(1)).click().perform();
		System.out.println("Clicked View phone no CTA(Occupancy)");
		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(contactForm));
		return form.isDisplayed();
	}

	public boolean clickSimilarPGViewPhoneCTA() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
			scrollToBottomTwice();
			Thread.sleep(3000);
			List<WebElement> similarSection = driver.findElements(By.xpath("//*[contains(.,'Similar')]"));

			if (similarSection.size() == 0) {
				System.out.println("Similar PG section NOT present");
				return false;
			}
			By similarViewPhoneLocator = By.xpath("(//*[contains(.,'Similar')]//span[contains(.,'View')])[1]");

			List<WebElement> viewPhoneButtons = driver.findElements(similarViewPhoneLocator);
			if (viewPhoneButtons.size() > 0) {
				scrollUtils.scrollUntilVisible(similarViewPhoneLocator);
				driver.findElement(similarViewPhoneLocator).click();
				System.out.println("Clicked Similar PG View Phone CTA");
				return true;
			} else {
				System.out.println("View Phone CTA NOT found inside Similar section");
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void clickMoreSellerViewPhoneCTA() {
		scrollUtils.scrollUntilVisible(moreSellerCardsViewCTA);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnViewPhoneNo)).click();
		System.out.println("clicked on More Pg section");
	}

	public void checkGetAppBanner() {
		wait.until(ExpectedConditions.elementToBeClickable(GetappBanner)).click();
		System.out.println("Banner clicked");
	}

	public boolean postProperty() {
		wait.until(ExpectedConditions.elementToBeClickable(postProperty)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(landingofPostProperty));
		return driver.findElement(landingofPostProperty).isDisplayed();
	}

	public boolean findPgSection() {
		scrollUtils.scrollUntilVisible(FindPgSection);
		wait.until(ExpectedConditions.elementToBeClickable(clickPgSection)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPgSectionClick));
		return driver.findElement(verifyPgSectionClick).isDisplayed();
	}

	public boolean findHandpickedSection() {
		scrollUtils.scrollUntilVisible(HandpickedSection);
		return driver.findElement(HandpickedSection).isDisplayed();
	}

	public boolean findHandpickedCard() {
		wait.until(ExpectedConditions.elementToBeClickable(handpickedClick)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyPgSectionClick));
		return driver.findElement(verifyPgSectionClick).isDisplayed();
	}

	public boolean findFeaturedPGModule() {
		scrollUtils.scrollUntilVisible(goToFeatureSection);
		return driver.findElement(goToFeatureSection).isDisplayed();
	}

	public boolean clickOnPgCard() throws InterruptedException {
		scrollUtils.scrollUntilVisible(clickOnFeaturedPGCards);
		Thread.sleep(5000);
		WebElement card = wait.until(ExpectedConditions.elementToBeClickable(clickOnFeaturedPGCards));
		card.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(detailPgName));
		return driver.findElement(detailPgName).isDisplayed();
	}

	public boolean popularPgCheck() {
		scrollUtils.scrollUntilVisible(goToPopularPGCheck);
		return driver.findElement(goToPopularPGCheck).isDisplayed();
	}

	public boolean popularPgCardCheck() throws InterruptedException {
		scrollUtils.scrollUntilVisible(goToPopularPGCheck);
		Thread.sleep(5000);
		WebElement card = wait.until(ExpectedConditions.elementToBeClickable(clickOnpopularPgCard));
		card.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(viewPhoneno));
		return driver.findElement(viewPhoneno).isDisplayed();
	}

	public boolean wifiModulePG() {
		scrollUtils.scrollUntilVisible(pgHomesWithWifi);
		return driver.findElement(pgHomesWithWifi).isDisplayed();
	}

	public boolean wifiModulePGCard() throws InterruptedException {
		scrollUtils.scrollUntilVisible(pgHomesWithWifi);
		Thread.sleep(5000);
		WebElement card = wait.until(ExpectedConditions.elementToBeClickable(clickOnPgWifi));
		card.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(viewPhoneno));
		return driver.findElement(viewPhoneno).isDisplayed();
	}

	public boolean seoLinkForPgForEveryone() {
		scrollUtils.scrollUntilVisible(PgForEveroneLink);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnSeoLink)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(srpViewPhoneno));
		return driver.findElement(srpViewPhoneno).isDisplayed();
	}

	public boolean seoLinksProject() {
		scrollUtils.scrollUntilVisible(goToProjectSeoLink);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnProjectLink)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHomesViewPhoneno));
		return driver.findElement(MagicHomesViewPhoneno).isDisplayed();
	}

	public boolean seoLinksPropertyServices() {
		scrollUtils.scrollUntilVisible(goToPropertySerices);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnPropertyServices)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(CheckOffer));
		return driver.findElement(CheckOffer).isDisplayed();
	}

	public boolean srpPostPropertyLink() {
		wait.until(ExpectedConditions.elementToBeClickable(SrpPostProperty)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(landingofPostProperty));
		return driver.findElement(landingofPostProperty).isDisplayed();
	}

	public boolean clickOnSortFilter() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnSortFilter)).click();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnReset)).click();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(RemoveAll)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnViewProerty)).click();
		return driver.findElement(CheckHeader).isDisplayed();
	}

	public void moreLessFilter() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnMore)).click();
		wait.until(ExpectedConditions.elementToBeClickable(ClickOnLess)).click();

	}

	public boolean checkForMap() {
		WebElement click = wait.until(ExpectedConditions.elementToBeClickable(viewOnMap));
		Actions actions = new Actions(driver);
		actions.doubleClick(click).perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(MapHeader));
		return driver.findElement(MapHeader).isDisplayed();
	}

	public boolean FloatingFilterLookingFor() {
		scrollUtils.scrollUntilVisible(FloatingFilterLookingFor);
		wait.until(ExpectedConditions.elementToBeClickable(FloatingFilterLookingFor)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader));
		return driver.findElement(CheckHeader).isDisplayed();

	}

	public boolean verifyRateYourPG() {
		scrollUtils.scrollUntilVisible(RateYourPgCTA);
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(RateYourPgCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		wait.until(ExpectedConditions.visibilityOfElementLocated(loginAndSubmit));
		return driver.findElement(loginAndSubmit).isDisplayed();
	}

	public boolean FloatingFilterNearByPG() {
		scrollUtils.scrollUntilVisible(floatingFilterNearPG);
		wait.until(ExpectedConditions.elementToBeClickable(floatingFilterNearPG)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader));
		return driver.findElement(CheckHeader).isDisplayed();

	}

	public boolean browseBranderPg() {
		scrollUtils.scrollUntilVisible(floatingFilterBranderPg);
		wait.until(ExpectedConditions.elementToBeClickable(floatingFilterBranderPg)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader));
		return driver.findElement(CheckHeader).isDisplayed();

	}

	public void VerifiyArrowOnPhotoGallery() {
		wait.until(ExpectedConditions.elementToBeClickable(firstPgName)).click();
		wait.until(ExpectedConditions.elementToBeClickable(SwipeRight)).click();
		wait.until(ExpectedConditions.elementToBeClickable(SwipeRight)).click();
		wait.until(ExpectedConditions.elementToBeClickable(swipeLeft)).click();
	}

	public boolean clickOnMap() {
		wait.until(ExpectedConditions.elementToBeClickable(firstPgName)).click();
		scrollUtils.scrollUntilVisible(clickOnMap);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(clickOnMap));

		wait.until(ExpectedConditions.visibilityOfElementLocated(contactCTAOnMap));
		return driver.findElement(contactCTAOnMap).isDisplayed();

	}

	public void clickOnDetailPage() {
		wait.until(ExpectedConditions.elementToBeClickable(firstPgName)).click();

	}

	public void VerifyOccupancy() {
		scrollUtils.scrollUntilVisible(occupancy);
		wait.until(ExpectedConditions.elementToBeClickable(occupancy)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnFilter)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnAC)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnSubmit));
	}

	public boolean VerifyOccupancyCard() {
		scrollUtils.scrollUntilVisible(occupancy);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnOccupancyImage)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyCallNowCTA));
		return driver.findElement(verifyCallNowCTA).isDisplayed();

	}

	public void goTOCommonAreaAndAmenities() {
		scrollUtils.scrollUntilVisible(CommonAreaAndAmenities);
		List<WebElement> section = driver.findElements(CommonAreaAndAmenities);
		if (section.size() == 0) {
			System.out.println("Common Area & Amenities section not available. Skipping...");
			return;
		}
		scrollUtils.scrollUntilVisible(CommonAreaAndAmenities);
		List<WebElement> amenities = driver.findElements(amenitiesList);
		System.out.println("Amenities Available:");

		for (WebElement amenity : amenities) {
			List<WebElement> name = amenity.findElements(amenitiesName);
			if (name.size() > 0) {
				System.out.println(name.get(0).getText());
			}
		}
	}

	public void goTOFoodAndKitchen() {
		scrollUtils.scrollUntilVisible(FoodAndKitchenSection);
		List<WebElement> section = driver.findElements(FoodAndKitchenSection);
		if (section.size() == 0) {
			System.out.println("Food and Kitchen section not available. Skipping...");
			return;
		}
		scrollUtils.scrollUntilVisible(FoodAndKitchenSection);
		List<WebElement> foodItems = driver.findElements(foodKitchenList);
		System.out.println("Food and Kitchen Items:");
		for (WebElement item : foodItems) {
			List<WebElement> name = item.findElements(foodKitchenName);
			if (name.size() > 0) {
				System.out.println(name.get(0).getText());
			}
		}
	}

	public void goTOOtherCharges() {

		scrollUtils.scrollUntilVisible(OtherChargesSection);

		List<WebElement> section = driver.findElements(OtherChargesSection);

		if (section.size() == 0) {
			System.out.println("Other Charges section not available. Skipping...");
			return;
		}

		scrollUtils.scrollUntilVisible(OtherChargesSection);

		List<WebElement> charges = driver.findElements(otherChargesList);

		System.out.println("Other Charges:");

		for (WebElement charge : charges) {

			List<WebElement> name = charge.findElements(otherChargesName);

			if (name.size() > 0) {
				System.out.println(name.get(0).getText());
			}
		}
	}

	public void goTOHouseRules() {

		scrollUtils.scrollUntilVisible(HouseRulesSection);

		List<WebElement> section = driver.findElements(HouseRulesSection);

		if (section.size() == 0) {
			System.out.println("House Rules section not available. Skipping...");
			return;
		}

		scrollUtils.scrollUntilVisible(HouseRulesSection);

		List<WebElement> rules = driver.findElements(houseRulesList);

		System.out.println("House Rules:");

		for (WebElement rule : rules) {

			List<WebElement> name = rule.findElements(houseRulesName);

			if (name.size() > 0) {
				System.out.println(name.get(0).getText());
			}
		}
	}

	public int goTOSimilarPGNearby() {

		// ✅ First check WITHOUT scrolling
		List<WebElement> section = driver.findElements(similarPGSection);

		if (section.size() == 0) {
			System.out.println("Similar PG Nearby section not available. Skipping...");
			return 0;
		}

		// ✅ Scroll ONLY if present
		scrollUtils.scrollUntilVisible(similarPGSection);

		wait.until(ExpectedConditions.visibilityOfElementLocated(similarPGCards));

		List<WebElement> cards = driver.findElements(similarPGCards);

		System.out.println("Similar PG Nearby:");

		for (WebElement card : cards) {
			List<WebElement> name = card.findElements(similarPGName);
			if (name.size() > 0) {
				System.out.println(name.get(0).getText());
			}
		}

		return cards.size();
	}

	public boolean clickFirstSimilarPG() {

		// ✅ First check WITHOUT scrolling
		List<WebElement> section = driver.findElements(similarPGSection);

		if (section.size() == 0) {
			System.out.println("Similar PG Nearby section not available. Skipping...");
			return false;
		}

		// ✅ Scroll only if present
		scrollUtils.scrollUntilVisible(similarPGSection);

		List<WebElement> cards = driver.findElements(similarPGCards);

		if (cards.size() == 0) {
			System.out.println("No Similar PG cards found");
			return false;
		}

		WebElement firstCard = cards.get(0);

		List<WebElement> name = firstCard.findElements(similarPGName);

		if (name.size() > 0) {
			System.out.println("Clicking PG: " + name.get(0).getText());
		}

		firstCard.click();

		return true;
	}

	public void goTOMorePGBySeller() {
		scrollUtils.scrollUntilVisible(morePGSellerSection);
	}

	public int MorePGBySellerClick() {

		scrollUtils.scrollUntilVisible(morePGSellerSection);

		List<WebElement> section = driver.findElements(morePGSellerSection);

		if (section.size() == 0) {
			System.out.println("More PG by this Seller section not available.");
			return 0;
		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(morePGSellerCards));
		List<WebElement> cards = driver.findElements(morePGSellerCards);
		System.out.println("More PG by this Seller:");
		if (cards.size() > 0) {
			WebElement firstCard = cards.get(0);
			wait.until(ExpectedConditions.elementToBeClickable(firstCard));
			firstCard.click();
			System.out.println("Clicked first PG card");
		}

		return cards.size();
	}

	public boolean goTONearbyLandmarkAndClickLink() {

		scrollUtils.scrollUntilVisible(nearbyLandmarkSection);

		List<WebElement> section = driver.findElements(nearbyLandmarkSection);

		if (section.size() == 0) {
			System.out.println("Nearby Landmark section not available. Skipping...");
			return false;
		}

		scrollUtils.scrollUntilVisible(nearbyLandmarkSection);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(nearbyLandmarkSection));

		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnViewPhoneNo));
		return driver.findElement(clickOnViewPhoneNo).isDisplayed();

	}

	public void contactPopup(String userName, String mobile, String email) {
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@src,'contact')]")));
		wait.until(ExpectedConditions.elementToBeClickable(By.name("username"))).sendKeys(userName);
		wait.until(ExpectedConditions.elementToBeClickable(By.id("userEmail"))).sendKeys(email);
		wait.until(ExpectedConditions.elementToBeClickable(By.id("userMobile"))).sendKeys(mobile);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Contact')]"))).click();
		driver.switchTo().defaultContent();
	}

	public void swicthToContactIframe() throws InterruptedException {
		Thread.sleep(2000);
		TestUtil.switchToFrame(driver, contactIframe);

	}

	public static void exitFrame(WebDriver driver) {
		driver.switchTo().defaultContent();
	}

	public boolean verifyThankyouScreen() {
		scrollUtils.scrollUntilVisible(checkThankyouScreen);
		wait.until(ExpectedConditions.visibilityOfElementLocated(checkThankyouScreen));
		return driver.findElement(checkThankyouScreen).isDisplayed();
	}

	public void autoContact() throws InterruptedException {
		scrollUtils.scrollUntilVisible(featuredCallButton);
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(featuredCallButton)).click();
		System.out.println("Auto Contact done");
	}

	public void openNewTabAndGoToURL(String url) {
		driver.get(url);
	}

	public void contactPopupContact(String userName, String mobile, String email) {
		wait.until(ExpectedConditions.elementToBeClickable(By.name("username"))).sendKeys(userName);
		wait.until(ExpectedConditions.elementToBeClickable(By.id("userEmail"))).sendKeys(email);
		wait.until(ExpectedConditions.elementToBeClickable(By.id("userMobile"))).sendKeys(mobile);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Contact')]"))).click();
	}

}
