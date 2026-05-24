package MsitePages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import oldutils.JavaScriptExecutorUtils;
import pages.srp.Mb_SRP;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class MobileSRP extends Mb_SRP {

	ScrollUtils scrollUtils = new ScrollUtils(driver, 8);

	// Mobile Locatorrs
	// private By searchIcon =
	// By.xpath("//span[@class='search-smart-filter__icon']");
	private By searchBar = By.xpath("//div[@class='mb-search__title'][normalize-space()='Search By City']");
	private By clearText = By.xpath("//div[@class='auto-suggest__tag-text']");
	private By close = By.xpath("//div[@class='auto-suggest__tag-close']");
	private By inputSearch = By.xpath("//input[@placeholder='Enter City, Locality, Project']");
	private By autoSuggest = By
			.xpath("//div[contains(@class,'auto-suggest__drop-down__item') and not(contains(@class,'title-heading'))]");
	private By doneButton = By.xpath("//div[@class='search-filter__done']");
	// private By viewResultButton = By.xpath("//div[@class='search-filter__btn']");
	private By pdpText=By.xpath("//h1[@class='pdp__name']");
	private By checkAdvanceFilterButton = By.xpath("//div[@class='advanced-filter-cta']");
	private By resetButton = By.xpath("//div[@class='search-filter__head__reset']");
	private By filterCount = By.xpath("//div[contains(@class,'search-filter__head__title')]/span");
	private By searchCount = By.xpath("//div[contains(text(),' results |')]");
	private By LocalityOption = By.xpath("(//*[@class=\"recent-proj-loc__wrap__item\"])[1]");
	private By budgetSection = By.xpath("//div[text()='Budget']");
	private By bhkBottomTray = By.xpath("//div[@class='smart-filter-bottom__item bottom-bhk']");
	private By budgetBottomTray = By.xpath("//div[contains(@class,'bottom-budget')]//span[contains(@class,'animation-tick')]");

	private By budgetApply = By.xpath("//div[@class='mb-srp__action--btn bottom-sticky-filter__btn-apply']");
	private By bhkBottom2 = By.xpath("(//label[normalize-space()='2 BHK'])[1]");
	private By bhkBottom3 = By.xpath("(//label[normalize-space()='3 BHK'])[1]");
	private By ApplyBhk = By.xpath("(//div[@class='mb-srp__action--btn bottom-sticky-filter__btn-apply'])[1]");
	private By searchIcon = By.xpath("//span[@class='search-smart-filter__icon']");
	private By viewResultButton = By.xpath("//div[@class='search-filter__btn']");
	private By mobileBHK_filter = By.xpath("//div[@class='title-ellipsis'][normalize-space()='BHK']");
	private By mobileoneBHk = By.xpath("//label[normalize-space()='1 BHK']");
	private By mobiletwoBHk = By.xpath("//label[normalize-space()='2 BHK']");
	private By mobilethreeBHk = By.xpath("//label[normalize-space()='3 BHK']");
	private By mobilefourBHk = By.xpath("//label[normalize-space()='4 BHK']");
	private By postedBy = By.xpath("//div[normalize-space()='Posted By']");
	private By ownerTag = By.xpath("//label[normalize-space()='Owners']");
	private By agentTag = By.xpath("//label[normalize-space()='Agents']");
	private By builderTag = By.xpath("//label[normalize-space()='Builders']");
	private By advanceFilter = By.xpath("//div[@class='advanced-filter-cta']");
	private By mobilecontactCTARed = By.xpath("//div[contains(@id,'cardid')]//span[contains(@class,'mb-srp-m__action--btn') and contains(normalize-space(),'Contact')]");
	private By filterContainer = By.cssSelector(".search-filter__wrap");
	private By sortFilter = By.xpath("//div[@class='smart-filter-bottom__item bottom-sort-filter']");
	private By sortFilterByRecent = By.xpath("//label[normalize-space()='Most Recent']");
	private By postedTodayText = By.xpath("(//div[contains(text(),'Posted:')])[2]");
	private By sortFilterByLowtoHigh = By.xpath("//label[normalize-space()='Price - Low to High']");
	private By sortFilterByHightoLow = By.xpath("//label[normalize-space()='Price - High to Low']");
	private By topFilterOwner = By.xpath("//div[@id='smarttopOwner']");
	private By topFilterMagichomes = By.xpath("//div[@id='newProjects']");
	private By topFilterVerifiesproperties= By.xpath("//div[@id='smarttopVerifiedProperties']");
	private By topFilterreadyToMove= By.xpath("//div[@id='smarttopPossessionStatus']");
	private By topFilternew= By.xpath("//div[@id='smarttopSaleTypeNew']");
	private By topFilterResale= By.xpath("//div[@id='smarttopSaleTypeResale']");
	private By topFilterMostRecent= By.xpath("//div[@id='smartsmartSortBy']");
	private By topFilterFurnished = By.xpath("//div[@id='smarttopFurnish']");
	private By topFilterBachelors = By.xpath("//div[@id='smarttopBachelors']");
	private By topFilterwithphotos = By.xpath("//div[@id='smarttopImageVideo']");
	private By newHomesText= By.xpath("//div[@class='mghome__newprojs__title__txt']");
	private By topFilterdownarrow= By.xpath("(//span[contains(@class,'mb-srp-m__card--desc--readmore')])[1]");
	private By topFilterAssertiontext= By.xpath("//div[contains(@class,'mb-srp-m__card--desc')]//span[contains(@class,'mb-srp-m__card__otrInfo__usp--tag') and starts-with(normalize-space(),'Transaction :')]");
	private By topFilterCoverdArea= By.xpath("//div[@id='smarttopAreaUnit']");
	private By topFilterCoverdAreaApplybutton= By.xpath("//div[contains(@class,'mb-srp__action--btn bottom-sticky-filter__btn-apply')]");
	private By whiteCTA= By.xpath("(//span[contains(@class,'mb-srp-m__action--btn medium btn-white')][normalize-space()='Get Phone No.'])[1]");
	private By whatsAppClick= By.xpath("//div[contains(@class,'contact-continue-whatsapp__btn')]");
	private By bottomNewProject= By.xpath("//div[@class='smart-filter-bottom__item bottom-newprjs-filter']");
	private By GetAppCTA= By.xpath("//div[@class='mb-getapp--action']");
	private By openAppCTA= By.xpath("//a[normalize-space()='Open App']");
	private By homeInteriorBanner= By.xpath("//img[contains(@class,'customLazy srp-m__inpromban--image_imgsrc')]");
	private By nearByElements= By.xpath("//span[contains(@class, 'mb-srp-m__card__nearby__tag--item')]");
	private By propertyCard= By.xpath("(//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp-m__card__head')])[2]");
	private By justOutTag= By.xpath("(//div[contains(text(),'Just Out')])[1]");
			//("//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp-m__card__tags--viewed')][normalize-space()='Just Out']");
	private By ViewedTag= By.xpath("(//div[contains(text(),'Viewed')])[1]");
			//("//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp-m__card__tags--posted')][normalize-space()='Viewed']");
	private By projectlinkfromSRP= By.xpath("(//span[@class='mb-srp-m__card__society--name'])[2]");
	private By srpPropertyPrice= By.xpath("(//div[contains(@class,'mb-srp-m__card__head')])[4]");
	private By ldpPropertyPrice= By.xpath("(//div[contains(@class,'ldp-m__dtl__price')])[1]");
	public By viewALlLinkmagichomes= By.xpath("//div[@class='mb-srp-m__newprjs__ctasec']");
	private By sponseredCard= By.xpath("(//div[contains(@class,'mb-srp-m__card__head')])[9]");
	private By rentTab= By.xpath("//div[normalize-space()='Rent']");
	private By buyTab= By.xpath("//div[normalize-space()='Buy']");
	private By srpHeading= By.xpath("//h1[@class='mb-srp-m__card__topHeading--headingRegular']");
	private By shareIcon= By.xpath("(//span[contains(@class,'mb-srp-m__card__share')])[2]");
	private By shareIcon2= By.xpath("//a[normalize-space()='Share']");
	private By copyLinkBtn= By.xpath("//div[@class='mb-dialog__box']//div[contains(@class,'flex-row--value')]");
	private By homeLoanCTA= By.xpath("//a[normalize-space()='Check Home Loan Eligibility']");
	private By flotingFilterBHK= By.xpath("//label[normalize-space()='2 BHK']");
	private By postPropertyCTA= By.xpath("//a[@class='mb-header__pp-link']");
	private By similarCardWidget= By.xpath("//div[normalize-space()='Showing Similar Properties']");
	private By cardLocator = By.xpath("//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp-m__card__head')]");
	private By projectCard = By.xpath("(//div[@class='mb-srp-m__newprjs__prjimg'])[1]");
	private By sharedRoom = By.xpath("//span[@class='filter-mobile-property-item__label__icon type-shared-room']");
			
	public MobileSRP(WebDriver driver) {		
		super(driver);
		ScrollUtils scrollUtils = new ScrollUtils(driver, 8);		
	}

	// ===============================
	// MOBILE LOCATOR OVERRIDES
	// ===============================

	@Override
	protected By getContactRedCTA() {
		return By.xpath("(//span[contains(@class,'mb-srp-m__action--btn medium btn-white')][normalize-space()='Get Phone No.'])[1]");
		//(//span[@class='mb-srp-m__action--btn medium btn-red'][normalize-space()='Contact Agent'])[1]
	}

	@Override
	protected By getContactWhiteCTA() {
		return By.xpath("(//span[contains(@class,'mb-srp-m__action--btn medium btn-white')][normalize-space()='Get Phone No.'])[1]");
	}

	 @Override
	    protected By contactCTA() {
	        return By.xpath("//span[contains(@class,'mb-srp-m__action--btn') and contains(text(),'Contact')]");
	    }
	 
	 @Override
		protected By getShortlistIcon() {
		return By.xpath("//div[starts-with(@id,'cardid')]//span[contains(@class,'mb-srp-m__card__sort--icon')]");
		}
		
	 
	@Override
	protected By getSortDropdown() {
		return By.xpath("//div[@class='mb-srp__tabs__sortby--title']");
	}

	@Override
	protected By getSortLowToHigh() {
		return By.xpath("//li[normalize-space()='Price - Low to High']");
	}

	@Override
	protected By getSortHighToLow() {
		return By.xpath("//li[normalize-space()='Price - High to Low']");
	}

	@Override
	protected By getPropertyCard() {
		return By.xpath("//div[contains(@class,'mb-srp__card')]");
	}

	@Override
	protected By getShareIcon() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getMoreFiltersTab() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getViewPropertiesCTA() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getProjectNameLink() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getLoanEligibilityCTA() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getViewMoreDropdown() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getPropertyTitle() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected By getBreadcrumb() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public By getpropertypelocatorflat() {
		// TODO Auto-generated method stub
		return By.xpath("//span[@class='filter-mobile-property-item__label__icon type-flat']");
	}

	@Override
	public By getpropertypelocatorVilla() {
		// TODO Auto-generated method stub
		return By.xpath("//span[@class='filter-mobile-property-item__label__icon type-house-villa']");
	}

	@Override
	public By getpropertypelocatorPlot() {
		// TODO Auto-generated method stub
		return By.xpath("//span[normalize-space()='Plot/Land']");
	}

	// ========================Mobile Methods ================================
	
	// Compact robust click helper: keeps original behavior (wait -> click -> JS fallback)
	// searchIconClickWithRetry remains as a convenience wrapper using defaults.
	public void searchIconClickWithRetry() throws InterruptedException {
		// keep backward-compatible behavior: 3 attempts, 10s wait
		clickWithRetry(searchIcon, 3, 10);
	}

	// Generic, compact click-with-retry. Retries on any exception, logs the cause and
	// falls back to JS click when native click fails.
	private boolean clickWithRetry(By locator, int maxRetries, int waitSeconds) throws InterruptedException {
		Exception lastEx = null;
		for (int attempt = 1; attempt <= maxRetries; attempt++) {
			try {
				WaitUtils.waitForElementClickable(driver, locator, waitSeconds);
				WebElement el = driver.findElement(locator);

				try {
					el.click();
				} catch (Exception nativeClickEx) {
					// try JS click as fallback
					try {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
					} catch (Exception jsEx) {
						// record and rethrow to be handled by outer catch
						lastEx = jsEx;
						throw jsEx;
					}
				}

				// success
				return true;

			} catch (Exception e) {
				lastEx = e;
				System.out.println("Attempt " + attempt + " failed to click " + locator + " due to: "
						+ e.getClass().getSimpleName() + " - " + e.getMessage());
				Thread.sleep(1000);
			}
		}

		throw new RuntimeException("Unable to click element " + locator + " after " + maxRetries + " attempts", lastEx);
	}

					
	// ✅ Apply Filter Posted By
	public void mobilebhkFilter(String type) throws InterruptedException {
		searchIconClickWithRetry();

		By filterBhk;

		String normalizedType = type.toLowerCase().trim();

		if (normalizedType.contains("1")) {
			filterBhk = mobileoneBHk;
		} else if (normalizedType.contains("2")) {
			filterBhk = mobiletwoBHk;
		} else if (normalizedType.contains("3")) {
			filterBhk = mobilethreeBHk;
		} else if (normalizedType.contains("4")) {
			filterBhk = mobilefourBHk;
		} else {
			throw new IllegalArgumentException("Invalid filter type: " + type);
		}

		WaitUtils.waitForElementClickable(driver, filterBhk, 10);
		driver.findElement(filterBhk).click();

		WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		driver.findElement(viewResultButton).click();
		Thread.sleep(3000);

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

	public void SearchSRPPages() throws Exception {
		searchIconClickWithRetry();

	}
	
	public void clickViewResultButton() throws Exception {
		 WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		  driver.findElement(viewResultButton).click();
		  Thread.sleep(2000);

	}

	public void srpSearchOnMsite(String searchText) throws InterruptedException {

		int maxRetries = 3;
		int attempt = 0;
		boolean isSelected = false;

		// Use ultraSafeClick to avoid click intercepted issues on the search icon
		TestUtil.ultraSafeClick(searchIcon, driver);

		while (attempt < maxRetries && !isSelected) {
			try {
				attempt++;

				TestUtil.waitForPageToLoad(driver);

				Thread.sleep(2000);
				// clearText / close sometimes are obscured — use ultraSafeClick which has fallbacks
				try {
					TestUtil.ultraSafeClick(clearText, driver);
				} catch (Exception e) {
					// ignore and continue
				}
				try {
					TestUtil.ultraSafeClick(close, driver);
				} catch (Exception e) {
					// ignore and continue
				}

				driver.findElement(inputSearch).clear();
				driver.findElement(inputSearch).sendKeys(searchText);

				Thread.sleep(2000);

				List<WebElement> options = driver.findElements(autoSuggest);

				for (WebElement option : options) {
					if (option.getText().trim().equalsIgnoreCase(searchText)) {
						try {
							option.click();
						} catch (ElementClickInterceptedException e) {
							// fallback to JS click when element is intercepted
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
						}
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
			if (!isSelected) {
				throw new RuntimeException("Not able to select after " + maxRetries + " attempts");
			}

			Thread.sleep(2000);
			// Use ultra safe click for done and view result buttons as well
			try {
				TestUtil.ultraSafeClick(doneButton, driver);
			} catch (Exception e) {
				// fallback to JS
				WebElement el = driver.findElement(doneButton);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
			}
			Thread.sleep(1000);
			try {
				clickViewResultButton();
			} catch (Exception e) {
				// convert checked exception to runtime to keep overridden signature compatible
				throw new RuntimeException("Failed to click view results", e);
			}

			try {
			Integer resultsCount = getSearchCountWithRetry();
			System.out.println("Total results: " + resultsCount);
			}
			catch(Exception e )
			{
				
				System.out.println("pdp text");
			}
		}

	}

	public String pdptext()
	{
		String pdptext=driver.findElement(pdpText).getText();
		return pdptext;
		
	}
	
	private WebElement findElement(By pdpText2) {
		// TODO Auto-generated method stub
		return null;
	}

	// Generic BHK Filter
	public void applyBHKBottomFilter() throws InterruptedException {
		int maxRetries = 3;
		int attempt = 0;
		boolean isSelected = false;

		JavascriptExecutor js = (JavascriptExecutor) driver;
		while (attempt < maxRetries && !isSelected) {
			try {
				attempt++;
				WaitUtils.waitForElementVisible(driver, bhkBottomTray, 10);
				driver.findElement(bhkBottomTray).click();

				WaitUtils.waitForElementVisible(driver, bhkBottom2, 10);
				WebElement element = driver.findElement(bhkBottom2);
				// 5️ Click suggestion using JS (critical for server)
				js.executeScript("arguments[0].click();", element);

				WaitUtils.waitForElementVisible(driver, bhkBottom3, 10);
				WebElement element2 = driver.findElement(bhkBottom3);
				// 5️ Click suggestion using JS (critical for server)
				js.executeScript("arguments[0].click();", element2);

				WaitUtils.waitForElementVisible(driver, ApplyBhk, 10);
				driver.findElement(ApplyBhk).click();
				Thread.sleep(2000);

			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element on attempt " + attempt);
				Thread.sleep(1000);

			}
		}
	}

	public  void mobileBottomBudgetFilter(String minValue, String maxValue)throws Exception
	{
		int maxRetries = 3;
		int attempt = 0;
		boolean isSelected = false;

		JavascriptExecutor js = (JavascriptExecutor) driver;
		while (attempt < maxRetries && !isSelected) {
			try {
				attempt++;
				WaitUtils.waitForElementVisible(driver, budgetBottomTray, 10);
				driver.findElement(budgetBottomTray).click();

			//	JavascriptExecutor js = (JavascriptExecutor) driver;
				// 4️ Wait for first suggestion to be present & visible
				WaitUtils.waitForElementVisible(driver, budgetSection, 10);
				WebElement element = driver.findElement(budgetSection);
				// 5️ Click suggestion using JS (critical for server)
				js.executeScript("arguments[0].click();", element);
				// Dropdowns
				WebElement minDropdown = WaitUtils.explicit_wait(driver,
						By.xpath("(//div[@class='filter-budget__fieldset__min-max min']//select)[1]"));

				WebElement maxDropdown = WaitUtils.explicit_wait(driver,
						By.xpath("(//div[@class='filter-budget__fieldset__min-max max']//select)[1]"));
				// Select select = new Select(dropdown);
				new Select(minDropdown).selectByVisibleText(minValue);
				new Select(maxDropdown).selectByVisibleText(maxValue);
				WaitUtils.waitForElementVisible(driver, budgetApply, 10);
				driver.findElement(budgetApply).click();
				Thread.sleep(2000);
				
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element on attempt " + attempt);
				Thread.sleep(1000);

			}
		}
		
	}
	
	public void mobileLocalityFilter(String searchtext) throws InterruptedException {
		searchIconClickWithRetry();

		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		// driver.findElement(clearText).click();
		// driver.findElement(close).click();

		// driver.findElement(inputSearch).clear();

		driver.findElement(clearText).click();
		driver.findElement(close).click();
		Thread.sleep(2000);
		driver.findElement(inputSearch).clear();
		Thread.sleep(2000);
		driver.findElement(inputSearch).sendKeys(searchtext);
		Thread.sleep(2000);

		List<WebElement> options = driver.findElements(autoSuggest);

		for (WebElement option : options) {
			if (option.getText().trim().equalsIgnoreCase(searchtext)) {
				option.click();
				// isSelected = true;
				break;
			}
		}		
		WaitUtils.waitForElementVisible(driver, doneButton, 10);
		driver.findElement(doneButton).click();
		driver.findElement(clearText).click();
		WaitUtils.waitForElementVisible(driver, LocalityOption, 10);
		driver.findElement(LocalityOption).click();
		WaitUtils.waitForElementVisible(driver, doneButton, 10);
		driver.findElement(doneButton).click();
		WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		driver.findElement(viewResultButton).click();

		Integer resultsCount = getSearchCountWithRetry();
		System.out.println("Total results: " + resultsCount);

	}

	// Generic Budget Filter
	public void mobileBudgetFilter(String minValue, String maxValue) throws InterruptedException {

		Thread.sleep(2000);
		TestUtil.ultraSafeClick(searchIcon, driver);
		//WaitUtils.waitForElementVisible(driver, searchIcon, 10);
		//driver.findElement(searchIcon).click();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		// 4️ Wait for first suggestion to be present & visible
		WaitUtils.waitForElementVisible(driver, budgetSection, 10);
		WebElement element = driver.findElement(budgetSection);
		// 5️ Click suggestion using JS (critical for server)
		js.executeScript("arguments[0].click();", element);
		// Dropdowns
		WebElement minDropdown = WaitUtils.explicit_wait(driver,
				By.xpath("(//div[@class='filter-budget__fieldset__min-max min']//select)[1]"));

		WebElement maxDropdown = WaitUtils.explicit_wait(driver,
				By.xpath("(//div[@class='filter-budget__fieldset__min-max max']//select)[1]"));
		// Select select = new Select(dropdown);
		new Select(minDropdown).selectByVisibleText(minValue);
		new Select(maxDropdown).selectByVisibleText(maxValue);
		WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		//driver.findElement(viewResultButton).click();

		//Integer resultsCount = getSearchCountWithRetry();
		//System.out.println("Total results: " + resultsCount);

	}
		

	// Mobile property type
	public void mobilepropertytypeFlat() throws Exception {
		searchIconClickWithRetry();
		WaitUtils.waitForElementVisible(driver, getpropertypelocatorVilla(), 10);
		driver.findElement(getpropertypelocatorVilla()).click();
		Thread.sleep(2000);
		clickViewResultButton();

	}

	public void mobilepropertytypeVilla() throws Exception {
		searchIconClickWithRetry();
		WaitUtils.waitForElementVisible(driver, getpropertypelocatorflat(), 10);
		driver.findElement(getpropertypelocatorflat()).click();
		Thread.sleep(2000);
		clickViewResultButton();

	}

	public void mobilepropertytypePlot() throws Exception {
		searchIconClickWithRetry();
		WaitUtils.waitForElementVisible(driver, getpropertypelocatorflat(), 10);
		driver.findElement(getpropertypelocatorflat()).click();
		WaitUtils.waitForElementVisible(driver, getpropertypelocatorVilla(), 10);
		driver.findElement(getpropertypelocatorVilla()).click();
		WaitUtils.waitForElementVisible(driver, sharedRoom, 10);
		driver.findElement(sharedRoom).click();
		Thread.sleep(2000);
		clickViewResultButton();

	}

	public void mobilepropertytypeAll() throws Exception {
		searchIconClickWithRetry();
		WaitUtils.waitForElementVisible(driver, getpropertypelocatorPlot(), 10);
		driver.findElement(getpropertypelocatorPlot()).click();
		/*
		 * WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		 * driver.findElement(viewResultButton).click();
		 * 
		 * Thread.sleep(2000);
		 */
		clickViewResultButton();
	}

	// ✅ Posted by: Generic Filter (Owner / Agent / Builder)
	public void mobilefilterPostedBy(String type) throws Exception {
		scrollToAdvanceFiltersAndclick();


		By filterLocator = null;
		switch (type.toLowerCase()) {
		case "owner":
			filterLocator = ownerTag;
			break;
		case "agent":
			filterLocator = agentTag;
			break;
		case "builder":
			filterLocator = builderTag;
			break;
		default:
			throw new IllegalArgumentException("Invalid filter type: " + type);
		}
		// WaitUtils.waitForElementClickable(driver, filterLocator, 10);


		WebElement propertytype = driver.findElement(filterLocator);

		((JavascriptExecutor) driver)
		.executeScript("arguments[0].scrollIntoView({block:'center'});", propertytype);

		((JavascriptExecutor) driver) .executeScript("arguments[0].click();",
				propertytype);

		//  driver.findElement(filterLocator).click();
		clickViewResultButton();		 
	}	

	// lazy loading
	// ✅ Contact CTA Validation (returns list of CTA texts), Used in postedby
	// -checking all SRP cards for Owner, Agent and Builder CTA's
	public List<String> mobileGetContactCTATexts() throws Exception {
		JavaScriptExecutorUtils.scrollbottom(driver);
		WaitUtils.waitForElementVisible(driver, mobilecontactCTARed, 10);

		List<WebElement> ctas = driver.findElements(mobilecontactCTARed);
		List<String> ctaTexts = new ArrayList<>();

		for (WebElement btn : ctas) {
			String text = btn.getText().trim();
			System.out.println("CTA Button: " + text);
			ctaTexts.add(text);
		}

		return ctaTexts;
	}

	
	public void scrollInsideFilter(By containerLocator, By elementLocator) {

		WebElement container = driver.findElement(containerLocator);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (int i = 0; i < 10; i++) {

			if (driver.findElements(elementLocator).size() > 0) {
				WebElement el = driver.findElement(elementLocator);
				js.executeScript("arguments[0].scrollIntoView(true);", el);
				return;
			}

			js.executeScript("arguments[0].scrollTop += 400", container);

			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
			}
		}

		throw new NoSuchElementException("Element not found in filter scroll");
	}

	public void scrollToAdvanceFiltersAndclick() {
		WaitUtils.waitForElementVisible(driver, advanceFilter, 10);
		WebElement element = driver.findElement(advanceFilter);
		((JavascriptExecutor) driver)
		.executeScript("arguments[0].scrollIntoView({block:'center'});", element);		
		WaitUtils.waitForElementClickable(driver, advanceFilter, 10);
		try {
			element.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}

	@Override
	public void isMostRecentSortIconVisible() throws Exception 
	{ 
		Thread.sleep(3000);
		WaitUtils.waitForElementVisible(driver, sortFilter, 10);
		TestUtil.ultraSafeClick(sortFilter, driver);
		
		Thread.sleep(3000);
	//	WaitUtils.waitForElementVisible(driver, sortFilter, 10);
		//driver.findElement(sortFilter).click();
	
	  WebElement element = driver.findElement(sortFilterByRecent);
	  ((JavascriptExecutor) driver)
	  .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	  try { element.click(); } catch (Exception e) { ((JavascriptExecutor)
	  driver).executeScript("arguments[0].click();", element); }
	  
	  clickViewResultButton();
	  
	}
	
	@Override
	public boolean mostRecent() throws InterruptedException 
	{
	  Thread.sleep(3000);
	  WaitUtils.waitForElementVisible(driver, postedTodayText, 10);
	  String postedtext=driver.findElement(postedTodayText).getText();
	  System.out.println("the posted text is  "+ postedtext);
	  return postedtext.contains("Today");
	 
	}
	
	@Override
	public void isLowToHighSortIconVisible() throws Exception 
	{ 
		Thread.sleep(3000);
		WaitUtils.waitForElementVisible(driver, sortFilter, 10);
		TestUtil.ultraSafeClick(sortFilter, driver);
		
		Thread.sleep(3000);
	//	WaitUtils.waitForElementVisible(driver, sortFilter, 10);
		//driver.findElement(sortFilter).click();
	
	  WebElement element = driver.findElement(sortFilterByLowtoHigh);
	  ((JavascriptExecutor) driver)
	  .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	  try { element.click(); } catch (Exception e) { ((JavascriptExecutor)
	  driver).executeScript("arguments[0].click();", element); }
	  
	  clickViewResultButton();
	 
	}

	@Override
	public void isHighToLowSortIconVisible() throws Exception 
	{ 
		Thread.sleep(3000);
		WaitUtils.waitForElementVisible(driver, sortFilter, 10);
		TestUtil.ultraSafeClick(sortFilter, driver);
		
		Thread.sleep(3000);
	//	WaitUtils.waitForElementVisible(driver, sortFilter, 10);
		//driver.findElement(sortFilter).click();
	
	  WebElement element = driver.findElement(sortFilterByHightoLow);
	  ((JavascriptExecutor) driver)
	  .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	  try { element.click(); } catch (Exception e) { ((JavascriptExecutor)
	  driver).executeScript("arguments[0].click();", element); }
	  
	  clickViewResultButton();
	}
	
	@Override
	public void topFilter(String topfiltertype) throws Exception {

	    By filterLocator;

	    switch (topfiltertype.toLowerCase()) {
	        case "owner":
	            filterLocator = topFilterOwner;
	            break;
	        case "magichomes":
	            filterLocator = topFilterMagichomes;
	            break;
	        case "verifiedproperties":
	            filterLocator = topFilterVerifiesproperties;
	            break;
	        case "readytomove":
	            filterLocator = topFilterreadyToMove;
	            break;
	        case "newproperties":
	            filterLocator = topFilternew;
	            break;
	        case "resale":
	            filterLocator = topFilterResale;
	            break;
	        case  "most recent":
	            filterLocator = topFilterMostRecent;
	            break;
	        case  "furnished":
	            filterLocator = topFilterFurnished;
	            break;
	        case  "bachelors":
	            filterLocator = topFilterBachelors;
	            break;
	        case  "withphotos":
	            filterLocator = topFilterwithphotos;
	            break;
	        default:
	            throw new IllegalArgumentException("Invalid filter type: " + topfiltertype);
	    }

	    // ✅ Now locator is guaranteed non-null
	    WaitUtils.waitForElementVisible(driver, filterLocator, 10);

	    WebElement element = driver.findElement(filterLocator);

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].click();", element);
	    Thread.sleep(3000);
	}
	
	@Override
	public boolean magicHomesAssertion() throws Exception
	{ 	Thread.sleep(4000);
		String text = driver.findElement(newHomesText).getText();
		System.out.println("The text is  "+ text);
		return text.contains("Projects");
	}
	
	@Override
	public String topFilterSRPAssertion() throws Exception
	{ 	Thread.sleep(4000);
	// ✅ Now locator is guaranteed non-null
    WaitUtils.waitForElementVisible(driver, topFilterdownarrow, 10);

    WebElement element = driver.findElement(topFilterdownarrow);

    ((JavascriptExecutor) driver)
        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

    ((JavascriptExecutor) driver)
        .executeScript("arguments[0].click();", element);
    WaitUtils.waitForElementVisible(driver, topFilterAssertiontext, 10);

    String text = driver.findElement(topFilterAssertiontext).getText(); 
  //  Thread.sleep(3000);
		System.out.println("The Transaction text  "+text);
		return text;
	}

	@Override
	// Generic Budget Filter
	public void mobileCoveredAreaTopFilter(String minValue, String maxValue) {

		  // ✅ Now locator is guaranteed non-null
	    WaitUtils.waitForElementVisible(driver, topFilterCoverdArea, 10);

	    WebElement element = driver.findElement(topFilterCoverdArea);

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].click();", element);

		/*
		 * JavascriptExecutor js = (JavascriptExecutor) driver; // 4️ Wait for first
		 * suggestion to be present & visible WaitUtils.waitForElementVisible(driver,
		 * budgetSection, 10); WebElement element1 = driver.findElement(budgetSection);
		 * // 5️ Click suggestion using JS (critical for server)
		 * js.executeScript("arguments[0].click();", element1);
		 */
		// Dropdowns
		WebElement minDropdown = WaitUtils.explicit_wait(driver,
				By.xpath("(//div[@class='filter-budget__fieldset__min-max min']//select)[1]"));
		WebElement maxDropdown = WaitUtils.explicit_wait(driver,
				By.xpath("(//div[@class='filter-budget__fieldset__min-max max']//select)[1]"));
		// Select select = new Select(dropdown);
		new Select(minDropdown).selectByVisibleText(minValue);
		new Select(maxDropdown).selectByVisibleText(maxValue);
		WaitUtils.waitForElementVisible(driver, topFilterCoverdAreaApplybutton, 10);
		//driver.findElement(viewResultButton).click();

		//Integer resultsCount = getSearchCountWithRetry();
		//System.out.println("Total results: " + resultsCount);

	}

	@Override
	public boolean isRedCTAVisible() throws Exception {

		Thread.sleep(3000);
		WaitUtils.waitForElementVisible(driver, getContactRedCTA(), 10);
		driver.findElement(getContactRedCTA()).click();
		WaitUtils.waitForElementVisible(driver, whatsAppClick, 10);
		driver.findElement(whatsAppClick).click();
	//	TabSwitch.tabswitchchild();	   
		Thread.sleep(2000);
		newWindowSwitch();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl().contains("api.whatsapp.com");

	}

	@Override
	public boolean isWhiteCTAVisible() throws Exception {
		Thread.sleep(3000);
		WaitUtils.waitForElementVisible(driver, whiteCTA, 10);
		driver.findElement(whiteCTA).click();
		WaitUtils.waitForElementVisible(driver, whatsAppClick, 10);
		driver.findElement(whatsAppClick).click();
		TabSwitch.tabswitchchild();	
		Thread.sleep(2000);
		newWindowSwitch();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl().contains("api.whatsapp.com");
	}


	public void newWindowSwitch() 
	{		String parentWindow = driver.getWindowHandle();
	// 3. Wait for new window to appear
	new WebDriverWait(driver, Duration.ofSeconds(10))
	        .until(driver -> driver.getWindowHandles().size() > 1);

	// 4. Switch to new window
	for (String window : driver.getWindowHandles()) {
	    if (!window.equals(parentWindow)) {
	        driver.switchTo().window(window);
	        break;
	    }
	}
		
	}

	// Generic Budget Filter
	public void clickBottomTrayNewProject() throws InterruptedException {
		int maxRetries = 3;
		int attempt = 0;
		boolean isSelected = false;

		while (attempt < maxRetries && !isSelected) {
			   try {attempt++;
		            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
		                    .until(ExpectedConditions.elementToBeClickable(bottomNewProject));

		            // Scroll into view (VERY IMPORTANT for bottom tray)
		            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

		            element.click();
		            return;				
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element on attempt " + attempt);
				Thread.sleep(1000);

			}
		}
	}
	

	public  boolean isOpenAppCTAVisible() throws Exception
	{
		//Thread.sleep(2000);
		JavaScriptExecutorUtils.scrollbottom(driver);
		Thread.sleep(2000);
		WaitUtils.waitForElementVisible(driver, openAppCTA, 10);
		driver.findElement(openAppCTA).click();
		Thread.sleep(2000);
		return driver.getCurrentUrl().contains("deferredDeepLinkApp.html");
		
	}
	public  boolean isGetAppCTAVisible() throws Exception
	{
		WaitUtils.waitForElementVisible(driver, GetAppCTA, 10);
		driver.findElement(GetAppCTA).click();
		Thread.sleep(2000);
		return driver.getCurrentUrl().contains("deferredDeepLinkApp.html");
		
	}

	public  boolean isInteriorBannerDisplayed() throws Exception
	{
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(homeInteriorBanner);
		WaitUtils.waitForElementVisible(driver, homeInteriorBanner, 10);
		TestUtil.ultraSafeClick(homeInteriorBanner, driver);
	//	driver.findElement(homeInteriorBanner).click();
		Thread.sleep(2000);
		return driver.getCurrentUrl().contains("home-interior");
		
	}
	

	public  boolean verifyPropertyDropdown() throws Exception
	{
		 Thread.sleep(3000);
	    WaitUtils.waitForElementVisible(driver, topFilterdownarrow, 10);
	    WebElement element = driver.findElement(topFilterdownarrow);
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].click();", element);
	    List <WebElement> nearbyelements=driver.findElements(nearByElements);
	    int sizecount=nearbyelements.size();    
	    return sizecount>1;
	    		
	}
	
	public  boolean isJustOutandViewdTagVisible()throws Exception
	{
		Thread.sleep(2000);
		WaitUtils.waitForElementVisible(driver, propertyCard, 10);
	    TestUtil.ultraSafeClick(propertyCard, driver);    
	    Thread.sleep(2000);
	    driver.get(driver.getCurrentUrl());
	  //  driver.navigate().back()
	    Thread.sleep(2000);
	    WaitUtils.waitForElementVisible(driver, ViewedTag, 10);  
	    String text= driver.findElement(ViewedTag).getText();
	    System.out.println("tag has been seen and the Tag text is  "+text);
	    return driver.findElement(ViewedTag).isDisplayed();		
	}
	
	public void verifyProjectLDPfromSRP()throws Exception
	{
		Thread.sleep(2000);
		WaitUtils.waitForElementVisible(driver, projectlinkfromSRP, 10);
	    TestUtil.ultraSafeClick(projectlinkfromSRP, driver); 
	    //Thread.sleep(4000);
	}
	
	public void clickViewAllProjectsLink()throws Exception
	{	
	Thread.sleep(2000);
	scrollUtils.scrollUntilVisible(viewALlLinkmagichomes);
	WaitUtils.waitForElementVisible(driver, viewALlLinkmagichomes, 10);
	TestUtil.ultraSafeClick(viewALlLinkmagichomes, driver);
	Thread.sleep(2000);		
	}
		
	public boolean isMagicHomicCardClick()throws Exception
	{
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(projectCard);
		WaitUtils.waitForElementVisible(driver, projectCard, 10);
		driver.findElement(projectCard).click();		
		return driver.getCurrentUrl().contains("pdpid");		
	}
	

	public By  sponseredCard()
	{
		return sponseredCard;
	}
	
	public By  propertyCard()
	{
		return propertyCard;
	}
	
	public boolean srpLDPpricecomparison(By locator) throws InterruptedException
	{
		Thread.sleep(3000);
		scrollUtils.scrollUntilVisible(locator);
		WaitUtils.waitForElementVisible(driver, locator, 10);
		String text = driver.findElement(locator).getText().replaceAll("\\s+", " ").trim();
		System.out.println("SRP text: " + text);
		TestUtil.ultraSafeClick(locator, driver);
		WaitUtils.waitForElementVisible(driver, ldpPropertyPrice, 10);
		String text1 = driver.findElement(ldpPropertyPrice).getText().replaceAll("\\s+", " ").trim();
		System.out.println("LDP text: " + text1);

		// Extract only main price
		String srpPrice = text.replaceAll("[^0-9.]", "");
		String ldpPrice = text1.split(" ")[0].replaceAll("[^0-9.]", "");

		double srp = Double.parseDouble(srpPrice);
		double ldp = Double.parseDouble(ldpPrice);
		return srp == ldp;
	}


	public String switchToRentTab()throws Exception
	{
		searchIconClickWithRetry();
		WaitUtils.waitForElementVisible(driver, rentTab, 10);
		driver.findElement(rentTab).click();		
		WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		driver.findElement(viewResultButton).click();
		Thread.sleep(3000);
		String srpheadingtext= driver.findElement(srpHeading).getText();
		return srpheadingtext;		
	}
	
	public String switchToBuyTab()throws Exception
	{
		searchIconClickWithRetry();
		WaitUtils.waitForElementVisible(driver, buyTab, 10);
		driver.findElement(buyTab).click();		
		WaitUtils.waitForElementVisible(driver, viewResultButton, 10);
		driver.findElement(viewResultButton).click();
		Thread.sleep(3000);
		String srpheadingtext= driver.findElement(srpHeading).getText();
		return srpheadingtext;		
	}

	public boolean clickShareIcon()throws Exception
	{
		Thread.sleep(2000);
		WaitUtils.waitForElementVisible(driver, shareIcon, 10);
		driver.findElement(shareIcon).click();
		WaitUtils.waitForElementVisible(driver, shareIcon, 10);
		driver.findElement(shareIcon2).click();	
		String url = driver.findElement(copyLinkBtn).getText().trim();
		System.out.println("Copied URL: " + url);
		// or "href"
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get(url);
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Opened URL: " + currentUrl);
		return currentUrl.contains("deferredDeepLinkApp");		
	}
	
	public boolean isSimilarSectionVisible() throws InterruptedException {
		

		 //   By cardLocator = By.xpath("//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp-m__card__head')]");

		    for (int i = 0; i < 10; i++) {

		        // Dynamic card locator
		        By dynamicCard = By.xpath("(" +
		                "//div[starts-with(@id,'cardid')]//div[contains(@class,'mb-srp-m__card__head')]" +
		                ")[" + (i + 1) + "]");

		        // Click card → opens Quick View
		        scrollUtils.scrollUntilVisible(dynamicCard);
		        TestUtil.ultraSafeClick(dynamicCard, driver);

		        Thread.sleep(2000);
		        // Wait for Quick View
		     //   By dialogBox = By.className("mb-dialog__box");
		      //  WaitUtils.waitForElementVisible(driver, dialogBox, 10);

		        // 🔁 Refresh to go back to SRP
		        driver.get(driver.getCurrentUrl());
		        Thread.sleep(2000);
		        // Wait for SRP to load again
		      

		        // ✅ Check Similar widget
		        try {
		            WaitUtils.waitForElementVisible(driver, similarCardWidget, 5);

		            if (driver.findElement(similarCardWidget).isDisplayed()) {
		                System.out.println("✅ Similar widget found at index: " + i);		                
		                return true;
		              
		            }

		        } catch (Exception e) {
		            System.out.println("❌ Widget not found, trying next...");
		        }
		    }

		    return false;
		}

	
	public boolean isHomeLoanCTAVisible()throws Exception{
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(homeLoanCTA);
		WaitUtils.waitForElementVisible(driver, homeLoanCTA, 10);
		driver.findElement(homeLoanCTA).click();	
		Thread.sleep(2000);
		TabSwitch.tabswitchchild();	
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl().contains("homeloan/eligibility-calculator");	
	}
	
	public void isFloatingFilterVisible()throws Exception{
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(flotingFilterBHK);
		WaitUtils.waitForElementVisible(driver, flotingFilterBHK, 10);
		driver.findElement(flotingFilterBHK).click();		
	}
	
	public String srpHeadingText()throws Exception{
	Thread.sleep(3000);
	String srpheadingtext= driver.findElement(srpHeading).getText();
	return 	srpheadingtext;
	}
	
	public boolean isTopPostPropertyCardVisible()throws Exception
	{
		Thread.sleep(2000);
		WaitUtils.waitForElementVisible(driver, postPropertyCTA, 10);
		driver.findElement(postPropertyCTA).click();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl().contains("post.magicbricks.com");
	}


}












