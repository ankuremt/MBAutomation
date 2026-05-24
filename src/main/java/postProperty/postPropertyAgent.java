package postProperty;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;
import utils.CaptchaLogin;
import utils.ConfigReader;
import utils.CookieUtils;
import utils.ScrollUtils;
import utils.WaitUtils;
import utils.TabSwitch;
import utils.TestUtil;

public class postPropertyAgent extends TestBase {
	private WebDriver driver;
	public static String city;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	private CaptchaLogin captchaUtils;

	int tempDay = ((LocalDate.now().getDayOfMonth()) % 5);
	int currentDay = LocalDate.now().getDayOfMonth();
	Random r = new Random();
	int MinRentPrice = Integer.parseInt(prop.getProperty("MinRentPrice"));
	int MaxRentPrice = Integer.parseInt(prop.getProperty("MaxRentPrice"));
	int MinSalePrice = Integer.parseInt(prop.getProperty("MinSalePrice"));
	int MaxSalePrice = Integer.parseInt(prop.getProperty("MaxSalePrice"));
	int MinBaseSalePrice = Integer.parseInt(prop.getProperty("MinBaseSalePrice"));
	int MaxBaseSalePrice = Integer.parseInt(prop.getProperty("MaxBaseSalePrice"));
	// int rentPrice = r.nextInt(maxprice-minprice) + minprice;

