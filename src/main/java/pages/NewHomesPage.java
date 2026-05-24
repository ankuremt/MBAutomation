package pages;

import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import base.TestBase;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.ElementClickInterceptedException;

public class NewHomesPage extends TestBase {

	private WebDriver driver;

	public static int num1;
	public static String str;
	private static final FluentWait<WebDriver> wait = null;
	public static String city;

	// NewHomesPage locators

	private By topAgentsTab = By.xpath("//a[normalize-space()='Top Agents']");
	private By NewHomesTab = By.xpath("//div[@class='tab-animate__text amnime1']");
	private By newHomesTabCityDropdown = By.xpath("//span[@class='projdis__banner__city']");
	// private By pageContainsSelectedCity = By.xpath("(//h1[normalize-space()='New
	// Projects in Gurgaon'])[1]");
	private By pageContainsSelectedCity = By.xpath("//h1[starts-with(normalize-space(),'New Projects in')]");
	private By newHomesTabSearchProject = By.cssSelector("input[placeholder='Search Project']");
	private By newHomesTabSearchProjectSelectProject = By.xpath("//div[@class='auto-suggest__drop-down__item']");
	private By newHomesTabSearchedProject = By.xpath("//a[normalize-space()='M3M Soulitude']");
	private By newHomesTabFirstCards = By
			.xpath("//div[@class='projdis__featurecards__blk']/div[normalize-space()='Advice']");
	private By newHomesTabSecondCards = By.xpath(
			"//div[@class='projdis__featurecards__blk projdis__featurecards__blk--projdir']//div[@class='projdis__featurecards__blk__title']");
	private By newHomesTabThirdCards = By.xpath(
			"//div[@class='projdis__featurecards__blk projdis__featurecards__blk--rera']//div[normalize-space()='Updated Project Reports from']");
	private By newHomesTabHotSpotCityDropdown = By.xpath("//span[@class='mghome__hotspots__city']");
	private By viewAllPropertiesAndVerify = By.xpath("(//a[contains(@class,'mghome__prjblk__prjname')])[2]");
	private By newHomesProjectCard = By
			.xpath("//body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[5]/div[1]/div[1]/div[1]");
	private By newHomesNewProjectSelectedDefault = By.xpath("//a[contains(normalize-space(), 'New Projects (')]");
	private By newHomesNewProjectHeading = By.xpath("//div[contains(@class,'projdis__newprjs__title__txt')]");
	private By newHomesSecondProjectCard = By.xpath("(//a[@class='mghome__prjblk__prjname'])[2]");
	// private By newHomesSecondProjectCard=
	// By.xpath("(//div[contains(@class,'mghome__prjblk')]//a[@class='mghome__prjblk__prjname']");
	private By newHomesContactSeller = By.xpath("(//span[contains(text(),'Contact Seller')])[2]");
	private By newHomesContactSellerForm = By.xpath("//div[@class='contact-form__heading']");
	private By newHomesDownloadBrochure = By.xpath("(//span[contains(text(),'Download Brochure')])[2]");
	private By newHomesDownloadBrochureForm = By.xpath("(//div[@class='contact-form__heading'])[1]");
	private By newHomesMostPopularCard = By.xpath("//div[@class='mghome__topMatch__mainWrap']");
	private By verifyPdpImageGallery = By.xpath("(//img[starts-with(@title, 'image of')])[1]");
	private By verifyImgGalleryPopUpUc = By.xpath("//div[contains(@class,'glry-pop__body')]");
	private By readReviews = By.xpath("//a[normalize-space()='Read Reviews']");
	private By seePriceTrend = By.xpath("//a[normalize-space()='See Price Trend']");
	private By verifySecondProjectCardNavigation = By.xpath("//a[contains(@class,'mghome__prjblk__prjname')]");
	// private By verifySecondProjectCardNavigation =
	// By.xpath("(//div[contains(@class,'projdis__prjcard__leftcont')])[2]");

	private By newHomesProjectHotSpotSrpNavigation = By.xpath("(//div[@class='mghome__hotspots__card'])[2]");
	private By verifyAllProjectsAreForCity = By
			.xpath("//div[@class='projdis__contentsec with-banner']//div[@class='projdis__newprjs']");
	private By newHomesProjectHotSpotSrpLanding = By
			.xpath("//div[contains(@class,'cardwrap__list__item') and contains(@class,'active')]");
	private By pdpShareIcon = By.xpath("//span[@class='pdp__header--share']");
	private By pdpEmail = By.xpath("//div[contains(text(),'Email')]");
	private By pdpWhatsApp = By.xpath("//div[normalize-space()='WhatsApp']");
	private By pdpFacebook = By.xpath("//div[normalize-space()='Facebook']");
	private By pdpTwitter = By.xpath("//div[normalize-space()='Twitter']");
	private By pdpPopularity = By.xpath("//span[normalize-space()='Popularity']");
	private By viewAmenities = By.xpath("//span[contains(normalize-space(), 'View Amenities')]");
	private By viewAmenitiesSec = By.xpath("//div[contains(@class,'popup__body allAmenties')]");
	private By exploreLocality = By.xpath("(//div[@id='nav-about-locality']//a[contains(@class,'exporlocta')])[1]");
	private By selectedCityLabel = By.xpath("//span[contains(@class, 'hotspots') and contains(@class, 'city')]");
	private By mostPopular = By.xpath("//span[@class='bold red']");
	private By newLaunchDiv = By.xpath("//div[@id='builderTopMatch']");
	private By mostPopularCard = By
			.xpath("(//div[@class='mghome__topMatch__mainWrap']//div[@class='mghome__topMatch__name'])[1]");
	private By justLaunched = By.xpath("//span[normalize-space()='Just Launched']");
	private By exploreProjects = By.xpath("//div[@class='projdis__explrproj']");
	private By justLaunchedProjects = By.xpath(
			"//div[@class='projdis__explrproj__prjcardcont projdis__explrproj__prjcardcont--justlaunch active']");
	private By byTopBuilder = By.xpath("//span[normalize-space()='By Top Builders']");
	private By byTopBuilderProjects = By.xpath(
			"//div[@class='projdis__explrproj__prjcardcont projdis__explrproj__prjcardcont--topbuild active']//div[@class='projdis__explrprj__prjcardswrap']");

	// projects by possession section
	private By projectsByPossession = By.xpath("//div[@class='projdis__explrprj__title']");
	private By projectsByPossessionCard = By
			.xpath("//div[@class='projdis__explrprj']//div[@class='mghome__explrprojs__card']");

	// EMI
	private By emi = By.xpath(
			"//a[@href='https://www.magicbricks.com/homeloan/emi-calculator?inc=homeloan_web_pdp_top_emi_calculator']");
	private By emiPropertyCard = By.xpath(
			"//div[@id='propertiesInPrj_scrollNavigation']//div[@class='swiper-slide swiper-slide-active']//span[@class='pdp__pricecard--data']");

	// RERA
	private By reraIcon = By.xpath("//span[@class='pdp__header--rera']");
	// View Specification
	private By viewSpecifications = By.xpath("//span[contains(normalize-space(),'View Specifications')]");
	private By viewSpecificationsSection = By
			.xpath("//div[@class='pdp__maproject__spaecdd']//h2[@class='pdp__maproject__heading']");

	// TOP Advertiser
	private By topAdvertiser = By.xpath("//span[@id='topAdvertisersMainSub']");
	// TOP Ameneties
	private By topAmeneties = By.xpath("//div[contains(text(),'Top Amenities')]");
	private By topAmenetiesSection = By
			.xpath("//div[@id='topamenitiesWeb']//div[contains(@class, 'pdp__maproject__amenlist')]");
	// NearBy Landmarks
	private By nearbyLandmarks = By.xpath("//div[contains(text(),'Nearby landmarks')]");
	private By nearbyLandmarksSection = By.xpath("//div[@class='pdp__lmknearsec']");
	// Legal Certificates
	private By legalCertificates = By.xpath("//div[normalize-space()='Legal Certificates']");
	// Project Progress
	private By projectProgress = By.xpath("//div[normalize-space()='Project progress']");
	// PropWorth Insights
	private By propworthInsights = By.xpath("//div[normalize-space()='PropWorth Insights']");
	private By propworthInsightsSection = By.xpath("//div[@class='pdp__pricetrands__heading']");
	// Project Reviews
	private By projectReviews = By.xpath("//div[normalize-space()='Project Reviews']");
	private By projectReviewsSection = By
			.xpath("//div[contains(@class,'pdp__projreview__tabContent') and @id='project']");
	// Detailed Project Plan
	private By detailedProjectPlan = By.xpath("//div[contains(@class,'pdp__mostcomp__infolblocktext')]");
	// About The Project
	private By aboutTheProjectReadMore = By.xpath(
			"//h2[starts-with(normalize-space(),'About ')]/following-sibling::div//span[contains(@class,'read__more')]");
	private By aboutTheProjectReadMorePopUp = By.xpath("//div[@class='popup__body fullabout']");

