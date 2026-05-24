package MsitePages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.aventstack.extentreports.ExtentTest;
import com.mysql.cj.util.TestUtils;

import base.TestBase;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class MsiteHomepage extends TestBase {

	private WebDriver driver;
	private ExtentTest reportLogger;

	public static int num1;
	public static String str;
	private static FluentWait<WebDriver> wait = null;
	public static String city;

	public MsiteHomepage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// HomePage locators
	private By getAppCTA = By.xpath("//div[@class='mb-getapp--action']");
	private By postPropertyCTA = By.xpath("//div[@class='mb-header__rt']");

	private By tabRent = By.xpath("//div[normalize-space()='Rent']");
	private By tabPg = By.xpath("//div[@id='tab-pg']");
	private By tabMagicHomes = By.xpath("//div[contains(@onclick,'new-projects')]");
	private By tabCommercial = By.xpath("//div[@class='mb-search__tab__item mb-search__tab__item--comm']");

	private By searchBar = By.xpath("//div[@class='mb-search__title'][normalize-space()='Search By City']");
	private By searchBarSrp = By.xpath("//div[@class='auto-suggest__tag-wrap forFlexView']");
	private By floatingSearchBar = By
			.xpath("//div[@class='mb-search__title'][normalize-space()='Search By City, Locality, Project']");
	private By floatingOpenapp = By.xpath("//div[@class='footer-sticky-bottom__appdownload__button']");
	private By clearText = By.xpath("//div[@class='auto-suggest__tag-text']");
	private By close = By.xpath("//div[@class='auto-suggest__tag-close']");
	private By inputSearch = By.xpath("//input[@placeholder='Enter City, Locality, Project']");
	private By autoSuggest = By
			.xpath("//div[contains(@class,'auto-suggest__drop-down__item') and not(contains(@class,'title-heading'))]");
	private By doneButton = By.xpath("//div[@class='search-filter__done']");
	private By viewResultButton = By.xpath("//div[@class='search-filter__btn']");
	private By checkAdvanceFilterButton = By.xpath("//div[@class='advanced-filter-cta']");
	private By resetButton = By.xpath("//div[@class='search-filter__head__reset']");
	private By filterCount = By.xpath("//div[contains(@class,'search-filter__head__title')]/span");
	private By minBudget = By.xpath("(//select[@class='filter-budget__select'])[1]");
	private By maxBudget = By.xpath("(//select[@class='filter-budget__select'])[2]");
	private By propType = By.xpath("//div[@class='filter-mobile-property-item']");
	private By immediatelyAvai = By.id("possessionYears_availfrom1");
	private By furnish = By.id("furnish_11900");

	private By bhkSelection(String bhkNumber) {
		return By.xpath("//label[normalize-space()='" + bhkNumber + " BHK']");
	}

	// because you searched
	private By srpLogo = By.xpath("//a[@class='mb-header__logo']");
	private By card = By.xpath("//div[@class='mbhome-m__collection-search__card card-shadow card-new-properties']//a");
	private By ptaBadloCard = By.xpath(
			"//div[contains(@class,'mbhome-m__collection-search__card')]//a[contains(@href,'patabadlolifebadlo')]");
	private By handPickedProject = By
			.xpath("//div[@class='mbhome-m__collection-search__card card-shadow card-handpicked-project']//a");
	private By exclusiveOwnerCard = By
			.xpath("//div[@class='mbhome-m__collection-search__card card-shadow card-near-localities']//a");

	private By continueLastSearch = By.xpath("//a[@id='lastSearchURL']"); // rent tab
	private By propCount = By.xpath("//span[@id='propertyCount']"); // rent tab
	// private By ownerPropcard =
	// By.xpath("(//div[contains(@class,'card-bigger-homes')]//span[@class='mbhome-m__collection-search__card__title--count'])[last()]/text()");
	// //rent tab

	private By ownerPropcard = By.xpath(
			"(//div[contains(@class,'card-bigger-homes')]//span[@class='mbhome-m__collection-search__card__title--count'])[last()]");
	private By popularLocalities = By
			.xpath("(//div[contains(@class,'card-near-localities')]//span[contains(@class,'title--count')])[last()]");
	// private By popularLocalities =
	// By.xpath("(//div[contains(@class,'mbhome-m__collection-search__card
	// card-shadow
	// card-near-localities')]//span[@class='mbhome-m__collection-search__card__title--count'])[last()]/text()");
	// smart filter
	private By magnifierIcon = By.xpath("//div[@class='search-smart-filter__wrap']");
	private By verifiedProperties = By.xpath("//label[@for='verifiedProperties_Y']");

	private By srpText = By.xpath("//div[@class='mb-srp-m__card__topHeading']");
	private By searchCount = By.xpath("//div[contains(text(),' results |')]");

	private By newHomesTabSearchProject = By.cssSelector("input[placeholder='Search Project']");

	private By sortFilter = By.xpath("//div[@class='smart-filter-bottom__item bottom-sort-filter']");

	private By postedBy(String userType) {
		return By.xpath("//label[normalize-space()='" + userType + "']");
	}

	// side menu

	private By sideMenu = By.xpath(
			"//span[@class='mb-header__hamburger'] | //header[@class='mb-header']//span[@class='mb-header__hamburger']");

	private By sideMenuBuy(String Input) {
		return By.xpath("//ul[@id='submenu-buy']//a[contains(text(),'" + Input + "')]");
	}

	private By srpSideMenuBuy(String Input) {
		return By.xpath("//ul[@class='mb-header__menu__sub__drop-links active']//a[contains(text(),'" + Input + "')]");
	}

	private By sideMenuRent(String Input) {
		return By.xpath("//ul[@id='submenu-rent']//a[contains(text(),'" + Input + "')]");
	}

	private By getAppBanner = By.xpath("//span[contains(@class,'getapp__cta')]");

	// PropWorth Section

	private By propworthGetEstimateCTA = By.xpath("//span[@class='pwbann__cta']");
	private By propworthSearchBar = By.xpath("//input[@placeholder='Enter Project/Locality']");

	private By pataBadloBannerCrousel = By.xpath("//div[@id='tvcScrollId']//img[@alt='Pata Badlo Life Badlo Video']");

	// inspiration section

	private By pataBadloBanner = By.xpath("//img[@alt='Pata Badlo Life Badlo Contest Alert Banner']");

	// We've got properties for everyone section
	private By postedByOwnersLink = By.xpath("//a[@id='postedByOwnersLink']");
	private By ownerProperties = By.id("ownerPostedPropertiesCount"); // rent tab
	private By immediatelyAvail = By.id("immediatelyAvailPropertiesCount"); // rent tab
	private By furnishedProp = By
			.xpath("//div[@class='mbhome-m__collection__card card-shadow']//a[contains(@href,'furnished')]");
	private By projectsLink = By.xpath("//a[@id='projectsLink']");
	private By pataBadloCard = By
			.xpath("//div[@class='mbhome-m__collection__card--graphic']/img[contains(@src, 'pata-badlo')]");
	private By budgetHomes = By.xpath("//span[@id='budgetHomesCount']");

	// Popular Owner Properties

	private By popularOwnerPropSection = By.xpath("//div[contains(@class,'mbhome-m__owner-prop-sale__card')]");
	private By seeAllProperties = By.xpath(
			"//div[@id='owner-properties']//a[@class='mbhome-m__section__title--anchor-see-all'][contains(text(),'See')]");

	// trending properties

	private By seeAllTrendProp = By.xpath("//div[@id='trending-properties']//a[normalize-space()='See all']");
	private By seeAllTrendTitle = By.xpath("//div[@id='trending-properties']//div[@class='mbhome-m__section__title']");
	private By seeAllTrendCards = By.xpath(
			"//div[contains(@class,'mbhome-m__trend-prop')]//div[contains(@class,'mbhome-m__trend-prop__card')]");

	// top localities
	private By topLocalitySection = By.xpath("//div[contains(@class,'mbhome-m__top-locality')]");
	private By seeAllTopLocality = By.xpath(
			"//div[@id='toplocalities-explore']//a[@class='mbhome-m__section__title--anchor-see-all'][contains(text(),'See')]");

	// exclusive owner properties

	private By exclusiveOwnerSection = By
			.xpath("(//div[@id='exclusive-ownerProperties']//div[contains(@class,'mbhome-m__trend-prop')]//div)");
	private By seeAllExclusiveOwner = By.xpath(
			"//div[@id='exclusive-ownerProperties']//a[@class='mbhome-m__section__title--anchor-see-all'][contains(text(),'See')]");

	// fresh properties Rent tab

	private By freshPropertiesSection = By.xpath("//div[contains(@class,'mbhome-m__fresh-prop__card')]");
	private By seeAllfreshProperties = By.xpath(
			"//div[@id='fresh-properties']//a[@class='mbhome-m__section__title--anchor-see-all'][normalize-space()='See all']");

	// preferred agent

	private By prefferedAgentSection = By.xpath("//div[contains(@class,'mbhome-m__agent__card')]");
	private By prefferedAgentViewDetails = By.xpath(
			"(//div[contains(@class,'mbhome-m__agent__card')])[1]//span[contains(@class,'mbhome-m__agent__cta--trans')]");
	private By prefferedAgentViewProp = By.xpath(
			"(//div[contains(@class,'mbhome-m__agent__card')])[1]//span[contains(@class,'mbhome-m__agent__cta--solid')]");

	// home interior

	private By interiorDesignersCTA = By.xpath("//a[normalize-space()='Interior Designers']");
	private By getInstantQuoteCTA = By.xpath("//a[normalize-space()='Get Instant Quote']");

	private By magicHomesWidget = By.xpath("//a[normalize-space()='View All Projects']");

	// real estate guide
	private By realEstateSeeall = By
			.xpath("//div[@class='estateSec__loc-video']//a[@class='estateSec__seeall'][normalize-space()='See all']");

	// industry insight
	private By industryInsightSeeall = By
			.xpath("//div[@class='estateSec__insight']//a[@class='estateSec__seeall'][normalize-space()='See all']");

	// legal updates
	private By legalUpdateeSeeall = By
			.xpath("//div[@class='estateSec__leglUpdate']//a[@class='estateSec__seeall'][normalize-space()='See all']");

	// advice and tool cards

	private By adviceToolCards = By.xpath("//div[contains(@class,'mbhome-m__tool-advice__card')]//a");

	// post property banner

	private By postPorpertyCta = By.xpath("//span[@class='mbhome-m__post-property--btn']");

	// property snapshot

	private By propertySnapshotCity = By.xpath("//a[@class='mbhome-m__section__title--cityname']");
	private By propertySnapshotFirstSuggestion = By.xpath("(//div[contains(@class,'tabbing__content')]//li//a)[1]");

	private By propertySnapshotBuyTab = By.xpath("//div[contains(text(),'Property Options in')]");
	private By propertySnapshotBuy = By.xpath("//div[@id='cat-buy']//a");
	private By propertySnapshotRent = By.xpath("//div[@id='cat-rent']//a");

	// residential projects
	private By residentialProject = By.xpath(
			"//div[contains(@class,'mbhome-m__browse-project__tabbing__content') and contains(@id,'cityTab')]//a");
	// 90

	private By interiorLinks = By.xpath(
			"//div[contains(@class,'mbhome-m__browse-project__tabbing__content') and contains(@id,'interiorTab')]//a"); // 17

	private By homeLoanLinks = By.xpath(
			"//div[contains(@class,'mbhome-m__browse-project__tabbing__content') and contains(@id,'homeloanTab')]//a"); // 58

	private By recommendedForYouLink = By.xpath("//div[contains(@class,'mbhome-m__browse-item__blog-tab')]//a");
	private By areaCalculatorLink = By.xpath("//div[contains(@class,'mbhome-m__browse-item__areaCalcWrapper')]//a");

	// More from our network

	private By moreFromNetworkLink = By.xpath("//div[@class='partnersLinks']//a");

	// properties in India

	private By proptiesInIndiaLink = By.xpath(
			"//div[contains(@class,'footer-m-props')]//div[text()='Properties in India']/following-sibling::div//a[@class='footer-m-props--item']");
	private By newProjectsInIndiaLink = By.xpath(
			"//div[contains(@class,'footer-m-props')]//div[text()='New Projects in India']/following-sibling::div//a[@class='footer-m-props--item']");

	private By playStoreLink = By.xpath("//a[@class='google-play']");
	private By fbLink = By.xpath("//a[@title='Facebook']");
	private By twitterLink = By.xpath("//a[@title='Twitter']");
	private By linkedinLink = By.xpath("//a[@title='Linkedin']");
	private By youTubeLink = By.xpath("//a[@title='youtube MBTV']");
	private By instagramLink = By.xpath("//a[@title='Instagram']");

	// bottom tray

	private By homeIcon = By.xpath("//a[@class='home-icn active']");
	private By searchIcon = By.xpath("//a[@class='search-icn']");
	private By shortlistIcon = By.xpath("//a[@class='saved-icn']");
	private By propworthIcon = By.xpath("//a[@class='propworth-icn']");
	private By primeIcon = By.xpath("//a[@class='mbprime-icn']");

	// footer links
	private By siteMap = By.xpath("//a[normalize-space()='Sitemap']");
	private By terms = By.xpath("//a[normalize-space()='Terms & Conditions']");
	private By privacyPolicy = By.xpath("//a[normalize-space()='Privacy Policy']");
	private By whistleBlower = By.xpath("//a[normalize-space()='Whistle Blower Policy']");
	private By blog = By.xpath("//a[normalize-space()='Blog']");
	private By carrers = By.xpath("//a[normalize-space()='Careers']");
	private By testimonials = By.xpath("//a[normalize-space()='Testimonials']");
	private By unsubscribe = By.xpath("//a[normalize-space()='Unsubscribe']");
	private By helpCentre = By.xpath("//a[@href='https://www.magicbricks.com/help/']");
	private By salesEnquiry = By.xpath("(//a[text()='Sales Enquiry'])[3]");
	private By buyServices = By.xpath("//a[normalize-space()='Buy Our Services']");
	private By news = By.xpath("//a[normalize-space()='News']");

	public int PropertyCount(By Locator) {

		WaitUtils.waitForElementVisible(driver, Locator, 10);
		String count = driver.findElement(Locator).getText().trim().toUpperCase().replace("+", "").replace(",", "");

		if (count.contains("K")) {
			return (int) (Double.parseDouble(count.replace("K", "")) * 1000);
		} else if (count.contains("L")) { // for Lakhs
			return (int) (Double.parseDouble(count.replace("L", "")) * 100000);

		} else {
			return Integer.parseInt(count);
		}
	}

	public int clickOnPopularLocalityCard() {

		int count = PropertyCount(popularLocalities);
		driver.findElement(popularLocalities).click();
		return count;
	}

	public int clickOnContinueLastSearch() {
		int count = PropertyCount(propCount);
		driver.findElement(continueLastSearch).click();
		return count;
	}

	public int clickOnOwnerPropcard() {

		int count = PropertyCount(ownerPropcard);
		driver.findElement(ownerPropcard).click();
		return count;
	}

	public boolean checkFurnishingCheckBoxSelection() {
		TestUtil.scrollToElementIntoViewJsMsite(driver, furnish);
		// WaitUtils.waitForElementClickable(driver, immediatelyAvai, 8);
		return driver.findElement(furnish).isSelected();

	}

	public boolean checkImmediatleyCheckBoxSelection() {
		TestUtil.scrollToElementIntoViewJsMsite(driver, immediatelyAvai);
		// WaitUtils.waitForElementClickable(driver, immediatelyAvai, 8);
		return driver.findElement(immediatelyAvai).isSelected();

	}

	public void clickSortFilter() throws InterruptedException {
		WaitUtils.waitForElementClickable(driver, sortFilter, 8);
		driver.findElement(sortFilter).click();
		Thread.sleep(3000);

	}

	public boolean PropType() {

		List<WebElement> checkboxes = driver.findElements(propType);
		Set<String> selected = new HashSet<>();

		for (WebElement item : checkboxes) {
			WebElement checkbox = item.findElement(By.xpath(".//input"));

			if (checkbox.isSelected()) {
				String label = item.findElement(By.xpath(".//span[contains(@class,'__text')]")).getText();
				selected.add(label);
			}
		}

		return selected.contains("Flat") && selected.contains("House/Villa");
	}

	public void selectBudget(String minValue, String maxValue) throws InterruptedException {

		Thread.sleep(3000);
		Select minDropdown = new Select(driver.findElement(minBudget));
		minDropdown.selectByValue(minValue);

		Select maxDropdown = new Select(driver.findElement(maxBudget));
		maxDropdown.selectByValue(maxValue);
	}

	public String seeAllTrendTitle() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, seeAllTrendTitle);

		return driver.findElement(seeAllTrendTitle).getText();
	}

	public int trendingInCity() {
		TestUtil.scrollToElementIntoViewJsMsite(driver, seeAllTrendCards);
		List<WebElement> cardList = driver.findElements(seeAllTrendCards);
		int cardlistsize = cardList.size();

		for (WebElement card : cardList) {

			cardList.get(0).click();
			break;
		}
		return cardlistsize;
	}

	public void seeAllTrendProp() {
		clickLink(seeAllTrendProp);
	}

	public void sideMenuGetApp() throws InterruptedException {

		driver.findElement(sideMenu).click();

		TestUtil.scrollToPosition(driver, 0.20);

		WaitUtils.waitForElementClickable(driver, getAppBanner, 10);
		driver.findElement(getAppBanner).click();

	}

	public void getSideMenuBuy(String input) {
		WaitUtils.waitForElementClickable(driver, sideMenu, 3);

		TestUtil.ultraSafeClick(sideMenuBuy(input), driver);
	}

	public void getSrpSideMenuBuy(String input) throws InterruptedException {

		WaitUtils.waitForElementClickable(driver, sideMenu, 3);
		driver.findElement(sideMenu).click();
		driver.findElement(By.xpath("//span[normalize-space()='Buy']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[normalize-space()='Buying Tools']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Tips and Guides']")).click();

		// driver.findElement(By.xpath("//div[@class='mb-header__menu__sub']//ul[@class='mb-header__menu__sub__drop-links']//a[normalize-space()='Tips
		// and Guides']")).click();
		// driver.findElement(sideMenu).click();
		// TestUtil.ultraSafeClick(srpSideMenuBuy(input), driver);
	}

	public void getSideMenuRent(String input) {
		WaitUtils.waitForElementClickable(driver, sideMenu, 3);

		TestUtil.ultraSafeClick(sideMenuRent(input), driver);
	}

	public void clickexclusiveOwnerCard() {

		clickLink(exclusiveOwnerCard);
	}

	public void clickhandPickedProject() throws InterruptedException {
		clickLink(handPickedProject);
		Thread.sleep(3000);
	}

	public void clickPtabadloCard() {

		clickLink(ptaBadloCard);

	}

	public void clickSrpLogoToMoveHomePage() {
		clickLink(srpLogo);
	}

	public void clickOnSiteMap() {
		clickLink(siteMap);
	}

	public void clickOnTerms() {
		clickLink(terms);
	}

	public void clickOnPrivacyPolicy() {
		clickLink(privacyPolicy);
	}

	public void clickOnWhistleBlower() {
		clickLink(whistleBlower);
	}

	public void clickOnBlog() {
		clickLink(blog);
	}

	public void clickOnCarrers() {
		clickLink(carrers);
	}

	public void clickOnTestimonials() {
		clickLink(testimonials);
	}

	public void clickOnUnsubscribe() {
		clickLink(unsubscribe);
	}

	public void clickOnHelpCentre() {
		clickLink(helpCentre);
	}

	public void clickOnSalesEnquiry() {
		clickLink(salesEnquiry);
	}

	public void clickOnBuyServices() {
		clickLink(buyServices);
	}

	public boolean homeIconBottomTray() {

		String oldUrl = driver.getCurrentUrl();
		driver.findElement(homeIcon).click();
		TestUtil.waitForPageToLoad(driver);
		String newUrl = driver.getCurrentUrl();

		if (newUrl == oldUrl) {

			return true;
		} else {
			return false;
		}
	}

	public boolean searchIconBottomTray() {

		try {
			TestUtil.waitForPageToLoad(driver);
			driver.findElement(searchIcon).click();
			TestUtil.waitForPageToLoad(driver);

			WaitUtils.waitForElementVisible(driver, checkAdvanceFilterButton, 10);

			if (driver.findElement(checkAdvanceFilterButton).isDisplayed()
					&& driver.findElement(viewResultButton).isDisplayed()) {

				return true;
			} else {
				return false;
			}

		} catch (Exception e) {
			return false;
		}
	}

	public void shortlistIconBottomTray() {

		clickLink(shortlistIcon);
	}

	public void propWorthIconBottomTray() {

		clickLink(propworthIcon);
	}

	public void primeIconBottomTray() {

		clickLink(primeIcon);
	}

	public void floatingSearchBarClick() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.20);

		WaitUtils.waitForElementClickable(driver, floatingSearchBar, 10);
		TestUtil.ultraSafeClick(floatingSearchBar, driver);
	}

	public void floatingOpenappClick() {

		clickLink(floatingOpenapp);
	}

	public boolean newProjectsInIndiaLink() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, newProjectsInIndiaLink);

		return traverseAndValidateLinks(newProjectsInIndiaLink, 0);
	}

	public boolean propertiesInIndiaLink() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, proptiesInIndiaLink);

		return traverseAndValidateLinks(proptiesInIndiaLink, 0);
	}

	public boolean moreFromNetworkLink() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, moreFromNetworkLink);

		return traverseAndValidateLinks(moreFromNetworkLink, 0);
	}

	public String propertySnapshotCityChange() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, propertySnapshotCity);
		driver.findElement(propertySnapshotCity).click();
		Thread.sleep(900);
		WaitUtils.waitForElementClickable(driver, propertySnapshotFirstSuggestion, 5);
		String cityName = driver.findElement(propertySnapshotFirstSuggestion).getText();
		driver.findElement(propertySnapshotFirstSuggestion).click();

		return cityName;
	}

	public boolean propertySnapshotBuyUrls() throws InterruptedException {

		propertySnapshotCityChange();
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, propertySnapshotCity);

		TestUtil.scrollToElementIntoViewJsMsite(driver, propertySnapshotBuyTab);

		return traverseAndValidateLinks(propertySnapshotBuy, 30);
	}

	public boolean propertySnapshotRentUrls() throws InterruptedException {

		propertySnapshotCityChange();
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, propertySnapshotCity);

		TestUtil.scrollToElementIntoViewJsMsite(driver, propertySnapshotRent);

		return traverseAndValidateLinks(propertySnapshotRent, 30);
	}

	public boolean residentialProjectTop8SectionURL() throws InterruptedException {

		propertySnapshotCityChange();
		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.16);
		TestUtil.scrollToElementIntoViewJsMsite(driver, residentialProject);

		TestUtil.scrollToElementIntoViewJsMsite(driver, residentialProject);

		return traverseAndValidateLinks(residentialProject, 20);
	}

	public boolean homeInteriorUrls() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, interiorLinks);

		return traverseAndValidateLinks(interiorLinks, 0);
	}

	public boolean homeLoanUrls() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, homeLoanLinks);

		return traverseAndValidateLinks(homeLoanLinks, 20);
	}

	public boolean recommendedForYouUrls() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, recommendedForYouLink);

		return traverseAndValidateLinks(recommendedForYouLink, 30);
	}

	public boolean areaCalculatorUrls() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);

		TestUtil.scrollToPosition(driver, 0.20);
		TestUtil.scrollToElementIntoViewJsMsite(driver, areaCalculatorLink);

		return traverseAndValidateLinks(areaCalculatorLink, 30);
	}

	public boolean traverseAndValidateLinks(By Locator, int urlCount) throws InterruptedException {
		// pass urlCount as Zero if you want to traverse all urls
		List<WebElement> links = driver.findElements(Locator);

		List<String> hrefs = new ArrayList<>();
		Map<String, String> urlTextMap = new LinkedHashMap<>();

		for (WebElement link : links) {
			String urlText = link.getText();
			String url = link.getAttribute("href");
			if (url != null && !url.isEmpty()) {
				hrefs.add(url);
				urlTextMap.put(urlText, url);
			}
		}

		if (hrefs.size() == 0) {
			System.out.println("No links to traverse for locator: " + Locator);
			return false;
		}

		int limit;
		if (urlCount == 0) {
			limit = hrefs.size();
		} else {
			limit = urlCount;
			if (limit == 0) {
				System.out.println("Calculated limit is 0 for locator: " + Locator);
				return false;
			}
		}

		boolean allPassed = true;

		// Traverse links
		int count = 0;
		for (Map.Entry<String, String> entry : urlTextMap.entrySet()) {
			if (count >= limit)
				break;

			String urlText = entry.getKey();
			String url = entry.getValue();

			// Check if urlTextMap exists in url
			if (!url.toLowerCase().contains(urlText.toLowerCase().replaceAll("\\s+", "-"))) {
				System.out.println("Text '" + urlText + "' not found in URL: " + url);
				allPassed = false;
			}

			driver.get(url);
			// System.out.println(url);
			Thread.sleep(1000);

			if (driver.getTitle() == null || driver.getTitle().isEmpty()
					|| driver.getTitle().contains("Oops... Something is missing")) {
				allPassed = false; // mark failure but continue
			}

			count++;
		}

		return allPassed;
	}

	public boolean traverseAndValidateLinksO(By Locator, int urlCount) throws InterruptedException {
		// pass urlCount as Zero if you want to traverse all urls
		List<WebElement> links = driver.findElements(Locator);

		List<String> hrefs = new ArrayList<>();

		for (WebElement link : links) {
			String pi = link.getText();
			String url = link.getAttribute("href");
			if (url != null && !url.isEmpty()) {
				hrefs.add(url);
			}
		}

		if (hrefs.size() == 0) {
			System.out.println("No links to traverse for locator: " + Locator);
			return false;
		}

		int limit;
		if (urlCount == 0) {
			limit = hrefs.size(); // traverse all
		} else {
			limit = urlCount;
			if (limit == 0) {
				System.out.println("Calculated limit is 0 for locator: " + Locator);
				return false;
			}
		}

		boolean allPassed = true;

		// Traverse links
		for (int i = 0; i < limit; i++) {
			String url = hrefs.get(i);
			driver.get(url);
			System.out.println(url);
			Thread.sleep(1000);

			if (driver.getTitle() == null || driver.getTitle().isEmpty()
					|| driver.getTitle().contains("Oops... Something is missing")) {

				allPassed = false; // mark failure but continue
			}
		}

		return allPassed;
	}

	public void realEstateSeeAllClick() throws InterruptedException {
		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, realEstateSeeall);
		driver.findElement(realEstateSeeall).click();
	}

	public void industryInsightSeeAllClick() throws InterruptedException {
		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.16);
		TestUtil.scrollToElementIntoViewJsMsite(driver, industryInsightSeeall);
		driver.findElement(realEstateSeeall).click();
	}

	public void legalUpdateeSeeAllClick() throws InterruptedException {
		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);

		TestUtil.scrollToElementIntoViewJsMsite(driver, legalUpdateeSeeall);
		WaitUtils.waitForElementClickable(driver, adviceToolCards, num1);
		driver.findElement(legalUpdateeSeeall).click();
	}

	public void postProprtyBannerCtaClick() throws InterruptedException {
		Thread.sleep(500);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, postPorpertyCta);
		driver.findElement(postPorpertyCta).click();
	}

	public Map<String, String> clickToolsAndGetLandingUrls(WebDriver driver) throws InterruptedException {

		Map<String, String> toolNameToUrl = new HashMap<>();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		List<WebElement> toolsList = driver.findElements(adviceToolCards);
		int totalTools = toolsList.size();

		// System.out.println("Total Tools & Advice Cards: " + totalTools);

		for (int i = 0; i < totalTools; i++) {
			toolsList = driver.findElements(adviceToolCards);

			WebElement tool = toolsList.get(i);
			String toolName = tool.getText().trim();

			System.out.println("Clicking on: " + toolName);

			TabSwitch.setMainWindowHandle();
			js.executeScript("arguments[0].click();", tool);
			TabSwitch.switchToChildTab();
			TestUtil.waitForPageToLoad(driver);

			String newUrl = driver.getCurrentUrl();
			toolNameToUrl.put(toolName, newUrl);

			TabSwitch.closeCurrentTabAndSwitchBack();
		}

		return toolNameToUrl;
	}

	public void exclusiveOwnerSectionClick() throws InterruptedException {
		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, exclusiveOwnerSection);
		List<WebElement> cards = driver.findElements(exclusiveOwnerSection);
		// System.out.println("Total cards: " + cards.size());

		if (cards.size() > 0) {
			driver.findElement(exclusiveOwnerSection).click();
		}
	}

	public void exclusiveOwnerSectionSeeAllClick() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.18);
		TestUtil.scrollToElementIntoViewJsMsite(driver, exclusiveOwnerSection);
		List<WebElement> cards = driver.findElements(exclusiveOwnerSection);
		// System.out.println("Total cards: " + cards.size());
		if (cards.size() > 0) {
			driver.findElement(seeAllExclusiveOwner).click();
		}
	}

	public void prefferedAgentViewDetailsClick() throws InterruptedException {
		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, prefferedAgentSection);
		List<WebElement> cards = driver.findElements(prefferedAgentSection);
		// System.out.println("Total cards: " + cards.size());

		if (cards.size() > 0) {
			driver.findElement(prefferedAgentViewDetails).click();
		}
	}

	public void prefferedAgentViewPropertiesClick() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, prefferedAgentSection);
		List<WebElement> cards = driver.findElements(prefferedAgentSection);
		// System.out.println("Total cards: " + cards.size());
		if (cards.size() > 0) {
			driver.findElement(prefferedAgentViewProp).click();
		}
	}

	public void freshPropCardClick() throws InterruptedException {

		TestUtil.scrollToElementIntoViewJsMsite(driver, freshPropertiesSection);
		List<WebElement> cards = driver.findElements(freshPropertiesSection);

		if (!cards.isEmpty()) {
			WebElement firstCardLink = cards.get(0).findElement(By.tagName("a"));
			firstCardLink.click();
		}
		Thread.sleep(1000);
	}

	public void freshPropCardSeeAll() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		TestUtil.scrollToElementIntoViewJsMsite(driver, seeAllfreshProperties);
		driver.findElement(seeAllfreshProperties).click();
		Thread.sleep(1000);
	}

	public void popularOnwerPropCardClick() throws InterruptedException {

		TestUtil.scrollToElementIntoViewJsMsite(driver, popularOwnerPropSection);
		List<WebElement> cards = driver.findElements(popularOwnerPropSection);

		if (!cards.isEmpty()) {
			WebElement firstCardLink = cards.get(0).findElement(By.tagName("a"));
			firstCardLink.click();
		}
		Thread.sleep(1000);
	}

	public void popularOwnerPropCardSeeAll() throws InterruptedException {

		// Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		WaitUtils.waitForElementClickable(driver, seeAllProperties, 10);
		TestUtil.scrollToElementIntoViewJsMsite(driver, seeAllProperties);
		driver.findElement(seeAllProperties).click();
		Thread.sleep(1000);
	}

	public void topLocalityCardClick() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		WaitUtils.waitForElementVisible(driver, topLocalitySection, 5);
		TestUtil.scrollToElementIntoViewJsMsite(driver, topLocalitySection);
		List<WebElement> cards = driver.findElements(topLocalitySection);

		if (cards.size() > 0) {
			driver.findElement(topLocalitySection).click();
		}

	}

	public void topLocalityCardSeeAll() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.15);
		// TestUtil.scrollToElementIntoViewJsMsite(driver, seeAllTopLocality);
		WaitUtils.waitForElementClickable(driver, topLocalitySection, 10);
		TestUtil.scrollToElementIntoViewJsMsite(driver, topLocalitySection);
		List<WebElement> cards = driver.findElements(seeAllTopLocality);

		if (cards.size() > 0) {
			driver.findElement(seeAllTopLocality).click();
		}

	}

	public void clickInteriorDesignersCTA() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.08);
		TestUtil.scrollToElementIntoViewJsMsite(driver, interiorDesignersCTA);
		driver.findElement(interiorDesignersCTA).click();
	}

	public void clickGetInstantQuoteCTA() throws InterruptedException {

		Thread.sleep(900);
		TestUtil.scrollToPosition(driver, 0.08);
		TestUtil.scrollToElementIntoViewJsMsite(driver, getInstantQuoteCTA);
		driver.findElement(getInstantQuoteCTA).click();

	}

	public void clickPataBadloBanner() throws InterruptedException {

		Thread.sleep(800);
		TestUtil.scrollToPosition(driver, 0.08);
		TestUtil.scrollToElementIntoViewJsMsite(driver, pataBadloBanner);
		driver.findElement(pataBadloBanner).click();

	}

	public void clickMagicHomesViewAllProjects() {
		TestUtil.waitForPageToLoad(driver);
		WaitUtils.waitForElementClickable(driver, magicHomesWidget, 10);
		TestUtil.scrollToCenter(magicHomesWidget, driver);
		driver.findElement(magicHomesWidget).click();
		logger.info("Clicked on New Project widget");
	}

	public void postedByOwners() {
		WaitUtils.waitForElementClickable(driver, postedByOwnersLink, 10);
		driver.findElement(postedByOwnersLink).click();

	}

	public void ownerProperties() {
		// rent case
		WaitUtils.waitForElementClickable(driver, ownerProperties, 10);
		driver.findElement(ownerProperties).click();
	}

	public void immediatelyAvailable() throws InterruptedException {
		// rent case
		// WaitUtils.waitForElementClickable(driver, immediatelyAvail, 10);
		Thread.sleep(2000);
		driver.findElement(immediatelyAvail).click();
	}

	public void furnishedProp() throws InterruptedException {

		// rent case
		// WaitUtils.waitForElementClickable(driver, furnishedProp, 10);
		Thread.sleep(2000);
		driver.findElement(furnishedProp).click();

	}

	public void projectsLink() {

		driver.findElement(projectsLink).click();

	}

	public void pataBadloCard() {

		driver.findElement(pataBadloCard).click();

	}

	public void budgetHomes(WebDriver driver) {
		TestUtil.scrollHorizontally(driver, budgetHomes, -100);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		driver.findElement(budgetHomes).click();

	}

	public boolean isOwnerFilterSelected() {
		WaitUtils.waitForElementClickable(driver,
				By.xpath("//div[@id='smarttopOwner' and contains(@class,'has-selected')]"), 10);
		return driver.findElements(By.xpath("//div[@id='smarttopOwner' and contains(@class,'has-selected')]"))
				.size() > 0;

	}

	public void becozYouSearchedCard() {

		clickLink(card);
	}

	public void clickPlayStore() {
		clickLink(playStoreLink);
	}

	public void clickFacebook() {
		clickLink(fbLink);
	}

	public void clickTwitter() {
		clickLink(twitterLink);
	}

	public void clickLinkedIn() {
		clickLink(linkedinLink);
	}

	public void clickYouTube() {
		clickLink(youTubeLink);
	}

	public void clickInstagram() {
		clickLink(instagramLink);
	}

	private void clickLink(By locator) {

		// TestUtil.scrollToElementOffset(driver, locator);
		// TestUtil.scrollToElementJs(driver, locator);
		WaitUtils.waitForElementClickable(driver, locator, 10);
		TestUtil.ultraSafeClick(locator, driver);
		// driver.findElement(locator).click();
	}

	public String getSrpText() {

		return driver.findElement(srpText).getText();
	}

	public void selectBHK(String bhkNumber) {

		driver.findElement(bhkSelection(bhkNumber)).click();

	}

	public void clickOnSearchBar() {

		driver.findElement(searchBar).click();
	}

	public void resetButtonClick() {

		WaitUtils.waitForElementClickable(driver, resetButton, 5);
		driver.findElement(resetButton).click();

	}

	public boolean verifyFilterReset() {
		WaitUtils.waitForElementVisible(driver, filterCount, 5);

		String countBeforeApply = driver.findElement(filterCount).getText();
		selectBHK("1");
		System.out.println("countBeforeApplycountBeforeApply " + countBeforeApply);
		driver.findElement(resetButton).click();

		String countAfterApply = driver.findElement(filterCount).getText();
		System.out.println("countAfterApplycountAfterApplycountAfterApply " + countAfterApply);

		return countBeforeApply.equals(countAfterApply);
	}

	public void clickOnGetApp() {

		driver.findElement(getAppCTA).click();
	}

	public void clickOnPostPropertyCTA() {
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(postPropertyCTA).click();
	}

	public void moveToHomePageRentTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		driver.findElement(tabRent).click();

		Thread.sleep(1000);

		logger.info("Rent page tab moved");
	}

	public void moveToHomePageMagicHomesTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		driver.findElement(tabMagicHomes).click();

		Thread.sleep(1000);

		logger.info("MagicHome page tab moved");
	}

	public void moveToHomePagePgTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		driver.findElement(tabPg).click();

		Thread.sleep(3000);

		logger.info("pg tab moved");
	}

	public void moveToHomePageCommercialTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);

		driver.findElement(tabCommercial).click();

		Thread.sleep(3000);

		logger.info("Commercial tab moved");
	}

	public void openSearchScreenFromSrp() throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);

		WaitUtils.waitForElementClickable(driver, magnifierIcon, 10);
		driver.findElement(magnifierIcon).click();

		/*
		 * int maxRetries = 2;
		 * 
		 * for (int i = 0; i <= maxRetries; i++) { try {
		 * WaitUtils.waitForElementClickable(driver, magnifierIcon, 4);
		 * driver.findElement(magnifierIcon).click();
		 * 
		 * 
		 * 
		 * } catch (Exception e) { System.out.println("Attempt " + (i + 1) +
		 * " failed.");
		 * 
		 * if (i == maxRetries) { throw e; // rethrow after final attempt } } }
		 */
	}

	public void clickVerifiedPropertiess() throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.scrollHorizontally(driver, verifiedProperties, -80);

		driver.findElement(verifiedProperties).click();

	}

	public void clickVerifiedProperties() {

		try {
			Thread.sleep(1000);
			TestUtil.scrollToElementIntoViewJsCentre(driver, verifiedProperties);
			// TestUtil.scrollToElementViewJs(driver, verifiedProperties);
			driver.findElement(verifiedProperties).click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void advanceFilterButtonClick() {
		try {
			Thread.sleep(2000);
			WaitUtils.waitForElementClickable(driver, checkAdvanceFilterButton, 10);
			TestUtil.scrollToElementJs(driver, checkAdvanceFilterButton);
			driver.findElement(checkAdvanceFilterButton).click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void selectUserType(String userType) {

		TestUtil.scrollToElementJs(driver, postedBy(userType));
		driver.findElement(postedBy(userType)).click();

	}

	public void viewSearchResultClick() {

		driver.findElement(viewResultButton).click();
	}

	public Integer getSearchCount() {

		WaitUtils.waitForElementVisible(driver, searchCount, 10);
		String text = driver.findElement(searchCount).getText();
		String numberOnly = text.replaceAll("[^0-9]", "");
		return Integer.parseInt(numberOnly);

	}

	public Integer getSearchCountWithRetry() {
		int maxRetries = 5;
		int attempt = 0;
		Integer resultsCount = null;

		while (attempt < maxRetries) {
			attempt++;

			try {
				String text = driver.findElement(searchCount).getText();
				String numberOnly = text.replaceAll("[^0-9]", "");

				System.out.println(
						"Attempt " + attempt + " -> raw text: [" + text + "] numberOnly: [" + numberOnly + "]");

				if (!numberOnly.isEmpty()) {
					resultsCount = Integer.parseInt(numberOnly);
					break; // success
				} else {
					System.out.println("Page not fully loaded yet. Retrying in 3 seconds...");
					Thread.sleep(3000);
				}

			} catch (Exception e) {
				System.out.println("Attempt " + attempt + " failed due to: " + e.getClass().getSimpleName());
				try {
					Thread.sleep(3000); // wait before retry
				} catch (InterruptedException ie) {
					ie.printStackTrace();
				}
			}
		}

		if (resultsCount == null) {
			throw new RuntimeException("Unable to fetch search count after " + maxRetries + " attempts");
		}

		return resultsCount;
	}

	// @Overload
	public void searchOnMsite(String searchText) throws InterruptedException {

		searchOnMsite(searchText, false);
	}

	public void searchOnMsite(String searchText, boolean isSRP) throws InterruptedException {

		int maxRetries = 3;
		int attempt = 0;
		boolean isSelected = false;

		while (attempt < maxRetries && !isSelected) {
			try {
				attempt++;

				TestUtil.waitForPageToLoad(driver);
				// WaitUtils.waitForElementClickable(driver, searchBar, 10);
				// Only click search bar when NOT on SRP
				if (isSRP) {

					WaitUtils.waitForElementClickable(driver, searchBarSrp, 10);
					driver.findElement(searchBarSrp).click();

				} else {
					WaitUtils.waitForElementClickable(driver, searchBar, 10);
					driver.findElement(searchBar).click();

				}
				WaitUtils.waitForElementClickable(driver, clearText, 5);
				driver.findElement(clearText).click();
				driver.findElement(close).click();

				driver.findElement(inputSearch).clear();
				driver.findElement(inputSearch).sendKeys(searchText);

				Thread.sleep(1000);

				List<WebElement> options = driver.findElements(autoSuggest);

				for (WebElement option : options) {
					if (option.getText().trim().equalsIgnoreCase(searchText)) {
						option.click();
						isSelected = true;
						break;
					}
				}

				if (!isSelected) {
					System.out.println("Attempt count " + attempt);
					Thread.sleep(1000);
				}

			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element on attempt " + attempt);
				Thread.sleep(1000);
			}
		}

		if (!isSelected) {
			throw new RuntimeException("Not able to select after " + maxRetries + " attempts");
		}

		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, doneButton, 10);
		driver.findElement(doneButton).click();
		WaitUtils.waitForElementClickable(driver, viewResultButton, 10);
		driver.findElement(viewResultButton).click();

		Integer resultsCount = getSearchCountWithRetry();
		System.out.println("Total results: " + resultsCount);
	}

	public void searchPropworth(String propName) throws Exception {
		Thread.sleep(2000);
		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {

				TestUtil.scrollToPosition(driver, 0.1);

				TestUtil.scrollToElementOffset(driver, propworthGetEstimateCTA);
				TestUtil.scrollToElementOffset(driver, propworthSearchBar);
				driver.findElement(By.xpath("//span[@class='pwbann__ipfield__txt']")).click();
				driver.findElement(propworthSearchBar).click();
				Thread.sleep(1000);
				driver.findElement(propworthSearchBar).sendKeys(propName);
				Thread.sleep(1000);
				By autoSuggest = By.xpath("//div[@class='auto-suggest__drop-down webkit__scroll-autosuggest']//div[3]");
				WaitUtils.explicit_wait(driver, autoSuggest);
				Thread.sleep(1000);
				driver.findElement(autoSuggest).click();
				driver.findElement(propworthGetEstimateCTA).click();
				logger.info("Search from homepage done through keyword **************");
				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(1000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}
	}

}
