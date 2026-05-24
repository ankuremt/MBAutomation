package agentPostProperty;
import java.lang.reflect.Method;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import base.TestBase;
import postProperty.DbPropertyValidation;
import postProperty.autoLogin;
import postProperty.loginUser;
import postProperty.postPropertyAgent;
import utils.DBUtilsUpdated;
import utils.TestUtil;


public class SubUserPostPropertyTest extends TestBase {
	private loginUser autoLoginUser;
	private postPropertyAgent postPropertyStep1Page;
	private DbPropertyValidation dbPropertyValidation;
	private autoLogin loginauto;
	private String environment;

	public SubUserPostPropertyTest() {
		super();
	}
	
	@Override
	public WebDriver getDriver() {
		return driver;
	}
	

	@Parameters({ "env" })
	@BeforeClass
	public void initializeBrowser(@Optional("prod") String env) {

		if (env == null || env.isEmpty()) {
			env = "stg";
		}
		this.environment = env;
		logger.info("Test class loaded. Environment: " + environment);

	}

	

	@SuppressWarnings("unchecked")
	@BeforeMethod
	public void setup(Method method) {
		super.setup("web");
		autoLoginUser = new loginUser(driver);
		postPropertyStep1Page = new postPropertyAgent(driver);
		loginauto = new autoLogin();
		dbPropertyValidation =new DbPropertyValidation();
		softAssert = new SoftAssert();
		DBUtilsUpdated.setEnvironment(environment);
		String url;
		switch (environment.toLowerCase()) {

		case "stg":
			url = prop.getProperty("urlstaging");
			break;
		case "prod":
			url = prop.getProperty("url");
			break;
		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}

		driver.get(url);

	}

	@AfterMethod(alwaysRun = true)
	
	  public void tearDown() 
	  
	{ 
		if (driver != null) 
			driver.quit(); 
	}

	@Test(priority = 1,description = "Verify successful property listing creation for Flat/Apartment (Sale-UnfurnishedResaleRTM) with valid data", testName = "TC_01", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleUnfurnishedResaleRTM(Map<String, String> data) throws Exception {
//		autoLoginUser.enterDetails(loginauto.getUrl());
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 2,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedResaleRTM) with valid data", testName = "TC_02", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedResaleRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	@Test(priority = 3,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedResaleUC) with valid data", testName = "TC_03", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedResaleUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 4,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedNewRTM)with valid data", testName = "TC_04", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedNewRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SaleBasicPrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 5,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedNewUC)with valid data", testName = "TC_05", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedNewUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SaleBasicPrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 6,description = "Verify successful property listing creation for Residential House (Sale -Furnished,Resale,RTM) with valid data", testName = "TC_06", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleFurnishedReRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 7,description = "Verify successful property listing creation for Residential House (Sale - Unfurnished-Resale - Ready to Move) with complete details", testName = "TC_07", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleUnFurnishedReRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 8,description = "Verify successful posting of Residential House (Sale – New Property – UC-Furnished) with complete valid data", testName = "TC_08", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleFurnishedReUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 9,description = "Verify successful property listing creation for Villa (Sale-Resale-RTM-Furnished) with valid data", testName = "TC_09", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedReRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 10,description = "Verify successful property listing creation for Villa (Sale-New Property_RTM) with valid data", testName = "TC_10", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedNewRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 11,description = "Verify successful property listing creation for Villa (Sale-Resale-UC) with valid data", testName = "TC_11", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedResaleUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 12,description = "Verify successful property listing creation for Villa (Sale--New Property-UC) with valid data", testName = "TC_12", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedNewUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 13,description = "Verify successful property listing creation for Builder Floor Apartment(Sale-Resale-RTM) with valid data", testName = "TC_13", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedResaleRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 14,description = "Verify successful property listing creation for Builder Floor Apartment (Sale-New Property_RTM) with valid data", testName = "TC_14", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedNewRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 15,description = "Verify successful property listing creation for Builder Floor Apartment (Sale-Resale-UC) with valid data", testName = "TC_15", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedResaleUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 16,description = "Verify successful property listing creation for Builder Floor Apartment (Sale--New Property-UC) with valid data", testName = "TC_16", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedNewPropertyUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 17,description = "Verify successful property listing creation for Residential Land/Plot (Sale--Resale) with valid data", testName = "TC_17", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPropertyPlotSaleResale(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential Land/ Plot");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_cityO"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.DynamicAnyConstructiondone(prop.getProperty("AnyConstructiondone_Plot_NO"));
		postPropertyStep1Page.DynamicBoundaryWall(prop.getProperty("BoundaryWall_Plot_Yes"));
		postPropertyStep1Page.DynamicGatedColony(prop.getProperty("GatedColony_Plot_No"));
		postPropertyStep1Page.FillAreaSection(data);	
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}
	
