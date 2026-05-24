package MsiteTestCases;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import listeners.TestListener;
import java.lang.reflect.Method;
import listeners.DataProviderTransformer;
import base.TestBase;
import pages.ContactPage;
import pages.Homepage;
import pages.Mb_SRP;
import utils.DBUtilsUpdated;
import utils.TestUtil;
import MsitePages.Msite_PDP;

@Listeners({ TestListener.class, DataProviderTransformer.class })

	public class MSitePDPTest extends TestBase implements TestListener.WebDriverProvider {

	    private Msite_PDP pdp;
	    
	    private String environment;

	    public MSitePDPTest() {
	        super();
	    }

	    @Parameters({ "env" })
	    @BeforeClass
	    public void initializeBrowser(@Optional("prod") String env) {

	        if (env == null || env.isEmpty()) {
	            env = "prod";
	        }

	        this.environment = env;
	        logger.info("Test class loaded. Environment: " + environment);
	    }

	    @Override
	    public WebDriver getDriver() {
	        return driver;
	    }

	    @BeforeMethod
	    public void setup(Method method) {

	        super.setup("mobile");

	        pdp = new Msite_PDP(driver);
	        new Homepage(driver);
	        new Mb_SRP(driver);
	        new ContactPage(driver, environment);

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
	        logger.info("🌐 Navigated to: " + url);
	    }

//	Msite_PDP pdp;
//
//	@BeforeMethod
//	@Parameters("platform")
//	public void setupTest(String platform) {
//
//		setup(platform);
//
//		getDriver().get(prop.getProperty("url"));
//
//		pdp = new Msite_PDP(getDriver());
//		softAssert = new SoftAssert();
//	}

	@AfterMethod

	public void tearDown() {

		if (getDriver() != null) {
			getDriver().quit(); // closes browser completely
		}

		System.out.println("Browser closed successfully");
	}

		@Test(priority = 1, description = "Verify that Magic_Home link is getting open", testName = "NH_MS_81", groups = { "P0" })
		public void Magic_Home_Page() throws InterruptedException {
	
			pdp.MagicHome();
			String actualUrl = getDriver().getCurrentUrl();
		    String expectedPath = prop.getProperty("MagicHomeUrl");
		    softAssert.assertTrue(actualUrl.contains(expectedPath),"Magic Home page URL is incorrect");
		    softAssert.assertAll();
	
		}
	
		@Test(priority = 2,description = "Verify Get App navigation", testName = "NH_MS_22", groups = { "P0" })
		public void Get_App_Open() throws InterruptedException {
			pdp.MagicHome();
			softAssert.assertTrue(pdp.MagicHome_GetApp(),"Get App button click failed");
			softAssert.assertAll();
		}
		
		@Test(priority = 3,description = "Verify Search button functionality", testName = "NH_MS_23", groups = { "P0" })
		public void Search_Bar() throws InterruptedException {
			pdp.MagicHome();
			pdp.MagicHome_SearchBar();
			softAssert.assertTrue(pdp.isSearchBarClickable(),"Search bar is not clickable");
			//softAssert.assertTrue(false,"Search bar is not clickable");
			softAssert.assertAll();
		}
		@Test(priority = 4,description = "Verify Share button functionality", testName = "NH_MS_24", groups = { "P0" })
		public void Share_Icon() throws InterruptedException {
			pdp.MagicHome();
			pdp.MagicHome_Share_Icon();
			softAssert.assertTrue(pdp.isSharePopupVisible(),"Share popup did not open");
		    softAssert.assertAll();
		}
		@Test(priority = 5,description = "Verify Project details navigation", testName = "NH_MS_26", groups = { "P0" })
		public void First_Project_Detail_Navigation_Check() throws InterruptedException {
			pdp.MagicHome();
			pdp.MagicHome_Project_Detail();
			String actualUrl = getDriver().getCurrentUrl();

		    softAssert.assertTrue(actualUrl.contains(prop.getProperty("ProjectDetailPageKey")),
		            "Project Detail Page did not open");

		    softAssert.assertAll();
		}
	
		@Test(priority = 6,description = "Verify Download Brochure button", testName = "NH_MS_27", groups = { "P0" })
		public void MagicHome_FirstProjectCard_Download_Brochure() throws InterruptedException {
			pdp.MagicHome();
			boolean DownloadBrochure_result = pdp.MagicHome_ProjectCard_DownloadBrochure();
			softAssert.assertTrue(DownloadBrochure_result,"Brochure popup did not open");
		    softAssert.assertAll();
		}
		
		@Test(priority = 7,description = "Verify Contact Seller button on project card", testName = "NH_MS_28", groups = { "P0" })
		public void MagicHome_FirstProjectCard_Contact_Button() throws InterruptedException {
			pdp.MagicHome();
			boolean Contact_Button_result = pdp.MagicHome_ProjectCard_Contact_Button();
			softAssert.assertTrue(Contact_Button_result,"Contact Seller popup is not displayed");
		    softAssert.assertAll();
		}
	
		@Test(priority =8,description = "Verify View Amenities and View Specifications link navigation", testName = "NH_MS_31", groups = { "P0" })
		public void MagicHome_PD_FirstProject_ViewAmenities_Navigation() throws InterruptedException {
			softAssert.assertTrue(pdp.MagicHome_PD_ProjectCard_ViewAmenities_Navigation(), 
					"Amenities and Specification section validation fail");
			softAssert.assertTrue(pdp.isAmenitiesSectionDisplayed(),
		            "Amenities section is not displayed");
		    softAssert.assertTrue(pdp.isSpecificationSectionDisplayed(),
		            "Specification section is not displayed");
		    softAssert.assertAll();
		}
		@Test(priority = 9,description = "Verify Floor Plans & Pricing section heading and BHK filter display and functionality", testName = "NH_MS_32", groups = { "P0" })
		public void MagicHome_PD_Floors_Pricing_BHK_Filter() throws InterruptedException {
		    String selectedBhk = pdp.MagicHome_PD_ProjectDetailPage_Floor_BHK_Filter();
			/*For Fail Condition
			String selectedBhk="4 BHK";
			*/
		    softAssert.assertTrue(
		            pdp.validateBhkCards(selectedBhk),
		            "Floor plan cards do not match selected BHK filter"
		    );
		    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		    softAssert.assertAll();
		}
		@Test(priority = 10,description = "Verify Skip and Show Interest functionality in Most Popular Projects", testName = "NH_MS_58", groups = { "P1" })
		public void MagicHome_ProjectDetail_Skip() throws InterruptedException {
			boolean Skip_result = pdp.MagicHome_Popular_Project_SKIP();
		    softAssert.assertTrue(Skip_result, "Skip button is not clickable or not working");
		    softAssert.assertAll();
		}

	@Test(priority = 11,description = "Verify Skip and Show Interest functionality in Most Popular Projects", testName = "NH_MS_58", groups = { "P1" })
	public void MagicHome_ProjectDetail_Show_INterest() throws InterruptedException {
		pdp.MagicHome();
		//pdp.MagicHome_Popular_Project_ShowInterest();
		boolean ShowIntrest_result = pdp.MagicHome_Popular_Project_ShowInterest();

	    softAssert.assertTrue(ShowIntrest_result, "ShowInterest button is not clickable or not working");
	    softAssert.assertAll();
	}
	
	@Test(priority = 12,description = "Verify About Project section visibility and Read More functionality", testName = "NH_MS_43", groups = { "P0" })
	public void MagicHome_ProjectDetail_AboutProject_ReadMore() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_AboutProject_ReadMore();
		softAssert.assertTrue(pdp.MagicHome_AboutProject_ReadMore(),
	            "Read More section is not visible"
	    );

	    softAssert.assertAll();
	}
	@Test(priority = 13,description ="Verify Top Amenities section visibility and View All navigation",testName = "NH_MS_44", groups = { "P1" })
	public void MagicHome_Detailed_project_plane_Amenities() throws InterruptedException {
		boolean isAmenitiesVisible = pdp.MagicHome_Detailed_Project_Plane_Amenities();
	    softAssert.assertTrue(isAmenitiesVisible,"Amenities section is not displayed after click");
	    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	    softAssert.assertAll();
	}
	
	@Test(priority = 14,description = "Verify Landmarks section visibility and \"+ more\" functionality", testName = "NH_MS_56", groups = { "P1" })
	public void MagicHome_Detailed_project_plane() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_Detailed_Project_Plane_Landmark();
		boolean isLandmarksVisible = pdp.MagicHome_Detailed_Project_Plane_Landmark();

	    softAssert.assertTrue(isLandmarksVisible,"Landmark section is not displayed after click");
	    softAssert.assertAll();
	}
	@Test(priority = 15,description = "Verify Detailed Project Plan ", testName = "NH_MS_42", groups = { "P0" })
	public void MagicHome_Detailed_project_plane_D() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		pdp.MagicHome_Detailed_Project_Plane();
		
		String actualUrl = getDriver().getCurrentUrl();
	    String expectedPath = prop.getProperty("MagicHome_Detailed_Rera");
	    softAssert.assertTrue(actualUrl.contains(expectedPath)," Rera Detailed_Project_Plane page URL is incorrect");
	    softAssert.assertAll();
	}
	@Test(priority = 16,description = "Verify information section visibility and cards display", testName = "NH_MS_40", groups = { "P0" })
	public void MagicHome_information() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_Information_Section();
		boolean isVisible = pdp.MagicHome_Information_Section();

	    softAssert.assertTrue(
	    		isVisible,
	            "Information section is not visible"
	    );

	    softAssert.assertAll();
	}
	@Test(priority = 17,description = "Verify Contact Agent button on property card", testName = "NH_MS_39", groups = { "P0" })
	public void MagicHome_Contact_CTA() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_Contact_CTA_Click();
		boolean isContactFormVisible = pdp.MagicHome_Contact_CTA_Click();
		softAssert.assertTrue(
				isContactFormVisible,
	            "Contact form is not visible after clicking CTA"
	    );

	    softAssert.assertAll();
		
	}
	@Test(priority = 18,description = "Verify property card details, image display, and View Floor Plan link", testName = "NH_MS_38", groups = { "P0" })
	public void MagicHome_ViewFloorPlan() throws InterruptedException {
		boolean ViewFloorPlanresult = pdp.MagicHome_ViewFloorPlan();
	    softAssert.assertTrue(ViewFloorPlanresult,"Either no Floor Plan cards found OR click did not open popup");
        softAssert.assertAll();
	}
	
	@Test(priority = 19,description = "Verify floor plan card details display and image interaction", testName = "NH_MS_33", groups = { "P0" })
	public void MagicHome_EMI() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_ViewFloorPlan_Emi();
		boolean ViewFloorPlan_Emi_result = pdp.MagicHome_ViewFloorPlan_Emi();
	    softAssert.assertTrue(ViewFloorPlan_Emi_result,"EMI is not showing on the View Floor plan Card");
        softAssert.assertAll();
	}
	
	@Test(priority = 20,description = "Verify floor plan card details display and image interaction", testName = "NH_MS_33", groups = { "P0" })
	public void MagicHome_ViewFloorPlan_Price_EMi() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_ViewFloorPlan_Price_EMi();
		boolean ViewFloorPlan_Price_result = pdp.MagicHome_ViewFloorPlan_Price_EMi();
	    softAssert.assertTrue(ViewFloorPlan_Price_result,"Card Price not showing on the View Floor plan Card");
        softAssert.assertAll();
	}
	
	@Test(priority = 21,description = "Verify Price, configuration, RERA, and rating display on project card", testName = "NH_MS_29", groups = { "P0" })
	public void MagicHome_Detailed_project_plane_PropWorth() throws InterruptedException {
		boolean propWorth = pdp.MagicHome_Detailed_Project_Plane_Propworth();
	    softAssert.assertTrue(propWorth, "PropWorth content not visible");
	    boolean review = pdp.MagicHome_Detailed_Project_Plane_ProjectReview();
	    softAssert.assertTrue(review, "Project Review content not visible");
	    boolean legal = pdp.MagicHome_Detailed_Project_Plane_LegalCertificate();
	    softAssert.assertTrue(legal, "Legal Certificate content not visible");
	    softAssert.assertAll();
	}
	/*
	@Test(priority = 22)
	public void MagicHome_Detailed_project_plane_Rera() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		Thread.sleep(2000);
		pdp.MagicHome_Detailed_Project_Plane_LegalCertificate();
		
	
	}
	*/
	
	@Test(priority = 22,description = "Verify See all properties link", testName = "NH_MS_35", groups = { "P0" })
	public void MagicHome_SeeAllProeprties() throws InterruptedException {
		boolean result = pdp.MagicHome_SeeAllProperties();
        softAssert.assertTrue(result,"See All Properties link validation failed");
        softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
        softAssert.assertAll();
        }
	@Test(priority = 23,description = "User is on New Home SRP page and sticky footer is visible", testName = "NH_MS_21", groups = { "P0" })
	public void MagicHome_StickeyButton() throws InterruptedException {
		pdp.MagicHome();
		//pdp.MagicHome_HOTSPOT();
		boolean isHotspotVisible = pdp.MagicHome_HOTSPOT();
	    softAssert.assertTrue(isHotspotVisible,
	            "Hotspot section is not visible after click");
		pdp.MagicHome_Preels();
		Thread.sleep(2000);
		String oldUrl = driver.getCurrentUrl();
		pdp.MagicHome_PopularProject();
		String newUrl = driver.getCurrentUrl();
		/*
		softAssert.assertTrue(oldUrl.equals(newUrl),
		        "Forcefully failing by expecting same URL");
		        */
		softAssert.assertFalse(oldUrl.equals(newUrl),
		        "URL did not change after clicking Popular Project");

		softAssert.assertAll(); 
		
	}
	
	@Test(priority = 24,description = "Verify New Home Property Card Image Navigation and Information Display", testName = "NH_MS_12", groups = { "P0" })
	public void MagicHome_FirstCardMatch() throws InterruptedException {
		pdp.MagicHome();
		//pdp.MagicHome_PropertyCard();
		boolean CardValidationresult = pdp.MagicHome_PropertyCard();
      softAssert.assertTrue(CardValidationresult,"Card Project name validation failed");
      softAssert.assertAll();
	}
	
	@Test(priority = 25,description = "Verify Hotspots City Dropdown Functionality", testName = "NH_MS_3", groups = { "P1" })
	public void MagicHome_OpenHotSpotsCity() throws InterruptedException {
		pdp.MagicHome();
		boolean HotSpotsSelectCity_result = pdp.MagicHome_OpenHotSpotsCityList();
      softAssert.assertTrue(HotSpotsSelectCity_result,"HotSpotsSelectCity validation failed");
      softAssert.assertAll();
	}
	
	@Test(priority = 26,description = "Verify Hotspot Navigation and City Change Update", testName = "NH_MS_4", groups = { "P1" })
	public void MagicHome_HotSpotsCityChange() throws InterruptedException {
		pdp.MagicHome();
	    String oldUrl = driver.getCurrentUrl();
	    pdp.MagicHome_Citychange();
	    String newUrl = driver.getCurrentUrl();
	    softAssert.assertNotEquals(newUrl, oldUrl,
	            "URL did not change after selecting a city");
	    softAssert.assertTrue(
	            newUrl.contains(prop.getProperty("MagicHomeUrl")),"URL does not contain expected text after selecting city");
	    softAssert.assertAll();
	}
	@Test(priority = 27,description = "Verify Filter Panel Open Functionality", testName = "NH_MS_6", groups = { "P1" })
	public void MagicHome_MH_Filter() throws InterruptedException {
		pdp.MagicHome();
		boolean Search_Filter_Section_result = pdp.MagicHome_Filter();
      softAssert.assertTrue(Search_Filter_Section_result,"Search_Filter_Section validation failed");
      softAssert.assertAll();
	}
	@Test(priority = 28,description = "Verify Filters Panel Back and Reset Button Functionality", testName = "NH_MS_8", groups = { "P1" })
	public void MagicHome_Reset_Filter() throws InterruptedException {
		pdp.MagicHome();
		boolean Reset_Filter_result = pdp.MagicHome_Filter_Reset();
      softAssert.assertTrue(Reset_Filter_result,"Search_Filter_Reset validation failed");
      softAssert.assertAll();
	}
	
	@Test(priority = 30,description = "Verify Pre-Launch Projects Navigation", testName = "NH_MS_10", groups = { "P1" })
	public void MagicHome_Pre_Launch_Projects() throws InterruptedException {
		pdp.MagicHome();
		String Pre_Launch_Projects_oldUrl = driver.getCurrentUrl();
	    pdp.MagicHome_PreLaunchProject();
	    String Pre_Launch_Projects_newUrl = driver.getCurrentUrl();
	    softAssert.assertNotEquals(Pre_Launch_Projects_newUrl, Pre_Launch_Projects_oldUrl,
	            "URL did not change after selecting a city");
	    softAssert.assertTrue(
	    		Pre_Launch_Projects_newUrl.contains(prop.getProperty("MagicHome_PreLaunchProject")),"URL does not contain expected text after Pre-Lauch Url get Open");
	    softAssert.assertAll();
	}
	
	@Test(priority = 31,description = "Verify Share Property Functionality (Popup, Social Share, Copy Link)", testName = "NH_MS_11", groups = { "P1" })
	public void MagicHome_ShareIcon_CopyLink() throws InterruptedException {
		pdp.MagicHome();
	    Boolean ShareIcon_CopyLink=pdp.MagicHome_Share_CopyLink();
	    softAssert.assertTrue(ShareIcon_CopyLink,"ShareIcon_CopyLink validation failed");
	    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
	      softAssert.assertAll();
	}
	
	/*
	@Test(priority = 32,description = "Verify Expert Reviews & Advice Section Visibility and Video Functionality", testName = "NH_MS_13", groups = { "P1" })
	public void MagicHome_ExpertReviewAdvice() throws InterruptedException {
		pdp.MagicHome();
	    pdp.MagicHome_ExpertReviewAdvice();
	    
	}
	
*/
	@Test(priority = 33,description = "Verify Preels Card Visibility", testName = "NH_MS_14", groups = { "P1" })
	public void MagicHome_MH_ViewAllPreels() throws InterruptedException {
		pdp.MagicHome();
		String ViewAllPreels_oldUrl = driver.getCurrentUrl();
		pdp.MagicHome_ViewAllPreels();
	    String ViewAllPreels_newUrl = driver.getCurrentUrl();
	    softAssert.assertNotEquals(ViewAllPreels_newUrl, ViewAllPreels_oldUrl,
	            "URL did not change Preels video is not get open");
	    softAssert.assertTrue(
	    		ViewAllPreels_newUrl.contains(prop.getProperty("MagicHome_ViewAllPreels")),"URL does not contain expected text after Preels get Open");
	    softAssert.assertAll();
	}
	
	@Test(priority = 34,description = "Verify RERA Reports Visibility", testName = "NH_MS_14", groups = { "P1" })
	public void MagicHome_MH_ReraReport() throws InterruptedException {
		pdp.MagicHome();
		String ReraReport_oldUrl = driver.getCurrentUrl();
		pdp.MagicHome_ViewRearReport();
	    String ReraReport_newUrl = driver.getCurrentUrl();
	    softAssert.assertNotEquals(ReraReport_newUrl, ReraReport_oldUrl,
	            "URL did not change Rera Report is not get open");
	    softAssert.assertTrue(
	    		ReraReport_newUrl.contains(prop.getProperty("MagicHome_Detailed_Rera")),"URL does not contain expected text after Rera Report get Open");
	    softAssert.assertAll();
	}
	
	@Test(priority = 35,description = "Verify Brochure CTA Functionality", testName = "NH_MS_15", groups = { "P1" })
	public void MagicHome_Brochure_CTA() throws InterruptedException {
		pdp.MagicHome();
		boolean Brochure_Contact_CTA_result = pdp.MagicHome_Brochure_Contact_CTA();
	      softAssert.assertTrue(Brochure_Contact_CTA_result,"Brochure_Contact_CTA validation failed");
	      softAssert.assertAll();
	}
	
	@Test(priority = 36,description = "Verify Preels Section and Card Visibility with Playback Functionality", testName = "NH_MS_17", groups = { "P1" })
	public void MagicHome_PreelsSection() throws InterruptedException {
		pdp.MagicHome();
		boolean PreelsSection_result = pdp.MagicHome_PreelsSection();
	      softAssert.assertTrue(PreelsSection_result,"Preels section validation failed");
	      softAssert.assertAll();
	}
	
	@Test(priority = 37,description = "Verify  Most Popular New Projects” Card Functionality (Skip & Show Interest)", testName = "NH_MS_18", groups = { "P1" })
	public void MagicHome_Popular_New_Projects() throws InterruptedException {
		pdp.MagicHome();
		boolean Popular_New_Projects_result = pdp.MagicHome_Popular_New_Projects();
	      softAssert.assertTrue(Popular_New_Projects_result,"Popular_New_Projects validation failed");
	      softAssert.assertAll();
	}
	
	@Test(priority = 38,description = "Verify Explore Projects Category Navigation & Project Card Interaction", testName = "NH_MS_19", groups = { "P1" })
	public void MagicHome_JustLaunch_TopBuilder() throws InterruptedException {
		pdp.MagicHome();
		boolean [] JustLaunched_TopBuilders_result = pdp.MagicHome_JustLaunched_TopBuilders();
	    //softAssert.assertTrue(JustLaunched_TopBuilders_result,"Just Launched or Top Builder validation failed");
	    softAssert.assertTrue(JustLaunched_TopBuilders_result[0], "Just Launched validation failed");
		softAssert.assertTrue(JustLaunched_TopBuilders_result[1], "Top Builder validation failed");
	    softAssert.assertAll();
	}
	
	@Test(priority = 39,description ="Verify Top Amenities section visibility and View All navigation",testName = "NH_MS_44", groups = { "P1" })
	public void MagicHome_Detailed_project_Plane_Amenities() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		//pdp.MagicHome_Detailed_Project_Plane_Amenities();
		boolean isAmenitiesVisible = pdp.MagicHome_Detailed_Project_Plane_Amenities();
	    softAssert.assertTrue(isAmenitiesVisible,"Amenities section is not displayed after click");
	    softAssert.assertAll();
	}
	
	@Test(priority = 40,description ="Verify Technical Specifications section visibility, Read More/Less, and See Expert Analysis",testName = "NH_MS_45", groups = { "P1" })
	public void MagicHomeTechnicalSpecifications() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean TechnicalSpecifications_ReadMore = pdp.MagicHome_Technical_Specifications();
	    softAssert.assertTrue(TechnicalSpecifications_ReadMore,"TechnicalSpecifications_ReadMore section is not get visible and clickable");
	    softAssert.assertAll();
	}
	
	@Test(priority = 41,description ="Verify Key USPs section visibility, Read More/Less, and See Expert Analysis",testName = "NH_MS_46", groups = { "P1" })
	public void MagicHomeUSPS() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean USPS_ReadMore_LessResult = pdp.MagicHome_USPs_section();
	    softAssert.assertTrue(USPS_ReadMore_LessResult,"USPS ReadMore and Less section is not get visible and clickable");
	    softAssert.assertAll();
	}
	
	@Test(priority = 42,description ="Verify Preels section visibility and card click functionality",testName = "NH_MS_48", groups = { "P1" })
	public void MagicHomeProjectDeatils_preels() throws InterruptedException {
		 String oldUrl = driver.getCurrentUrl();
		    pdp.MagicHomePreelsection();
		    String newUrl = driver.getCurrentUrl();
		    softAssert.assertNotEquals(newUrl, oldUrl,
		            "URL did not change after selecting clicking the preels");
		    softAssert.assertTrue(
		            newUrl.contains(prop.getProperty("MagicHome_ViewAllPreels")),"URL does not contain expected text after click on preels");
		    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		    softAssert.assertAll();
	}
	
	@Test(priority = 43,description ="Verify Preels section visibility and card click functionality",testName = "NH_MS_48", groups = { "P1" })
	public void MagicHomeProjectDeatils_ViewAllpreels() throws InterruptedException {
		driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		 String oldUrl = driver.getCurrentUrl();
		    pdp.MagicHomeViewAllPreelsection();
		    String newUrl = driver.getCurrentUrl();
		    softAssert.assertNotEquals(newUrl, oldUrl,
		            "URL did not change after selecting clicking the View All preels button");
		    softAssert.assertTrue(
		            newUrl.contains(prop.getProperty("MagicHome_ViewAllPreels")),"URL does not contain expected text after click on View All preels button");
		    softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		    softAssert.assertAll();
	}
	
	@Test(priority = 44,description ="Verify Ratings & Reviews section visibility and rating display",testName = "NH_MS_50", groups = { "P1" })
	public void MagicHomeProjectDeatils_Ratings_Reviews() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean RatingandReviewResult = pdp.MagicHome_Ratings_Reviews();
		softAssert.assertTrue(RatingandReviewResult,"Ratings summary, overall rating, Buyer Reviews Block is not dispaly");
		softAssert.assertAll();
	}
	
	@Test(priority = 45,description ="Verify View All Reviews and Show More functionality",testName = "NH_MS_51", groups = { "P1" })
	public void MagicHomeProjectDeatils_Buyer_Reviews_ShowMore_ReviewAll() throws InterruptedException {
		boolean[] ShowMore_ReviewAll_result = pdp.MagicHomeViewAllReviews_showMore();
		softAssert.assertTrue(ShowMore_ReviewAll_result[0], "Show More button not clicked");
		softAssert.assertTrue(ShowMore_ReviewAll_result[1], "View All Reviews button not clicked");
		softAssert.assertAll();
	}
	
	@Test(priority = 46,description ="Verify mandatory field validation in review form",testName = "NH_MS_53", groups = { "P1" })
	public void MagicHomeProjectDeatils_validation_in_review() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean Write_Review_Result = pdp.MagicHome_validation_in_review();
		softAssert.assertTrue(Write_Review_Result,"mandatory field validation fail");
		softAssert.assertAll();
	}
	
	@Test(priority = 47,description ="Verify Write Project Review button and form submission",testName = "NH_MS_52", groups = { "P1" })
	public void MagicHomeProjectDeatils_WriteReviewSubmit() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean Write_ReviewSubmit_Result = pdp.MagicHome_review_formsubmission();
		softAssert.assertTrue(Write_ReviewSubmit_Result,"review is not get submitted");
		softAssert.assertAll();
	}
	@Test(priority = 48,description ="Verify Compare Projects section visibility and Get Started button",testName = "NH_MS_54", groups = { "P1" })
	public void MagicHomeProjectDeatils_CompareProjectVisibilty() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean CompareProject_Result = pdp.MagicHome_CompareProjectVisibilty();
		softAssert.assertTrue(CompareProject_Result,"Compare project block is not visible");
		softAssert.assertAll();
	}
	
	@Test(priority = 49,description ="Verify What's Nearby section, Show on Map, and \"View on Map\" redirection",testName = "NH_MS_55", groups = { "P1" })
	public void MagicHomeProjectDeatils_Nearbysection_Showon_Map() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean NearBy_ShowMap_Result = pdp.MagicHome_Nearbysection_Showon_Map();
		softAssert.assertTrue(NearBy_ShowMap_Result,"Near By and show map pin info not visible");
		softAssert.assertAll();
	}
	
	@Test(priority = 50,description ="Verify Landmarks section visibility",testName = "NH_MS_56", groups = { "P1" })
	public void MagicHomeProjectDeatils_Landmarks_section() throws InterruptedException {
		boolean LandMarkSection_Result = pdp.MagicHome_Landmarks_section();
		softAssert.assertTrue(LandMarkSection_Result,"Near by landmark wrapper is not visible");
		softAssert.assertTrue(!TestUtil.isPageDisplayed("Oops... something is missing", driver), "page 404");
		softAssert.assertAll();
	}
	
	@Test(priority = 51,description ="Verify Most Popular Projects section visibility",testName = "NH_MS_57", groups = { "P1" })
	public void MagicHomeProjectDeatils_Projects_section_visibility() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean MostPopular_Projects_section_visibility_Result = pdp.MagicHome_Popular_Projects_section_visibility();
		softAssert.assertTrue(MostPopular_Projects_section_visibility_Result,"Most Popular project section, name,skip,show Intrest not visible");
		softAssert.assertAll();
	}
	
	@Test(priority = 52,description ="Verify Skip and Show Interest functionality in Most Popular Projects",testName = "NH_MS_58", groups = { "P1" })
	public void MagicHomeProjectDetail_Skip_ShowIntrest() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean[] ProjectDetail_Skip_ShowIntrest_result = pdp.MagicHome_ProjectDetail_Skip_ShowIntrest();
		softAssert.assertTrue(ProjectDetail_Skip_ShowIntrest_result[0], "Most Popular Project top match skip button not clicked");
		softAssert.assertTrue(ProjectDetail_Skip_ShowIntrest_result[1], "Most Popular Project top match Show Intrest button not clicked");
		softAssert.assertAll();
	}
	
	@Test(priority = 53,description ="Verify Legal Certificates section visibility, View button, and View All functionality",testName = "NH_MS_59", groups = { "P1" })
	public void MagicHomeProjectDetail_LegalRera() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean[] ProjectDetail_LegalRera_result = pdp.MagicHome_ProjectDetail_LegalRera();
		softAssert.assertTrue(ProjectDetail_LegalRera_result[0], "Legal Rera for card 1 view button is not clickable");
		softAssert.assertTrue(ProjectDetail_LegalRera_result[1], "Legal Rera viewAll button is not clickable");
		softAssert.assertAll();
	}
	
	@Test(priority = 54,description ="Verify Project Highlights section visibility and View more functionality",testName = "NH_MS_60", groups = { "P1" })
	public void MagicHomeProjectDetail_Highlights_section() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_Highlights_section_result = pdp.MagicHome_ProjectDeatils_Highlights_section();
		softAssert.assertTrue(ProjectDetail_Highlights_section_result,"Highlights_section,view more,view less button not visible");
		softAssert.assertAll();
	}
	
	@Test(priority = 55,description ="Verify RERA Details redirection from Project Highlights",testName = "NH_MS_61", groups = { "P1" })
	public void MagicHomeProjectDetail_Rera() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_LegalBlockRera_result = pdp.MagicHome_ProjectDeatils_Rera();
		softAssert.assertTrue(ProjectDetail_LegalBlockRera_result,"Legal Block Rera is not get clickable");
		softAssert.assertAll();
	}
	
	@Test(priority = 56,description ="Verify RERA Details redirection from Project Highlights Rera",testName = "NH_MS_61_1", groups = { "P1" })
	public void MagicHomeProjectDetail_HighlightRera() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_HighlightRera_result = pdp.MagicHome_ProjectDeatils_HighlightRera();
		softAssert.assertTrue(ProjectDetail_HighlightRera_result,"High light Rera is not get clickable");
		softAssert.assertAll();
	}
	
	@Test(priority = 57,description ="Verify Photos & Videos section visibility, thumbnail click, and See All functionality",testName = "NH_MS_66", groups = { "P1" })
	public void MagicHomeProjectDetail_Photogallery() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_PrjTour_SeeAll_Photos_Videos_result = pdp.MagicHome_ProjectDeatils_PrjTour_SeeAll_Photos_Videos();
		softAssert.assertTrue(ProjectDetail_PrjTour_SeeAll_Photos_Videos_result,"SeeAll_Photos_Videos is not get clickable and showing");
		softAssert.assertAll();
	}
	
	@Test(priority = 58,description ="Verify Contact Seller and Developer insight buttons in Developer section",testName = "NH_MS_72", groups = { "P1" })
	public void MagicHomeProjectDetail_Developer_insight() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_Developer_insight_result = pdp.MagicHome_ProjectDeatils_Developer_insight();
		softAssert.assertTrue(ProjectDetail_Developer_insight_result,"Devloper insight button is not get clickable");
		softAssert.assertAll();
	}
	
	@Test(priority = 59,description ="Verify Top Advertisers section visibility and call functionality",testName = "NH_MS_73", groups = { "P1" })
	public void MagicHomeProjectDetail_Developer_insightvisible() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_Developer_insightvisible_result = pdp.MagicHome_ProjectDeatils_Developer_insight_visible();
		softAssert.assertTrue(ProjectDetail_Developer_insightvisible_result,"Devloper insight is not get visible");
		softAssert.assertAll();
	}
	
	@Test(priority = 60,description ="Verify Similar Projects section visibility, card redirection, and View Phone No. functionality",testName = "NH_MS_76", groups = { "P1" })
	public void MagicHomeProjectDetail_Developer_SimilarProject() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_SimilarProject_result = pdp.MagicHome_ProjectDeatils_Similar_Projects();
		softAssert.assertTrue(ProjectDetail_SimilarProject_result,"Similar Project contact button not clickable");
		softAssert.assertAll();
	}
	
	@Test(priority = 61,description ="Verify FAQs section visibility and Show More functionality",testName = "NH_MS_78", groups = { "P1" })
	public void MagicHomeProjectDetail_FAQ() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_FAQ_result = pdp.MagicHome_ProjectDeatils_FAQ();
		softAssert.assertTrue(ProjectDetail_FAQ_result,"FAQ not visible and not expand");
		softAssert.assertAll();
	}
	
	@Test(priority = 62,description ="Verify Popular Stories section and blog redirection",testName = "NH_MS_79", groups = { "P1" })
	public void MagicHomeProjectDetail_StoriesBlog() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_StoriesAndBlog_result = pdp.MagicHome_ProjectDeatils_Stories_And_Blog();
		softAssert.assertTrue(ProjectDetail_StoriesAndBlog_result,"Stories and Blog is not navigating to respective blog");
		softAssert.assertAll();
	}
	
	@Test(priority = 63,description ="Verify Other Projects by Developer section visibility, card redirection, and Contact Agent",testName = "NH_MS_77", groups = { "P1" })
	public void MagicHomeProjectDetail_OtherProject() throws InterruptedException {
		pdp.MagicHome();
		pdp.MagicHome_Project_Detail();
		boolean ProjectDetail_OtherProject_result = pdp.MagicHome_ProjectDeatils_OtherProject();
		softAssert.assertTrue(ProjectDetail_OtherProject_result,"Other project is not present and navigation, contact button is showing Incorrect");
		softAssert.assertAll();
	}
	@Test(priority = 64,description ="Verify Expert Reviews & Advice Section Visibility and Video Functionality",testName = "NH_MS_13", groups = { "P1" })
	public void MagicHomeExpertReview() throws InterruptedException {
		pdp.MagicHome();
		boolean ExpertReview_result = pdp.MagicHome_ExpertReview_Video();
		softAssert.assertTrue(ExpertReview_result,"Expert review and it's video is not visible");
		softAssert.assertAll();
	}
	@Test(priority = 65,description ="Verify Explore Projects by Possession Filters and View All Projects Navigation",testName = "NH_MS_20", groups = { "P1" })
	public void MagicHomePossCheckProject() throws InterruptedException {
		pdp.MagicHome();
		boolean PossCheckProject_result = pdp.MagicHome_ExploreProject_poss();
		softAssert.assertTrue(PossCheckProject_result,"Project card poss is mismatch with Possession Filters");
		softAssert.assertAll();
	}
	
	/*
	 * 
	 * Dhiraj Code Merge
	 
	 */

    @Test(priority = 66, description = "Verify user land on new project page", testName="NH_MS_1",groups = {"PO"})
    public void moveToNewHomesTab() throws Exception {
    	pdp.moveToNewHomesTab();
	}

    @Test(priority = 67, description = "Verify City Dropdown Functionality", testName="NH_MS_2",groups = {"PO"})
    public void newHomesTabCitySelection() throws Exception {
    	pdp.moveToNewHomesTab();
    	pdp.newHomesTabCitySelection(prop.getProperty("cityName"));
    	
}
    @Test(priority = 68, description = "Verify Hotspots City Dropdown Functionality", testName="NH_MS_3",groups = {"P1"})
    public void newHomesTabHotSpotCityDropdown() throws Exception {
    	pdp.moveToNewHomesTab();
    	pdp.newHomesTabHotSpotCityDropdown(prop.getProperty("cityName"));
}
    @Test(priority = 69, description = "Verify Search Project Functionality and Selection Navigation", testName="NH_MS_5",groups = {"PO"})
    public void newHomesTabSearchProject() throws Exception {
    	pdp.moveToNewHomesTab();
    	pdp.newHomesTabCitySelection(prop.getProperty("cityName"));
    	pdp.newHomesTabSearchProject();
    	Thread.sleep(2000);
    	pdp.newHomesTabSearchedProject("M3M capital");
    	Thread.sleep(2000);
    	    }  
    @Test(priority = 70, description = "Verify Filters Panel Functionality (City, Hotspot, Budget, BHK, Possession Within)",testName = "NH_MS_7", groups = {"PO"})
   	public void verifyReadyToMove() throws Exception {
       	 String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
       	Thread.sleep(500);
       	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	pdp.newHomesProjectHotSpotFilterBudget();
       	pdp.verifyBhkAndPossession();
       	pdp.verifyPriceRange();
       	
   	}
    
    
    @Test(priority = 71, description = "Verify Quick Filters Functionality with Specific Values (City, Budget, BHK, Completion Status, Possession Within, Ready to Move)",testName = "NH_MS_9", groups = {"PO"})
   	public void newHomesProjectHotSpotSrpNavigation() throws Exception {
       	 String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
       	Thread.sleep(500);
       	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	pdp.verifyReadyToMove();
       	
   	}
    
    @Test(priority = 72, description = "Verify Contact Seller CTA Functionality",testName = "NH_MS_16", groups = {"PO"})
   	public void newHomesContactSeller() throws Exception {
       	 String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
       	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
       	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	pdp.newHomesContactSeller();
}
    
    
    @Test(priority = 73, description = "Verify Contact button on floor plan card",testName = "NH_MS_34", groups = {"PO"})
   	public void newHomesSecondProjectCard() throws Exception {
       	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
}
    
    @Test(priority = 74, description = "Verify About Locality section visibility, rating, and rank display", testName="NH_MS_67",groups = {"P1"})
    public void exploreLocality() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	Thread.sleep(500);
    	pdp.exploreLocality();
    
    }
    @Test(priority = 75, description = "Verify locality video thumbnail functionality", testName="NH_MS_68",groups = {"P1"})
    public void validateVideoThumbnailFunctionality() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	Thread.sleep(500);
    	pdp.validateVideoThumbnailFunctionality();
    
    }
    
    @Test(priority = 76, description = "Verify Read More/Read Less functionality in locality description", testName="NH_MS_69",groups = {"P1"})
    public void validateLocalityReadMore() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	pdp.validateLocalityReadMore();
      
    
    }
    @Test(priority = 77, description = "Verify In-depth Neighbourhood Analysis and Explore Location button functionality", testName="NH_MS_70",groups = {"P1"})
    public void validateExploreLocality() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	pdp.validateExploreLocality();
      
    
    }
    
    @Test(priority = 78, description = "Verify Developer section visibility, details display, and name redirection", testName="NH_MS_71",groups = {"P1"})
    public void validateDeveloperSection() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
       	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	pdp.validateDeveloperSection();
      
    
    }
    @Test(priority = 79, description = "Verify Book your Spot functionality", testName="NH_MS_71",groups = {"P1"})
    public void validateBookYourSpot() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
       	pdp.moveToNewHomesTab();
      	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
      	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	pdp.validateBookYourSpotCTA();
      
    
    }
    @Test(priority = 80, description = "Verify #PataBadloLifeBadlo campaign redirection", testName="NH_MS_75",groups = {"P1"})
    public void validatePatabadloBannerCTA() throws Exception {
    	String selectedCity = prop.getProperty("cityName");
    	pdp.moveToNewHomesTab();
    	pdp.newHomesTabHotSpotCityDropdown(selectedCity);
      	Thread.sleep(500);
      	pdp.newHomesProjectHotSpotSrpNavigation();
       	Thread.sleep(500);
       	pdp.newHomesSecondProjectCard();
       	pdp.validatePatabadloBannerCTA();
      
    
    }

    
    @Test(priority = 81, description = "Verify Estimated Sale Value CTA and Check Estimate Now functionality", testName="NH_MS_64",groups = {"P1"})
    public void validatePropWorthBannerCTA() throws Exception {
        String selectedCity = prop.getProperty("cityName");
        pdp.moveToNewHomesTab();
        pdp.newHomesTabHotSpotCityDropdown(selectedCity);
        Thread.sleep(500);
        pdp.newHomesProjectHotSpotSrpNavigation();
        Thread.sleep(500);
        pdp.newHomesSecondProjectCard();
        pdp.validatePropWorthBannerCTA(selectedCity);
    }
    
    
    @Test(priority = 82, description = "Verify Home Loan EMI Calculator section and Check Home Loan Eligibility", testName="NH_MS_65",groups = {"P1"})
    public void validateHomeLoanEligibilityCTA() throws Exception {
        String selectedCity = prop.getProperty("cityName");
        pdp.moveToNewHomesTab();
        pdp.newHomesTabHotSpotCityDropdown(selectedCity);
        Thread.sleep(500);
        pdp.newHomesProjectHotSpotSrpNavigation();
        Thread.sleep(500);
        pdp.newHomesSecondProjectCard();
        pdp.validateHomeLoanEligibilityCTA();
    }
    
    
    @Test(priority = 83, description = "Verify PropWorth Insights section tab and duration filter functionality", testName="NH_MS_63",groups = {"P1"})
    public void verifyPropWorthInsights() throws Exception {
        String selectedCity = prop.getProperty("cityName");
        pdp.moveToNewHomesTab();
        pdp.newHomesTabHotSpotCityDropdown(selectedCity);
        Thread.sleep(500);
        pdp.newHomesProjectHotSpotSrpNavigation();
        Thread.sleep(500);
        pdp.newHomesSecondProjectCard();
        pdp.verifyPropWorthInsights();
    }
}
