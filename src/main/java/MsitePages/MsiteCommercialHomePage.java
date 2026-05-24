package MsitePages;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import utils.ScrollUtils;

public class MsiteCommercialHomePage {

	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;
	private ScrollUtils scrollUtils;

	public MsiteCommercialHomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.js = (JavascriptExecutor) driver;
		this.scrollUtils = new ScrollUtils(driver, 15);
	}

	// ================= LOCATORS =================

	private By commercialTabActive = By.xpath("//div[contains(@class,'mb-search__tab__item--comm') and contains(@class,'active')]");
	private By searchCTA = By.xpath("//div[@onclick='loadsearchForm()']");
	private By filterCityInput = By.xpath("//input[contains(@placeholder,'Search') or contains(@class,'topCity')]");
	private By filterAutoSuggest = By.xpath("//div[contains(@class,'auto-suggest__drop-down__item')]");
	private By filterDoneBtn = By.xpath("//div[contains(@class,'search-filter__done')]");
	private By viewPropertiesBtn = By.xpath("//div[contains(text(),'View') and contains(text(),'Properties')]");
	private By businessTypeLinks = By.xpath("//div[@id='shopsByBusinessType']//a[contains(@class,'m-prop__suitable__urls')]");
	private By ownerSectionHeading = By.xpath("//div[@id='propertiesByOwnerMobileDiv']//div[contains(text(),'Properties by owners')]");
	private By ownerPropertyCards = By.xpath("//div[@id='propertiesByOwnerMobileDiv']//div[contains(@class,'m-prop__multbnr__slideblock')]");
	private By topAgentsSlider = By.xpath("//div[contains(@class,'slider__tca')]");
	private By topAgentCards = By.xpath("//div[@id='topComAgentInCIty']//div[contains(@class,'slideblock__tca')]");
	private By propertyOptionSection = By.xpath("//div[contains(text(),'Property Options')]");
	private By buyTab = By.xpath("//li[@data-tab='cat-buy']");
	private By rentTab = By.xpath("//li[@data-tab='cat-rent']");
	private By buyLinks = By.xpath("//div[@id='cat-buy']//li//a");
	private By rentLinks = By.xpath("//div[@id='cat-rent']//li//a");
	private By srpHeading = By.xpath("//h1[contains(@class,'mb-srp-m__card__topHeading--headingRegular')]");
	private By guruSection = By.xpath("//div[contains(@class,'m-prop__multbnr__slider')]");
	private By guruCards = By.xpath("//div[contains(@class,'m-prop__multbnr__slideblock')]");
	private By hScrollContainer = By.xpath("//div[contains(@class,'mbhome-m__hscroll-2')]");
	private By hScrollCards = By.xpath("//div[contains(@class,'mbhome-m__collection__card__title')]");
	private By shopsSection = By.xpath("//*[contains(text(),'suitable for your business')]");
	private By selectedCityClose = By.xpath("//div[contains(@class,'auto-suggest__tag-close')]");
	private By homeContainer = By.xpath("//div[contains(@class,'mb')]");
	private By commercial = By.xpath("//*[text()='Commercial']");
	private By commercialCollections = By.id("commercialCollections");
	private By collectionCards = By.xpath("//div[@id='commercialCollections']//div[@class='collectionBox']//a");
	private By filterTab = By.xpath("//input[contains(@placeholder,'Search')]");
	private By viewDetailsBtn = By.xpath(".//a[contains(text(),'View Details')]");
	private By toolsHeading = By.xpath("//div[@id='toolAdviceId']//h2[contains(text(),'Tools')]");
	private By scrollBox = By.xpath("//section[.//div[text()='Tools to Help You Decide Better']]//div[contains(@class,'hscroll-2')]");
	private By videoList = By.xpath("//div[contains(@class,'estateSec__loc-video__vidWrap__lst')]//a");
	private By videoClose = By.className("loc-img__popup__close");
	private By videoFrame = By.id("loc-video-frame");
	private By realEstateGuideHeading = By.xpath("//h2[contains(text(),'Your Real Estate Guide')]");
	private By industryHeading = By.xpath("//div[text()='Industry Insights']");
	private By industryLinks = By.xpath("//div[contains(@class,'estateSec__insight')]//ul//a");
	private By legalHeading = By.xpath("//div[text()='Legal Updates']");
	private By legalItems = By.xpath("//div[contains(@class,'estateSec__leglUpdate')]//ul//a");
	private By topAgentSection = By.id("topComAgentInCIty");
	private By viewDetailCTA = By.xpath("(//div[@id='topComAgentInCIty']//div[contains(@class,'slideblock__call')])[1]");
	private By magicInteriorSection = By.id("property-services");
	private By interiorDesignerCTA = By.xpath("//div[@id='property-services']//a[contains(text(),'Interior Designers')]");
	private By socialSection = By.xpath("//div[@class='footer-m-social']");
	private By socialIcons = By.xpath("//div[@class='footer-m-social']//a");
	By toolLinkByText(String title) {return By.xpath("//a[.//div[text()='" + title + "']]");}
	// ================= BASIC ACTIONS =================
	public void clickCommercialTab() {
		WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(commercial));
		js.executeScript("arguments[0].click();", tab);
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void waitForHomePage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(homeContainer));
	}

	public boolean isCommercialTabHighlighted() {
		return driver.findElement(commercialTabActive).isDisplayed();
	}

	public boolean isCommercialPageLoaded() {
		return driver.getCurrentUrl().contains("commercial");
	}

	// ================= SEARCH FLOW =================
	public void clickSearchCTA() {
		WebElement search = wait.until(ExpectedConditions.presenceOfElementLocated(searchCTA));
		wait.until(ExpectedConditions.elementToBeClickable(search));
		js.executeScript("arguments[0].click();", search);
	}

	public void replaceCity(String city) {
		// ✅ then wait city input
		wait.until(ExpectedConditions.visibilityOfElementLocated(filterCityInput));
		List<WebElement> closeBtns = driver.findElements(selectedCityClose);
		if (!closeBtns.isEmpty()) {
			for (WebElement close : closeBtns) {
				try {
					close.click();
				} catch (Exception e) {
					js.executeScript("arguments[0].click();", close);
				}
			}
		}
		WebElement input = wait.until(ExpectedConditions.elementToBeClickable(filterCityInput));
		input.clear();
		input.sendKeys(city);
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(filterAutoSuggest));
		List<WebElement> suggestions = driver.findElements(filterAutoSuggest);
		for (WebElement option : suggestions) {
			if (option.getText().toLowerCase().contains(city.toLowerCase())) {
				option.click();
				break;
			}
		}
	}

	public void waitForFilterPage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(filterTab));
	}

	public void clickDoneCTA() {
		WebElement done = wait.until(ExpectedConditions.elementToBeClickable(filterDoneBtn));
		wait.until(ExpectedConditions.visibilityOf(done));
		done.click();
	}

	public void clickViewPropertiesCTA() {

		WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(viewPropertiesBtn));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);

		wait.until(ExpectedConditions.elementToBeClickable(btn));

		try {

			btn.click();

		} catch (Exception e) {

			js.executeScript("arguments[0].click();", btn);

		}

	}

	// ================= BUSINESS TYPE =================
	public boolean scrollToBusinessTypeSection() {
		for (int i = 0; i < 10; i++) {
			List<WebElement> section = driver.findElements(shopsSection);
			if (section.size() > 0 && section.get(0).isDisplayed()) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", section.get(0));
				return true;
			}
			js.executeScript("window.scrollBy(0,800)");
		}
		return false;
	}

	public int getBusinessTypeCount() {
		return driver.findElements(businessTypeLinks).size();
	}

	public String getBusinessTypeTextByIndex(int index) {
		List<WebElement> links = driver.findElements(businessTypeLinks);
		return links.get(index).getText();
	}

	public void clickBusinessTypeByIndex(int index) {
		List<WebElement> links = driver.findElements(businessTypeLinks);
		WebElement link = links.get(index);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", link);
		link.click();
	}

	public boolean isBusinessTypeApplied() {
		return driver.getCurrentUrl().contains("businessType=");
	}

	// ================= OWNER SECTION =================
	public boolean scrollToOwnerSection() {
		for (int i = 0; i < 10; i++) {
			List<WebElement> section = driver.findElements(ownerSectionHeading);
			if (section.size() > 0 && section.get(0).isDisplayed()) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", section.get(0));
				return true;
			}
			js.executeScript("window.scrollBy(0,800)");
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
			}
		}
		return false;
	}

	public List<WebElement> getOwnerPropertyCards() {
		scrollToOwnerSection();
		wait.until(ExpectedConditions.presenceOfElementLocated(ownerSectionHeading));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(ownerPropertyCards));
	}

	public void clickOwnerCard(int index) {
		List<WebElement> cards = getOwnerPropertyCards();
		cards.get(index).click();
	}

	public void clickViewDetails(int index) {
		List<WebElement> cards = getOwnerPropertyCards();
		WebElement btn = cards.get(index).findElement(viewDetailsBtn);
		btn.click();
	}
	// ================= TOP AGENTS =================

	public boolean scrollToTopAgentsSection() {
		By topAgentsSection = By.id("topComAgentInCIty");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 10; i++) {
			List<WebElement> section = driver.findElements(topAgentsSection);
			if (section.size() > 0 && section.get(0).isDisplayed()) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", section.get(0));
				return true;
			}
			js.executeScript("window.scrollBy(0,800)");
			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
			}
		}
		return false;
	}

	public List<WebElement> getTopAgentCards() {
		return driver.findElements(topAgentCards);
	}

	public void clickTopAgentCard(int index) {
		List<WebElement> cards = getTopAgentCards();
		WebElement card = cards.get(index);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", card);
		try {
			card.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", card);
		}
	}

	public void scrollTopAgentsSliderRight() {
		WebElement slider = driver.findElement(topAgentsSlider);
		js.executeScript("arguments[0].scrollLeft += 300;", slider);
	}

	public void waitForCommercialHomeReload() {
		wait.until(ExpectedConditions.urlContains("commercial"));
	}

	// ================= PROPERTY OPTIONS =================
	public boolean scrollToPropertyOptions() {
		for (int i = 0; i < 10; i++) {
			List<WebElement> section = driver.findElements(propertyOptionSection);
			if (section.size() > 0 && section.get(0).isDisplayed()) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", section.get(0));
				return true;
			}
			js.executeScript("window.scrollBy(0,800)");
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
			}
		}
		return false;
	}

	public void clickBuyTab() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(buyTab));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", tab);
		wait.until(ExpectedConditions.elementToBeClickable(tab));
		tab.click();
	}

	public void clickRentTab() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(rentTab));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", tab);
		wait.until(ExpectedConditions.elementToBeClickable(tab));
		tab.click();
	}

	public List<WebElement> getBuyPropertyLinks() {
		return driver.findElements(buyLinks);
	}

	public List<WebElement> getRentPropertyLinks() {
		return driver.findElements(rentLinks);
	}

	public void clickBuyPropertyLink(int index) {
		List<WebElement> links = driver.findElements(buyLinks);
		links.get(index).click();
	}

	public void clickRentPropertyLink(int index) {
		List<WebElement> links = driver.findElements(rentLinks);
		links.get(index).click();
	}

	public boolean isBuySRPDisplayed() {
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(srpHeading));
		return heading.getText().toLowerCase().contains("sale");
	}

	public boolean isRentSRPDisplayed() {
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(srpHeading));
		return heading.getText().toLowerCase().contains("rent");
	}

	public boolean isSaleSRP() {
		return isBuySRPDisplayed();
	}

	public boolean isRentSRP() {
		return isRentSRPDisplayed();
	}

	public List<WebElement> getGuruCards() {
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(guruCards, 0));
		return driver.findElements(guruCards);
	}

	public void clickGuruCard(int index) {
		List<WebElement> cards = getGuruCards();
		WebElement card = cards.get(index);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", card);
		card.click();
	}

	public void clickCardFromHScroll(String cardText) {
		scrollUtils.scrollUntilVisible(hScrollContainer);
		for (int i = 0; i < 5; i++) {
			List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hScrollCards));
			for (WebElement card : cards) {
				if (card.getText().toLowerCase().contains(cardText.toLowerCase())) {
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", card);
					card.click();
					return;
				}
			}
			WebElement container = driver.findElement(hScrollContainer);
			js.executeScript("arguments[0].scrollLeft += 300;", container);
		}
		throw new RuntimeException("Card not found: " + cardText);
	}

	public boolean scrollToGuruSection() {
		for (int i = 0; i < 10; i++) {
			List<WebElement> section = driver.findElements(guruSection);
			if (section.size() > 0 && section.get(0).isDisplayed()) {
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
						section.get(0));
				return true;
			}
			((JavascriptExecutor) driver).executeScript("window.scrollBy(0,800)");
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
			}
		}
		System.out.println("Guru section not found");
		return false;
	}

	public void scrollToShopsSection() {
		
		WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(shopsSection));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", section);
		js.executeScript("window.scrollBy(0,-80)");
		wait.until(ExpectedConditions.visibilityOf(section));
	}

	public void scrollToCommercialCollection() {
		WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(commercialCollections));
		js.executeScript("window.scrollTo(0, arguments[0].offsetTop - 200);", section);
		wait.until(ExpectedConditions.visibilityOf(section));
	}

	public void clickCollectionByIndex(int index) {
		List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(collectionCards));
		WebElement card = cards.get(index);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", card);
		wait.until(ExpectedConditions.elementToBeClickable(card));
		try {
			card.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", card);
		}
	}

	public void waitForHScrollVisible() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(hScrollContainer));
	}

	public void waitForPageLoad() {
		wait.until(
				driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	public void openSRPFromSearch() {
		clickSearchCTA();
		wait.until(ExpectedConditions.visibilityOfElementLocated(filterTab));
		clickViewPropertiesCTA();
	}

	public boolean verifyHScrollCards() {
		Map<String, String> expectedUrlKeyword = new HashMap<>();
		expectedUrlKeyword.put("Work with best agents", "top-agents");
		expectedUrlKeyword.put("Office Spaces on Lease", "property-for-rent");
		expectedUrlKeyword.put("Commercial space under", "commercial-real-estate");
		expectedUrlKeyword.put("Coworking Space", "coworking-space");
		for (String card : expectedUrlKeyword.keySet()) {
			clickCardFromHScroll(card);
			waitForPageLoad();
			String currentUrl = getCurrentUrl().toLowerCase();
			if (!currentUrl.contains(expectedUrlKeyword.get(card))) {
				return false;
			}
			driver.navigate().back();
			waitForHScrollVisible();
		}
		return true;
	}

	public boolean verifyTopCommercialCollections() {
		String[] collections = { "Furnished Offices", "Commercial Shop", "Commercial Land", "Owner Properties" };
		for (int i = 0; i < collections.length; i++) {
			scrollToCommercialCollection();
			clickCollectionByIndex(i);
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.urlContains("property"));
			String currentUrl = driver.getCurrentUrl();
			if (!currentUrl.contains("magicbricks")) {
				return false;
			}
			driver.navigate().back();
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.presenceOfElementLocated(By.id("commercialCollections")));
		}
		return true;
	}

	public boolean verifyGuruPropertyCards() {
		List<WebElement> cards = driver.findElements(guruCards);
		if (cards.size() == 0) {
			return false;
		}
		WebElement card = cards.get(0);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});", card);
		card.click();
		waitForPageLoad();
		if (!driver.getCurrentUrl().contains("propertyDetails")) {
			return false;
		}
		driver.navigate().back();
		scrollToGuruSection();
		return true;
	}

	public boolean verifyBusinessTypeLinks() {
		if (!scrollToBusinessTypeSection()) {
			return true; // optional section
		}
		int totalLinks = getBusinessTypeCount();
		if (totalLinks == 0) {
			return true;
		}
		int limit = Math.min(4, totalLinks);
		for (int i = 0; i < limit; i++) {
			String linkText = getBusinessTypeTextByIndex(i);
			clickBusinessTypeByIndex(i);
			waitForPageLoad();
			if (!isBusinessTypeApplied()) {
				return false;
			}
			if (linkText.toLowerCase().contains("sale")) {
				if (!isSaleSRP())
					return false;
			}
			if (linkText.toLowerCase().contains("rent")) {
				if (!isRentSRP())
					return false;
			}
			driver.navigate().back();
			waitForPageLoad();
			scrollToBusinessTypeSection();
		}
		return true;
	}

	public boolean verifyOwnerPropertyDisplay() {
		boolean sectionFound = scrollToOwnerSection();
		if (!sectionFound) {
			System.out.println("Owner section not found → skipping");
			return true;
		}
		List<WebElement> cards = getOwnerPropertyCards();
		if (cards.size() == 0) {
			System.out.println("Owner cards not found → skipping");
			return true;
		}
		clickOwnerCard(0);
		waitForPageLoad();
		if (!driver.getCurrentUrl().contains("propertyDetails")) {
			return false;
		}
		driver.navigate().back();
		waitForPageLoad();
		return true;
	}

	public boolean verifyViewDetailsCTA() {
		if (!scrollToOwnerSection())
			return true;
		List<WebElement> cards = getOwnerPropertyCards();
		if (cards.size() == 0)
			return true;
		clickViewDetails(0);
		waitForPageLoad();
		String url = driver.getCurrentUrl();
		if (!url.toLowerCase().contains("commercial"))
			return false;
		driver.navigate().back();
		waitForPageLoad();
		return true;
	}

	public boolean verifyTopCommercialAgents() {
		if (!scrollToTopAgentsSection())
			return true;
		List<WebElement> agents = getTopAgentCards();
		if (agents.size() == 0)
			return true;
		clickTopAgentCard(0);
		waitForPageLoad();
		String url = driver.getCurrentUrl();
		if (!url.contains("agent"))
			return false;
		driver.navigate().back();
		waitForCommercialHomeReload();
		return true;
	}

	public boolean verifyPropertyOptionLinks() throws InterruptedException {
		if (!scrollToPropertyOptions())
			return true;
		Thread.sleep(3000);
		clickBuyTab();
		List<WebElement> buyLinks = getBuyPropertyLinks();
		if (buyLinks.size() == 0)
			return true;
		clickBuyPropertyLink(0);
		waitForPageLoad();
		if (!isBuySRPDisplayed())
			return false;
		driver.navigate().back();
		waitForCommercialHomeReload();
		scrollToPropertyOptions();
		clickRentTab();
		List<WebElement> rentLinks = getRentPropertyLinks();
		if (rentLinks.size() == 0)
			return true;
		clickRentPropertyLink(0);
		waitForPageLoad();
		if (!isRentSRPDisplayed())
			return false;
		return true;
	}

	public void scrollToTools() {
		scrollUtils.scrollUntilVisible(toolsHeading);
	}

	public void scrollRight() {
		WebElement box = driver.findElement(scrollBox);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollLeft + 350", box);
		try {
			Thread.sleep(500);
		} catch (Exception e) {
		}
	}

	public boolean verifyToolsLinksFlow() {
		try {
			String[] tools = { "EMI Calculator", "Interiors Budget Estimator", "Property Valuation", "Rates & Trends",
					"Research Insights" };
			for (String title : tools) {
				scrollToTools();
				Thread.sleep(1000);
				String parent = driver.getWindowHandle();
				WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(toolLinkByText(title)));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
				Thread.sleep(500);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
				Thread.sleep(3000);
				for (String win : driver.getWindowHandles()) {
					if (!win.equals(parent)) {
						driver.switchTo().window(win);
						break;
					}
				}
				String url = driver.getCurrentUrl();
				if (!url.contains("magicbricks")) {
					return false;
				}
				driver.close();
				driver.switchTo().window(parent);
				waitForPageLoad();
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToRealEstateGuide() {
		scrollUtils.scrollUntilVisible(realEstateGuideHeading);
	}

	public boolean playLocalityVideos() {
		try {
			scrollToRealEstateGuide();
			Thread.sleep(3000);
			List<WebElement> videos = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(videoList));
			int count = Math.min(2, videos.size());
			for (int i = 0; i < count; i++) {
				WebElement v = videos.get(i);
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", v);
				Thread.sleep(800);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", v);
				wait.until(ExpectedConditions.visibilityOfElementLocated(videoFrame));
				Thread.sleep(1500);
				WebElement close = wait.until(ExpectedConditions.elementToBeClickable(videoClose));
				close.click();
				Thread.sleep(1000);
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToIndustryInsight() {
		scrollUtils.scrollUntilVisible(industryHeading);
	}

	public boolean verifyIndustryInsightLinks() {
		try {
			scrollToRealEstateGuide();
			scrollToIndustryInsight();
			int count = 2;
			for (int i = 0; i < count; i++) {
				List<WebElement> links = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(industryLinks));
				WebElement link = links.get(i);
				String href = link.getAttribute("href");
				System.out.println("Link = " + href);
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
				Thread.sleep(500);
				link.click();
				waitForPageLoad();
				String url = driver.getCurrentUrl();
				if (!url.contains("/blog/")) {
					return false;
				}
				driver.navigate().back();
				waitForPageLoad();
				scrollToRealEstateGuide();
				scrollToIndustryInsight();
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToLegalUpdates() {
		scrollUtils.scrollUntilVisible(legalHeading);
	}

	public boolean verifyLegalVideosReloadFlow() {
		try {
			scrollToRealEstateGuide();
			scrollToLegalUpdates();
			List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(legalItems));
			WebElement first = items.get(0);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", first);
			Thread.sleep(500);
			first.click();
			Thread.sleep(2000);
			if (driver.findElements(videoFrame).size() > 0) {
				System.out.println("Video popup opened");
				WebElement close = wait.until(ExpectedConditions.elementToBeClickable(videoClose));
				close.click();
			} else {
				waitForPageLoad();
				driver.navigate().back();
			}
			driver.navigate().refresh();
			waitForPageLoad();
			Thread.sleep(2000);
			scrollToRealEstateGuide();
			scrollToLegalUpdates();
			List<WebElement> items2 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(legalItems));
			WebElement second = items2.get(1);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", second);
			Thread.sleep(500);
			second.click();
			Thread.sleep(2000);
			if (driver.findElements(videoFrame).size() > 0) {
				WebElement close = wait.until(ExpectedConditions.elementToBeClickable(videoClose));
				close.click();
			} else {
				waitForPageLoad();
				driver.navigate().back();
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToTopAgentSection() {
		scrollUtils.scrollUntilVisible(topAgentSection);
	}

	public boolean verifyTopAgentViewDetail() {
		try {
			scrollToTopAgentSection();
			WebElement view = wait.until(ExpectedConditions.elementToBeClickable(viewDetailCTA));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", view);
			Thread.sleep(500);
			js.executeScript("arguments[0].click();", view);
			waitForPageLoad();
			String url = driver.getCurrentUrl();
			System.out.println(url);
			if (url.contains("top-agent-details") || url.contains("commercial-guru-details")
					|| url.contains("agentid")) {
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToMagicInterior() {
		scrollUtils.scrollUntilVisible(magicInteriorSection);
	}

	public boolean verifyMagicInteriorDesignerCTA() {
		try {
			scrollToRealEstateGuide();
			scrollToLegalUpdates();
			scrollToMagicInterior();
			WebElement cta = wait.until(ExpectedConditions.elementToBeClickable(interiorDesignerCTA));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", cta);
			Thread.sleep(500);
			String parent = driver.getWindowHandle();
			js.executeScript("arguments[0].click();", cta);
			Thread.sleep(2000);
			for (String win : driver.getWindowHandles()) {
				if (!win.equals(parent)) {
					driver.switchTo().window(win);
					break;
				}
			}
			waitForPageLoad();
			String url = driver.getCurrentUrl();
			System.out.println(url);
			if (url.contains("home-interior") && url.contains("interior-designers")) {
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToSocialSection() {
		scrollUtils.scrollUntilVisible(socialSection);
	}

	public boolean verifySocialMediaLinks() {
		try {
			scrollToSocialSection();
			List<WebElement> icons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(socialIcons));
			String[] expected = { "facebook", "x.com", "linkedin", "youtube", "instagram" };
			for (int i = 0; i < icons.size(); i++) {
				scrollToSocialSection();
				List<WebElement> list = driver.findElements(socialIcons);
				WebElement icon = list.get(i);
				String parent = driver.getWindowHandle();
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", icon);
				Thread.sleep(500);
				js.executeScript("arguments[0].click();", icon);
				Thread.sleep(2000);
				for (String win : driver.getWindowHandles()) {
					if (!win.equals(parent)) {
						driver.switchTo().window(win);
						break;
					}
				}
				String url = driver.getCurrentUrl().toLowerCase();
				System.out.println("Opened = " + url);
				if (!url.contains(expected[i])) {
					return false;
				}
				driver.close();
				driver.switchTo().window(parent);
				Thread.sleep(1000);
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void openFilterFromHomeFlow() throws InterruptedException {
		waitForHomePage();
		Thread.sleep(4000);
		clickCommercialTab();
		clickSearchCTA();
	}
	public void serach() {
	waitForHomePage();
	clickCommercialTab();
	clickSearchCTA();
	}
	
	public void citySelect() throws InterruptedException {
		clickDoneCTA();
		Thread.sleep(4000);
		clickViewPropertiesCTA();
	}
}