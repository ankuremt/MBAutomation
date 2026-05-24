package MsitePages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import utils.ScrollUtils;
import utils.WaitUtils;

public class MsiteCommercialFilterPage {

	private WebDriver driver;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	private String lastSelectedType;

	public MsiteCommercialFilterPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	// ===== LOCATORS =====
	private By filterContainer = By.xpath("//div[contains(@class,'filter__common__component__row')]");
	private By allCommercialCheckboxes = By.xpath("//input[@name='propCommercial']");
	private By commercialFilterTab = By
			.xpath("//div[contains(@class,'search-filter__tab__item active') and text()='Commercial']");
	private By propertyTypeSection = By
			.xpath("//div[contains(@class,'filter__common__component')]//div[text()='Property Type']");
	private By pentryTypeSection = By.xpath("//div[text()='Pantry/Cafeteria']");
	private By propertyTypeLabels = By.xpath("//input[@name='propCommercial']/following-sibling::label");
	private By viewPropertiesBtn = By.xpath("//div[contains(@class,'search-filter__btn')]");
	private By businessTypeSection = By.xpath("//div[text()='Business Type']");
	private By shopBusinessType = By.xpath("//span[contains(text(),'Shop')]");
	private By coveredAreaSection = By.xpath("//div[contains(text(),'Covered Area')]");
	private By coveredAreaMinDropdown = By.xpath("//div[@id='moreFilter_0']//div[contains(@class,'min')]//select");
	private By budgetSection = By.xpath("//div[text()='Budget']");
	private By budgetMaxDropdown = By.xpath("(//div[@class='filter-budget__fieldset__min-max max']//select)[1]");
	private By advanceFilter = By.xpath("//div[contains(text(),'Check Advance Filters')]");
	private By filterTab = By.xpath("//div[contains(@class,'search-filter__tab')]");
	private By rentToggleLabel = By.xpath("//label[@for='category_categoryR']");
	private By postedBySection = By.id("moreFilter_11");
	private By ownerCheckbox = By.xpath("//div[@id='moreFilter_11']//label[@for='inputListings_I']");
	private By agentCta = By.xpath("//label[text()='Agents']");
	private By dryCTA = By.xpath("//label[text()='Dry']");
	private By parkingSection = By.xpath("//div[text()='Parking']");
	private By twoplusParkingCTA = By.xpath("//label[@for='parkings_2']");
	private By possesionHeader = By.xpath("//div[text()='Possession Status']");
	private By underconstuction = By.xpath("//label[text()='Under Construction']");
	private By otherCommercial = By.xpath("//label[.//span[text()='Other Commercial']]");

	private By getLocality(String locality) {
		return By.xpath("//label[contains(text(),'" + locality + "')]");
	}

	private By commercialspace = By.xpath("//label[.//span[text()='Commercial Office Space']]");

