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
import postProperty.GenericNavigation;
import postProperty.autoLogin;
import postProperty.loginUser;
import postProperty.postPropertyAgent;
import utils.DBUtilsUpdated;
import utils.TestUtil;


public class OwnerPostPropertyTest extends TestBase {
	private loginUser autoLoginUser;
	private postPropertyAgent postPropertyStep1Page;
	// ExcelR excelR;
	private autoLogin loginauto;
	private DbPropertyValidation dbPropertyValidation;
	private GenericNavigation Genericnavigation;
	private String environment;
//	private postPropertyStepTwo stepTwoPage;

	public OwnerPostPropertyTest() {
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
		Genericnavigation = new GenericNavigation();
		postPropertyStep1Page = new postPropertyAgent(driver);
		loginauto = new autoLogin();
		softAssert = new SoftAssert();
		dbPropertyValidation =new DbPropertyValidation();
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

	@Test(priority = 1,description = "Verify successful property listing creation for Flat/Apartment (Sale-UnfurnishedRTM) with valid data", testName = "TC_01", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleUnfurnishedRTM(Map<String, String> data) throws Exception {
//		autoLoginUser.enterDetails(loginauto.getUrl());
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_FlatApartmentCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.Image_UploadOwner();
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" );
		softAssert.assertAll();
	}
	
	@Test(priority = 2,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedRTM) with valid data", testName = "TC_02", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_FlatApartmentCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" );
		softAssert.assertAll();
	}
	@Test(priority = 3,description = "Verify successful property listing creation for Flat/Apartment (Sale-FurnishedUC) with valid data", testName = "TC_03", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatSaleFurnishedUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_FlatApartmentCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10002" );
		softAssert.assertAll();
	}

	@Test(priority = 4,description = "Verify successful property listing creation for Residential House (Sale -Furnished,RTM) with valid data", testName = "TC_04", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleFurnishedRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 5,description = "Verify successful property listing creation for Residential House (Sale - Unfurnished-UC) with complete details", testName = "TC_05", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseSaleUnFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10001" ); 
		softAssert.assertAll();
	}
	
	
	
