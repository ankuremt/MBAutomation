package MsitePages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;

public class MsitePlotLDPPage {

	WebDriver driver;
	WebDriverWait wait;
	private ScrollUtils scrollUtils;

	public MsitePlotLDPPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	By clickOnSearch = By.xpath("(//div[@class='mb-search__title'])[2]");
	By clickOnPlot = By.xpath("//div[contains(@class,'search-filter__tab__item') and normalize-space()='Plot']");
	By clickOnCity = By.xpath("//div[@class='auto-suggest__tag-text']");
	By closeCrossCity = By.xpath("//div[@class='auto-suggest__tag-close']");
	By clickOninternalSearch = By.xpath("//input[@class='auto-suggest__input topCityLocality']");
	By giveCityName = By.xpath("//div[@class='auto-suggest__drop-down__item']");
	By giveCityText = By.xpath("//li[contains(@onclick,'pickLocation')]");
	By clickOnDoneCTA = By.xpath("//div[@class='search-filter__done']");
	By clickOnViewProerty = By.xpath("//div[@class='search-filter__btn']");

	By clickOnCard = By.xpath("//img[@class='mb-srp-m__card__photo__fig--graphic customLazy']");

	By clickOnGetPhoneNo = By.xpath("//a[@class='mb-ldp__action--btn small btn-red checkWhatsappFalse freecab ']");
	By verifyContactForm = By.xpath("//*[contains(text(),'Your Name')]");

	By clickOnContactAgent = By.xpath("//a[contains(text(),'Contact Agent')] | //a[contains(text(),'Contact Owner')]");
	By MoreDetailContactCTA = By.xpath("(//a[@class='mb-ldp__action--btn large d-block btn-red'])[2]");

	By stickyGetPhoneNo = By.xpath("//div[contains(@class,'sticky')]//a[contains(text(),'Get Phone')]");
	By stickyContactAgent = By.xpath("(//a[@class='mb-ldp__action--btn large btn-red'])");

	By contactOwnerCTA = By.xpath(
			"(//div[contains(text(),'People who viewed this property')]/ancestor::section//a[contains(text(),'Contact Owner')])[1]");
	By peopleViewedSection = By.xpath("//div[contains(@class,'mb-ldp__section__title') and contains(.,'liked')]");

	By gotoTools = By.xpath("//div[contains(text(),'Tools to Help You Decide Better')]");
	By similarSection = By.xpath("//div[contains(text(),'Similar Plots in Nearby Projects')]");
	By contactAgentCTA = By.linkText("Contact Agent");

	By contactAgeCTA = By.xpath("//a[@class='ldp-m__mbProps__card--contAg']");

	By goToContactform = By.xpath("//div[@class='mb-ldp__contact-info__title--text1']");
	By username = By.id("userName");
	By email = By.id("userEmail");
	By mobileNumber = By.id("userMobile");
	By contactFormButton = By.xpath("//button[@class='contact-form__btn']");
	By verifycontactform = By.xpath("//button[@class='contact-form__btn']");

	By goToPropertyLocation = By.xpath("//*[contains(text(),'Property Location')]");
	By clickOnMapExlpore = By.xpath("//*[contains(text(),'Explore nearby Landmarks on map')]");
	By verifyMap = By.id("pg_plot_map_contact");

	By propertiesMBSection = By.xpath("//div[contains(text(),'Properties Available Only on MB')]");
	By propertyCards = By.cssSelector(".mb-ldp__plot-prop-mb__card");

	By contactAgentBtn = By.partialLinkText("Contact");

	By investmentSectionTitle = By.cssSelector(".mb-ldp__section__title--text1");
	By investmentCards = By.cssSelector(".mb-ldp__top-invest");

	By toolsSectionTitle = By.cssSelector(".mb-ldp__section__title--text1");
	By toolsCards = By.cssSelector(".mb-ldp__tool-help");

	By clickOnReadMore = By.xpath("(//a[contains(text(),'Read more')])");

