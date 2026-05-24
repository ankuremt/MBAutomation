package pages;

import java.time.Duration;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.TabSwitch;

public class AINewHomesPage {

	private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(15);

	private final WebDriver driver;
	private final WebDriverWait wait;

	// Hero / landing
	private final By pageHeading = By.xpath("//h1[contains(@class,'newprjs__title')]");
	private final By cityDropdown = By.xpath("//span[contains(@class,'projdis__banner__city')]");
	private final By cityDropdownPanel = By.xpath("//div[contains(@class,'projdis__banner__city-dd')]");
	private final By cityDropdownOptions = By.xpath("//div[contains(@class,'projdis__banner__city-dd')]//div[contains(@class,'city-dd__item') or contains(@class,'projdis__city')]");

	// Featured cards
	private final By featuredCards = By.xpath("//div[contains(@class,'projdis__featurecards__blk')]");

	// Hotspot widgets
	private final By hotspotDropdown = By.xpath("//div[contains(@class,'projdis__hotspot__city')]");
	private final By hotspotDropdownPanel = By.xpath("//div[contains(@class,'projdis__hotspot__city-dd')]");
	private final By hotspotCityItems = By.xpath("//div[contains(@class,'projdis__hotspot__city-dd')]//div[contains(@class,'city-dd__item')]");
	private final By hotspotCards = By.xpath("//div[contains(@class,'projdis__hotspot__cards')]//div[contains(@class,'projdis__hotspot__card')]");
	private final By hotspotCardLinks = By.xpath("//div[contains(@class,'projdis__hotspot__cards')]//a[contains(@class,'projdis__hotspot__card__action')]");

	// List tabs / counts
	private final By newProjectTab = By.xpath("//button[contains(@class,'projdis__newprjs__tab') and contains(.,'New Projects') or contains(@data-tab,'new-projects')]");
	private final By newProjectCount = By.xpath("//div[contains(@class,'projdis__newprjs__count')]");
	private final By newProjectCardTitle = By.xpath("//div[contains(@class,'projdis__newprjs__card')]//a[contains(@class,'projdis__newprjs__card__title')]");
	private final By contactSellerCTA = By.xpath("//button[contains(.,'Contact Seller')]");
	private final By downloadBrochureCTA = By.xpath("//button[contains(.,'Download Brochure') or contains(.,'Download brochure')]");
	private final By contactFormModal = By.xpath("//div[contains(@class,'contact-form')]");

	// Most popular / new launch / explore
	private final By mostPopularSection = By.xpath("//section[contains(@class,'projdis__popular')]");
	private final By mostPopularCard = By.xpath("//section[contains(@class,'projdis__popular')]//a[contains(@class,'popular-card')]");
	private final By newLaunchBanner = By.xpath("//section[contains(@class,'projdis__newlaunch')]");
	private final By exploreProjectsSection = By.xpath("//section[contains(@class,'projdis__explore')]");
	private final By exploreProjectsTabs = By.xpath("//section[contains(@class,'projdis__explore')]//button[contains(@class,'tab')]");
	private final By exploreProjectsCards = By.xpath("//section[contains(@class,'projdis__explore')]//div[contains(@class,'card')]");
	private final By explorePossessionSection = By.xpath("//section[contains(@class,'projdis__possession')]");