	@Test(priority = 6,description = "Verify successful property listing creation for Villa (Sale-RTM-Furnished) with valid data", testName = "TC_06", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleFurnishedRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 7,description = "Verify successful property listing creation for Villa (Sale-UC) with valid data", testName = "TC_07", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaSaleUnFurnishedUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.No_OF_Openside();
		postPropertyStep1Page.Widthofroadfacingtheplot(prop.getProperty("Widthofroad_facingthe_plot"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10017" ); 
		softAssert.assertAll();
	}
	
	
	
	
	
	@Test(priority = 8,description = "Verify successful property listing creation for Builder Floor Apartment(Sale-RTM) with valid data", testName = "TC_08", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleFurnishedRTM(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	
	
	
	@Test(priority = 9,description = "Verify successful property listing creation for Builder Floor Apartment (Sale--UC) with valid data", testName = "TC_09", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorSaleUnFurnishedUC(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 10,description = "Verify successful property listing creation for Residential Land/Plot (Sale) with valid data", testName = "TC_10", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPropertyPlotSale(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.ProccedAdditonalFeatures();
		postPropertyStep1Page.ValidateStep2();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10000" ); 
		softAssert.assertAll();
	}
	
	
	
	@Test(priority = 11,description = "Verify successful property listing creation for Penthouse (Sale-RTM,Furnished) with valid data", testName = "TC_11", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseRTMFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	@Test(priority = 12,description = "Verify successful property listing creation for Penthouse (Sale-UC,UnFurnished) with valid data", testName = "TC_12", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseUCUnFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10021" ); 
		softAssert.assertAll();
	}
	
	
	
	
	@Test(priority = 13,description = "Verify successful property listing creation for Studio (Sale-RTM,Semi-Furnished) with valid data", testName = "TC_13", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioRTMSemiFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_StudioCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusRTM"));
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 14,description = "Verify successful property listing creation for Studio (Sale-UC,Furnished) with valid data", testName = "TC_14", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioUCFurnished(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_StudioCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicPossessionStatus(prop.getProperty("PostProperty_PossessionStatusUC"));
		postPropertyStep1Page.AvailableFrom();
		postPropertyStep1Page.SalePrice();
		postPropertyStep1Page.BookingAmount(prop.getProperty("BookingAmount_Sale"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationSale( tppmtrfnum, "S", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 15,description = "Verify successful property listing creation for Flat/Apartment (Rent-UnfurnishedImmediately) with valid data", testName = "TC_15", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatRentUnfurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_FlatApartmentCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 16,description = "Verify successful property listing creation for Flat/Apartment (Rent-UnFurnishedSelectDate) with valid data", testName = "TC_16", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postFlatRentFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_FlatApartmentCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10002" ); 
		softAssert.assertAll();
	}
	@Test(priority = 17,description = "Verify successful property listing creation for Residential House (Rent -Furnished) with valid data", testName = "TC_17", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10001" ); 
		softAssert.assertAll();
	}
	@Test(priority = 18,description = "Verify successful property listing creation for Residential House (Rent -UnFurnished) with valid data", testName = "TC_18", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postResidentialHouseRentUnFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10001" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 19,description = "Verify successful property listing creation for Villa (Rent-Furnished,Immediately) with valid data", testName = "TC_19", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 20,description = "Verify successful property listing creation for Villa (Rent-UnFurnished,SelectDate) with valid data", testName = "TC_20", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postVillaRentUnFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_ResidentialHouse_VillaCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.DynamicCornerPlot(prop.getProperty("CornerPlot"));
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10017" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 21,description = "Verify successful property listing creation for Builder Floor Apartment (Rent-) with valid data", testName = "TC_21", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorRentUnFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Unfurnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 22,description = "Verify successful property listing creation for Builder Floor Apartment (Rent-Selectdate) with valid data", testName = "TC_22", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postBuilderFloorRentUnFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.Step3Owner();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10003" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 23,description = "Verify successful property listing creation for Penthouse (Rent,Furnished,Immediately) with valid data", testName = "TC_23", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 24,description = "Verify successful property listing creation for Penthouse (Rent,Furnished,SelectDate) with valid data", testName = "TC_24", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postPenthouseRentFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_BuilderFloorCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10021" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 25,description = "Verify successful property listing creation for Studio (Rent,Semi-Furnished) with valid data", testName = "TC_25", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioRentSemiFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_StudioCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Semi-Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 26,description = "Verify successful property listing creation for Studio (Rent,Furnished,SelectDate) with valid data", testName = "TC_26", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postStudioRentFurnishedSelectDate(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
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
		postPropertyStep1Page.PropertyFeatures_StudioCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentSelectDate();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10022" ); 
		softAssert.assertAll();
	}
	
	@Test(priority = 27,description = "Verify successful property listing creation for Service (Rent,Furnished) with valid data", testName = "TC_27", groups = {
	"P0" }, dataProvider = "DataProviders", dataProviderClass = utils.DataProviders.class)
	public void postServiceRentFurnishedImmediately(Map<String, String> data) throws Exception {
		postPropertyStep1Page.OwnerLogin();
		postPropertyStep1Page.OpenPostPropertyUrl();
		postPropertyStep1Page.Select_package();
		postPropertyStep1Page.RentProperty();
		postPropertyStep1Page.selectPropertyType("Service Apartment");
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedPropertyType(),
		        data.get("PropertyType"),
		        "Property Type mismatch"
		);
		Thread.sleep(2000);
		postPropertyStep1Page.enterCity(prop.getProperty("PostProperty_city"));
		postPropertyStep1Page.Enterlocality();
		postPropertyStep1Page.PropertyFeatures_FlatApartmentCommon();
		postPropertyStep1Page.DynamicFurnishedStatus(prop.getProperty("Furnished"));
		softAssert.assertEquals(
		        postPropertyStep1Page.getSelectedFurnishedStatus(),
		        data.get("FurnishedStatusType"),"FurnishedStatus Type mismatch");
		postPropertyStep1Page.FloorAllowedForConstruction(prop.getProperty("PostProperty_FloorAllowedForConstruction10"));
		postPropertyStep1Page.FillAreaSection(data);
		postPropertyStep1Page.TransactionTypeRentImmediately();
		postPropertyStep1Page.DynamicAgeOfConstruction(prop.getProperty("PostProperty_AgeOfConstruction1"));
		postPropertyStep1Page.EnterRentPriceDetails();
		postPropertyStep1Page.MaintenanceChargesPrice(prop.getProperty("MaintanceRentPrice"));
		postPropertyStep1Page.SecurityAmountRent(prop.getProperty("PostProperty_security"));
		postPropertyStep1Page.continueButton();
		postPropertyStep1Page.propertyDescription();
		postPropertyStep1Page.Submit();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		postPropertyStep1Page.GoToDashBoard();
		postPropertyStep1Page.switchToChildTabAndWait();
		postPropertyStep1Page.OwnerPaymentUnderProcessCard();
		String tppmtrfnum = postPropertyStep1Page.OwnerDashBoardpmtrfnum(); 
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");   
		dbPropertyValidation.DbPropertyValidationRent( tppmtrfnum, "R", "10020" ); 
		softAssert.assertAll();
	}
	
	
}