	By seoSectionTitle = By.cssSelector(".footer-m-secheading");
	By seoLinks = By.cssSelector(".footer-m-props--lists a");

	By clickOnImage = By.xpath("//div[@class='ldp-m__hero__photo ']");
	By verifyLockedCard = By.xpath("//div[@class='vrf__getapp']");

	By clickOnshare = By.xpath("(//div[@class='ldp-m__hero__icon share-icon'])[2]");
	By verfiyShareProperty = By.xpath("//*[contains(text(),' Share Property ')]");

	By ldpSearchIcon = By.xpath("//div[@class='ldp-m__hero__icon search-icon']");

	By clickOnBackButton = By.xpath("//span[@class='ldp-m__hero__back']");

	By clickOnMenuButton = By.xpath("//div[@class='ldp-m__sticky-hdr__menu-btn']");
	By clickOnReport = By
			.xpath("//li[contains(@class, 'ldp-m__sticky-hdr__menu__item') and contains(@class, 'icon-report-issue')]");
	By clickOnYes = By.xpath("//span[@class='mb-share-feed__options--item']");

	By clickOnApp = By.xpath("//div[@class='footer-sticky-bottom__appdownload__button']");
	By verifyLogo = By.xpath("//div[@class='loader-title']");

	By clickOnViewDetails = By.xpath("//span[contains(text(),'View all details')]");
	By clickOnHomeLoanDeal = By.xpath("(//a[contains(text(),'Grab best Home Loan Deal')])");

	By goToLocality = By.xpath("//div[contains(text(),'About Project & Locality')] | //div[contains(text(),'About Locality')]");
	By clickOnLocalityCard = By.xpath("//div[@class='ldp-m__abtProj__blocks--link']");
	By verifyCTA = By.xpath("//a[contains(text(),'Share Your Requirement')]");

	By sponsoredCard = By.xpath("//div[@class='mb-ldp__itarget__card--graphic']");
	By verifyContactDetails = By.xpath("//button[@class='contact-form__btn']");

	By loginToview = By.xpath("//*[contains(text(),'Login to View') or " + "contains(text(),'Contact Agent') or "
			+ "contains(text(),'Contact Owner')]");