	// Element Locators
	private By Name = By.id("name");
	private By Email = By.id("email");
	private By property_Type_R = By.xpath("//input[@id='propertyForR']");
	private By property_Type_S = By.xpath("//input[@id= 'propertyForS']");
	private By Property_Type_Section = By.xpath("//input[@id='propertyTypeVal']");
	private By propertyType_FlatApartment = By.xpath("//li[@value='10002']");
	private By propertyType_ResidentialHouse = By.xpath("//li[@value='10001']");
	private By propertyType_villa = By.xpath("//li[@value='10017']");
	private By propertyType_BuilderFloorApartment = By.xpath("//li[@value='10003']");
	private By propertyType_Studio_Apartment = By.xpath("//li[@value='10022']");
	private By firstSuggestion = By.xpath("//option[@value='10002']");
	private By cross = By.xpath("pp-exit-intent__close");
	private By Totalnoflat_InYourSociety = By.xpath("//li[contains(text(), '50-100')]");
	private By cityname = By.xpath("//input[@id='quickCity']");
//		@FindBy(xpath = "//input[@id='quickCity']")
//		WebElement getActualText;
	private By City_firstSuggestion = By.xpath("(//input[@placeholder='Enter City'])[1]");
	private By City_firstSuggestion1 = By.xpath("(//div[contains(@class,'cityAutoSuggestDivs')])[1]");
	private By ProjectSociety_Name = By.xpath("//input[@placeholder='Name Of Project/Society']");
//		private By adreess = By.xpath("//input[@placeholder='Name Of Project/Society']");
	private By ReraId = By.xpath("//input[@id='reraId']");
	private By balconies = By.xpath("(//li[@class='csF blOption'][4])[1]");
	private By BedroomCommon = By.xpath("//li[contains(@onclick,'bedrooms') and normalize-space()='3']");
	private By balconiesCommon = By.xpath("//li[contains(@onclick,'balconies') and normalize-space()='2']");
	private By FloornoCommon = By.xpath("//li[contains(@onclick,'floorNumber') and text()='4']");
	private By TotalFloorCommon = By.xpath("//li[contains(@onclick,'totalFloorNumber') and normalize-space()='8']");
	private By BathroomCommon = By.xpath("//li[contains(@onclick,'bathrooms') and normalize-space()='2']");
	private By adressfromsuggestion = By.xpath("//div[@id='projSugg1Val']");
	private By adressfromsuggestionFirst = By.xpath("//div[@id='projectSocietyForMASuggest']//div[1]");
	private By Bedrooms = By.xpath("//li[text()='3']");
	private By FloorNo = By.xpath("//li[@onclick=\"selectList('5','floorNumber');\"]");
	private By totalfloor = By.xpath("//li[@onclick=\"selectList('9','totalFloorNumber');\"]");
	private By totalfloor_BuilderFloor = By.xpath("//li[@class='csF blOption' and text()='6']");
	private By totalfloor_BuilderFloorCommon = By.xpath("//li[contains(@onclick,'totalFloorNumber') and normalize-space()='6']");
//		@FindBy(xpath = "//li[@value='12058']")
//		WebElement totalfloor;
	// li[@value='12058']
	private By FurnishedStatus = By.xpath("//li[text()='Furnished']");
	private By Bathrooms = By.xpath("//li[@onclick=\"selectList('2','bathrooms');\"]");
	private By roomac = By.xpath("//input[@id='acCountVal']");
	private By roomac1 = By.xpath("//li[@value='2']");
	private By floorallowed = By.xpath("//input[@value='Total Floor']");
	private static final String FLOORallowed_forconstruction_OPTION_XPATH = "//ul[@id='floorAllowUL']//li[normalize-space()='%s']";
	private By floorallowed_forconstruction = By.xpath("//li[@value='12059']");
	private By carpetarea = By.xpath("//input[@id='carpetArea']");
	private By superarea = By.xpath("//input[@placeholder='Super Area']");
	private By Builtuparea_Anchor = By.xpath("//a[@id='builtUpAreaAnchor']");
	private By Builtuparea = By.xpath("//input[@placeholder='BuiltUp Area']");
	private By plotarea = By.xpath("//input[@name='plotArea']");
	private By coverarea = By.xpath("//input[@id='coveredArea']");
	private By cornerplot = By.xpath("//span[@class='customRadioButton']/input[@id='cornerPlotN']");
	private static final String Cornerplot_XPATH = "//input[@name='cornerPlot' and @value='%s']";
	private By cornerplot_Div = By.xpath("//div[@id='additinalFeatureCornerPlot']");
	private By plotlenght = By.xpath("//input[@id='plotLength']");
	private static final String FurnishedStatus_OPTION_XPATH = "//li[contains(text(),'%s')]";
	// input[@id='cornerPlotN']
//		private By trancationtype = By.xpath("//input[@id='10102']");
	@FindBy(xpath = "//input[@id='10102']")
	WebElement trancationtype;
	@FindBy(xpath = "//input[@id='10101']")
	WebElement trancationtypeSelectDate;
	private By SelectDatecalendar = By.xpath("//input[@id='availableDateStr']");
	private By CalendarNextButton = By.xpath("//span[contains(@class,'ui-icon-circle-triangle-e') and normalize-space()='Next']");
//	private By CalendarNextButton1 = By.xpath("//span[contains(@class,'ui-icon') and contains(@class,'triangle-e')]");
	private By SelectCalendarDate = By.xpath("//a[@class='ui-state-default' and normalize-space()='21']");
	@FindBy(xpath = "//a[@class='btn__add-photo']")
	WebElement photo;
//		private By trancationtype1 = By.xpath("//input[@name='possessionStatus' and @value='10081']");
	@FindBy(xpath = "//input[@name='possessionStatus' and @value='10081']")
	WebElement ReadyToMove;
	private By livingroom= By.xpath("//a[@class='lr']");
	private By bedroom= By.xpath("//a[@class='br']");
	private By PossessionStatusBlock = By.xpath("//div[text()='Possession Status']");
	private static final String PossessionStatus_XPATH = "//input[@name='possessionStatus' and @value='%s']";
	private By ageofconstruction = By.xpath("//input[@id='ageofconsVal']");
	private By ageofconstruction_Value = By.xpath("//li[@value='11654']");
	private static final String TOTAL_Ageofconstruction_XPATH = "//li[contains(normalize-space(),'%s')]";
	private static final String PriceIncludes_XPATH = "//input[@name='priceIncludes' and @value='%s']";
	private By PriceIncludeBlock = By.xpath("//div[@id='priceIncludes']");
	private By rentprice1 = By.xpath("//input[@id='totalPrice']");
	private By saleprice_Section = By.xpath("//input[@id='totalPrice']");
	private By Basic_Price = By.xpath("//input[@placeholder='Enter Basic Price']");
	private By MaintanceSale = By.xpath("//input[@id='maintenanceCharges']");
	private By security1 = By.xpath("//input[@id='bookingAmount']");
	private By BrokerageRent = By.xpath("//input[@id='agentBrokerageRateVal']");
	private By BrokerageRentSelectDay = By.xpath("//div[@class='unitBlockAreaDropDown']//li[normalize-space()='%s']");
	private By maintance1 = By.xpath("//input[@name='maintenanceCharges']");
	private By continuebutton = By.xpath("(//a[text()='Continue to Post'])[4]");
	private By continuebutton1 = By.xpath("//a[@id='mylink']");
	private By Iframe = By.id("listingFrame");
	private By FeatchOtp1 = By.xpath("//input[@id='verify01']");
	private By verify1 = By.xpath("//*[@id=\"verifyOtpDiv\"]/div[2]/div[3]/button");
//		private By Resale = By.xpath("//input[@name='transactionType' and @value='20500']");
	@FindBy(xpath = "//input[@name='transactionType' and @value='20500']")
	WebElement Resale;
	@FindBy(xpath = "//input[@id='propertyForR']")
	WebElement Property_TypeRent;
	@FindBy(xpath = "//div[@id='transactionTypeLi']")
	WebElement TransactionBlock;
//	private By TransactionBlock = By.xpath("//div[@id='transactionTypeLi']");
	private static final String TRANSACTION_TYPE_XPATH = "//input[@name='transactionType' and @value='%s']";
	private By Resale1 = By.xpath("//label[@for='transactionType2']");
	private By MBlogo = By.xpath("//div[@class='mb-header__main__logo']");
	private By Postproperty_button = By.xpath("(//a[@href='https://post.magicbricks.com'])[1]");
	private By SelectPack_lisiting1 = By.xpath("(//li[contains(@onclick,'customSelectArea')])[1]");
	private By SelectPack_lisiting = By.xpath("(//li[contains(@onclick,'customSelectArea') and not(contains(text(),'Select'))])[1]");
	private By SelectPack_lisitingOwner = By.xpath("(//li[contains(@onclick,'customSelectArea')])[2]");
	private By Package_Section = By.xpath("//input[@name='selectedListingTypeVal']");
	private By PropertyListingWidget = By.xpath("(//label[@class='radioContainer'])[1]");
	private By PropertyListingWidget1 = By.xpath("//label[contains(@class,'radioContainer') and contains(.,'Property Listing')]");
	private By uploadPhoto = By.xpath("//a[@class='btn__add-photo']");
	private By UnderConstruction = By.xpath("//input[@id='possessionStatus1']");
	private By Availalblefrom = By.xpath("//input[@id='availFromMonthVal']");
	private By AvailalblefromMonth = By.xpath("//li[@value='4']");
	private By AvailalblefromMonth1 = By.xpath("//li[contains(@onclick,'availFromMonth') and text()='April']");
	private By AvailalblefromYear1 = By.xpath("//li[contains(@onclick,'availFromYear') and contains(text(),'2032')]");
	private By AvailalblefromYearSection = By.xpath("//input[@id='availFromYearVal']");
	private By AvailalblefromYear = By.xpath("//li[@value='2032']");
	private By Locality = By.xpath("//input[@id='locality']");
	private By Locality_Suggestion = By.xpath("//span[text()='New'][1]");
	private By Locality_Suggestion1 = By.xpath("//div[@id='localitySuggest']/div[1]");
	private static final String PROPERTY_TYPE_XPATH = "//li[contains(normalize-space(),'%s')]";
	private static final String TOTAL_FLATInSociety_XPATH = "//li[contains(text(),'%s')]";
	private By Brokerage = By.xpath("//input[@id='buyBrokerageRateVal']");
	private static final String Brokerage_XPATH = "//li[contains(@onclick,'buyBrokerageRate') and contains(normalize-space(),'%s')]";
	private static final String BrokerageRent_XPATH = "//li[contains(@onclick,'agentBrokerageRate') and contains(normalize-space(),'%s')]";
	private By Booking_Amount = By.xpath("//input[@id='bookingAmount']");
	private By Description = By.xpath("//textarea[@id= 'propertyDescription']");
	private By Submit = By.xpath("//a[text()='Submit']");
	private static final String Photo_XPATH = "//a[@class='btn__add-photo']";
	private By uploadProgress = By.cssSelector("div.progress__top__block[style*='display: block']");
	private By No_of_OpenSides = By.xpath("//input[@id='openSidesVal']");
	private By No_of_OpenSides_For1 = By.xpath("//li[@value='1']");
	private By Widthofroadfacingthe_plot = By.xpath("//input[@id='roadWidthFacingPlot']");
	private static final String AnyConstructiondone_XPATH = "//input[contains(@name,'anyConstructionDone') and @value='%s']";
	private static final String Boundarywall_XPATH = "//input[contains(@name,'boundryWallMade') and @value='%s']";
	private By AdditionalFeaturePlot_Block = By.xpath("//div[@id='additinalFeature2']");
	private static final String GatedColony_XPATH = "//input[contains(@name,'isInAGatedColony') and @value='%s']";
	private static final String FillAreaSection_XPATH = "//input[contains(@placeholder,'%s')]";
	private By Step3OwnerDone = By.xpath("//a[contains(@onclick,'validatePostPropertyStep3')]");
	private By PropertyId = By.xpath("//a[contains(@class,'idLink')]");
	private By PopupActionRequired = By.xpath("//div[@class='similar-p-popup__close']");
	private By ProceedToAdditionalFeatures = By.xpath("//a[contains(@onclick,'postPlotDocument') and contains(text(),'Proceed to Additional Features')]");
	private By ValidateStep2 = By.xpath("//a[contains(@onclick,'validateStep2') and contains(text(),'Submit')]");
	private By SelectedPropertyType = By.xpath("//input[@id='propertyTypeVal']");
	private By FurnishedActiveValue = By.xpath("//li[contains(@class,'active') and (normalize-space()='Furnished' or normalize-space()='Semi-Furnished' or normalize-space()='Unfurnished')]");
	private By HomepageCrossbutt = By.xpath("//div[contains(@class,'onmodal__cross')]");
	private By CityValidationError = By.xpath("//div[contains(@id,'quickCityError')]");
	private By ProjectSocityValidationError = By.xpath("//div[contains(@id,'projectSocietyForMAError') and contains(@class,'formErr')]");
	private By BedroomValidationError = By.xpath("//div[contains(@id,'bedroomsError')]");
	private By FloornoValidationError = By.xpath("//div[contains(@id,'floorNumberError')]");
	private By TotalFloornoValidationError = By.xpath("//div[contains(@id,'totalFloorNumberError')]");
	private By FurnishedValidationError = By.xpath("//div[contains(@id,'furnishedError') and contains(@class,'formErr')]");
	private By OwnerDashBoardPmt = By.xpath("//span[contains(@class,'propid')]");
	private By OwnerDashBoardMyDetailsAreFine = By.xpath("//a[contains(@class,'mbExecInput__inputSec__fineCta') and contains(text(),'My details are fine')]");
	private By OwnerPaymentUnderproclose = By.xpath("//a[contains(@onclick,'underprocess-card')]");
	private By OwnerGoToDashBoard = By.xpath("//a[contains(@class,'owner-services__header-link') and contains(@href,'property-information')]");
	private By clickOnAgent = By.xpath("//label[@for='loginTypeAgent/Builder']");
	private By mobilenumber = By.xpath("(//input[@class='m-login__input'])[1]");
	private By pswd = By.xpath("//input[contains(@name,'password')]");
	private By loginButton = By.xpath("//button[@type='submit' and contains(@id,'btnLogin')]");
	private By clickCross = By.xpath("//div[@class='onmodal__cross']");
	private By B2CBanner = By.xpath("(//a[contains(@class,'mbB2cPSTable__action__btn')])[1]");
	private By FOMO = By.xpath("//a[contains(@class,'mbfomo-scrn__btm--btn')]");
	private By FOMO2 = By.xpath("//span[contains(@class,'dis-fomo__r__viewall--link')\r\n"
			+ "and contains(normalize-space(),'Continue with Free Plan')]");
	private By CloseEducationPopup = By.xpath("//a[contains(@onclick,'closeEducationPopup')]");
	private By Submitcommon = By.xpath("//a[contains(@onclick,'validateStep2') and normalize-space()='Submit']");
	private By QuickPost = By.xpath("(//a[contains(@class,'oppPopup_close') and contains(@class,'md-close')])[2]");
//		@FindBy(xpath = "//div[@id= 'localitySuggest'][1]//span[1]")
//		WebElement getActual1;