	// ===== FILTER VALIDATIONS =====
	public boolean isCommercialFilterTabActive() {
		try {
			WebElement tab = wait.until(ExpectedConditions.visibilityOfElementLocated(commercialFilterTab));
			return tab.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String getSelectedPropertyType() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(filterContainer));
		List<WebElement> checkboxes = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(allCommercialCheckboxes));
		for (WebElement checkbox : checkboxes) {
			if (checkbox.isSelected()) {
				String id = checkbox.getAttribute("id");
				WebElement labelText = driver
						.findElement(By.xpath("//label[@for='" + id + "']//span[contains(@class,'__text')]"));
				return labelText.getText().trim();
			}
		}
		throw new RuntimeException("No commercial property type is selected in filter panel.");
	}

	// ===== TOGGLE ACTIONS =====
	public void selectRentToggle() {
		WebElement rent = wait.until(ExpectedConditions.visibilityOfElementLocated(rentToggleLabel));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", rent);
		wait.until(ExpectedConditions.elementToBeClickable(rent));
		try {
			rent.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", rent);
		}
	}

	public boolean isRentSelected() {
		WebElement rent = driver.findElement(By.id("category_categoryR"));
		return rent.isSelected();
	}

	// ===== PROPERTY TYPE ACTIONS =====
	public void scrollToPropertyTypeSection() {
		scrollUtils.scrollUntilVisible(propertyTypeSection);
	}

	public void scrollToPentrySection() {
		scrollUtils.scrollUntilVisible(pentryTypeSection);
	}

	public void selectAllPropertyTypes() {
		List<WebElement> labels = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(propertyTypeLabels));
		for (WebElement label : labels) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", label);
			label.click();
		}
	}

	// ===== BUSINESS TYPE SECTION =====
	public void scrollToBusinessTypeSection() {
		scrollUtils.scrollUntilVisible(businessTypeSection);
	}

	public boolean isBusinessTypeSectionVisible() {
		WebElement businessType = wait.until(ExpectedConditions.visibilityOfElementLocated(businessTypeSection));
		return businessType.isDisplayed();
	}

	public void selectShopShowroomBusinessType() {
		WaitUtils.waitForElementClickable(driver, shopBusinessType, 10);
		driver.findElement(shopBusinessType).click();
	}

	public void selectCommercialOfficeSpaceType() {
		WaitUtils.waitForElementClickable(driver, commercialspace, 10);
		driver.findElement(commercialspace).click();
	}
	public void selectOtherCommercialType() {
		WaitUtils.waitForElementClickable(driver, otherCommercial, 10);
		driver.findElement(otherCommercial).click();
	}
	public void clickAdvanceFilters() {
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(advanceFilter));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		try {
			element.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}

	public void selectBudgetMax(double maxPrice) {
		scrollToBudgetSection();

		String valueText = convertToBudgetText(maxPrice);

		WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(budgetMaxDropdown));

		Select select = new Select(dropdown);
		select.selectByVisibleText(valueText);
	}

	public void selectCoveredArea(String area) {
		scrollToBudgetSection();

		WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(coveredAreaMinDropdown));
		Select select = new Select(dropdown);
		select.selectByVisibleText(area);
	}

	private String convertToBudgetText(double price) {

		if (price >= 10000000) {
			double cr = price / 10000000;

			if (cr % 1 == 0) {
				return "₹ " + (int) cr + " Cr";
			} else {
				return "₹ " + cr + " Cr";
			}
		} else if (price >= 100000) {
			double lac = price / 100000;

			if (lac % 1 == 0) {
				return "₹ " + (int) lac + " Lac";
			} else {
				return "₹ " + lac + " Lac";
			}
		}

		return "₹ " + price;
	}

	public void scrollToCoveredArea() {
		scrollUtils.scrollUntilVisible(coveredAreaSection);
	}

	public void clickShowProperties() {
		WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(viewPropertiesBtn));
		// Scroll to the button
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
		wait.until(ExpectedConditions.elementToBeClickable(btn));
		try {
			btn.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
		}
	}

	public void scrollToBudgetSection() {
		scrollUtils.scrollUntilVisible(budgetSection);
	}

	public void scrollToAdvanceFilters() {
		scrollUtils.scrollUntilVisible(advanceFilter);
	}

	public void waitForFilterPage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(filterTab));
	}

	public void openSRPDirectFlow() {
		waitForFilterPage();
		clickShowProperties();
	}

	public void selectBusinessTypeFlow() {
		scrollToPropertyTypeSection();
		selectShopShowroomBusinessType();
		scrollToBusinessTypeSection();
	}

	public void captureSelectedPropertyType() {
		lastSelectedType = getSelectedPropertyType();
	}

	public String getStoredPropertyType() {
		return lastSelectedType;
	}

	public boolean verifyFilterPageOpen() {
		if (!isCommercialFilterTabActive())
			return false;
		return true;
	}

	public void scrollToPostedBySection() {
		scrollUtils.scrollUntilVisible(postedBySection);
	}

	public void selectOwnerOnly() {
		WebElement owner = wait.until(ExpectedConditions.elementToBeClickable(ownerCheckbox));
		if (!owner.isSelected()) {
			owner.click();
		}
	}

	public void selectAgent() {
		WebElement agent = wait.until(ExpectedConditions.elementToBeClickable(agentCta));
		if (!agent.isSelected()) {
			agent.click();
		}
	}

	public void selectLocality(String locality) {
		By localityXpath = getLocality(locality);
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(localityXpath));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
		el.click();
	}

	public void applyFilter() {
		scrollToAdvanceFilters();
		clickAdvanceFilters();
		scrollToCoveredArea();
	}

	public void coverAreaFilter() {
		scrollToAdvanceFilters();
		clickAdvanceFilters();
		scrollToCoveredArea();
	}

	public void selectDry() {
		WebElement dry = wait.until(ExpectedConditions.elementToBeClickable(dryCTA));
		if (!dry.isSelected()) {
			dry.click();
		}
	}

	public void scrollToParkingSection() {
		scrollUtils.scrollUntilVisible(parkingSection);
	}

	public void select2plus() {
		WebElement twoplus = wait.until(ExpectedConditions.elementToBeClickable(twoplusParkingCTA));
		if (!twoplus.isSelected()) {
			twoplus.click();
		}
	}

	public void verifyAminitiesFilter() {
		scrollToAdvanceFilters();
		clickAdvanceFilters();
		scrollToPentrySection();
		selectDry();
		scrollToParkingSection();
		select2plus();
	}

	public void scrollToPossesionSection() {
		scrollUtils.scrollUntilVisible(possesionHeader);
	}

	public void selectUnderconstruction() {
		WebElement twoplus = wait.until(ExpectedConditions.elementToBeClickable(underconstuction));
		if (!twoplus.isSelected()) {
			twoplus.click();
		}
	}
}