	@Test(priority = 18,description = "Verify successful property listing creation for Residential Land/Plot (Sale-New Property) with valid data", testName = "TC_18", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPropertyPlotSaleNewProperty(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential Land/ Plot");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_cityO"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.DynamicAnyConstructiondone(prop.getProperty("AnyConstructiondone_Plot_NO"));
		postPropertyStep1Page.DynamicBoundaryWall(prop.getProperty("BoundaryWall_Plot_Yes"));
		postPropertyStep1Page.DynamicGatedColony(prop.getProperty("GatedColony_Plot_No"));
		postPropertyStep1Page.FillAreaSection(data);	
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}
	
	@Test(priority = 19,description = "Verify successful property listing creation for Penthouse (Sale-Resale,RTM,Furnished) with valid data", testName = "TC_19", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseResaleRTMFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 20,description = "Verify successful property listing creation for Penthouse (Sale-New Proeprty,RTM,Furnished) with valid data", testName = "TC_20", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseNewRTMFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 21,description = "Verify successful property listing creation for Penthouse (Sale-Resale,UC,Furnished) with valid data", testName = "TC_21", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseResaleUCFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 22,description = "Verify successful property listing creation for Penthouse (Sale-New Property,UC,Furnished) with valid data", testName = "TC_22", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseNewUCFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 23,description = "Verify successful property listing creation for Studio (Sale-Resale,RTM,Semi-Furnished) with valid data", testName = "TC_23", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioResaleRTMSemiFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 24,description = "Verify successful property listing creation for Studio (Sale-New Property,RTM,Furnished) with valid data", testName = "TC_24", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioNewRTMFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 25,description = "Verify successful property listing creation for Studio (Sale-Resale,UC,Semi-Furnished) with valid data", testName = "TC_25", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioResaleUCSemiFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 26,description = "Verify successful property listing creation for Studio (Sale-New Property,UC,Furnished) with valid data", testName = "TC_26", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioNewUCFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.Image_Upload();
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	@Test(priority = 27,description = "Verify successful property listing creation for Flat/Apartment (rent) with valid data", testName = "TC_27", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostFlatRentUnfurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 28,description = "Verify successful property listing creation for Flat/Apartment (rent-select date)with valid data", testName = "TC_28", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostFlatRentUnfurnishedSelectdate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 29,description = "Verify successful property listing creation for Flat/Apartment (Rent-Furnished)with valid data", testName = "TC_29", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostFlatRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 30,description = "Verify successful property listing creation for Villa (Rent-Immediatly-Furnished) with valid data", testName = "TC_30", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostVillaRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 31,description = "Verify successful property listing creation for Villa (rent-Select Date_Furnished) with valid data", testName = "TC_31", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostVillaRentFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 32,description = "Verify successful property listing creation for Builder Floor Apartment(rent-Immediatly-Furnished) with valid data", testName = "TC_32", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostBuilderFloorRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 33,description = "Verify successful property listing creation for Builder Floor Apartment (rent-Select date-Un Furnished) with valid data", testName = "TC_33", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostBuilderFloorRentFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 34,description = "Verify successful property listing creation for Penthouse (rent-Immediatly,Furnished) with valid data", testName = "TC_34", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostPenthouseRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 35,description = "Verify successful property listing creation for Penthouse (Rent-Select Date ,Unfurnished) with valid data", testName = "TC_35", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostPenthouseRentUnfurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 36,description = "Verify successful property listing creation for Studio (Rent-,Semi-Furnished) with valid data", testName = "TC_36", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostStudioRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10022" ); 
		softAssert.assertAll();
	}
	@Test(priority = 37,description = "Verify successful property listing creation for Studio (Rent-Select Date,UnFurnishe) with valid data", testName = "TC_37", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostStudioRentUnfurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10022" ); 
		softAssert.assertAll();
	}
	@Test(priority = 38,description = "Verify successful property listing creation for Residential House (rent - Immediatly) with valid data", testName = "TC_38", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostResidentialHouseRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 39,description = "Verify successful property listing creation for Residential House (rent - Select Date-UnFurnished) with complete details", testName = "TC_39", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostResidentialHouseRentUnFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.AgentSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10001" ); 
		softAssert.assertAll();
	}
	@Test(priority = 40,description = "Verify successful property listing creation for Flat/Apartment (Sale-UnfurnishedResaleRTM) with valid data", testName = "TC_40", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleUnfurnishedResaleRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 41,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedResaleRTM) with valid data", testName = "TC_41", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedResaleRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	@Test(priority = 42,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedResaleUC) with valid data", testName = "TC_42", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedResaleUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 43,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedNewRTM)with valid data", testName = "TC_43", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedNewRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SaleBasicPrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 44,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedNewUC)with valid data", testName = "TC_44", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedNewUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.enterReraId(prop.getProperty("PostProperty_ReraIDDetail"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SaleBasicPrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 45,description = "Verify successful property listing creation for Residential House (Sale -Furnished,Resale,RTM) with valid data", testName = "TC_45", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleFurnishedReRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.enterLocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 46,description = "Verify successful property listing creation for Residential House (Sale - Unfurnished-Resale - Ready to Move) with complete details", testName = "TC_46", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleUnFurnishedReRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 47,description = "Verify successful posting of Residential House (Sale – New Property – UC-Furnished) with complete valid data", testName = "TC_47", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleFurnishedReUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 48,description = "Verify successful property listing creation for Villa (Sale-Resale-RTM-Furnished) with valid data", testName = "TC_48", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedReRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 49,description = "Verify successful property listing creation for Villa (Sale-New Property_RTM) with valid data", testName = "TC_49", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedNewRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 50,description = "Verify successful property listing creation for Villa (Sale-Resale-UC) with valid data", testName = "TC_50", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedResaleUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 51,description = "Verify successful property listing creation for Villa (Sale--New Property-UC) with valid data", testName = "TC_51", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedNewUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 52,description = "Verify successful property listing creation for Builder Floor Apartment(Sale-Resale-RTM) with valid data", testName = "TC_52", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedResaleRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 53,description = "Verify successful property listing creation for Builder Floor Apartment (Sale-New Property_RTM) with valid data", testName = "TC_53", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedNewRTMSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 54,description = "Verify successful property listing creation for Builder Floor Apartment (Sale-Resale-UC) with valid data", testName = "TC_54", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedResaleUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 55,description = "Verify successful property listing creation for Builder Floor Apartment (Sale--New Property-UC) with valid data", testName = "TC_55", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedNewPropertyUCSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 56,description = "Verify successful property listing creation for Residential Land/Plot (Sale--Resale) with valid data", testName = "TC_56", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPropertyPlotSaleResaleSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential Land/ Plot");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_cityO"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.DynamicAnyConstructiondone(prop.getProperty("AnyConstructiondone_Plot_NO"));
		postPropertyStep1Page.DynamicBoundaryWall(prop.getProperty("BoundaryWall_Plot_Yes"));
		postPropertyStep1Page.DynamicGatedColony(prop.getProperty("GatedColony_Plot_No"));
		postPropertyStep1Page.FillAreaSection(data);	
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}
	
	@Test(priority = 57,description = "Verify successful property listing creation for Residential Land/Plot (Sale-New Property) with valid data", testName = "TC_57", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPropertyPlotSaleNewPropertySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Residential Land/ Plot");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_cityO"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.DynamicAnyConstructiondone(prop.getProperty("AnyConstructiondone_Plot_NO"));
		postPropertyStep1Page.DynamicBoundaryWall(prop.getProperty("BoundaryWall_Plot_Yes"));
		postPropertyStep1Page.DynamicGatedColony(prop.getProperty("GatedColony_Plot_No"));
		postPropertyStep1Page.FillAreaSection(data);	
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}
	
	@Test(priority = 58,description = "Verify successful property listing creation for Penthouse (Sale-Resale,RTM,Furnished) with valid data", testName = "TC_58", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseResaleRTMFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 59,description = "Verify successful property listing creation for Penthouse (Sale-New Proeprty,RTM,Furnished) with valid data", testName = "TC_59", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseNewRTMFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 60,description = "Verify successful property listing creation for Penthouse (Sale-Resale,UC,Furnished) with valid data", testName = "TC_60", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseResaleUCFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 61,description = "Verify successful property listing creation for Penthouse (Sale-New Property,UC,Furnished) with valid data", testName = "TC_61", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseNewUCFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 62,description = "Verify successful property listing creation for Studio (Sale-Resale,RTM,Semi-Furnished) with valid data", testName = "TC_62", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioResaleRTMSemiFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 63,description = "Verify successful property listing creation for Studio (Sale-New Property,RTM,Furnished) with valid data", testName = "TC_63", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioNewRTMFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 64,description = "Verify successful property listing creation for Studio (Sale-Resale,UC,Semi-Furnished) with valid data", testName = "TC_64", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioResaleUCSemiFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeRe"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 65,description = "Verify successful property listing creation for Studio (Sale-New Property,UC,Furnished) with valid data", testName = "TC_65", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioNewUCFurnishedSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicTransactionType(prop.getProperty("PostProperty_TransactionTypeNew"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.DynamicPriceIncludes(prop.getProperty("CarParking"));
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceSalePrice"));
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.DynamicBrokerage(prop.getProperty("Brokerage_option"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	@Test(priority = 66,description = "Verify successful property listing creation for Flat/Apartment (rent) with valid data", testName = "TC_66", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostFlatRentUnfurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 67,description = "Verify successful property listing creation for Flat/Apartment (rent-select date)with valid data", testName = "TC_67", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostFlatRentUnfurnishedSelectdateSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 68,description = "Verify successful property listing creation for Flat/Apartment (Rent-Furnished)with valid data", testName = "TC_68", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostFlatRentFurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Flat/ Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		postPropertyStep1Page.selectTotalFlats_InYourSociety(prop.getProperty("PostProperty_TotalFlatsOption2"));
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.ProjectSociety_Name1(prop.getProperty("PostProperty_ProjectName"));
		postPropertyStep1Page.PropertyFeatures_FlatApartment();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 69,description = "Verify successful property listing creation for Villa (Rent-Immediatly-Furnished) with valid data", testName = "TC_69", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostVillaRentFurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 70,description = "Verify successful property listing creation for Villa (rent-Select Date_Furnished) with valid data", testName = "TC_70", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostVillaRentFurnishedSelectDateSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Villa");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 71,description = "Verify successful property listing creation for Builder Floor Apartment(rent-Immediatly-Furnished) with valid data", testName = "TC_71", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostBuilderFloorRentFurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 72,description = "Verify successful property listing creation for Builder Floor Apartment (rent-Select date-Un Furnished) with valid data", testName = "TC_72", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostBuilderFloorRentFurnishedSelectDateSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Builder Floor Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 73,description = "Verify successful property listing creation for Penthouse (rent-Immediatly,Furnished) with valid data", testName = "TC_73", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostPenthouseRentFurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 74,description = "Verify successful property listing creation for Penthouse (Rent-Select Date ,Unfurnished) with valid data", testName = "TC_74", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostPenthouseRentUnfurnishedSelectDateSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Penthouse");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_BuilderFloor();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 75,description = "Verify successful property listing creation for Studio (Rent-,Semi-Furnished) with valid data", testName = "TC_75", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostStudioRentFurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10022" ); 
		softAssert.assertAll();
	}
	@Test(priority = 76,description = "Verify successful property listing creation for Studio (Rent-Select Date,UnFurnishe) with valid data", testName = "TC_76", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostStudioRentUnfurnishedSelectDateSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Studio Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_Studio();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10022" ); 
		softAssert.assertAll();
	}
	@Test(priority = 77,description = "Verify successful property listing creation for Residential House (rent - Immediatly) with valid data", testName = "TC_77", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostResidentialHouseRentFurnishedImmediatelySubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		postPropertyStep1Page.AcBedSelectionRent();
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 78,description = "Verify successful property listing creation for Residential House (rent - Select Date-UnFurnished) with complete details", testName = "TC_78", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void PostResidentialHouseRentUnFurnishedSelectDateSubUser(Map<String, String> data) throws Exception {
		postPropertyStep1Page.BuilderSubUserLogin();
		postPropertyStep1Page.HomePageCrossButton();
		postPropertyStep1Page.PostPropertyButton();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.PropertyListing_Widget();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Residential House");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_Villa();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.DynamicRentBrokerage(prop.getProperty("Brokerage_optionRent"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Popup();
		String tppmtrfnum = postPropertyStep1Page.pmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10001" ); 
		softAssert.assertAll();
	}
	
	
}