	// Methods
	public void VerifyPlotTab() {
		scrollUtils.scrollUntilVisible(clickOnSearch);
		WebElement searchClick = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnSearch));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchClick);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnPlot)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnCity)).click();
		wait.until(ExpectedConditions.elementToBeClickable(closeCrossCity)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOninternalSearch)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOninternalSearch)).sendKeys("Bangalore");
		wait.until(ExpectedConditions.elementToBeClickable(giveCityName)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnDoneCTA)).click();
		scrollUtils.scrollUntilVisible(clickOnViewProerty);
		WebElement cardClick = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnViewProerty));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cardClick);
	}

	public void clickOnCard() {
		WebElement cardClick = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnCard));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cardClick);
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnImage));

	}

	public boolean getPhoneNo() {
		scrollUtils.scrollUntilVisible(clickOnGetPhoneNo);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnGetPhoneNo)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyContactForm));
		return driver.findElement(verifyContactForm).isDisplayed();
	}

	public boolean ContactAgent() {
		scrollUtils.scrollUntilVisible(clickOnContactAgent);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnContactAgent)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyContactForm));
		return driver.findElement(verifyContactForm).isDisplayed();
	}

	public boolean ContactAgentMoreDetail() {
		scrollUtils.scrollUntilVisible(MoreDetailContactCTA);
		wait.until(ExpectedConditions.elementToBeClickable(MoreDetailContactCTA)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyContactForm));
		return driver.findElement(verifyContactForm).isDisplayed();
	}

	public boolean stickyGetPhone() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-200)");
		WebElement stickyBtn = wait.until(ExpectedConditions.presenceOfElementLocated(stickyGetPhoneNo));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", stickyBtn);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyContactForm));
		return driver.findElement(verifyContactForm).isDisplayed();
	}

	public boolean stickyContactAgent() {

		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-200)");
		WebElement stickyBtn = wait.until(ExpectedConditions.presenceOfElementLocated(stickyContactAgent));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", stickyBtn);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyContactForm));
		return driver.findElement(verifyContactForm).isDisplayed();
	}

	public boolean clickContactOwnerFromPeopleSection() {
		if (driver.findElements(peopleViewedSection).isEmpty()) {
			System.out.println("No Call icon found in similar section");
			return false;
		}
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(contactAgentCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		System.out.println("Call icon clicked for Popular PG");
		return true;

	}

	public boolean clickContactAgentFromSimilarSection() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		if (driver.findElements(contactAgentCTA).isEmpty()) {
			System.out.println("No Call icon found in similar section");
			return false;
		}
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(contactAgentCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		System.out.println("Call icon clicked for Popular PG");
		return true;
	}

	public boolean clickContactAgentCTAFromSimilarSection() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		if (driver.findElements(similarSection).isEmpty()) {
			System.out.println("No Call icon found in similar section");
			return false;
		}
		WebElement callBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(contactAgeCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", callBtn);
		System.out.println("Call icon clicked for Popular PG");
		return true;
	}

	public void ContactFormCTA() throws InterruptedException {
		if (driver.findElements(username).size() > 0) {
			wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys("Anurag Kumar");
			wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys("anurag@yopmail.com");
			wait.until(ExpectedConditions.visibilityOfElementLocated(mobileNumber)).sendKeys("9039847210");
			System.out.println("All details are filled");
		} else {
			System.out.println("Not available, skipping");
			return;
		}

	}

	public boolean mapNearby() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(clickOnMapExlpore);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnMapExlpore)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyMap));
		return driver.findElement(verifyMap).isDisplayed();
	}

	public int getPropertiesCountInMBSection() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(propertiesMBSection);

		java.util.List<WebElement> sections = driver.findElements(propertiesMBSection);
		if (sections.isEmpty()) {
			System.out.println("❌ Properties Available Only on MB section NOT available");
			return 0;
		}

		System.out.println("✅ Section available");

		WebElement section = sections.get(0);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", section);

		java.util.List<WebElement> cards = driver.findElements(propertyCards);

		int count = cards.size();

		System.out.println("✅ Total properties found: " + count);

		return count;
	}

	public boolean clickFirstPropertyFromMBSection() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(propertiesMBSection);
		java.util.List<WebElement> sections = driver.findElements(propertiesMBSection);

		WebElement targetSection = null;

		for (WebElement section : sections) {

			if (section.getText().contains("Properties Available Only on MB")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ MB section NOT available");
			return false;
		}

		System.out.println("✅ MB section available");

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);

		java.util.List<WebElement> cards = driver.findElements(propertyCards);
		if (cards.isEmpty()) {
			System.out.println("❌ No cards found");
			return false;
		}

		WebElement firstCard = cards.get(0);

		// 🔥 Click anchor inside card
		WebElement clickable = firstCard.findElement(By.tagName("a"));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);

		System.out.println("✅ Clicked first MB property");

		return true;
	}

	public void clickContactOwnerFromMBSection() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(propertiesMBSection);

		java.util.List<WebElement> sections = driver.findElements(propertiesMBSection);

		WebElement targetSection = null;

		for (WebElement section : sections) {

			String text = section.getText().trim();

			if (text.contains("Properties Available Only on MB")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ MB section NOT available");
		}

		System.out.println("✅ MB section available");

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);

		java.util.List<WebElement> cards = driver.findElements(propertyCards);

		if (cards.isEmpty()) {
			System.out.println("❌ No cards found");
		}

		WebElement firstCard = cards.get(1);

		// 🔥 Step 4: Find Contact Owner CTA inside card
		WebElement contactOwnerBtn = firstCard.findElement(By.partialLinkText("Contact Owner"));

		// Step 5: Click CTA
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", contactOwnerBtn);

		System.out.println("✅ Clicked Contact Owner CTA");
	}

	public int getInvestmentSectionCount() {

		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(investmentSectionTitle);
		java.util.List<WebElement> sections = driver.findElements(investmentSectionTitle);

		WebElement targetSection = null;

		for (WebElement section : sections) {

			String text = section.getText().trim();

			if (text.contains("Top Investment Destinations")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ Investment section NOT available");
			return 0;
		}

		System.out.println("✅ Investment section available");

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);

		java.util.List<WebElement> cards = driver.findElements(investmentCards);

		int count = cards.size();

		System.out.println("✅ Total cards: " + count);

		return count;
	}

	public boolean clickFirstInvestmentCard() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(investmentSectionTitle);

		java.util.List<WebElement> sections = driver.findElements(investmentSectionTitle);

		WebElement targetSection = null;

		for (WebElement section : sections) {

			if (section.getText().contains("Top Investment Destinations")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ Investment section NOT available");
			return false;
		}

		System.out.println("✅ Investment section available");

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);

		java.util.List<WebElement> cards = driver.findElements(investmentCards);

		if (cards.isEmpty()) {
			System.out.println("❌ No cards found");
			return false;
		}

		WebElement firstCard = cards.get(0);
		WebElement clickable = firstCard.findElement(By.tagName("a"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);
		System.out.println("✅ Clicked first investment card");

		return true;
	}

	public boolean verifyToolsSection() {
		scrollUtils.scrollUntilVisible(gotoTools);
		scrollUtils.scrollUntilVisible(similarSection);
		scrollUtils.scrollUntilVisible(toolsSectionTitle);

		java.util.List<WebElement> sections = driver.findElements(toolsSectionTitle);

		WebElement targetSection = null;

		for (WebElement section : sections) {

			String text = section.getText().trim();

			if (text.contains("Tools to Help You Decide Better")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ Tools section NOT available");
			return false;
		}
		System.out.println("✅ Tools section available");
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);
		return targetSection.isDisplayed();
	}

	public boolean clickToolCardAndVerifyNavigation() {

		scrollUtils.scrollUntilVisible(toolsSectionTitle);
		java.util.List<WebElement> sections = driver.findElements(toolsSectionTitle);
		WebElement targetSection = null;
		for (WebElement section : sections) {
			String text = section.getText().trim();
			if (text.contains("Tools to Help You Decide Better")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ Tools section NOT available");
			return false;
		}

		System.out.println("✅ Tools section available");

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);

		java.util.List<WebElement> cards = driver.findElements(toolsCards);

		if (cards.isEmpty()) {
			System.out.println("❌ No tool cards found");
			return false;
		}

		String oldUrl = driver.getCurrentUrl();

		WebElement firstCard = cards.get(0);

		WebElement clickable = firstCard.findElement(By.tagName("a"));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);

		java.util.Set<String> allTabs = driver.getWindowHandles();

		if (allTabs.size() > 1) {
			for (String tab : allTabs) {
				driver.switchTo().window(tab);
			}
		}

		wait.until(driver -> !driver.getCurrentUrl().equals(oldUrl));
		String newUrl = driver.getCurrentUrl();
		System.out.println("Old URL: " + oldUrl);
		System.out.println("New URL: " + newUrl);
		return !newUrl.equals(oldUrl);
	}

	public void readmoreDisclaimer() {
		scrollUtils.scrollUntilVisible(loginToview);
		scrollUtils.scrollUntilVisible(gotoTools);

		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(clickOnReadMore));

	}

	public boolean clickSEOLinkAndVerifyNavigation() {
		scrollUtils.scrollUntilVisible(seoSectionTitle);
		java.util.List<WebElement> sections = driver.findElements(seoSectionTitle);
		WebElement targetSection = null;
		for (WebElement section : sections) {
			String text = section.getText().trim();
			if (text.contains("Properties in India")) {
				targetSection = section;
				break;
			}
		}

		if (targetSection == null) {
			System.out.println("❌ SEO section NOT available");
			return false;
		}

		System.out.println("✅ SEO section available");

		// Step 2: Scroll to section
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetSection);

		// Step 3: Get all SEO links
		java.util.List<WebElement> links = driver.findElements(seoLinks);

		if (links.isEmpty()) {
			System.out.println("❌ No SEO links found");
			return false;
		}

		// Step 4: Capture current URL
		String oldUrl = driver.getCurrentUrl();

		WebElement firstLink = links.get(0);

		System.out.println("Clicking link: " + firstLink.getText());

		// Step 5: Click link
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstLink);

		// Step 6: Handle new tab (if opens)
		java.util.Set<String> tabs = driver.getWindowHandles();

		if (tabs.size() > 1) {
			for (String tab : tabs) {
				driver.switchTo().window(tab);
			}
		}
		wait.until(driver -> !driver.getCurrentUrl().equals(oldUrl));
		String newUrl = driver.getCurrentUrl();
		System.out.println("Old URL: " + oldUrl);
		System.out.println("New URL: " + newUrl);

		return !newUrl.equals(oldUrl);
	}

	public boolean clickOnImage() {

		wait.until(ExpectedConditions.elementToBeClickable(clickOnImage)).click();

		List<WebElement> elements = driver.findElements(verifyLockedCard);

		return elements.size() > 0;
	}

	public void clickOnShare() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnshare)).click();
		System.out.println("clicked on share property");

	}

	public boolean clickOnSearch() {
		wait.until(ExpectedConditions.elementToBeClickable(ldpSearchIcon)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnViewProerty));
		return driver.findElement(clickOnViewProerty).isDisplayed();

	}

	public boolean backButton() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBackButton)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnCard));
		return driver.findElement(clickOnCard).isDisplayed();

	}

	public boolean viewOnMap() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBackButton)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnCard));
		return driver.findElement(clickOnCard).isDisplayed();
	}

	public boolean reportAnIssue() {
		scrollUtils.scrollUntilVisible(goToLocality);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnMenuButton)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnReport)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnYes));
		return driver.findElement(clickOnYes).isDisplayed();
	}

	public boolean clickOnApp() {
		scrollUtils.scrollUntilVisible(goToLocality);
		WebElement cardClick = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnApp));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cardClick);
		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyLogo));
		return driver.findElement(verifyLogo).isDisplayed();
	}

	public void homeLoan() {
		scrollUtils.scrollUntilVisible(goToLocality);
		if (driver.findElements(clickOnViewDetails).size() > 0) {
			wait.until(ExpectedConditions.elementToBeClickable(clickOnViewDetails)).click();
			System.out.println("view detail section is available");
		} else {
			System.out.println("view details not available, skipping");
			return;
		}

		if (driver.findElements(clickOnHomeLoanDeal).size() > 0) {
			wait.until(ExpectedConditions.elementToBeClickable(clickOnHomeLoanDeal)).click();
			System.out.println("Clicked on Home Loan");
		} else {
			System.out.println("Home Loan not available, skipping");
			return;
		}
	}

	public void ClickOnReadMore() {
		scrollUtils.scrollUntilVisible(loginToview);
		scrollUtils.scrollUntilVisible(gotoTools);
		if (driver.findElements(clickOnReadMore).size() > 0) {
			scrollUtils.scrollUntilVisible(clickOnReadMore);
			wait.until(ExpectedConditions.elementToBeClickable(clickOnReadMore)).click();
			System.out.println("Clicked on Read more");
		} else {
			System.out.println("Not available, skipping");
			return;
		}

	}

	public boolean checkLocality() {
		scrollUtils.scrollUntilVisible(gotoTools);
		if (driver.findElements(goToLocality).size() == 0) {
			return false;
		}
		scrollUtils.scrollUntilVisible(goToLocality);
		WebElement cardClick = driver.findElement(clickOnLocalityCard);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cardClick);
		return true;
	}

	public boolean sponsoredCard() {
		scrollUtils.scrollUntilVisible(gotoTools);
		WebElement cardClick = wait.until(ExpectedConditions.visibilityOfElementLocated(sponsoredCard));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cardClick);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyContactDetails));
		return driver.findElement(verifyContactDetails).isDisplayed();
	}

}