	public postPropertyAgent(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);
		this.scrollUtils = new ScrollUtils(driver, 10);
		this.captchaUtils = new CaptchaLogin(driver);
	}

	// Method to scroll the page
//	public void scrolldown(int x, int y) {
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
//	}
	
	public void PostPropertyAgentLogin() throws InterruptedException {
		driver.get(GenericNavigation.POST_PROPERTY_Agent);
	}
	
	public void PostPropertyMBlogo() throws InterruptedException {
		WaitUtils.waitForElementClickable(driver, MBlogo, 10);
		driver.findElement(MBlogo).click();
		driver.navigate().refresh();
//		driver.get("https://www.magicbricks.com/");
	}
	
	public void OpenPostPropertyUrl() throws InterruptedException {
		driver.get(GenericNavigation.POST_PROPERTY_URL);
	}
	
	public void OwnerLogin() throws InterruptedException {
		driver.get(GenericNavigation.POST_PROPERTY_Owner);
	}
	public void BuilderLogin() throws InterruptedException {
		driver.get(GenericNavigation.POST_PROPERTY_Builder);
	}
	public void AgentSubUserLogin() throws InterruptedException {
		driver.get(GenericNavigation.POST_PROPERTY_Agent_SubUser);
	}
	public void BuilderSubUserLogin() throws InterruptedException {
		driver.get(GenericNavigation.POST_PROPERTY_Builder_SubUser);
	}
	public void HomePageCrossButton() {
		try {
			WaitUtils.waitForElementClickable(driver, HomepageCrossbutt, 10);
			driver.findElement(HomepageCrossbutt).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while clicking on Home Page Cross button: " + e.getMessage());
		}
	}
	
	public void PostPropertyButton() {
		try {
			scrollUtils.scrollUntilVisible(Postproperty_button);
			WaitUtils.waitForElementClickable(driver, Postproperty_button, 10);
			driver.findElement(Postproperty_button).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while clicking Post Property button: " + e.getMessage());
		}
	}

	public void Select_package() {
		try {
			scrollUtils.scrollUntilVisible(Package_Section);
			WaitUtils.waitForElementClickable(driver, Package_Section, 10);
			driver.findElement(Package_Section).click();
			WaitUtils.waitForElementClickable(driver, SelectPack_lisiting, 10);
			driver.findElement(SelectPack_lisiting).click();
		} catch (Exception e) {
			System.out.println(
					"Exception: Error while clicking and selecting Post Property Lisitng_Package: " + e.getMessage());
		}
	}
	
	public void Select_packageOwner() {
		try {
			scrollUtils.scrollUntilVisible(Package_Section);
			WaitUtils.waitForElementClickable(driver, Package_Section, 10);
			driver.findElement(Package_Section).click();
			WaitUtils.waitForElementClickable(driver, SelectPack_lisitingOwner, 10);
			driver.findElement(SelectPack_lisitingOwner).click();
		} catch (Exception e) {
			System.out.println(
					"Exception: Error while clicking and selecting Post Property Lisitng_Package: " + e.getMessage());
		}
	}

	public void SaleProperty() throws InterruptedException {
		try {
			WaitUtils.waitForElementClickable(driver, property_Type_S, 10);
			driver.findElement(property_Type_S).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while clicking Sale: " + e.getMessage());
		}
	}

	public void RentProperty() throws InterruptedException {
		try {
			Property_TypeRent.click();
		} catch (Exception e) {
			System.out.println("Exception: Error while clicking Rent: " + e.getMessage());
		}
	}

	public By getDynamicLocator(String value) {
		return By.xpath(String.format(PROPERTY_TYPE_XPATH, value));
	}

	public void selectPropertyType(String propertyType) {
		try {
			WaitUtils.waitForElementClickable(driver, Property_Type_Section, 10);
			driver.findElement(Property_Type_Section).click();
			By locator = getDynamicLocator(propertyType);
			WaitUtils.waitForElementClickable(driver, locator, 10);
			driver.findElement(locator).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while selecting the property type: " + e.getMessage());
		}
	}
	
	public String getSelectedPropertyType() {
	    WaitUtils.waitForElementVisible(driver, SelectedPropertyType, 10);
	    return driver.findElement(SelectedPropertyType).getAttribute("value").trim();
	}
	
	public By getTotalFlatLocator(String value) {
		return By.xpath(String.format(TOTAL_FLATInSociety_XPATH, value));
	}

	public void selectTotalFlats_InYourSociety(String totalFlats) {
		try {
			scrollUtils.scrollUntilVisible(Totalnoflat_InYourSociety);
			By locator = getTotalFlatLocator(totalFlats);
			WaitUtils.waitForElementClickable(driver, locator, 10);
			driver.findElement(locator).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while selecting total flats: " + e.getMessage());
		}
	}
	
	public void enterCity(String city) throws InterruptedException {
		try {
	    scrollUtils.scrollUntilVisible(cityname);
	    WaitUtils.waitForElementClickable(driver, cityname, 10);
	    driver.findElement(cityname).sendKeys(city);
	    Thread.sleep(2000);
	    WaitUtils.waitForElementClickable(driver, City_firstSuggestion1, 10);
	    driver.findElement(City_firstSuggestion1).click();
	    Thread.sleep(2000);
		}catch(Exception e) {}
	}
	

	public void ProjectSociety_Name(String projectName) throws InterruptedException {
		scrollUtils.scrollUntilVisible(ProjectSociety_Name);
		WaitUtils.waitForElementClickable(driver, ProjectSociety_Name, 10);
		driver.findElement(ProjectSociety_Name).click();
		Thread.sleep(2000);
//				scrolldown(540, 540);
//				scrollUtils.scrollUntilVisible(adreess);
		WaitUtils.waitForElementClickable(driver, ProjectSociety_Name, 10);
		driver.findElement(ProjectSociety_Name).sendKeys(projectName);
	}
	
	public void ProjectSociety_Name1(String projectName) throws InterruptedException {
		scrollUtils.scrollUntilVisible(ProjectSociety_Name);
		WaitUtils.waitForElementClickable(driver, ProjectSociety_Name, 10);
		driver.findElement(ProjectSociety_Name).click();
		Thread.sleep(2000);
//				scrolldown(540, 540);
//				scrollUtils.scrollUntilVisible(adreess);
		WaitUtils.waitForElementClickable(driver, ProjectSociety_Name, 10);
		driver.findElement(ProjectSociety_Name).sendKeys(projectName);
		Thread.sleep(2000);
//		WaitUtils.waitForElementClickable(driver, adressfromsuggestionFirst, 10);
		driver.findElement(adressfromsuggestionFirst).click();
	}
	
	
	
	

	public void enterLocality() throws InterruptedException {
		locality();
	}

	public void enterReraId(String reraDetail) {
		try {
			WaitUtils.waitForElementClickable(driver, balconies, 10);
			driver.findElement(balconies).click();
			scrollUtils.scrollUntilVisible(ReraId);
			WaitUtils.waitForElementClickable(driver, ReraId, 10);
			driver.findElement(ReraId).sendKeys(reraDetail);
		} catch (Exception e) {
			System.out.println("Exception: Error while clicking and enter Rera Id: " + e.getMessage());
		}
	}

	// Method to select project details like balconies, bedrooms, floor number, etc.
	public void PropertyFeatures_FlatApartment() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconies, 10);
			driver.findElement(balconies).click();