	public AINewHomesPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
	}

	public void open(String url) {
		driver.get(url);
		wait.until(ExpectedConditions.presenceOfElementLocated(pageHeading));
	}

	public boolean isOnNewProjectsPage(String citySlug) {
		String currentUrl = driver.getCurrentUrl().toLowerCase(Locale.ENGLISH);
		return currentUrl.contains("new-projects") && currentUrl.contains(citySlug.toLowerCase(Locale.ENGLISH));
	}

	public String getDisplayedCity() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading));
		String heading = driver.findElement(pageHeading).getText();
		return heading.replace("New Projects in", "").trim();
	}

	public boolean isCityPresentInDropdown(String cityName) {
		openCityDropdown();
		boolean present = driver.findElements(cityDropdownOptions).stream()
				.anyMatch(option -> option.getText().equalsIgnoreCase(cityName));
		driver.findElement(cityDropdown).click();
		return present;
	}

	public void selectCity(String cityName) {
		openCityDropdown();
		List<WebElement> options = driver.findElements(cityDropdownOptions);
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase(cityName)) {
				option.click();
				wait.until(ExpectedConditions.textToBePresentInElementLocated(pageHeading, cityName));
				return;
			}
		}
		throw new NoSuchElementException("City not found in dropdown: " + cityName);
	}

	private void openCityDropdown() {
		wait.until(ExpectedConditions.elementToBeClickable(cityDropdown)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(cityDropdownPanel));
	}

	public boolean arePrimaryCardsVisible() {
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(featuredCards));
		List<WebElement> cards = driver.findElements(featuredCards);
		if (cards.size() < 3) {
			return false;
		}
		boolean advice = cards.stream().anyMatch(c -> c.getText().toLowerCase(Locale.ENGLISH).contains("advice"));
		boolean directory = cards.stream().anyMatch(c -> c.getText().toLowerCase(Locale.ENGLISH).contains("project directory"));
		boolean rera = cards.stream().anyMatch(c -> c.getText().toLowerCase(Locale.ENGLISH).contains("rera"));
		return advice && directory && rera;
	}

	public void openHotspotDropdown() {
		wait.until(ExpectedConditions.elementToBeClickable(hotspotDropdown)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(hotspotDropdownPanel));
	}

	public void selectHotspotCity(String cityName) {
		openHotspotDropdown();
		for (WebElement element : driver.findElements(hotspotCityItems)) {
			if (element.getText().equalsIgnoreCase(cityName)) {
				element.click();
				wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hotspotCards));
				return;
			}
		}
		throw new NoSuchElementException("Hotspot city not found: " + cityName);
	}

	public boolean areHotspotCardsVisible() {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hotspotCards));
		return !driver.findElements(hotspotCards).isEmpty();
	}

	public boolean openHotspotCard(int index) {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hotspotCardLinks));
		List<WebElement> links = driver.findElements(hotspotCardLinks);
		if (links.isEmpty() || index >= links.size()) {
			return false;
		}
		String parent = driver.getWindowHandle();
		String previousUrl = driver.getCurrentUrl();
		links.get(index).click();
		boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, parent);
		boolean result = switched && driver.getCurrentUrl().contains("hotspot");
		if (switched) {
			driver.close();
			driver.switchTo().window(parent);
		} else {
			driver.navigate().back();
			wait.until(ExpectedConditions.urlToBe(previousUrl));
		}
		return result;
	}

	public boolean isDefaultNewProjectTabSelected() {
		WebElement tab = wait.until(ExpectedConditions.visibilityOfElementLocated(newProjectTab));
		String classAttr = tab.getAttribute("class");
		return classAttr != null && classAttr.contains("active");
	}

	public int getDisplayedProjectCount() {
		String countText = wait.until(ExpectedConditions.visibilityOfElementLocated(newProjectCount)).getText()
				.replaceAll("[^0-9]", "");
		return countText.isEmpty() ? 0 : Integer.parseInt(countText);
	}

	public boolean doesHeadingReflectCityAndCount(String cityName) {
		String heading = wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading)).getText().toLowerCase(Locale.ENGLISH);
		return heading.contains(cityName.toLowerCase(Locale.ENGLISH)) && getDisplayedProjectCount() > 0;
	}

	public boolean openFirstProjectCard() {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(newProjectCardTitle));
		WebElement firstCard = driver.findElements(newProjectCardTitle).get(0);
		String parent = driver.getWindowHandle();
		firstCard.click();
		boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, parent);
		boolean navigated = switched && driver.getCurrentUrl().contains("propertydetails");
		if (switched) {
			driver.close();
			driver.switchTo().window(parent);
		}
		return navigated;
	}

	public boolean clickContactSellerCTA() {
		wait.until(ExpectedConditions.elementToBeClickable(contactSellerCTA)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(contactFormModal));
		boolean visible = driver.findElement(contactFormModal).isDisplayed();
		driver.findElement(By.xpath("//button[contains(@class,'close') or contains(@class,'dismiss') or contains(.,'Close')]")).click();
		return visible;
	}

	public boolean clickDownloadBrochureCTA() {
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(downloadBrochureCTA));
		String parent = driver.getWindowHandle();
		button.click();
		boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, parent);
		if (switched) {
			boolean loginPage = driver.getCurrentUrl().contains("login") || driver.getCurrentUrl().contains("brochure");
			driver.close();
			driver.switchTo().window(parent);
			return loginPage;
		}
		return false;
	}

	public boolean isMostPopularSectionVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(mostPopularSection)).isDisplayed();
	}

	public boolean openMostPopularProject() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(mostPopularCard)).click();
		String parent = driver.getWindowHandle();
		boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, parent);
		boolean navigated = switched;
		if (switched) {
			driver.close();
			driver.switchTo().window(parent);
		}
		return navigated;
	}

	public boolean isNewLaunchBannerVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(newLaunchBanner)).isDisplayed();
	}

	public boolean isExploreProjectsSectionVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(exploreProjectsSection)).isDisplayed();
	}

	public boolean selectExploreProjectsTab(String tabText) {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(exploreProjectsTabs));
		for (WebElement tab : driver.findElements(exploreProjectsTabs)) {
			if (tab.getText().equalsIgnoreCase(tabText)) {
				tab.click();
				wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(exploreProjectsCards));
				return !driver.findElements(exploreProjectsCards).isEmpty();
			}
		}
		return false;
	}

	public boolean isExploreProjectsByPossessionVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(explorePossessionSection)).isDisplayed();
	}
}