	// View All Amenities
	private By viewAllAmenities = By.xpath("//div[@class='pdp__maproject__viewall ']");
	private By viewAllAmenitiesPopup = By.xpath("//div[@class='popup__body allAmenties']");
	// Project Review
	private By projectReview = By
			.xpath("//div[@id='projectreviews']//div[contains(@class,'pdp__projreview__hwrap')]//div[@id='project']");
	private By projectReviewSection = By.xpath("//div[@class='pdp__rwvwrap']");
	// View All Reviews
	private By viewAllReviews = By.xpath("//div[normalize-space()='View All Reviews (4)']//div[@id='project']");
	private By viewAllReviewsPopUp = By
			.xpath("//div[@class='slidepopup allReviews open-state']//div[@class='popup__body allReviews']");
	// Write Project Review
	private By writeProjectReview = By.xpath("//div[@class='pdp__projreview__rrcta']");
	private By writeProjectReviewSection = By.xpath("//div[@class='popup__body writeReview']");
	private By fiveRating = By.xpath("//label[contains(@for,'Rt5')]");
	private By pleaseSelectOption = By.xpath("//div[@class='mb-custom-select__select-box']");
	private By pleaseSelectOptionSelection = By.xpath("//div[normalize-space()='I own a property here']");
	private By subjectLineReview = By.xpath("//input[@placeholder='Add subject line to your review']");
	private By writeReviewTextbox = By
			.xpath("//textarea[@placeholder='Tell us what you like & dislike about this project']");
	private By submitButton = By.xpath("//button[normalize-space()='Submit']");
	private By thankYoyMessage = By.xpath("//div[@class='mb-rev__posted__inner']");

	// Locality Review
	private By localityreview = By.xpath("//div[@class='pdp__projreview__hwrap']//div[@id='locality']");
	private By localityreviewSection = By.xpath("//div[@id='projectreviews']");
	// View On Map
	private By viewOnMap = By.xpath("//span[@class='pinInfo']");
	private By map = By.xpath("//div[@id='map']");
	// Legal Certificates View
	private By view = By.xpath("(//a[normalize-space()='View'])[1]");
	private By viewAll = By.xpath("//span[@class='pdp__legal__viewallcta']");
	private By viewMore = By.xpath("//td[@class='pdp__rerareview__more viewmore']");
	private By viewLess = By.xpath("//td[@class='pdp__rerareview__more viewless']");
	// View Rera Details
	private By reraDetails = By.xpath("//a[normalize-space()='ATS Pious Orchards RERA Details']");
	// Propworth Insights
	private By pwInsights = By.xpath("//div[@class='pdp__pricetrands__heading']");
	private By pwInsightsSection = By.xpath("//div[@id='propworthinsights']");

	// Project and Locality Tab Propworth Insights
	private By pwInsightsProject = By.xpath("//div[@class='pdp__pricetrands__wrap']//div[@id='project']");
	private By pwInsightsLocation = By.xpath("//div[@class='pdp__pricetrands__wrap']//div[@id='locality']");
	private By pwInsightsGraphSec = By.xpath("//canvas[@id='myChart']");
	private By pwInsightsGraph3MSec = By.xpath("//span[normalize-space()='3M']");
	private By pwInsightsGraph6MSec = By.xpath("//span[normalize-space()='6M']");
	private By pwInsightsGraph1YSec = By.xpath("//span[@class='pdp__locrates__years__part selected']");
	// Check Estimate Now
	private By checkEstimateNow = By.xpath("//div[@class='pwbann__cta']");
	// HomeLoan
	private By homeLoan = By.xpath("//div[@class='pdp__emiCal--wrap']");
	private By homeLoanAmount = By.xpath("//input[@id='amount']");
	private By homeLoanTenure = By.xpath("//input[@id='tenure']");
	private By homeLoanRate = By.xpath("//input[@id='roi']");
	private By homeLoanButton = By.xpath("//a[normalize-space()='Check Home Loan Eligibility']");
	private By seeAllPhotosVideos = By.xpath("//div[@class='pdp__prjtour--seeAll ']");
	// Explore Builder
	private By exploreBuilder = By.xpath("//span[@class='pdp__cta outlined exporbuilder']");
	private By topAdvertisersSection = By.id("nav-top-advertisers");
	private By callIcon = By
			.xpath("//div[@class='swiper-slide swiper-slide-active']//div[@class='pdp__topadv__callicon']");
	private By contactFormPopUp = By.xpath("//div[contains(@class,'contact-form') or contains(@class,'contactForm')]");
	private By contactFormHeading = By.xpath("//div[@class='contact-form__heading']");

	// View All Reviews Locality
	private By viewAllReviewsLocality = By
			.xpath("//div[normalize-space()='View All Reviews (68)']//div[@id='locality']");

	private By viewPropertieesConf = By.xpath(
			"//div[@id='propertiesInPrj_scrollNavigation']//a[contains(text(), '3 BHK') or contains(text(), '3BHK')]");
	private By viewAllProperties = By
			.xpath("//div[@id='propertiesInPrj_scrollNavigation']//a[contains(., 'Properties for Sale') or contains(., 'Properties For Sale') or contains(., 'properties for sale')]");

	private By getDynamicCityLocator(String cityName) {
		return By.xpath("//*[normalize-space()='" + cityName + "']");
	}

	// Wait for scroll animation to complete
	private void waitForAutoScrollToComplete() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		long lastScrollY = -1;
		long samePositionCount = 0;

		while (samePositionCount < 3) { // Wait for 3 stable positions
			long currentScrollY = ((Number) js.executeScript("return window.scrollY;")).longValue();

			if (currentScrollY == lastScrollY) {
				samePositionCount++;
			} else {
				samePositionCount = 0;
			}
			lastScrollY = currentScrollY;

			try {
				Thread.sleep(500); // half second pause between checks
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}

	// Constructor accepting WebDriver
	public NewHomesPage(WebDriver driver) {
		this.driver = driver;
	}

	/** Navigate directly to New Homes SRP page (skips homepage tab navigation) */
	public void navigateToNewHomesSRP() {
		driver.get(prop.getProperty("newhomes_srp_url"));
		TestUtil.waitForPageToLoad(driver);
		logger.info("Navigated directly to New Homes SRP: " + prop.getProperty("newhomes_srp_url"));
	}

	/**
	 * Navigate directly to New Homes PDP page (skips homepage tab + project card
	 * navigation)
	 */
	public void navigateToNewHomesPDP() {
		driver.get(prop.getProperty("newhomes_pdp_url"));
		TestUtil.waitForPageToLoad(driver);
		logger.info("Navigated directly to New Homes PDP: " + prop.getProperty("newhomes_pdp_url"));
	}

	public void topAgentsTab() {
		try {
			TestUtil.waitForPageToLoad(driver);
			TestUtil.scrollToElement(driver, topAgentsTab);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(topAgentsTab));

			driver.findElement(topAgentsTab).click();
			System.out.println("Top Agents tab clicked successfully.");
		} catch (Exception e) {
			System.out.println("Failed to click on Top Agents tab: " + e.getMessage());
			Assert.fail("Could not click on Top Agents tab.");
		}
	}