//			WaitUtils.waitForElementClickable(driver, adressfromsuggestion, 10);
//			driver.findElement(adressfromsuggestion).click();
			WaitUtils.waitForElementClickable(driver, Bedrooms, 10);
			driver.findElement(Bedrooms).click();
			WaitUtils.waitForElementClickable(driver, FloorNo, 10);
			driver.findElement(FloorNo).click();
			WaitUtils.waitForElementClickable(driver, totalfloor, 10);
			driver.findElement(totalfloor).click();
//			WaitUtils.waitForElementClickable(driver, FurnishedStatus, 10);
//			driver.findElement(FurnishedStatus).click();
			WaitUtils.waitForElementClickable(driver, Bathrooms, 10);
			driver.findElement(Bathrooms).click();
			// scrolldown(590, 590);
		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	public void PropertyFeatures_FlatApartmentCommon() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconiesCommon, 10);
			driver.findElement(balconiesCommon).click();
			WaitUtils.waitForElementClickable(driver, BedroomCommon, 10);
			driver.findElement(BedroomCommon).click();
			WaitUtils.waitForElementClickable(driver, FloornoCommon, 10);
			driver.findElement(FloornoCommon).click();
			WaitUtils.waitForElementClickable(driver, TotalFloorCommon, 10);
			driver.findElement(TotalFloorCommon).click();
			WaitUtils.waitForElementClickable(driver, BathroomCommon, 10);
			driver.findElement(BathroomCommon).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	public void PropertyFeatures_ResidentialHouse_Villa() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconies, 10);
			driver.findElement(balconies).click();
			WaitUtils.waitForElementClickable(driver, Bedrooms, 10);
			driver.findElement(Bedrooms).click();
			scrollUtils.scrollUntilVisible(totalfloor);
			WaitUtils.waitForElementClickable(driver, totalfloor, 10);
			driver.findElement(totalfloor).click();
			WaitUtils.waitForElementClickable(driver, Bathrooms, 10);
			driver.findElement(Bathrooms).click();

		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	
	public void PropertyFeatures_ResidentialHouse_VillaCommon() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconiesCommon, 10);
			driver.findElement(balconiesCommon).click();
			WaitUtils.waitForElementClickable(driver, BedroomCommon, 10);
			driver.findElement(BedroomCommon).click();
			scrollUtils.scrollUntilVisible(TotalFloorCommon);
			WaitUtils.waitForElementClickable(driver, TotalFloorCommon, 10);
			driver.findElement(TotalFloorCommon).click();
			WaitUtils.waitForElementClickable(driver, BathroomCommon, 10);
			driver.findElement(BathroomCommon).click();

		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}

	public void PropertyFeatures_BuilderFloor() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconies, 10);
			driver.findElement(balconies).click();
			WaitUtils.waitForElementClickable(driver, Bedrooms, 10);
			driver.findElement(Bedrooms).click();
			scrollUtils.scrollUntilVisible(FloorNo);
			WaitUtils.waitForElementClickable(driver, FloorNo, 10);
			driver.findElement(FloorNo).click();
			WaitUtils.waitForElementClickable(driver, totalfloor_BuilderFloor, 10);
			driver.findElement(totalfloor_BuilderFloor).click();
			WaitUtils.waitForElementClickable(driver, Bathrooms, 10);
			driver.findElement(Bathrooms).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	
	public void PropertyFeatures_BuilderFloorCommon() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconiesCommon, 10);
			driver.findElement(balconiesCommon).click();
			WaitUtils.waitForElementClickable(driver, BedroomCommon, 10);
			driver.findElement(BedroomCommon).click();
			scrollUtils.scrollUntilVisible(FloornoCommon);
			WaitUtils.waitForElementClickable(driver, FloornoCommon, 10);
			driver.findElement(FloornoCommon).click();
			WaitUtils.waitForElementClickable(driver, totalfloor_BuilderFloorCommon, 10);
			driver.findElement(totalfloor_BuilderFloorCommon).click();
			WaitUtils.waitForElementClickable(driver, BathroomCommon, 10);
			driver.findElement(BathroomCommon).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	

	public void PropertyFeatures_Studio() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconies, 10);
			driver.findElement(balconies).click();
			scrollUtils.scrollUntilVisible(FloorNo);
			wait.until(ExpectedConditions.elementToBeClickable(FloorNo)).click();
			WaitUtils.waitForElementClickable(driver, FloorNo, 10);
			driver.findElement(FloorNo).click();
			WaitUtils.waitForElementClickable(driver, totalfloor_BuilderFloor, 10);
			driver.findElement(totalfloor_BuilderFloor).click();
			WaitUtils.waitForElementClickable(driver, Bathrooms, 10);
			driver.findElement(Bathrooms).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	
	public void PropertyFeatures_StudioCommon() throws InterruptedException {
		try {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, balconiesCommon, 10);
			driver.findElement(balconiesCommon).click();
			scrollUtils.scrollUntilVisible(FloornoCommon);
			WaitUtils.waitForElementClickable(driver, FloornoCommon, 10);
			driver.findElement(FloornoCommon).click();
			WaitUtils.waitForElementClickable(driver, totalfloor_BuilderFloorCommon, 10);
			driver.findElement(totalfloor_BuilderFloorCommon).click();
			WaitUtils.waitForElementClickable(driver, BathroomCommon, 10);
			driver.findElement(BathroomCommon).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while enter the PropertyFeatures: " + e.getMessage());
		}
	}
	public By getFloorAllowedforconstructionOption(String value) {
		return By.xpath(String.format(FLOORallowed_forconstruction_OPTION_XPATH, value));
	}

	public void FloorAllowedForConstruction(String floorNumberAllowed) {
		try {
			scrollUtils.scrollUntilVisible(floorallowed);
			WaitUtils.waitForElementClickable(driver, floorallowed, 10);
			driver.findElement(floorallowed).click();
			By locator = getFloorAllowedforconstructionOption(floorNumberAllowed);
			WaitUtils.waitForElementClickable(driver, locator, 10);
			driver.findElement(locator).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while selecting FloorAllowedforconstruction: " + e.getMessage());
		}
	}
	
	public By getFurnishedStatus(String value) {
		return By.xpath(String.format(FurnishedStatus_OPTION_XPATH, value));
	}

	public void DynamicFurnishedStatus(String getFurnishedStatusType) {
		try {
//			scrollUtils.scrollUntilVisible(floorallowed);
//			WaitUtils.waitForElementClickable(driver, floorallowed, 10);
//			driver.findElement(floorallowed).click();
			By locator = getFurnishedStatus(getFurnishedStatusType);
			WaitUtils.waitForElementClickable(driver, locator, 10);
			driver.findElement(locator).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while selecting getFurnishedStatusType: " + e.getMessage());
		}
	}
	

	public String getSelectedFurnishedStatus() {
	    WaitUtils.waitForElementVisible(driver, FurnishedActiveValue, 10);
	    return driver.findElement(FurnishedActiveValue).getText().trim();
	}

	
	public By getCornerPlot(String value) {
	    return By.xpath(String.format(Cornerplot_XPATH, value));
	}
	public void DynamicCornerPlot(String value) {
	    try {
	    	scrollUtils.scrollUntilVisible(cornerplot_Div);
	        By locator = getCornerPlot(value);
	        WebElement element = WaitUtils.explicit_wait(driver, locator);
	        element.click();
	    } catch (Exception e) {
	        System.out.println("Error selecting Corner Plot: " + e.getMessage());
	    }
	}
	

	public void locality() throws InterruptedException {
		try {
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='locality']"))).click();
			WaitUtils.waitForElementClickable(driver, Locality, 10);
			driver.findElement(Locality).click();
			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='locality']"))).sendKeys("New Town");
			WaitUtils.waitForElementClickable(driver, Locality, 10);
			driver.findElement(Locality).sendKeys("Camorta Island test");
			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='New'][1]"))).click();
			WaitUtils.waitForElementClickable(driver, Locality_Suggestion, 10);
			driver.findElement(Locality_Suggestion).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while function a locality: " + e.getMessage());
		}

	}
	
	public void Enterlocality() throws InterruptedException {
		try {
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='locality']"))).click();
			WaitUtils.waitForElementClickable(driver, Locality, 10);
			driver.findElement(Locality).click();
			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='locality']"))).sendKeys("New Town");
			WaitUtils.waitForElementClickable(driver, Locality, 10);
			driver.findElement(Locality).sendKeys("Camorta Island test");
			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='New'][1]"))).click();
			WaitUtils.waitForElementClickable(driver, Locality_Suggestion1, 10);
			driver.findElement(Locality_Suggestion1).click();
		} catch (Exception e) {
			System.out.println("Exception: Error while function a locality: " + e.getMessage());
		}

	}
	
	
	public By getFieldInput(String label) {
	    return By.xpath(String.format(FillAreaSection_XPATH, label));
	}
	
	public void fillDynamicField(String label, String value) {
	    try {
	        By locator = getFieldInput(label);
	        WebElement element = WaitUtils.explicit_wait(driver, locator);
	        scrollUtils.scrollUntilVisible(element);
	        element.clear();
	        element.sendKeys(value);
	    } catch (Exception e) {
	        System.out.println("Skipping field (not present): " + label);
	    }
	}
	
	public void FillAreaSection(Map<String, String> data) {
	    for (Map.Entry<String, String> entry : data.entrySet()) {
	        String label = entry.getKey();
	        String value = entry.getValue();
	        if (label.equalsIgnoreCase("TestName") || value == null || value.isEmpty()) {
	            continue;
	        }
	        if (label.toLowerCase().contains("area") ||
	            label.toLowerCase().contains("length") ||
	            label.toLowerCase().contains("breadth")) {
	            fillDynamicField(label, value);
	        }
	    }
	}
	
	public By getTransactionType(String value) {
		return By.xpath(String.format(TRANSACTION_TYPE_XPATH, value));
	}

	public void DynamicTransactionType(String transactiontype) {
		try {
			scrollUtils.scrollUntilVisible(TransactionBlock);
			By locator = getTransactionType(transactiontype);
			WebElement Transaction = WaitUtils.explicit_wait(driver, locator);
			Transaction.click();
		} catch (Exception e) {
			System.out.println("Exception: Error selecting transaction type: " + e.getMessage());
		}
	}

	// Method to select transaction type rent / sell (Will Handel After)
	public void TransactionTypeRentImmediately() throws InterruptedException {
		scrollUtils.scrollUntilVisible(trancationtype);
		trancationtype.click();
	}

	public void TransactionTypeRentSelectDate() throws InterruptedException {
		scrollUtils.scrollUntilVisible(trancationtypeSelectDate);
		trancationtypeSelectDate.click();
		WaitUtils.waitForElementClickable(driver, SelectDatecalendar, 10);
		driver.findElement(SelectDatecalendar).click();
		scrollUtils.scrollUntilVisible(CalendarNextButton);
		for (int i = 0; i < 4; i++) {
			WaitUtils.waitForElementClickable(driver, CalendarNextButton, 10);
		    driver.findElement(CalendarNextButton).click();
		    Thread.sleep(1000); // optional wait for page load/animation
		}
		WaitUtils.waitForElementClickable(driver, SelectCalendarDate, 10);
		driver.findElement(SelectCalendarDate).click();
	}
	
	public By getPossessionStatus(String value) {
		return By.xpath(String.format(PossessionStatus_XPATH, value));
	}

	public void DynamicPossessionStatus(String possessionStatus) {
		try {
			scrollUtils.scrollUntilVisible(PossessionStatusBlock);
			By locator = getPossessionStatus(possessionStatus);
			WebElement PossessionStatus_element = WaitUtils.explicit_wait(driver, locator);
			PossessionStatus_element.click();
		} catch (Exception e) {
			System.out.println("Exception: Error selecting possession status: " + possessionStatus);
		}
	}

	public By getAgeOfConstruction(String value) {
		return By.xpath(String.format(TOTAL_Ageofconstruction_XPATH, value));
	}

	public void DynamicAgeOfConstruction(String value) {
		try {
			scrollUtils.scrollUntilVisible(ageofconstruction);
			WaitUtils.waitForElementClickable(driver, ageofconstruction, 10);
			driver.findElement(ageofconstruction).click();
			By locator = getAgeOfConstruction(value);
			WebElement AgeOfConstructionelement = WaitUtils.explicit_wait(driver, locator);
			AgeOfConstructionelement.click();
		} catch (Exception e) {
			System.out.println("Exception: Error selecting Age of Construction: " + e.getMessage());
		}
	}

	public By getPriceIncludes(String value) {
		return By.xpath(String.format(PriceIncludes_XPATH, value));
	}

	public void DynamicPriceIncludes(String value) {
		try {
//	        scrollUtils.scrollUntilVisible(PriceIncludeBlock);
			WaitUtils.waitForElementClickable(driver, PriceIncludeBlock, 10);
			driver.findElement(PriceIncludeBlock).click();
			By locator = getPriceIncludes(value);
			WebElement PriceIncludes_option = WaitUtils.explicit_wait(driver, locator);
			PriceIncludes_option.click();
		} catch (Exception e) {
			System.out.println("Error selecting Price Includes: " + e.getMessage());
		}
	}
