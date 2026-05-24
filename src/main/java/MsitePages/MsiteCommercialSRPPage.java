package MsitePages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MsiteCommercialSRPPage {

	WebDriver driver;
	WebDriverWait wait;
	private String lastSrpTitle;
	private ScrollUtils scrollUtils;

	public MsiteCommercialSRPPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	// ===== Locators =====
	private By firstPropertyCard = By.xpath("(//div[contains(@class,'mb-srp-m__card__container')])[1]");
	private By propertyPrice = By.xpath("(//div[contains(@class,'mb-srp-m__card__price')])[1]");
	private By propertyTitle = By.xpath("(//h2[contains(@class,'mb-srp-m__card--title')])[1]");
	private By srpTopHeading = By.xpath("//h1[contains(@class,'mb-srp-m__card__topHeading--headingRegular')]");
	private By propertyCards = By.xpath("//div[contains(@class,'mb-srp-m__card')]");
	private By contactCTA = By.xpath("(//span[contains(text(),'Contact Agent') or contains(text(),'Contact Owner')])[1]");
	private By getPhoneCTA = By.xpath("(//span[contains(@class,'mb-srp-m__action--btn') and contains(@class,'btn-white')])[1]");
	private By contactFormContainer = By.xpath("//div[contains(@class,'contact-form__content')]");
	private By wishlistIcon = By.xpath("(//div[contains(@class,'has-shortlist')]//span)[1]");
	private By wishlistLoginForm = By.xpath("//div[contains(@class,'mb-modal__box')]");
	private By srpHeading = By.xpath("//h1[contains(@class,'mb-srp-m__card__topHeading--headingRegular')]");
	private By srpTitles = By.xpath("//h2[contains(@class,'mb-srp-m__card--title')]");
	private By propertyCardLast = By.xpath("(//div[contains(@class,'mb-srp-m__card__container')])[35]");
	private By cabinsFilter = By.id("smarttopCabins");
	private By cabin2Plus = By.xpath("//label[@for='cabins_cabins2']");
	private By possesionValue = By.xpath("//div[contains(text(),'Possession')]");
	private By srpCards = By.xpath("//div[contains(@class,'mb-srp-m__card') and not(contains(@class,'has-package')) and .//div[contains(@class,'mb-srp-m__card__price')]]");
	private By applyFilter = By.xpath("(//div[contains(@class,'bottom-sticky-filter__btn-apply')])[1]");
	private By cabinValue = By.xpath(".//div[text()='Cabins']/following-sibling::div");
	private By parkingSelected = By.xpath("//div[@id='smarttopParking' and contains(@class,'has-selected')]");
	private By pantrySelected = By.xpath("//div[@id='smarttopPantry' and contains(@class,'has-selected')]");
	private By appliedFilters = By.xpath("//li[contains(@class,'mb-srp__nsr__result-show__list--item')]");
	private By allPropertyPrice = By.xpath(".//div[contains(@class,'mb-srp-m__card__price')][normalize-space()]");

	// ===== Property Details =====
	public String getPropertyTitle() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(propertyTitle)).getText().trim();
	}

	public String getPropertyPrice() {
		for (int i = 0; i < 3; i++) {
			try {
				return wait.until(ExpectedConditions.visibilityOfElementLocated(propertyPrice)).getText().trim();
			} catch (StaleElementReferenceException e) {
				System.out.println("Retrying due to stale element...");
			}
		}
		throw new RuntimeException("Failed due to stale element");
	}

	public void clickFirstProperty() {
		WebElement firstCard = wait.until(ExpectedConditions.elementToBeClickable(firstPropertyCard));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstCard);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstCard);
	}

	// ===== Price Handling =====
	public String getNormalizedSRPPrice() {
		String price = getPropertyPrice();
		return normalizePrice(price);
	}

	private String normalizePrice(String price) {
		if (price == null)
			return "";
		return price.replace("₹", "").replace(" ", "").replace(".0", "").trim().toLowerCase();
	}

	// ===== Page Validations =====
	public boolean isSRPPageLoaded(String city) throws InterruptedException {
		Thread.sleep(6000);
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(srpTopHeading));
		String headingText = heading.getText().toLowerCase();
		System.out.println("SRP Heading: " + headingText);
		return headingText.contains(city.toLowerCase()) && headingText.contains("commercial");
	}

	public boolean isPropertyListingVisible() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(propertyCards)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// ===== Contact Flow =====
	public void clickContactAgentCTA() {
		WebElement contactBtn = wait.until(ExpectedConditions.elementToBeClickable(contactCTA));
		contactBtn.click();
	}

	public void clickGetPhoneCTA() {
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(getPhoneCTA));
		btn.click();
	}

	public boolean isContactFormOpened() {
		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(contactFormContainer));
		return form.isDisplayed();
	}

	// ===== Wishlist Flow =====
	public void clickWishlistIcon() {
		WebElement icon = wait.until(ExpectedConditions.elementToBeClickable(wishlistIcon));
		icon.click();
	}

	public boolean isWishlistFormOpened() {
		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(wishlistLoginForm));
		return form.isDisplayed();
	}

	// ===== SRP Type Validation =====
	public boolean isRentSRPOpened() {
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(srpHeading));
		String text = heading.getText();
		return text.toLowerCase().contains("rent");
	}

	public boolean isBuySRPOpened() {
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(srpHeading));
		String text = heading.getText();
		return text.toLowerCase().contains("sale");
	}

	public void waitForSRPPage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(propertyCards));
	}

	public String[] getSrpTitleAndPrice() {
		String title = getPropertyTitle();
		String price = getNormalizedSRPPrice();
		return new String[] { title, price };
	}

	public void captureFirstPropertyTitle() {
		lastSrpTitle = getPropertyTitle();
	}

	public boolean isSameTitleAfterBack() {
		String titleAfterBack = getPropertyTitle();
		if (lastSrpTitle == null) {
			return false;
		}
		return lastSrpTitle.equals(titleAfterBack);
	}

	public String[] getSrpData() {
		String title = getPropertyTitle();
		String price = getNormalizedSRPPrice();
		return new String[] { title, price };
	}

	public boolean verifyBuySRPOpen() {
		if (!isBuySRPOpened())
			return false;
		return true;
	}

	public boolean isOfficeSRPOpened() {
		WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(propertyTitle));
		String text = heading.getText().toLowerCase();
		System.out.println("SRP Heading = " + text);
		return text.contains("office");
	}

	public boolean isOwnerCTAVisible() {
		WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(contactCTA));
		String text = btn.getText().toLowerCase();
		System.out.println("CTA = " + text);
		return text.contains("owner");
	}

	public boolean isAgentCTAVisible() {
		WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(contactCTA));
		String text = btn.getText().toLowerCase();
		System.out.println("CTA = " + text);
		return text.contains("agent");
	}

	public boolean isCityPresentInTitle(String city) throws InterruptedException {
		waitForSRPPage();
		Thread.sleep(4000);
		List<WebElement> titles = driver.findElements(srpTitles);

		for (WebElement el : titles) {
			String text = el.getText().toLowerCase();

			if (text.contains(city.toLowerCase())) {
				return true;
			}
		}

		return false;
	}

	public boolean srpLazyLoad() throws InterruptedException {
		Thread.sleep(5000);
		scrollUtils.scrollUntilVisible(propertyCardLast);
		WebElement f = wait.until(ExpectedConditions.visibilityOfElementLocated(propertyCardLast));
		return f.isDisplayed();
	}

	public void clickCabinsFilter() throws InterruptedException {
		Thread.sleep(4000);
		driver.findElement(cabinsFilter).click();
	}

	public void selectCabin2Plus() throws InterruptedException {
		driver.findElement(cabin2Plus).click();
		driver.findElement(applyFilter).click();
		Thread.sleep(4000);
	}

	public boolean verifyCabinGreaterThan2() {
		List<WebElement> cards = driver.findElements(srpCards);
		for (WebElement card : cards) {
			List<WebElement> cabinList = card.findElements(cabinValue);
			if (cabinList.size() > 0) {
				String text = cabinList.get(0).getText().trim();
				int cabin = Integer.parseInt(text);
				if (cabin < 2) {
					return false;
				}
			}
		}
		return true;
	}

	public boolean isPantrySelected() throws InterruptedException {
		Thread.sleep(4000);
		return driver.findElement(pantrySelected).isDisplayed();
	}

	public boolean isParkingSelected() {
		return driver.findElement(parkingSelected).isDisplayed();
	}

	public boolean verifyUnderConstruction() throws InterruptedException {
		Thread.sleep(4000);
		List<WebElement> cards = driver.findElements(srpCards);
		for (WebElement card : cards) {
			List<WebElement> possessionList = card.findElements(possesionValue);
			if (possessionList.size() > 0) {
				String text = possessionList.get(0).getText().toLowerCase().trim();
				// If Ready to Move found → fail
				if (text.contains("ready")) {
					return false;
				}
				if (text.contains("possession")) {
					continue;
				}
			}
		}
		return true;
	}

	public boolean verifyFiltersApplied(String filterName) {
		List<WebElement> filters = driver.findElements(appliedFilters);
		for (WebElement f : filters) {
			if (f.getText().contains(filterName)) {
				return true;
			}
		}
		return false;
	}

	public boolean verifyMultipleFiltersApplied() {
		List<WebElement> filters = driver.findElements(appliedFilters);
		boolean budget = false;
		boolean possession = false;
		for (WebElement f : filters) {
			String text = f.getText();
			if (text.contains("Cr"))
				budget = true;
			if (text.contains("Under"))
				possession = true;
		}
		return budget && possession;
	}

	public List<Double> getTop100Prices() {

		List<WebElement> priceList = driver.findElements(allPropertyPrice);
		List<Double> prices = new ArrayList<>();

		int count = Math.min(priceList.size(), 100);

		for (int i = 0; i < count; i++) {
			String text = priceList.get(i).getText().trim();

			// Skip invalid values
			if (text.isEmpty() || text.contains("Request"))
				continue;

			prices.add(convertPrice(text));
		}

		return prices;
	}

	public double convertPrice(String priceText) {
		priceText = priceText.replace("₹", "").trim();

		if (priceText.contains("Cr")) {
			return Double.parseDouble(priceText.replace("Cr", "").trim()) * 10000000;
		} else if (priceText.contains("Lac")) {
			return Double.parseDouble(priceText.replace("Lac", "").trim()) * 100000;
		}

		return 0;
	}

	public void scrollTillEnoughProperties(int expectedCount) throws InterruptedException {

		int previousCount = 0;

		for (int i = 0; i < 10; i++) { // max scroll attempts

			List<WebElement> cards = driver.findElements(srpCards);
			int currentCount = cards.size();

			if (currentCount >= expectedCount) {
				System.out.println("Loaded required properties: " + currentCount);
				break;
			}

			if (currentCount == previousCount) {
				System.out.println("No more properties loading");
				break;
			}

			previousCount = currentCount;

			((JavascriptExecutor) driver).executeScript("window.scrollBy(0,1500)");
			Thread.sleep(2000);
		}
	}

	public boolean verifyPriceInRange(double minPrice, double maxPrice) {

	    List<WebElement> cards = driver.findElements(srpCards);
	    boolean isValid = true;

	    for (int i = 0; i < cards.size(); i++) {

	        try {
	            WebElement card = cards.get(i);

	            // ✅ Check if THIS card is after Similar section
	            if (driver.findElements(By.xpath("//div[contains(@class,'mb-srp__nsr__similar-prop')]"))
	                      .size() > 0 &&
	                card.findElements(By.xpath(".//preceding::div[contains(@class,'mb-srp__nsr__similar-prop')]"))
	                      .size() > 0) {

	                System.out.println("Reached Similar Properties → stopping validation");
	                break;
	            }

	            List<WebElement> priceList = card.findElements(allPropertyPrice);

	            String text = "";

	            for (WebElement priceEl : priceList) {
	                text = priceEl.getText().trim();
	                if (!text.isEmpty() && text.matches(".*\\d.*")) {
	                    break;
	                }
	            }
	            if (text.isEmpty() || text.contains("Request") || text.equalsIgnoreCase("Call for Price")) {
	                continue;
	            }
	            double price = convertPrice(text);
	            System.out.println("Property " + (i + 1) + " Price: " + text);
	            if (price < minPrice || price > maxPrice) {
	                System.out.println("❌ OUT OF RANGE: " + text);
	                isValid = false;
	            }
	        } catch (StaleElementReferenceException e) {
	            i--;
	        }
	    }
	    return isValid;
	}
	public boolean verifyGetPhoneWhatsAppRedirection() {
	    String parent = driver.getWindowHandle();
	    // ✅ Wait for new tab to open
	    Set<String> allWindows = driver.getWindowHandles();
	    // 🔥 Wait until new tab appears
	    int attempts = 0;
	    while (allWindows.size() == 1 && attempts < 5) {
	        try {
	            Thread.sleep(1000);
	        } catch (InterruptedException e) {}
	        allWindows = driver.getWindowHandles();
	        attempts++;
	    }
	    // ❌ No new tab opened
	    if (allWindows.size() <= 1) {
	        return false;
	    }
	    // ✅ Switch to new tab
	    for (String win : allWindows) {
	        if (!win.equals(parent)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }
	    String url = driver.getCurrentUrl();
	    System.out.println("Redirected URL: " + url);
	    // ✅ Validate WhatsApp URL
	    boolean isValid = url.contains("api.whatsapp.com");
	    // 🔁 Switch back
	    driver.close();
	    driver.switchTo().window(parent);
	    return isValid;
	}
}