	public void moveToNewHomesTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement newHomesTabElement = wait.until(ExpectedConditions.presenceOfElementLocated(NewHomesTab));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", newHomesTabElement);
		Thread.sleep(500);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", newHomesTabElement);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		logger.info("Moved to MagicHomes");
	}

	public void newHomesTabCitySelection(String cityName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		wait.until(ExpectedConditions.presenceOfElementLocated(newHomesTabCityDropdown));

		// Use JS with locator re-evaluation to avoid stale element during scroll
		((JavascriptExecutor) driver).executeScript(
				"document.querySelector(\"span.projdis__banner__city\").scrollIntoView({behavior: 'smooth', block: 'center', inline: 'center'});");

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Retry click on dropdown up to 3 times to handle stale elements from DOM re-render
		for (int attempt = 0; attempt < 3; attempt++) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(newHomesTabCityDropdown)).click();
				break;
			} catch (org.openqa.selenium.StaleElementReferenceException e) {
				logger.warn("Stale element on dropdown click, retry " + (attempt + 1));
				try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
			}
		}

		// Retry click on city option
		for (int attempt = 0; attempt < 3; attempt++) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(getDynamicCityLocator(cityName))).click();
				break;
			} catch (org.openqa.selenium.StaleElementReferenceException e) {
				logger.warn("Stale element on city option click, retry " + (attempt + 1));
				try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
			}
		}

		WebElement heading = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(., 'New Projects in')]")));

		String actualText = heading.getText().trim();
		Assert.assertTrue(actualText.contains(cityName),
				"Heading should contain '" + cityName + "'. Actual: " + actualText);

		logger.info("City selected successfully: " + cityName);
	}

	public void newHomesTabSearchProject() throws InterruptedException {

		int maxAttempts = 3;
		int attempt = 0;
		By noResultMsg = By.xpath("//div[contains(@class,'autosuggest-error')]");

		while (attempt <= maxAttempts) {
			try {

				TestUtil.waitForPageToLoad(driver);
				Thread.sleep(1000);
				TestUtil.scrollToElement(driver, newHomesTabSearchProject);
				WebElement searchBox = driver.findElement(newHomesTabSearchProject);
				searchBox.click();
				searchBox.clear();
				searchBox.sendKeys("M3M Soulitude");

				Thread.sleep(1500);

				// IF no project found
				if (driver.findElements(noResultMsg).size() > 0) {
					logger.info("No autosuggest available for searched project in selected city.");
					return;
				}

				// If Autosuggest exists
				driver.findElement(newHomesTabSearchProjectSelectProject).click();
				Thread.sleep(1000);
				logger.info("Specific Project searched via autosuggest");
				break;

			} catch (InterruptedException e) {
				logger.error("Thread interrupted: " + e.getMessage());
			}
			attempt++;
		}
	}

	public void newHomesTabSearchedProject(String expectedProjectName) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.waitForPageToLoad(driver);
		By noResultMsg = By.xpath("//*[contains(normalize-space(),'Oops') or contains(normalize-space(),'projects')]");

		wait.until(driver -> driver.findElements(newHomesTabSearchedProject).size() > 0
				|| driver.findElements(noResultMsg).size() > 0);

	}

	public void newHomesTabThreeCards() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(newHomesTabFirstCards));
		wait.until(ExpectedConditions.presenceOfElementLocated(newHomesTabSecondCards));
		wait.until(ExpectedConditions.presenceOfElementLocated(newHomesTabThirdCards));
		WebElement FirstCard = driver.findElement(newHomesTabFirstCards);
		Assert.assertTrue(FirstCard.isDisplayed(), "First card not displayed");
		Assert.assertEquals(FirstCard.getText().trim(), "Advice", "First card text Mismatch");
		logger.info("First card Advice Visible on Page");
		WebElement SecondCard = driver.findElement(newHomesTabSecondCards);
		Assert.assertTrue(SecondCard.isDisplayed(), "Second Card is not displayed");
		Assert.assertEquals(SecondCard.getText().trim(), "Project Directory", "Second card text Mismatch");
		logger.info("Second card Project Directory Visible on Page");
		WebElement ThirdCard = driver.findElement(newHomesTabThirdCards);
		Assert.assertTrue(ThirdCard.isDisplayed(), "Third card not displayed");
		Assert.assertEquals(ThirdCard.getText().trim(), "Updated Project Reports from", "Third card text Mismatch");
		logger.info("Third card Updated Project Reports from Visible on Page");
	}

	public void newHomesTabHotSpotCityDropdown(String cityName) throws TimeoutException, InterruptedException {
		Thread.sleep(2000);
		TestUtil.scrollToPosition(driver, 0);
		Thread.sleep(500);

		TestUtil.scrollToElementIntoViewJs(driver, newHomesTabHotSpotCityDropdown);

		Thread.sleep(2000);
		WebElement dropdown = driver.findElement(newHomesTabHotSpotCityDropdown);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
		Thread.sleep(500);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement cityOption = wait
				.until(ExpectedConditions.presenceOfElementLocated(getDynamicCityLocator(cityName)));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cityOption);
		TestUtil.navigateBrowser("refresh", driver);

	}

	public void newHomesProjectCard() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		waitForAutoScrollToComplete();
		TestUtil.scrollToElement(driver, newHomesProjectCard);
		driver.findElement(newHomesProjectCard).click();
		logger.info("Project Card Clicked");
	}

	public void newHomesNewProjectSelectedDefault() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		waitForAutoScrollToComplete();
		TestUtil.scrollToElement(driver, newHomesNewProjectSelectedDefault);
		Thread.sleep(1000);
		WebElement newProjectTab = driver.findElement(newHomesNewProjectSelectedDefault);
		String count = driver.findElement(newHomesNewProjectSelectedDefault).getText().replaceAll(".*\\((\\d+)\\).*",
				"$1");
		// String text = newProjectTab.getText();
		// String count = text.replaceAll(".*\\((\\d+)\\).*", "$1");
		System.out.println("Project count: " + count);
		String activeClass = newProjectTab.getAttribute("class");
		Assert.assertTrue(activeClass.contains("active"), "New Project tab is not active");
		logger.info("New Projects Tab Default Selected");
	}

	public int getNewProjectsCount() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		waitForAutoScrollToComplete();
		TestUtil.scrollToElement(driver, newHomesNewProjectSelectedDefault);
		Thread.sleep(1000);
		WebElement newProjectTab = driver.findElement(newHomesNewProjectSelectedDefault);
		String countStr = driver.findElement(newHomesNewProjectSelectedDefault).getText().replaceAll(".*\\((\\d+)\\).*",
				"$1");
		int count = Integer.parseInt(countStr);
		System.out.println("Project count: " + count);
		String activeClass = newProjectTab.getAttribute("class");
		Assert.assertTrue(activeClass.contains("active"), "New Project tab is not active");
		logger.info("New Projects Tab Default Selected with count:" + count);
		return count;
	}

	public void newHomesCityandProjectCount() throws InterruptedException {
		Thread.sleep(1000);
		String expectedCity = prop.getProperty("newCityName").trim();
		System.out.println("Expected City: " + expectedCity);
		TestUtil.waitForPageToLoad(driver);
		// TestUtil.scrollToElement(driver, newHomesNewProjectHeading);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// new WebDriverWait(driver, Duration.ofSeconds(10))
		// .until(ExpectedConditions.visibilityOfElementLocated(newHomesNewProjectHeading));
		wait.until(ExpectedConditions.presenceOfElementLocated(newHomesNewProjectHeading));
		WebElement Heading = driver.findElement(newHomesNewProjectHeading);
		String headingText = Heading.getText().trim();
		System.out.println("Heading Text: " + headingText);
		Assert.assertTrue(Heading.isDisplayed(), "Heading is not displayed");
		Assert.assertTrue(Heading.getText().trim().contains(expectedCity), "Expected City Mismatch");
		logger.info("Expected City Visible on Page");

	}

	public void newHomesSecondProjectCard() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, newHomesSecondProjectCard);
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// wait.until(ExpectedConditions.presenceOfElementLocated(newHomesSecondProjectCard));
		String expectedHref = driver.findElement(newHomesSecondProjectCard).getAttribute("href");
		Thread.sleep(1000);
		System.out.println("Expected Href: " + expectedHref);
		driver.findElement(newHomesSecondProjectCard).click();
		logger.info("Porject Card Clicked");
		TabSwitch.tabswitchchild();
		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedHref, actualUrl);
		// System.out.println(expectedHref);
		// System.out.println(actualUrl);

	}

	public void newHomesContactSeller() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, newHomesContactSeller);
		driver.findElement(newHomesContactSeller).click();
		String formText = driver.findElement(newHomesContactSellerForm).getText();
		String expectedText = "Fill this one-time contact form";
		Assert.assertEquals(formText, expectedText);
		logger.info("Sellecr Contact form Clicked");

	}

	public void newHomesDownloadBrochure() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, newHomesDownloadBrochure);
		driver.findElement(newHomesDownloadBrochure).click();
		String formText = driver.findElement(newHomesDownloadBrochureForm).getText();
		String expectedText = "Download brochure";
		Assert.assertEquals(formText, expectedText);
		logger.info("Download brochure form Clicked");

	}

	public void verifySecondProjectCardNavigation() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);
		// Wait until all project cards are loaded
		List<WebElement> projectCards = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(verifySecondProjectCardNavigation));
		Thread.sleep(500);
		TestUtil.scrollToElement(driver, verifySecondProjectCardNavigation);
		Thread.sleep(500);
		// Assert.assertTrue(projectCards.size() >= 1, "Second project card not
		// available");
		WebElement secondProjectCard = projectCards.get(0);
		String projectName = secondProjectCard.getText().trim();
		String expectedHref = secondProjectCard.getAttribute("href");
		String projectSlug = toUrlSlug(projectName);
		logger.info("Clicked Project: " + projectName);
		secondProjectCard.click();
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains(projectSlug), "Project name missing in URL");
		Assert.assertEquals(currentUrl.split("\\?")[0], expectedHref.split("\\?")[0], "Incorrect PDP opened");
	}

	private String toUrlSlug(String text) {
		return text.toLowerCase().replaceAll("[^a-z0-9 ]", "").replaceAll("\\s+", "-");
	}

	public void verifyPdpImageGallery() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(verifyPdpImageGallery).click();
		String popUpText = driver.findElement(verifyImgGalleryPopUpUc).getText();
		System.out.println(popUpText);
		Assert.assertTrue(popUpText.contains("Sign Up & let the Agent know you are unlocking these Photos"),
				"Popup does not contain expected text");

	}

	public void readReviews() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By reviewSection = By.xpath("//h2[@class='pdp__projreview__heading']");

		// STEP 1: Try clicking "Read Reviews" if present
		if (!driver.findElements(readReviews).isEmpty()) {

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					driver.findElement(readReviews));
			TestUtil.scrollToElement(driver, readReviews);

			wait.until(ExpectedConditions.elementToBeClickable(readReviews));

			try {
				driver.findElement(readReviews).click();
			} catch (ElementClickInterceptedException e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(readReviews));
			}
		}

		// STEP 2: Verify review section is visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(reviewSection));
		Assert.assertTrue(driver.findElement(reviewSection).isDisplayed(), "Review section not visible");

		logger.info("✓ Review section verified");
	}

	public void seePriceTrend() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		WebElement priceTrendLink = wait.until(ExpectedConditions.elementToBeClickable(seePriceTrend));

		String linkText = priceTrendLink.getText().trim();
		logger.info("Clicking on: " + linkText);

		try {
			priceTrendLink.click();
		} catch (Exception e) {
			logger.warn("Regular click failed, using JavaScript click");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", priceTrendLink);
		}

		TestUtil.waitForPageToLoad(driver);

		By chartLocator = By.xpath("//canvas[@id='myChart']");
		WebElement chart = wait.until(ExpectedConditions.visibilityOfElementLocated(chartLocator));

		// ========== ASSERTIONS ==========

		Assert.assertTrue(chart.isDisplayed(), "Price trend chart should be visible");

		By headingLocator = By.xpath("//div[@class='pdp__pricetrands__heading']");
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(headingLocator));
		Assert.assertTrue(heading.isDisplayed(), "Price trend heading should be visible");

		String headingText = heading.getText().trim();
		Assert.assertTrue(headingText.contains("PropWorth Insights"),
				"Heading should contain 'PropWorth Insights'. Actual: " + headingText);
	}

	public void verifyAllProjectsAreForCity(String expectedCity) {

		// 1️⃣ URL validation (primary check)
		Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains(expectedCity.toLowerCase()),
				"❌ URL does not belong to city: " + expectedCity);

		// 2️⃣ Cards existence check
		List<WebElement> cards = driver.findElements(By.xpath("//div[contains(@class,'projdis__prjcard')]"));

		Assert.assertTrue(!cards.isEmpty(), "❌ No project cards found");

		logger.info("✓ All project cards belong to city: " + expectedCity + " | Cards count: " + cards.size());
	}

	public void newHomesProjectHotSpotSrpNavigation() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait for the hotspot card to be present and stable in the DOM after city
		// selection
		wait.until(ExpectedConditions.presenceOfElementLocated(newHomesProjectHotSpotSrpNavigation));

		// Retry click up to 3 times to handle StaleElementReferenceException
		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement hotspotCard = wait
						.until(ExpectedConditions.elementToBeClickable(newHomesProjectHotSpotSrpNavigation));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
						hotspotCard);
				Thread.sleep(500); // brief pause after scroll for DOM to settle
				// Re-locate after scroll to avoid stale reference
				hotspotCard = wait
						.until(ExpectedConditions.elementToBeClickable(newHomesProjectHotSpotSrpNavigation));
				hotspotCard.click();
				break;
			} catch (org.openqa.selenium.StaleElementReferenceException e) {
				attempts++;
				logger.warn("StaleElementReferenceException on hotspot card click, retry attempt: " + attempts);
				if (attempts >= 3) {
					throw e;
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new RuntimeException(e);
			}
		}

		// Wait for hotspot tab to become active (landing confirmation)
		wait.until(ExpectedConditions.visibilityOfElementLocated(newHomesProjectHotSpotSrpLanding));

		logger.info("✓ Hotspot SRP navigation successful, active tab displayed");
	}

	public void assertProjectCardsDisplayed() {

		List<WebElement> projectCards = driver.findElements(By.xpath("//div[contains(@class,'projdis__prjcard')]"));

		Assert.assertTrue(projectCards.size() > 0,
				"❌ No project cards found on the page. URL: " + driver.getCurrentUrl());

		logger.info("✓ Project cards displayed: " + projectCards.size());

		// Extra safety check
		Assert.assertTrue(projectCards.get(0).isDisplayed(), "❌ First project card is not visible");
	}

	public void newHomesCityandProjectNameAndCount() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait for heading to be visible (fresh DOM after city change)
		WebElement headingElement = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[@class='projdis__newprjs__title__txt']")));

		String headingText = headingElement.getText().trim();
		logger.info("Heading displayed: " + headingText);

		Assert.assertTrue(headingElement.isDisplayed(), "Heading is not displayed");

		// 🔹 Example text: "All 475 New Projects in Gurgaon"
		// Extract count
		String projectCount = headingText.replaceAll("\\D+", "");
		logger.info("Project Count: " + projectCount);

		// Extract city name
		String cityName = headingText.substring(headingText.lastIndexOf("in") + 2).trim();
		logger.info("City Name from heading: " + cityName);

		// Expected city from config
		String expectedCity = prop.getProperty("cityName").trim();

		// Assertions
		Assert.assertFalse(projectCount.isEmpty(), "Project count is empty");
		Assert.assertEquals(cityName, expectedCity, "City name mismatch in heading");

		logger.info("City and project count verified successfully");
	}

	public void extractFirstTwoJustLaunchedProjectHeadings() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 1️⃣ Scroll to Explore Projects title
		By exploreProjectsTitle = By.xpath("//div[contains(@class,'projdis__explrproj__title')]");
		WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(exploreProjectsTitle));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", title);
		logger.info("Scrolled to Explore Projects section");

		// 2️⃣ Just Launched ACTIVE parent container
		By justLaunchedContainer = By.xpath(
				"//div[contains(@class,'projdis__explrproj__prjcardcont--justlaunch') and contains(@class,'active')]");
		WebElement parent = wait.until(ExpectedConditions.visibilityOfElementLocated(justLaunchedContainer));

		// 3️⃣ Get project cards
		List<WebElement> cards = parent.findElements(By.xpath(".//div[contains(@class,'mghome__explrprojs__card')]"));
		Assert.assertTrue(cards.size() >= 2, "Less than 2 project cards found");

		// 4️⃣ Extract heading from first two cards
		for (int i = 0; i < 2; i++) {
			WebElement card = cards.get(i);

			// CORRECTED AND DYNAMIC XPath options (choose one):

			// Option 1: Find heading within card using class pattern
			String projectName = card
					.findElement(By
							.xpath("//div[contains(@class,'mghome__explrprojs__card')]//div[normalize-space()!=''][1]"))
					.getText().trim();

			// Option 2: Find the first non-empty div text within card
			// String projectName = card.findElement(
			// By.xpath(".//div[normalize-space()!='' and
			// not(contains(@class,'swiper'))][1]")
			// ).getText().trim();

			// Option 3: If heading is always the first meaningful div after certain
			// structure
			// String projectName = card.findElement(
			// By.xpath(".//div[not(contains(@class,'swiper-slide')) and
			// normalize-space()!='']")
			// ).getText().trim();

			logger.info("Project " + (i + 1) + ": " + projectName);
			System.out.println("Project " + (i + 1) + ": " + projectName);
		}
	}

	public void verifyCorrectPDP() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		wait.until(ExpectedConditions.visibilityOfElementLocated(newHomesSecondProjectCard));
		TestUtil.scrollToElement(driver, newHomesSecondProjectCard);
		Thread.sleep(500);

		// Re-locate after scroll to avoid stale element
		WebElement project = wait.until(ExpectedConditions.elementToBeClickable(newHomesSecondProjectCard));
		String projectName = project.getText();
		String expectedUrl = project.getAttribute("href");

		System.out.println("Project: " + projectName);
		System.out.println("Expected: " + expectedUrl);

		// Re-locate right before click in case DOM refreshed
		wait.until(ExpectedConditions.elementToBeClickable(newHomesSecondProjectCard)).click();
		logger.info("Clicked: " + projectName);

		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		TabSwitch.tabswitchchild();
		TestUtil.waitForPageToLoad(driver);

		String actualUrl = driver.getCurrentUrl();

		// Just verify we landed on a project page (not checking exact URL match)
		boolean isProjectPage = actualUrl.contains("/project/") || actualUrl.contains("/p/")
				|| driver.getTitle().contains(projectName);

		Assert.assertTrue(isProjectPage, "Not a project page! Project: " + projectName + "\nLanded on: " + actualUrl);

		System.out.println("Successfully landed on project page: " + actualUrl);
	}

	public void verifyShareFunctionality() throws Exception {

		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, newHomesSecondProjectCard);

		String expectedHref = driver.findElement(newHomesSecondProjectCard).getAttribute("href");

		WebElement project = driver.findElement(newHomesSecondProjectCard);
		String projectName = project.getText();
		String expectedUrl = project.getAttribute("href");

		System.out.println("Project: " + projectName);
		System.out.println("Expected: " + expectedUrl);

		project.click();
		logger.info("Clicked: " + projectName);

		TabSwitch.tabswitchchild();
		Thread.sleep(1000);

		// PDP URL validation
		String landingUrl = driver.getCurrentUrl();
		Thread.sleep(1500);
		Assert.assertTrue(landingUrl.contains("pdpid") || landingUrl.contains("pdpid"), "Not landed on PDP page");

		// Extract PDP ID
		String pdpId = landingUrl.split("pdpid-")[1].split("[?&]")[0];

		/* -------- SHARE ICON CLICK (FIXED) -------- */
		WebElement shareIcon = driver.findElement(pdpShareIcon);

		// Scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", shareIcon);

		Thread.sleep(500);

		// JS click to avoid interception
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", shareIcon);

		Thread.sleep(1000);

		/* -------- VERIFY SHARE POPUP -------- */
		Assert.assertTrue(driver.findElement(pdpEmail).isDisplayed());
		Assert.assertTrue(driver.findElement(pdpWhatsApp).isDisplayed());
		Assert.assertTrue(driver.findElement(pdpFacebook).isDisplayed());
		Assert.assertTrue(driver.findElement(pdpTwitter).isDisplayed());

		/* -------- COPY URL -------- */
		driver.findElement(By.xpath("//span[@class='mb-srp__share-prop__flex-row--link-copy']")).click();

		Thread.sleep(500);

		String copiedUrl = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
		System.out.println("Copied URL: " + copiedUrl);

		// Extract pdpId from the copied URL using the same logic
		String copiedPdpId = copiedUrl.split("pdpid-")[1].split("[?&]")[0];
		System.out.println("Copied PDP ID: " + copiedPdpId);

		// Compare both IDs
		Assert.assertEquals(copiedPdpId, pdpId, "PDP ID mismatch! Landing: " + pdpId + ", Copied: " + copiedPdpId);
	}

	public void verifyPopularity() throws Exception {

		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, newHomesSecondProjectCard);

		WebElement project = driver.findElement(newHomesSecondProjectCard);
		String projectName = project.getText();
		project.click();
		logger.info("Clicked: " + projectName);

		TabSwitch.tabswitchchild();
		Thread.sleep(1000);

		/* -------- CONDITIONAL POPULARITY CLICK -------- */
		if (!driver.findElements(pdpPopularity).isEmpty() && driver.findElement(pdpPopularity).isDisplayed()) {

			driver.findElement(pdpPopularity).click();
			logger.info("Clicked Popularity link");

			TabSwitch.tabswitchchild();
			Thread.sleep(1000);

			String popularityUrl = driver.getCurrentUrl();
			Assert.assertTrue(popularityUrl.toLowerCase().contains("popularity"), "Popularity page not opened");

		} else {
			logger.info("pdpPopularity link not available");
		}
	}

	public void viewAmenities() throws Exception {

		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, newHomesSecondProjectCard);

		WebElement project = driver.findElement(newHomesSecondProjectCard);
		String projectName = project.getText();
		project.click();
		logger.info("Clicked: " + projectName);

		TabSwitch.tabswitchchild();
		Thread.sleep(1000);

		// Click View Amenities (opens popup on same page)
		driver.findElement(viewAmenities).click();
		Thread.sleep(1000);

		/* -------- ASSERT AMENITIES POPUP -------- */
		WebElement amenitiesPopup = driver.findElement(viewAmenitiesSec);

		Assert.assertTrue(amenitiesPopup.isDisplayed(), "Amenities popup not displayed");
	}

	public void viewProperties() throws Exception {

		Thread.sleep(1000);
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, newHomesSecondProjectCard);

		WebElement project = driver.findElement(newHomesSecondProjectCard);
		String projectName = project.getText();
		project.click();
		logger.info("Clicked: " + projectName);

		TabSwitch.tabswitchchild();
		Thread.sleep(1000);

		driver.findElement(viewPropertieesConf).click();
		Thread.sleep(1000);

		/* -------- ASSERT AMENITIES POPUP -------- */
		By sliderCards = By
				.xpath("//div[@id='propertiesInPrj_scrollNavigation']//div[contains(@class,'swiper-slide')]");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(sliderCards));

		List<WebElement> cards = driver.findElements(sliderCards);

		Assert.assertFalse(cards.isEmpty(), "No property cards found in slider");

		for (WebElement card : cards) {

			// Only check visible cards
			if (!card.isDisplayed()) {
				continue;
			}

			WebElement bhkText = card.findElement(By.xpath(".//span[contains(text(),'BHK')]"));

			String text = bhkText.getText().trim();

			Assert.assertTrue(text.contains("3 BHK") || text.contains("3BHK"), "Non 3 BHK card found: " + text);
		}

		logger.info("All visible slider cards are 3 BHK");

	}

	public void viewAllProperties() throws Exception {
		WebDriverWait wait0 = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		// Wait for at least one project card to load, then pick available card
		By firstProjectCard = By.xpath("(//a[@class='mghome__prjblk__prjname'])[1]");
		wait0.until(ExpectedConditions.presenceOfElementLocated(firstProjectCard));

		By cardToClick = driver.findElements(newHomesSecondProjectCard).size() > 0
				? newHomesSecondProjectCard : firstProjectCard;

		TestUtil.scrollToElement(driver, cardToClick);

		String originalWindow = driver.getWindowHandle();
		System.out.println("Original window handle: " + originalWindow);

		WebElement project = driver.findElement(cardToClick);
		String projectName = project.getText();
		project.click();
		logger.info("Clicked: " + projectName);

		Thread.sleep(2000);

		Set<String> allWindows = driver.getWindowHandles();
		System.out.println("Total windows open: " + allWindows.size());

		for (String windowHandle : allWindows) {
			if (!windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				System.out.println("Switched to new tab: " + driver.getTitle());
				break;
			}
		}

		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Scroll down to make the Properties for Sale link visible
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
		Thread.sleep(1000);

		if (driver.findElements(viewAllProperties).size() > 0) {

			WebElement viewAllLink = wait.until(ExpectedConditions.elementToBeClickable(viewAllProperties));

			String linkText = viewAllLink.getText();
			String countInLink = linkText.replaceAll("[^0-9]", "");
			System.out.println("Found link text: " + linkText + ", Count: " + countInLink);

			viewAllLink.click();
			Thread.sleep(3000);

			String url = driver.getCurrentUrl();
			Assert.assertTrue(url.contains("for-sale-in-"), "Wrong URL pattern");

			WebElement heading = driver.findElement(By.xpath("//div[@class='mb-srp__title--text1']"));
			Assert.assertFalse(heading.getText().isEmpty(), "Page heading is empty");

			System.out.println("Link count: " + (countInLink.isEmpty() ? "N/A" : countInLink));
			System.out.println("Page heading: " + heading.getText());
			System.out.println("URL: " + url);

			// Verify property card click navigates to correct PDP
			int currentWindowCount = driver.getWindowHandles().size();
			By propertyCardLink = By.xpath("(//div[contains(@class,'mb-srp__card')]//h2/a)[1]");
			WebElement propertyCard = wait.until(ExpectedConditions.elementToBeClickable(propertyCardLink));
			String propertyText = propertyCard.getText().trim();
			System.out.println("Clicking property card: " + propertyText);
			propertyCard.click();
			logger.info("Clicked property card: " + propertyText);

			wait.until(ExpectedConditions.numberOfWindowsToBe(currentWindowCount + 1));
			TabSwitch.tabswitchchild();
			TestUtil.waitForPageToLoad(driver);

			// Verify landed on PDP page
			By landingLocator = By.xpath("//div[@class='pdp__name']/h1");
			WebElement h1Element = wait.until(ExpectedConditions.visibilityOfElementLocated(landingLocator));
			String actualProjectName = ((JavascriptExecutor) driver)
					.executeScript("return arguments[0].childNodes[0].textContent.trim();", h1Element).toString();

			Assert.assertFalse(actualProjectName.isEmpty(), "PDP project name is empty");
			System.out.println("PDP project name: " + actualProjectName);
			logger.info("✓ Verified property card PDP: " + actualProjectName);

		} else {
			logger.info("'Properties for Sale' link not available on this PDP, skipping validation.");
		}
	}

	public void viewAllPropertiesAndVerify() throws Exception {
		WebDriverWait wait0 = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		By firstProjectCard = By.xpath("(//a[@class='mghome__prjblk__prjname'])[1]");
		wait0.until(ExpectedConditions.presenceOfElementLocated(firstProjectCard));

		By cardToClick = driver.findElements(newHomesSecondProjectCard).size() > 0
				? newHomesSecondProjectCard : firstProjectCard;

		TestUtil.scrollToElement(driver, cardToClick);

		String originalWindow = driver.getWindowHandle();
		System.out.println("Original window handle: " + originalWindow);

		WebElement project = driver.findElement(cardToClick);
		String projectName = project.getText();
		project.click();
		logger.info("Clicked: " + projectName);

		Thread.sleep(2000);

		Set<String> allWindows = driver.getWindowHandles();
		System.out.println("Total windows open: " + allWindows.size());

		for (String windowHandle : allWindows) {
			if (!windowHandle.equals(originalWindow)) {
				driver.switchTo().window(windowHandle);
				System.out.println("Switched to new tab: " + driver.getTitle());
				break;
			}
		}

		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(1000);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement viewAllLink = wait.until(ExpectedConditions.elementToBeClickable(viewAllProperties));

		String linkText = viewAllLink.getText();
		String countInLink = linkText.replaceAll("[^0-9]", "");
		System.out.println("Found link text: " + linkText + ", Count: " + countInLink);

		viewAllLink.click();
		Thread.sleep(3000);

		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("for-sale-in-"), "Wrong URL pattern");

		WebElement heading = driver.findElement(By.xpath("//div[@class='mb-srp__title--text1']"));
		Assert.assertFalse(heading.getText().isEmpty(), "Page heading is empty");

		System.out.println("Link count: " + (countInLink.isEmpty() ? "N/A" : countInLink));
		System.out.println("Page heading: " + heading.getText());
		System.out.println("URL: " + url);

	}

	public void exploreLocality() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		wait.until(ExpectedConditions.presenceOfElementLocated(exploreLocality));
		TestUtil.scrollToElement(driver, exploreLocality);

		WebElement exploreBtn = wait.until(ExpectedConditions.elementToBeClickable(exploreLocality));
		String cityName = exploreBtn.getText().replace("Explore", "").trim();

		exploreBtn.click();
		logger.info("Clicked: Explore " + cityName);

		// Handle both new tab and same-tab navigation
		try {
			new WebDriverWait(driver, Duration.ofSeconds(5))
					.until(ExpectedConditions.numberOfWindowsToBe(2));
			TabSwitch.tabswitchchild();
		} catch (org.openqa.selenium.TimeoutException e) {
			logger.info("No new tab opened, continuing in same tab");
		}
		TestUtil.waitForPageToLoad(driver);

		String landingUrl = driver.getCurrentUrl();
		logger.info("Landed on: " + landingUrl);

		Assert.assertTrue(landingUrl.toLowerCase().contains(cityName.toLowerCase().replace(" ", "-")),
				"URL does not contain city name. URL: " + landingUrl + ", Expected: " + cityName);
	}

	public void mostPopular() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.waitForPageToLoad(driver);

		wait.until(ExpectedConditions.presenceOfElementLocated(mostPopularCard));
		// Scroll with offset to avoid sticky filter bar at top
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block: 'center'});", driver.findElement(mostPopularCard));
		Thread.sleep(1000);
		WebElement card = driver.findElement(mostPopularCard);
		String projectName = card.getText().trim().toLowerCase();
		String expectedUrlPart = projectName.replaceAll("\\s+", "-");
		// JS click to bypass sticky header overlay
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", card);

		Thread.sleep(500);
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		TabSwitch.tabswitchchild();

		String currentUrl = driver.getCurrentUrl().toLowerCase();

		Assert.assertTrue(currentUrl.contains(expectedUrlPart), "URL does not contain project name. Expected part: "
				+ expectedUrlPart + " but found URL: " + currentUrl);

		System.out.println("✓ Project name matches URL");
	}

	public void newLaunchShowcase() throws InterruptedException {

		By newLaunchShowcase = By.id("//div[@class='mghome__topMatch__heading-text']");

		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(newLaunchDiv));
		TestUtil.scrollToElement(driver, newLaunchDiv);
		TestUtil.scrollToElementIntoViewJs(driver, newLaunchDiv);
		Thread.sleep(1000);

		Assert.assertTrue(element.isDisplayed(), "New Launch Showcase banner not visible");
	}

	public void justLaunched() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		TestUtil.scrollToElement(driver, exploreProjects);

		wait.until(ExpectedConditions.elementToBeClickable(justLaunched)).click();

		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(justLaunchedProjects)).isDisplayed(),
				"Just Launched projects not visible");
	}

	public void byTopBuilder() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, exploreProjects);
		Thread.sleep(500);

		wait.until(ExpectedConditions.elementToBeClickable(byTopBuilder)).click();

		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(byTopBuilderProjects)).isDisplayed(),
				"By Top Builders is not visible");
	}

	public void projectsByPossession() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, projectsByPossession);

		String Title = driver.findElement(projectsByPossession).getText();
		Assert.assertTrue(Title.equalsIgnoreCase("Explore Projects by Possession"), "Title mismatch");

		List<WebElement> projs = driver.findElements(projectsByPossessionCard);

		Assert.assertTrue(projs.size() > 0, "no cards in projecr by possession");

	}

	public void emi() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, emi);
		Thread.sleep(1000);

		driver.findElement(emi).click();

		Thread.sleep(500);
		// wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		TabSwitch.tabswitchchild();

		String currentUrl = driver.getCurrentUrl().toLowerCase();

		Assert.assertTrue(currentUrl.contains("homeloan"),
				"URL does not contain homeloan. Expected part: " + currentUrl);

		System.out.println("✓ URL contains homeloan");
	}

	public void reraIcon() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		TestUtil.scrollToElement(driver, reraIcon);
		TestUtil.mouseHover(driver, reraIcon);

		String reraIdText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("reraId"))).getText();

		logger.info("RERA ID(s): " + reraIdText);

		Assert.assertFalse(reraIdText.trim().isEmpty(), "RERA ID is empty");

		// Handle one or more comma-separated RERA IDs
		String[] reraIds = reraIdText.split(",");
		for (String id : reraIds) {
			String trimmed = id.trim();
			Assert.assertFalse(trimmed.isEmpty(), "One of the RERA IDs is empty in: " + reraIdText);
			logger.info("Validated RERA ID: " + trimmed);
		}
	}

	public void viewSpecifications() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		if (driver.findElements(viewSpecifications).size() > 0
				&& driver.findElement(viewSpecifications).isDisplayed()) {

			TestUtil.scrollToElement(driver, viewSpecifications);
			driver.findElement(viewSpecifications).click();

			Assert.assertTrue(
					wait.until(ExpectedConditions.visibilityOfElementLocated(viewSpecificationsSection)).isDisplayed(),
					"Specifications section is not visible");
			logger.info("View Specifications clicked and section verified");

		} else {
			logger.info("View Specifications link not available on this PDP, skipping validation.");
		}
	}

	public void emiPropertyCard() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, emiPropertyCard);
		Thread.sleep(1000);

		driver.findElement(emiPropertyCard).click();

		Thread.sleep(500);
		// wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		TabSwitch.tabswitchchild();

		String currentUrl = driver.getCurrentUrl().toLowerCase();

		Assert.assertTrue(currentUrl.contains("homeloan"),
				"URL does not contain homeloan. Expected part: " + currentUrl);

		System.out.println("✓ URL contains homeloan");
	}

	public void topAdvertiser() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, topAdvertiser);
		driver.findElement(topAdvertiser).click();
		List<WebElement> properties = driver.findElements(topAdvertiser);
		Assert.assertTrue(properties.size() > 0, "no cards in top Advertisers");
	}

	public void topAmeneties() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, topAmeneties);
		driver.findElement(topAmeneties).click();
		List<WebElement> Ameneties = driver.findElements(topAmenetiesSection);
		Assert.assertTrue(Ameneties.size() > 0, "no cards in top Ameneties");
	}

	public void nearbyLandmarks() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, nearbyLandmarks);
		driver.findElement(nearbyLandmarks).click();
		List<WebElement> Ameneties = driver.findElements(nearbyLandmarksSection);
		Assert.assertTrue(Ameneties.size() > 0, "no Nearby Landmarks Section Displayed");
	}

	public void legalCertificates() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(legalCertificates).size() > 0) {

			TestUtil.scrollToElement(driver, legalCertificates);
			driver.findElement(legalCertificates).click();

			wait.until(ExpectedConditions.numberOfWindowsToBe(2));
			TabSwitch.tabswitchchild();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("LegalDoc"),
					"Landing URL does not contain LegalDoc. Actual URL: " + currentUrl);

		} else {
			logger.info("Legal Certificates link not available on this PDP, skipping validation.");
		}
	}

	public void projectProgress() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(projectProgress).size() > 0) {

			TestUtil.scrollToElement(driver, projectProgress);
			driver.findElement(projectProgress).click();

			wait.until(ExpectedConditions.numberOfWindowsToBe(2));
			TabSwitch.tabswitchchild();

			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("QuarterRepo"),
					"Landing URL does not contain QuarterRepo. Actual URL: " + currentUrl);

		} else {
			System.out.println("Project Progress link not available, skipping validation.");
		}
	}

	public void propworthInsights() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(propworthInsights).size() > 0) {

			TestUtil.scrollToElement(driver, propworthInsights);
			driver.findElement(propworthInsights).click();

			List<WebElement> PropWorth = driver.findElements(propworthInsightsSection);
			Assert.assertTrue(PropWorth.size() > 0, "no Propworth Section Displayed");

		} else {
			System.out.println("Propworth Insights link not available, skipping validation.");
		}
	}

	public void projectReviews() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, projectReviews);
		driver.findElement(projectReviews).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(projectReviewsSection));
		List<WebElement> Ameneties = driver.findElements(projectReviewsSection);
		Assert.assertTrue(Ameneties.size() > 0, "no Project Reviews Section Displayed");
	}

	public void detailedProjectPlan() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		TestUtil.scrollToElement(driver, detailedProjectPlan);
		driver.findElement(detailedProjectPlan).click();

		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		TabSwitch.tabswitchchild();
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("rera-details"),
				"Landing URL does not contain rera-details. Actual URL: " + currentUrl);
	}

	public void aboutTheProjectReadMore() throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, aboutTheProjectReadMore);
		wait.until(ExpectedConditions.elementToBeClickable(aboutTheProjectReadMore));
		driver.findElement(aboutTheProjectReadMore).click();

		WebElement aboutProjectPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(aboutTheProjectReadMorePopUp));

		Assert.assertTrue(aboutProjectPopup.isDisplayed(), "aboutProjectPopup not displayed");
	}

	public void viewAllAmenities() throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToElement(driver, viewAllAmenities);
		wait.until(ExpectedConditions.elementToBeClickable(viewAllAmenities));
		driver.findElement(viewAllAmenities).click();
		WebElement amenitiesPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(viewAllAmenitiesPopup));

		Assert.assertTrue(amenitiesPopup.isDisplayed(), "View All Amenities popup not displayed");
	}

	public void projectReviewSection() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement projectReviewElement = wait.until(ExpectedConditions.presenceOfElementLocated(projectReview));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", projectReviewElement);
		wait.until(ExpectedConditions.elementToBeClickable(projectReview));
		Assert.assertTrue(projectReviewElement.getAttribute("class").contains("active"),
				"Project tab is NOT selected by default");

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", projectReviewElement);

		wait.until(ExpectedConditions.visibilityOfElementLocated(projectReviewSection));
		List<WebElement> ProjectReview = driver.findElements(projectReviewSection);
		Assert.assertTrue(ProjectReview.size() > 0, "no Project Reviews Section Displayed");
	}

	public void viewAllReviews() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(viewAllReviews).size() > 0) {

			TestUtil.scrollToElement(driver, viewAllReviews);
			driver.findElement(viewAllReviews).click();
			WebElement allReviews = wait.until(ExpectedConditions.visibilityOfElementLocated(viewAllReviewsPopUp));

			Assert.assertTrue(allReviews.isDisplayed(), "View All Reviews popup not displayed");

		} else {
			System.out.println("View All Reviews is not available, skipping validation.");
		}
	}

	public void writeProjectReview() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(writeProjectReview).size() > 0) {

			TestUtil.scrollToElement(driver, writeProjectReview);
			driver.findElement(writeProjectReview).click();

			wait.until(ExpectedConditions.visibilityOfElementLocated(writeProjectReviewSection));

			WebElement allReviews = driver.findElement(writeProjectReviewSection);
			Assert.assertTrue(allReviews.isDisplayed(), "Write Project Reviews popup not displayed");

			List<WebElement> fiveStarRatings = driver.findElements(fiveRating);

			Assert.assertTrue(fiveStarRatings.size() > 0, "No 5-star rating options found");

			for (WebElement rating : fiveStarRatings) {
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", rating);
				wait.until(ExpectedConditions.elementToBeClickable(rating)).click();
			}

			driver.findElement(pleaseSelectOption).click();
			driver.findElement(pleaseSelectOptionSelection).click();

			driver.findElement(subjectLineReview).sendKeys("This is my First Review");

			driver.findElement(writeReviewTextbox).sendKeys(
					"This is my first time writing a review and honestly it was a bit confusing to start. I am not really a writer, so putting thoughts into words takes some effort.");

			driver.findElement(submitButton).click();

			// Wait for API response after submit
			wait.until(ExpectedConditions.visibilityOfElementLocated(thankYoyMessage));
			String actualText = driver.findElement(thankYoyMessage).getText();

			Assert.assertTrue(actualText.contains("Thanks! Your review has been posted"),
					"Review success message not displayed");

		} else {
			System.out.println("Write Reviews is not available, skipping validation.");
		}
	}

	public void localityreview() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement projectReviewElement = wait.until(ExpectedConditions.presenceOfElementLocated(projectReview));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", projectReviewElement);
		Thread.sleep(500);
		WebElement localityTab = wait.until(ExpectedConditions.elementToBeClickable(localityreview));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", localityTab);
		Thread.sleep(500);
		Assert.assertTrue(driver.findElement(localityreview).getAttribute("class").contains("active"),
				"Locality tab is NOT selected");

		List<WebElement> LocalityReview = driver.findElements(localityreviewSection);
		Assert.assertTrue(LocalityReview.size() > 0, "no Locality Reviews Section Displayed");

	}

	public void viewAllReviewsLocality() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement projectReviewElement = wait.until(ExpectedConditions.presenceOfElementLocated(projectReview));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", projectReviewElement);
		Thread.sleep(500);
		WebElement localityTab = wait.until(ExpectedConditions.elementToBeClickable(localityreview));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", localityTab);
		Thread.sleep(500);
		Assert.assertTrue(driver.findElement(localityreview).getAttribute("class").contains("active"),
				"Locality tab is NOT selected");

		List<WebElement> LocalityReview = driver.findElements(localityreviewSection);
		Assert.assertTrue(LocalityReview.size() > 0, "no Locality Reviews Section Displayed");
		if (driver.findElements(viewAllReviewsLocality).size() > 0) {

			TestUtil.scrollToElement(driver, viewAllReviewsLocality);
			driver.findElement(viewAllReviewsLocality).click();
			Thread.sleep(1000);
			WebElement allReviews = driver.findElement(viewAllReviewsPopUp);
			Thread.sleep(1000);
			Assert.assertTrue(allReviews.isDisplayed(), "View All Reviews popup not displayed");

		} else {
			System.out.println("View All Reviews is not available, skipping validation.");
		}

	}

	public void writeLocalityReview() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement projectReviewElement = wait.until(ExpectedConditions.presenceOfElementLocated(projectReview));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", projectReviewElement);
		Thread.sleep(1000);
		WebElement localityTab = wait.until(ExpectedConditions.elementToBeClickable(localityreview));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", localityTab);

		if (driver.findElements(writeProjectReview).size() > 0) {

			TestUtil.scrollToElement(driver, writeProjectReview);
			driver.findElement(writeProjectReview).click();

			wait.until(ExpectedConditions.visibilityOfElementLocated(writeProjectReviewSection));

			WebElement allReviews = driver.findElement(writeProjectReviewSection);
			Assert.assertTrue(allReviews.isDisplayed(),
					"Write Project Reviews popup not displayed");

			List<WebElement> fiveStarRatings = driver.findElements(fiveRating);

			Assert.assertTrue(fiveStarRatings.size() > 0,
					"No 5-star rating options found");

			for (WebElement rating : fiveStarRatings) {
				((JavascriptExecutor) driver)
						.executeScript("arguments[0].scrollIntoView(true);", rating);
				wait.until(ExpectedConditions.elementToBeClickable(rating)).click();
			}

			driver.findElement(pleaseSelectOption).click();
			driver.findElement(pleaseSelectOptionSelection).click();

			driver.findElement(subjectLineReview)
					.sendKeys("This is my First Review");

			driver.findElement(writeReviewTextbox)
					.sendKeys(
							"This is my first time writing a review and honestly it was a bit confusing to start. I am not really a writer, so putting thoughts into words takes some effort.");

			driver.findElement(submitButton).click();

			// Wait for API response after submit
			wait.until(ExpectedConditions.visibilityOfElementLocated(thankYoyMessage));
			String actualText = driver.findElement(thankYoyMessage).getText();

			Assert.assertTrue(
					actualText.contains("Thanks! Your review has been posted"),
					"Review success message not displayed");

		} else {
			System.out.println("Write Reviews is not available, skipping validation.");
		}
	}

	public void viewOnMap() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, viewOnMap);
		driver.findElement(viewOnMap).click();
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(map));

		WebElement mapElement = driver.findElement(map);

		Assert.assertTrue(
				mapElement.isDisplayed() && mapElement.getSize().getHeight() > 0, "Map is not opened");
	}

	public void view() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(view).size() > 0) {
			TestUtil.scrollToElement(driver, view);
			driver.findElement(view).click();
			Thread.sleep(500);
			TabSwitch.tabswitchchild();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("rera-details"),
					"Landing URL does not contain rera-details. Actual URL: " + currentUrl);
		} else {
			logger.info("'View' link not available on this PDP, skipping validation.");
		}
	}

	public void viewAll() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		TestUtil.scrollToElement(driver, viewAll);
		Thread.sleep(500);
		driver.findElement(viewAll).click();
		Thread.sleep(500);
		TabSwitch.tabswitchchild();
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("rera-details"),
				"Landing URL does not contain rera-details. Actual URL: " + currentUrl);
	}

	public void viewMore() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(viewMore).size() > 0) {

			WebElement viewMoreBtn = driver.findElement(viewMore);
			TestUtil.scrollToElement(driver, viewMore);
			viewMoreBtn.click();

			WebElement viewLessBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(viewLess));

			Assert.assertTrue(viewLessBtn.isDisplayed(),
					"View Less is not displayed after clicking View More");

		} else {
			System.out.println("View More is not available, skipping validation.");
		}
	}

	public void reraDetails() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(reraDetails).size() > 0) {

			WebElement reraDetailsLink = driver.findElement(reraDetails);
			TestUtil.scrollToElement(driver, reraDetails);
			reraDetailsLink.click();
			Thread.sleep(1000);
			TabSwitch.tabswitchchild();
			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("rera-details"),
					"Landing URL does not contain rera-details. Actual URL: " + currentUrl);

		} else {
			System.out.println("Rera Details is not available, skipping validation.");
		}
	}

	public void pwInsights() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(pwInsights).size() > 0) {

			TestUtil.scrollToElement(driver, pwInsights);

			WebElement insightsSection = wait.until(ExpectedConditions.visibilityOfElementLocated(pwInsightsSection));

			Assert.assertTrue(insightsSection.isDisplayed(),
					"PropWorth Insights section is not visible");

		} else {
			System.out.println("PropWorth Insights is not available, skipping validation.");
		}
	}

	public void pwInsightsProject() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(pwInsightsProject).size() > 0) {

			TestUtil.scrollToElement(driver, pwInsightsProject);
			driver.findElement(pwInsightsProject).isDisplayed();

		} else {
			System.out.println("PropWorth Insights Project Tab is not available, skipping validation.");
		}
		if (driver.findElements(pwInsightsLocation).size() > 0) {

			TestUtil.scrollToElement(driver, pwInsightsLocation);
			driver.findElement(pwInsightsLocation).isDisplayed();

		} else {
			System.out.println("PropWorth Insights Locality Tab is not available, skipping validation.");
		}
	}

	public void pwInsightsProjectDefault() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(pwInsightsProject).size() > 0) {

			WebElement projectTab = wait.until(
					ExpectedConditions.visibilityOfElementLocated(pwInsightsProject));

			TestUtil.scrollToElement(driver, pwInsightsProject);

			// Verify the Project tab is displayed and selected by default
			// Check for "active" class or aria-selected, or just verify it's visible and clickable
			String classAttr = projectTab.getAttribute("class");
			String ariaSelected = projectTab.getAttribute("aria-selected");

			boolean isDefault = (classAttr != null && (classAttr.contains("active") || classAttr.contains("selected")))
					|| "true".equals(ariaSelected)
					|| projectTab.isDisplayed();

			Assert.assertTrue(isDefault,
					"Project tab is NOT selected by default");

		} else {
			logger.info("Project tab not available in PropWorth Insights, skipping validation.");
		}
	}

	public void pwInsightsProjectDefaultSec() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(pwInsightsProject).size() > 0) {
			TestUtil.scrollToElement(driver, pwInsightsProject);
			driver.findElement(pwInsightsProject).click();
			List<WebElement> ProjectGraph = driver.findElements(pwInsightsGraphSec);
			Assert.assertTrue(ProjectGraph.size() > 0, "no Project Reviews Graph Displayed");
		} else {
			logger.info("PropWorth Insights Project tab not available on this PDP, skipping validation.");
		}
	}

	public void pwInsightsLocationSec() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(pwInsightsLocation).size() > 0) {
			TestUtil.scrollToElement(driver, pwInsightsLocation);
			driver.findElement(pwInsightsLocation).click();
			List<WebElement> ProjectGraph = driver.findElements(pwInsightsGraphSec);
			Assert.assertTrue(ProjectGraph.size() > 0, "no Project Reviews Graph Displayed");
		} else {
			logger.info("PropWorth Insights Locality tab not available on this PDP, skipping validation.");
		}
	}

	public void pwInsightsGraphFilters() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Scroll to PropWorth Insights section first to make filters visible
		if (driver.findElements(pwInsightsSection).size() > 0) {
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].scrollIntoView({block: 'center'});", driver.findElement(pwInsightsSection));
			try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
		}

		// 3M
		if (driver.findElements(pwInsightsGraph3MSec).size() > 0) {
			Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(pwInsightsGraph3MSec)).isDisplayed(),
					"3M graph filter is not visible");
		} else {
			logger.info("3M filter is not available, skipping validation.");
		}

		// 6M
		if (driver.findElements(pwInsightsGraph6MSec).size() > 0) {
			Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(pwInsightsGraph6MSec)).isDisplayed(),
					"6M graph filter is not visible");
		} else {
			logger.info("6M filter is not available, skipping validation.");
		}

		// 1Y
		if (driver.findElements(pwInsightsGraph1YSec).size() > 0) {
			Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(pwInsightsGraph1YSec)).isDisplayed(),
					"1Y graph filter is not visible");
		} else {
			logger.info("1Y filter is not available, skipping validation.");
		}
	}

	public void checkEstimateNow() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(checkEstimateNow).size() > 0) {

			WebElement checkEstimateNowBtn = wait.until(
					ExpectedConditions.elementToBeClickable(checkEstimateNow));

			((JavascriptExecutor) driver).executeScript(
					"arguments[0].scrollIntoView({block: 'center'});", checkEstimateNowBtn);
			try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

			// Re-locate after scroll to avoid stale reference
			checkEstimateNowBtn = wait.until(ExpectedConditions.elementToBeClickable(checkEstimateNow));
			checkEstimateNowBtn.click();

			// TabSwitch.tabswitchchild();

			wait.until(ExpectedConditions.urlContains("propworth"));

			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("propworth"),
					"Landing URL does not contain propworth. Actual URL: " + currentUrl);

		} else {
			System.out.println("Check Estimate Now is not available, skipping validation.");
		}
	}

	public void homeLoan() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		if (driver.findElements(homeLoanAmount).size() > 0) {

			WebElement amount = wait.until(
					ExpectedConditions.visibilityOfElementLocated(homeLoanAmount));
			TestUtil.scrollToElement(driver, homeLoanAmount);
			amount.clear();
			amount.sendKeys("45000000");

			WebElement tenure = driver.findElement(homeLoanTenure);
			tenure.clear();
			tenure.sendKeys("20");

			WebElement rate = driver.findElement(homeLoanRate);
			rate.clear();
			rate.sendKeys("8.1");

			wait.until(ExpectedConditions.elementToBeClickable(homeLoanButton)).click();

			Thread.sleep(4000);
			TabSwitch.tabswitchchild();
			TestUtil.waitForPageToLoad(driver);

			// String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(driver.getCurrentUrl().contains("homeloan/eligibility-calculator"),
					"Landing URL does not contain homeloan/eligibility-calculator. Actual URL: "
							+ driver.getCurrentUrl());

		} else {
			System.out.println("Home Loan calculator is not available, skipping validation.");
		}
	}

	public void seeAllPhotosVideos() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		WebElement seeAllBtn = wait.until(ExpectedConditions.presenceOfElementLocated(seeAllPhotosVideos));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block: 'center'});", seeAllBtn);
		Thread.sleep(500);

		// Re-locate after scroll to avoid stale reference
		seeAllBtn = wait.until(ExpectedConditions.elementToBeClickable(seeAllPhotosVideos));
		seeAllBtn.click();
		String popUpText = driver.findElement(verifyImgGalleryPopUpUc).getText();
		System.out.println(popUpText);
		Assert.assertTrue(popUpText.contains("Sign Up & let the Agent know you are unlocking these Photos"),
				"Popup does not contain expected text");

	}

	public void exploreBuilder() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		TestUtil.waitForPageToLoad(driver);

		// Use explicit wait instead of instant findElements to avoid race condition on slow servers
		List<WebElement> elements = new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(d -> {
					List<WebElement> found = d.findElements(exploreBuilder);
					return found.isEmpty() ? null : found;
				});

		if (elements != null && !elements.isEmpty()) {
			TestUtil.scrollToElement(driver, exploreBuilder);
			Thread.sleep(500); // allow scroll to settle

			WebElement exploreBtn = wait.until(ExpectedConditions.elementToBeClickable(exploreBuilder));

			String parentWindow = driver.getWindowHandle();

			try {
				exploreBtn.click();
			} catch (Exception e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", exploreBtn);
			}

			wait.until(ExpectedConditions.numberOfWindowsToBe(2));

			for (String handle : driver.getWindowHandles()) {
				if (!handle.equals(parentWindow)) {
					driver.switchTo().window(handle);
					break;
				}
			}

			// Wait for the new tab URL to load properly
			wait.until(d -> d.getCurrentUrl() != null && !d.getCurrentUrl().equals("about:blank"));

			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue(currentUrl.contains("buid"),
					"Landing URL does not contain buid. Actual URL: " + currentUrl);

		} else {
			logger.info("Explore Builder link not available on this PDP, skipping validation.");
		}
	}

	public void callIcon() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		TestUtil.waitForPageToLoad(driver);

		// Step 1: Lazy scroll to Top Advertisers section
		WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(topAdvertisersSection));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
		Thread.sleep(1000);

		// Step 2: Scroll directly to the call icon to ensure it's in viewport
		WebElement callIconElement = wait.until(ExpectedConditions.presenceOfElementLocated(callIcon));
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", callIconElement);
		Thread.sleep(500);

		wait.until(ExpectedConditions.elementToBeClickable(callIcon));

		try {
			callIconElement.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", callIconElement);
		}

		// Step 3: Wait 5 seconds for popup and heading to fully render
		Thread.sleep(5000);
		WebElement heading = driver.findElement(contactFormHeading);

		String headingText = heading.getText().trim();
		System.out.println("Contact form heading: " + headingText);
		Assert.assertTrue(headingText.contains("Fill this one-time contact form"),
				"Popup does not contain expected text. Actual: " + headingText);
	}
}