/*
	public void AvailableFrom() {
		WaitUtils.waitForElementClickable(driver, Availalblefrom, 10);
		driver.findElement(Availalblefrom).click();
		WaitUtils.waitForElementClickable(driver, AvailalblefromMonth, 10);
		driver.findElement(AvailalblefromMonth).click();
		WaitUtils.waitForElementClickable(driver, AvailalblefromYearSection, 10);
		driver.findElement(AvailalblefromYearSection).click();
		WaitUtils.waitForElementClickable(driver, AvailalblefromYear, 10);
		driver.findElement(AvailalblefromYear).click();
	}
*/	
	public void AvailableFrom() throws InterruptedException {
		WaitUtils.waitForElementClickable(driver, Availalblefrom, 10);
		driver.findElement(Availalblefrom).click();
		WaitUtils.waitForElementClickable(driver, AvailalblefromMonth1, 10);
		driver.findElement(AvailalblefromMonth1).click();
		Thread.sleep(2000);		
		WaitUtils.waitForElementClickable(driver, AvailalblefromYearSection, 10);
		driver.findElement(AvailalblefromYearSection).click();
		WaitUtils.waitForElementClickable(driver, AvailalblefromYear1, 10);
		driver.findElement(AvailalblefromYear1).click();
	}

	// Method to enter rent, security deposit and maintenance charges
	public void EnterRentPriceDetails() {

		String rentPrice = String.valueOf(r.nextInt(MaxRentPrice - MinRentPrice) + MinRentPrice);
		{
			WaitUtils.waitForElementClickable(driver, rentprice1, 10);
			driver.findElement(rentprice1).sendKeys(rentPrice);
		}
	}
	
	public void SecurityAmountRent(String SecurityPrice) {
		try {
			scrollUtils.scrollUntilVisible(security1);
			WaitUtils.waitForElementClickable(driver, security1, 10);
			driver.findElement(security1).sendKeys(SecurityPrice);
		}catch(Exception e) {
			System.out.println("Error selecting Security amount: " + e.getMessage());
		}
	}
	
	public By getRentBrokerageRate(String value) {
	    return By.xpath(String.format(BrokerageRent_XPATH, value));
	}
	public void DynamicRentBrokerage(String value) {
		try {
//	        scrollUtils.scrollUntilVisible(Brokerage);
			WaitUtils.waitForElementClickable(driver, BrokerageRent, 10);
			driver.findElement(BrokerageRent).click();
			By locator = getRentBrokerageRate(value);
			WebElement Brokerage_option = WaitUtils.explicit_wait(driver, locator);
			Brokerage_option.click();
		} catch (Exception e) {
			System.out.println("Error selecting Rent Brokerage_option: " + e.getMessage());
		}
	}
	
	public void AcBedSelectionRent() {
		try {
			scrollUtils.scrollUntilVisible(roomac);
			WaitUtils.waitForElementClickable(driver, roomac, 10);
			driver.findElement(roomac).click();
			WaitUtils.waitForElementClickable(driver, roomac1, 10);
			driver.findElement(roomac1).click();
		}catch(Exception e) {
			System.out.println("Error selecting Ac Bed: " + e.getMessage());
		}
	}

	public void saleValuevilla(String salepricevilla) {
		// System.out.println("value "+propertystaustype2.getAttribute("value"));

//					JavascriptExecutor js = (JavascriptExecutor) driver;
//					js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", saleprice1);
//					wait.until(ExpectedConditions.visibilityOf(saleprice1)).sendKeys(salepricevilla);
		scrollUtils.scrollUntilVisible(saleprice_Section);
		WaitUtils.waitForElementClickable(driver, saleprice_Section, 10);
		driver.findElement(saleprice_Section).sendKeys(salepricevilla);
	}

	public void saleValuebuilderfloor(String salepricebuilderfloor) {
//					JavascriptExecutor js = (JavascriptExecutor) driver;
//					js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", saleprice1);
//					wait.until(ExpectedConditions.visibilityOf(saleprice1)).sendKeys(salepricebuilderfloor);
		scrollUtils.scrollUntilVisible(saleprice_Section);
		WaitUtils.waitForElementClickable(driver, saleprice_Section, 10);
		driver.findElement(saleprice_Section).sendKeys(salepricebuilderfloor);
	}

	public void SalePrice() {
		String SalePrice = String.valueOf(r.nextInt(MaxSalePrice - MinSalePrice) + MinSalePrice);
		scrollUtils.scrollUntilVisible(saleprice_Section);
		WaitUtils.waitForElementClickable(driver, saleprice_Section, 10);
		driver.findElement(saleprice_Section).sendKeys(SalePrice);
	}
	
	public void SaleBasicPrice() {
		String BasePrice = String.valueOf(r.nextInt(MaxBaseSalePrice - MinBaseSalePrice) + MinBaseSalePrice);
		scrollUtils.scrollUntilVisible(Basic_Price);
		WaitUtils.waitForElementClickable(driver, Basic_Price, 10);
		driver.findElement(Basic_Price).sendKeys(BasePrice);
	}

	public void BookingAmount(String BookingAmountPrice) {
		scrollUtils.scrollUntilVisible(Booking_Amount);
		WaitUtils.waitForElementClickable(driver, Booking_Amount, 10);
		driver.findElement(Booking_Amount).sendKeys(BookingAmountPrice);
	}
	public void MaintenanceChargesPrice(String MaintenanceCharges) {
		scrollUtils.scrollUntilVisible(MaintanceSale);
		WaitUtils.waitForElementClickable(driver, MaintanceSale, 10);
		driver.findElement(MaintanceSale).sendKeys(MaintenanceCharges);
	}
	
	public By getBrokerageRate(String value) {
	    return By.xpath(String.format(Brokerage_XPATH, value));
	}
	public void DynamicBrokerage(String value) {
		try {
//	        scrollUtils.scrollUntilVisible(Brokerage);
			WaitUtils.waitForElementClickable(driver, Brokerage, 10);
			driver.findElement(Brokerage).click();
			By locator = getBrokerageRate(value);
			WebElement Brokerage_option = WaitUtils.explicit_wait(driver, locator);
			Brokerage_option.click();
		} catch (Exception e) {
			System.out.println("Error selecting Brokerage_option: " + e.getMessage());
		}
	}
	

	public void PropertyListing_Widget() {
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", postWidget);
//			wait.until(ExpectedConditions.elementToBeClickable(postWidget)).click();
//		scrollUtils.scrollUntilVisible(PropertyListingWidget);
		WaitUtils.waitForElementClickable(driver, PropertyListingWidget, 20);
		driver.findElement(PropertyListingWidget).click();
	}

	public void No_OF_Openside() {
	scrollUtils.scrollUntilVisible(No_of_OpenSides);
	WaitUtils.waitForElementClickable(driver, No_of_OpenSides, 10);
	driver.findElement(No_of_OpenSides).click();
	WaitUtils.waitForElementClickable(driver, No_of_OpenSides_For1, 10);
	driver.findElement(No_of_OpenSides_For1).click();
}
	
	public void Widthofroadfacingtheplot(String Widthofroadfacingtheplotvalue) {
		scrollUtils.scrollUntilVisible(Widthofroadfacingthe_plot);
		WaitUtils.waitForElementClickable(driver, Widthofroadfacingthe_plot, 10);
		driver.findElement(Widthofroadfacingthe_plot).click();
		WaitUtils.waitForElementClickable(driver, Widthofroadfacingthe_plot, 10);
		driver.findElement(Widthofroadfacingthe_plot).sendKeys(Widthofroadfacingtheplotvalue);
	}
	
	public By getAnyConstructiondone(String value) {
	    return By.xpath(String.format(AnyConstructiondone_XPATH, value));
	}
	public void DynamicAnyConstructiondone(String value) {
		try {
			scrollUtils.scrollUntilVisible(AdditionalFeaturePlot_Block);
			By locator = getAnyConstructiondone(value);
			WebElement AnyConstructiondone_element = WaitUtils.explicit_wait(driver, locator);
			AnyConstructiondone_element.click();
		} catch (Exception e) {
			System.out.println("Error selecting AnyConstructiondone: " + e.getMessage());
		}
	}
	
	public By getBoundaryWall(String value) {
	    return By.xpath(String.format(Boundarywall_XPATH, value));
	}
	public void DynamicBoundaryWall(String value) {
		try {
			scrollUtils.scrollUntilVisible(AdditionalFeaturePlot_Block);
			By locator = getBoundaryWall(value);
			WebElement BoundaryWall_element = WaitUtils.explicit_wait(driver, locator);
			BoundaryWall_element.click();
		} catch (Exception e) {
			System.out.println("Error selecting BoundaryWall: " + e.getMessage());
		}
	}
	
	public By getGatedColony(String value) {
	    return By.xpath(String.format(GatedColony_XPATH, value));
	}
	public void DynamicGatedColony(String value) {
		try {
			scrollUtils.scrollUntilVisible(AdditionalFeaturePlot_Block);
			By locator = getGatedColony(value);
			WebElement GatedColony_element = WaitUtils.explicit_wait(driver, locator);
			GatedColony_element.click();
		} catch (Exception e) {
			System.out.println("Error selecting GatedColony: " + e.getMessage());
		}
	}
	
	public void switchToChildTabAndWait() {
	    try {
	        TabSwitch.setMainWindowHandle();
	        TabSwitch.switchToChildTab();
	        TestUtil.waitForPageToLoad(driver);
	    } catch (Exception e) {
	        System.out.println("Error while switching to child tab: " + e.getMessage());
	    }
	}
	
	 
	
	public void imageUploadphotodump() {
		WebElement fileInput = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']"))
				);

		String basePath = System.getProperty("user.dir") + 
				"\\src\\test\\resources\\Images\\";

		fileInput.sendKeys(
						basePath + "projectimage.jpg\n" +
						basePath + "propertyImage1.jpg\n" +
						basePath + "propertyImage2.jpg"
				);
	}
	
	public void Image_Upload()throws InterruptedException {

	    scrollUtils.scrollUntilVisible(photo);

	    // Exterior
	    imageUploadphotodump();
	    waitForUploadToDisappear();

	    // Living Room
	    TestUtil.ultraSafeClick(livingroom, driver);
	    imageUploadphotodump();
	    waitForUploadToDisappear();

	    // Bedroom
	    TestUtil.ultraSafeClick(bedroom, driver);
	    imageUploadphotodump();
	    waitForUploadToDisappear();
	}
	
	public void Image_UploadOwner()throws InterruptedException {
		try {
	    scrollUtils.scrollUntilVisible(photo);
	    // Exterior
	    imageUploadphotodump();
	    waitForUploadToDisappear();
	    Thread.sleep(1000);
		}catch(Exception e) {
			
		}
	}
	


	public void waitForUploadToDisappear() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    try {
	        // Wait until overlay is NOT visible anymore
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.cssSelector("div.progress__top__block[style*='display: block']")
	        ));

	    } catch (Exception e) {
	        System.out.println("Overlay did not disappear properly: " + e.getMessage());
	    }
	}
	

	public void continueButton() throws InterruptedException {
		try {
		WaitUtils.waitForElementClickable(driver, continuebutton, 10);
		driver.findElement(continuebutton).click();
		Thread.sleep(3000);
		}catch(Exception e) {
			
		}
	}
	public void propertyDescription() throws InterruptedException {
		try {
		Thread.sleep(3000);
		scrollUtils.scrollUntilVisible(Description);
		WaitUtils.waitForElementClickable(driver, Description, 20);
		driver.findElement(Description).click();
		WaitUtils.waitForElementClickable(driver, Description, 20);
		driver.findElement(Description)
		.sendKeys("This is the nice place to visit in this state please visit on this place");
		Thread.sleep(2000);
		}catch(Exception e) {
			
		}
	}

	public void Submit() throws InterruptedException {
		try {
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(Submit);
		WaitUtils.waitForElementClickable(driver, Submit, 20);
		driver.findElement(Submit).click();
		Thread.sleep(4000);
		}catch(Exception e) {
			
		}
	}
	
	public void Step3Owner() {
		try {
			Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, Step3OwnerDone, 20);
		driver.findElement(Step3OwnerDone).click();
		}catch(Exception e) {
			System.out.println("Step 3 Owner not working properly: " + e.getMessage());
		}

	}
	
	public void ProccedAdditonalFeatures() {
		try {
			Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, ProceedToAdditionalFeatures, 20);
		driver.findElement(ProceedToAdditionalFeatures).click();
		}catch(Exception e) {
			System.out.println("Procced Additonal Features not working properly: " + e.getMessage());
		}
	}
	
	public void ValidateStep2() {
		try {
			Thread.sleep(1000);
		WaitUtils.waitForElementClickable(driver, ValidateStep2, 20);
		driver.findElement(ValidateStep2).click();
		}catch(Exception e) {
			System.out.println("Validate Step two not working properly: " + e.getMessage());
		}
	}

	public String pmtrfnum() throws InterruptedException {
		Thread.sleep(2000);
	    String pmtid = driver.findElement(PropertyId).getText();
	    System.out.println("Property ID: " + pmtid);
	    return pmtid;
	}
	
	public void Popup() {
		try {
			Thread.sleep(1000);
	    	WaitUtils.waitForElementClickable(driver, PopupActionRequired, 30);
			driver.findElement(PopupActionRequired).click();	
	    }
		catch (Exception e) {
		System.out.println("Popup not present or not clickable, continuing...");
    }}
	
	public void Validation() {
		try {
	    	WaitUtils.waitForElementClickable(driver, CityValidationError, 10);
			driver.findElement(CityValidationError).isDisplayed();	
			WaitUtils.waitForElementClickable(driver, ProjectSocityValidationError, 10);
			driver.findElement(ProjectSocityValidationError).isDisplayed();
			WaitUtils.waitForElementClickable(driver, BedroomValidationError, 10);
			driver.findElement(BedroomValidationError).isDisplayed();
			WaitUtils.waitForElementClickable(driver, FloornoValidationError, 10);
			driver.findElement(FloornoValidationError).isDisplayed();
			WaitUtils.waitForElementClickable(driver, TotalFloornoValidationError, 10);
			driver.findElement(TotalFloornoValidationError).isDisplayed();
			WaitUtils.waitForElementClickable(driver, FurnishedValidationError, 10);
			driver.findElement(FurnishedValidationError).isDisplayed();
			enterCity(prop.getProperty("PostProperty_city"));
			ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
			PropertyFeatures_FlatApartment();	
	    }
		catch (Exception e) {
		System.out.println("Error: Check validation is working or not");
    }}
	public String OwnerDashBoardpmtrfnum() throws Exception {
		try {
			Thread.sleep(1000);
	    String OwnerDashBoardpmtid = driver.findElement(OwnerDashBoardPmt).getText();
	    String propertyId = OwnerDashBoardpmtid.replaceAll(".*Property Id:\\s*(\\d+).*", "$1");
	    System.out.println("Property ID: " + propertyId);
	    return propertyId;
		}catch(Exception e) {
		throw e;
		}
	}
	
	public void OwnerPaymentUnderProcessCard() {
		try {
			Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, OwnerPaymentUnderproclose, 20);
		driver.findElement(OwnerPaymentUnderproclose).click();
	    
		}catch(Exception e) {
		}
	}
	public void GoToDashBoard() {
		try {
	    WaitUtils.waitForElementClickable(driver, OwnerDashBoardMyDetailsAreFine, 30);
		driver.findElement(OwnerDashBoardMyDetailsAreFine).click();
		WaitUtils.waitForElementClickable(driver, OwnerGoToDashBoard, 20);
		driver.findElement(OwnerGoToDashBoard).click();
		}catch(Exception e) {
			System.out.println("Exception: GoToDashBoard button not working");
		}
	}
	
	public void loginFlow() throws Exception {
		driver.get(ConfigReader.getProperty("loginUrl"));
		TestUtil.waitForPageToLoad(driver);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnAgent)).click();
		wait.until(ExpectedConditions.elementToBeClickable(mobilenumber)).sendKeys("vishalmahto89@yopmail.com");
		captchaUtils.readCaptchaImage();
		wait.until(ExpectedConditions.elementToBeClickable(pswd)).sendKeys("times@123");
		wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickCross)).click();
//		CookieUtils.saveCookies(driver, "loginCookies.data");
	}
	
	public void B2C() {
		try {
	    WaitUtils.waitForElementClickable(driver, B2CBanner, 30);
		driver.findElement(B2CBanner).click();
		WaitUtils.waitForElementClickable(driver, FOMO, 30);
		driver.findElement(FOMO).click();
		scrollUtils.scrollUntilVisible(FOMO2);
		WaitUtils.waitForElementClickable(driver, FOMO2, 30);
		driver.findElement(FOMO2).click();
		WaitUtils.waitForElementClickable(driver, CloseEducationPopup, 30);
		driver.findElement(CloseEducationPopup).click();
		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(Submitcommon);
		WaitUtils.waitForElementClickable(driver, Submitcommon, 30);
		driver.findElement(Submitcommon).click();
		
		}catch(Exception e) {
			System.out.println("Exception: GoToDashBoard button not working");
		}
	}
	
	public void QuickPost() {
		try {
	    WaitUtils.waitForElementClickable(driver, QuickPost, 20);
		driver.findElement(QuickPost).click();
		}catch(Exception e) {
			System.out.println("Exception: GoToDashBoard button not working");
		}
	}
	
	}
