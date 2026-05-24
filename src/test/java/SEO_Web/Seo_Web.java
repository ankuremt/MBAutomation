package SEO_Web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import base.TestBase;
import listeners.TestListener;
import SEO_Pages.ExcelUtil;
import SEO_Pages.SRP;

@Listeners(TestListener.class)
public class Seo_Web extends TestBase implements TestListener.WebDriverProvider {

	private SRP SRP;
	protected SoftAssert softAssert;

	// ✅ Constructor (must match class name)
	public Seo_Web() {
		super();
	}

	// ✅ Required for Listener (same as your reference class)
	@Override
	public WebDriver getDriver() {
		return driver;
	}

	// ✅ Setup before each test (same pattern as your reference)
	@BeforeMethod
	public void setup() {
		super.setup("web"); // important: matches your framework

		SRP = new SRP(driver);
		softAssert = new SoftAssert();
	}

	// ✅ Tear down (optional but recommended)
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@DataProvider(name = "cityUrls") // Data Provider Name
	public static Object[][] getCityUrls() { // Returns a 2D Object array
		return new Object[][] { // Each inner array ({...}) is a set of parameters for one test run
				{ "Noida" }, { "Bangalore" }, { "Pune" }, { "Chennai" } };
	}

	@Test(priority = 1, dataProvider = "cityUrls")
	public void CitySRP(String city) throws Exception {

		SRP.cityLevelSearch(city);
	}

	@DataProvider(name = "cityBHKH1Urls")
	public static Object[][] getcityBHKH1Urls() {
		return new Object[][] { { "Noida", "2 BHK" }, { "Bangalore", "3 BHK" }, { "Pune", "4 BHK" },
				{ "Faridabad", "1 BHK" } };
	}

	@Test(priority = 2, dataProvider = "cityBHKH1Urls")
	public void CityBHKSRP(String city, String bhk) throws Exception {

		SRP.cityLevelBHKSearch(city, bhk);

	}

	@DataProvider(name = "cityUrlsSearchbar")
	public static Object[][] getcityUrlsSearchbar() {
		return new Object[][] { { "Noida" }, { "Bangalore" }, { "Pune" }, { "Chennai" } };
	}

	@Test(priority = 3, dataProvider = "cityUrlsSearchbar")
	public void CitySearchBar(String city) throws Exception {

		SRP.citySearchBarValidation(city);

	}

	@DataProvider(name = "cityUrlsFirstCard")
	public static Object[][] getcityUrlsFirstCard() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Noida" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Bangalore" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Pune" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "Chennai" } };
	}

	@Test(priority = 4, dataProvider = "cityUrlsFirstCard")
	public void CityLevelFirstCard(String city, String url, String expectedText) throws Exception {
		{

			SRP.citylevelCardValidation(city, url, expectedText);
			Thread.sleep(2000);

		}
	}

	@DataProvider(name = "CityCardInfo")
	public static Object[][] getCityCardInfo() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs" } };
	}

	@Test(priority = 5, dataProvider = "CityCardInfo")
	public void cityCardInformation(String city, String url) throws Exception {
		{

			SRP.cityLevelCardDetail(city, url);
			Thread.sleep(2000);

		}
	}

	@DataProvider(name = "cityUrlsRateandTrends")
	public static Object[][] getcityUrlsRateandTrends() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs",
						"Noida Properties Rates & Trends" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"Bangalore Properties Rates & Trends" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs",
						"Pune Properties Rates & Trends" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs",
						"Chennai Properties Rates & Trends" } };
	}

	@Test(priority = 6, dataProvider = "cityUrlsRateandTrends")

	public void CityRateandTrend(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityLevelRateTrends(city, url, expectedText);
			Thread.sleep(2000);

		}
	}

	@DataProvider(name = "cityUrlsPropertyType")
	public static Object[][] getcityUrlsPropertyType() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Flat" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Flat" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Flat" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "Flat" } };
	}

	@Test(priority = 7, dataProvider = "cityUrlsPropertyType")
	public void CitylevelFilterValidation(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityLevelPropertyTypeValidation(city, url, expectedText);
			// driver.quit();

		}
	}

	@DataProvider(name = "cityUrlsBHKValidation")
	public static Object[][] getcityUrlsBHKValidation() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/2-bhk-flats-in-noida-for-sale-pppfs", "2 BHK" },
				{ "Bangalore", "https://www.magicbricks.com/2-bhk-flats-in-bangalore-for-sale-pppfs", "2 BHK" },
				{ "Pune", "https://www.magicbricks.com/2-bhk-flats-in-pune-for-sale-pppfs", "2 BHK" },
				{ "Chennai", "https://www.magicbricks.com/2-bhk-flats-in-chennai-for-sale-pppfs", "2 BHK" } };
	}

	@Test(priority = 8, dataProvider = "cityUrlsBHKValidation")
	public void CitylevelBedroomValidation(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityLevelBHKValidation(city, url, expectedText);

		}

	}


	@DataProvider(name = "CitybhkLeveleBredcumb")
	public Object[][] getCitybhkLeveleBredcumb() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "CityBhkBredCumb");
	}

	@Test(priority = 9, dataProvider = "CitybhkLeveleBredcumb")
	public void CityBhklevelBredcumValidation(String city, String bhk, String url, String ExpectedBredcumbOne,
			String ExpectedBredcumbTwo, String ExpectedBredcumbThree) throws Exception {
		{

			SRP.CitybhkLevelBredcumbValidation(city, bhk, url, ExpectedBredcumbOne, ExpectedBredcumbTwo,
					ExpectedBredcumbThree);

		}
	}

	@DataProvider(name = "CityLevelBredcumb")
	public Object[][] getCityLeveleBredcumb() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "CityBredCumb");
	}

	@Test(priority = 10, dataProvider = "CityLevelBredcumb")
	public void CitylevelBredcumValidation(String city, String url, String ExpectedBredcumbOne,
			String ExpectedBredcumbTwo) throws Exception {
		{

			SRP.CityLevelBredcumbValidation(city, url, ExpectedBredcumbOne, ExpectedBredcumbTwo);

		}
	}

	@DataProvider(name = "LocalityLevelBredcumb")
	public Object[][] getLocalityLevelBredcumb() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityLevelBredcum");
	}

	@Test(priority = 11, dataProvider = "LocalityLevelBredcumb")
	public void LocalitylevelBredcumValidation(String city, String locality, String url, String ExpectedBredcumbOne,
			String ExpectedBredcumbTwo, String ExpectedBredcumbThree) throws Exception {
		{

			SRP.LocalityLevelBredcumbValidation(city, locality, url, ExpectedBredcumbOne, ExpectedBredcumbTwo,
					ExpectedBredcumbThree);

		}
	}

	@DataProvider(name = "LocalityLevelBhkBredcumb")
	public Object[][] getLocalityLevelBhkBredcumb() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityBhkLevelBredcum");
	}

	@Test(priority = 12, dataProvider = "LocalityLevelBhkBredcumb")
	public void LocalityBhklevelBredcumValidation(String city, String locality, String url, String bhk,
			String ExpectedBredcumbOne, String ExpectedBredcumbTwo, String ExpectedBredcumbThree,
			String ExpectedBredcumbFour) throws Exception {
		{

			SRP.LocalityLevelBhkBredcumbValidation(city, locality, bhk, // keep order same as method
					url, ExpectedBredcumbOne, ExpectedBredcumbTwo, ExpectedBredcumbThree, ExpectedBredcumbFour);

		}
	}

//        @DataProvider(name = "cityUrlsBestPlace")
//	    public static Object[][] getcityUrlsBestPlace() {
//	        return new Object[][] {
//	            {"Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Where is the best place to buy a flat in Noida?"},
//	            {"Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Best Places to Buy a Flat in Bangalore"},
//	            {"Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Best Places to Buy a Flat in Pune"},
//	            {"Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "Best Places to Buy an Apartment in Chennai"}
//	        };
//	    }
//        
//        @Test(priority = 9,dataProvider="cityUrlsBestPlace")
//        public void BestPlaceToBuy(String city,String url,String expectedText) throws Exception {{
//			
//        	//String Url = config.getProperty("CityURL");
//		SRP.CityBestPlaceToBuy(city,url,expectedText);
//			Thread.sleep(3000);
//						
//        }
//		}

	@DataProvider(name = "cityUrlsBestProject")
	public static Object[][] getcityUrlsBestProject() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs",
						"Ready to Move Projects in Noida" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"Ready to Move Projects in Bangalore" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs",
						"Ready to Move Projects in Pune" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs",
						"Ready to Move Projects in Chennai" } };
	}

	@Test(priority = 13, dataProvider = "cityUrlsBestProject")
	public void BestProject(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityBestProject(city, url, expectedText);
			Thread.sleep(3000);

		}
	}

	@DataProvider(name = "cityUrlsPlatPrice")
	public static Object[][] getcityUrlsPlatPrice() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Flats price in Noida" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"Flats price in Bangalore" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Flats price in Pune" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs",
						"Flats price in Chennai" } };
	}

	@Test(priority = 14, dataProvider = "cityUrlsPlatPrice")
	public void FlatPrice(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityFlatPrice(city, url, expectedText);
			Thread.sleep(3000);

		}
	}

	@DataProvider(name = "cityUrlsPlatPriceUpdateDate")
	public static Object[][] cityUrlsPlatPriceUpdayeDate() {
		return new Object[][] {
				{ "Koramangala", "https://www.magicbricks.com/flats-in-koramangala-bangalore-for-sale-pppfs" },
				{ "Bannerghatta Main Road",
						"https://www.magicbricks.com/flats-in-bannerghatta-main-road-bangalore-for-sale-pppfs" },
				{ "HAL Stage 2", "https://www.magicbricks.com/flats-in-hal-stage-2-bangalore-for-sale-pppfs" },
				{ "Dollars Colony", "https://www.magicbricks.com/flats-in-dollars-colony-bangalore-for-sale-pppfs" } };
	}

	@Test(priority = 15, dataProvider = "cityUrlsPlatPriceUpdateDate")
	public void FlatPriceUpdateDate(String locality, String url) throws Exception {
		{

			SRP.CityFlatPriceUpdateDate(locality, url);
			Thread.sleep(3000);

		}
	}

	@DataProvider(name = "cityDemographics")
	public static Object[][] getcityUrlsAboutCity() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs",
				"What is the demographics of Noida?" },

		};
	}

	@Test(priority = 16, dataProvider = "cityDemographics")
	public void demographics(String city, String url, String expectedText) throws Exception {
		{

			SRP.Citydemographics(city, url, expectedText);
			Thread.sleep(3000);

		}
	}

//        @DataProvider(name = "cityUrlsCityNews")
//	    public static Object[][] getcityUrlsCityNews() {
//	        return new Object[][] {
//	            {"Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Noida in the News"},
//	            {"Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Bangalore in the News"},
//	            {"Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Pune in the News"},
//	            {"Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "Chennai in the News"}
//	        };
//	    }
//        
//        
//        @Test(priority = 13, dataProvider="cityUrlsCityNews")
//        public void news(String city,String url,String expectedText) throws Exception {{
//			
//        
//			SRP.CityNews(city,url,expectedText);
//			Thread.sleep(3000);
//		
//        }	
//        }

	@DataProvider(name = "cityUrlsRealEstateMarket")
	public static Object[][] getcityUrlsRealEstateMarket() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs",
						"How is the real estate market in Noida now?", "Source: MagicBricks Research" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"Bangalore Real Estate Market", "Source: MagicBricks Research" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Pune Real Estate Market",
						"Source: MagicBricks Research" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs",
						"Chennai Real Estate Market", "Source: MagicBricks Research" } };
	}

	@Test(priority = 17, dataProvider = "cityUrlsRealEstateMarket")
	public void RealEstateMkt(String city, String url, String expectedText, String source) throws Exception {
		{

			SRP.CityRealEstateMarket(city, url, expectedText, source);
			Thread.sleep(3000);

		}
	}

	@DataProvider(name = "cityUrlsFloatingFilter")
	public static Object[][] getcityUrlsFloatingFilter() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "2 BHK",
						"2 BHK Flats in Noida" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "2 BHK",
						"2 BHK Flats in Bangalore" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "2 BHK", "2 BHK Flats in Pune" },
				{ "Faridabad", "https://www.magicbricks.com/flats-in-faridabad-for-sale-pppfs", "2 BHK",
						"2 BHK Flats in Faridabad" } };
	}

	@Test(priority = 18, dataProvider = "cityUrlsFloatingFilter")
	public void CityFloatingBHkFilter(String city, String url, String expectedBHKTextAfterApplied,
			String expectedAppliedFloatingHeading) throws Exception {
		{

			SRP.CityBHKFloatingFilter(city, url, expectedBHKTextAfterApplied, expectedAppliedFloatingHeading);
			Thread.sleep(3000);

		}
	}

	@DataProvider(name = "cityUrlsBudgetFloatingFilter")
	public static Object[][] getcityUrlsBudgetFloatingFilter() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "What is your budget?" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"What is your budget?" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "What is your budget?" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "What is your budget?" } };
	}

	@Test(priority = 19, dataProvider = "cityUrlsBudgetFloatingFilter")
	public void CityFloatingBudgetFilter(String city, String url, String expectedBudgetTextAfterApplied)
			throws Exception {
		{

			SRP.CityFloatingBudget(city, url, expectedBudgetTextAfterApplied);
			Thread.sleep(2000);
		}
	}

	@DataProvider(name = "cityUrlsBudgetFloatingFilterApplied")
	public static Object[][] getcityUrlsBudgetFloatingFilterApplied() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "80 Lacs - 1.5 Crores" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"80 Lacs - 1.5 Crores" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "80 Lacs - 1.5 Crores" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "80 Lacs - 1.5 Crores" } };
	}

	@Test(priority = 20, dataProvider = "cityUrlsBudgetFloatingFilterApplied")
	public void CityFloatingBudgetFilterApplied(String city, String url,
			String BudgetFloatingFilterAppliedexpectedBudgetText) throws Exception {
		{

			SRP.CitySaleBudgetRange(city, url, BudgetFloatingFilterAppliedexpectedBudgetText);
			Thread.sleep(1000);

		}

	}

	@DataProvider(name = "cityUrlsFAQs")
	public static Object[][] getcityUrlsFAQs() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs",
						"Flats for Sale in Noida FAQs" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"Flats for Sale in Bangalore FAQs" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Flats for Sale in Pune FAQs" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs",
						"Flats for Sale in Chennai FAQs" } };
	}

//*******************************************Fetch Data Via Excel**************************************************************
//        @DataProvider(name = "cityFAQData")
//        public Object[][] getCityFAQData() throws Exception {
//        	String filePath="TestData/CityCases.xlsx";
//            return ExcelUtil.readExcelData(filePath, "City_FAQ");
//        }
//        
//        @Test(priority = 18,dataProvider = "cityFAQData")
//        public void CityFAQs(String city, String url, String expectedText) {
//            SRP.CityLevelFAQs(city, url, expectedText);
//        }
//**************************************************************************************************************************************

	@Test(priority = 21, dataProvider = "cityUrlsFAQs")
	public void CityFAQs(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityLevelFAQs(city, url, expectedText);
			Thread.sleep(1000);

		}
	}

	@DataProvider(name = "cityUrlsFAQsCount")
	public static Object[][] getcityUrlsFAQsCount() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs",
						"Flats for Sale in Noida FAQs" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs",
						"Flats for Sale in Bangalore FAQs" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Flats for Sale in Pune FAQs" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs",
						"Flats for Sale in Chennai FAQs" },
				{ "Mussoorie", "https://www.magicbricks.com/flats-in-mussoorie-for-sale-pppfs",
						"Flats for Sale in Mussoorie FAQs" },
				{ "Kotdwar", "https://www.magicbricks.com/flats-in-kotdwar-for-sale-pppfs",
						"Flats for Sale in Kotdwar FAQs" } };
	}

	@Test(priority = 22, dataProvider = "cityUrlsFAQsCount")
	public void CityFAQsCount(String city, String url, String expectedText) throws Exception {
		{

			SRP.CityLevelFAQsCount(city, url, expectedText);
			Thread.sleep(1000);

		}
	}

	@DataProvider(name = "cityUrlsImageGallery")
	public static Object[][] getcityUrlsImageGallery() {
		return new Object[][] {
				{ "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Contact Owner" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Contact Owner" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Contact Owner" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "Contact Owner" } };
	}

	@Test(priority = 23, dataProvider = "cityUrlsImageGallery")
	public void CityImageGallery(String city, String url, String ImageGalleryExpectedText) throws Exception {
		{

			SRP.CityLevelImageGallery(city, url, ImageGalleryExpectedText);
			Thread.sleep(1000);

		}

	}

	@DataProvider(name = "cityUrlsPropertyDesc")
	public static Object[][] getcityUrlsPropertyDesc() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Read less" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Read less" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Read less" },
				{ "Chennai", "https://www.magicbricks.com/flats-in-chennai-for-sale-pppfs", "Read less" } };
	}

	@Test(priority = 24, dataProvider = "cityUrlsPropertyDesc")
	public void CitySRPReadMOre(String city, String url, String ReadLessExpectedText) throws Exception {
		{

			SRP.CityLevelDecription(city, url, ReadLessExpectedText);
			Thread.sleep(1000);

		}

	}

	@DataProvider(name = "cityUrlsTopTab")
	public static Object[][] getcityUrlsTopTab() {
		return new Object[][] { { "Noida", }, { "Bangalore", }, { "Pune", }, { "Chennai", } };
	}

	@Test(priority = 25, dataProvider = "cityUrlsTopTab")
	public void CityTopTab(String city) throws Exception {
		{

			SRP.CityLevelTab(city);
			Thread.sleep(1000);

		}
	}

	@DataProvider(name = "cityUrlsBestProjectShowMore")
	public static Object[][] getcityUrlsBestProjectShowMore() {
		return new Object[][] { { "Noida", "https://www.magicbricks.com/flats-in-noida-for-sale-pppfs", "Show Less" },
				{ "Bangalore", "https://www.magicbricks.com/flats-in-bangalore-for-sale-pppfs", "Show Less" },
				{ "Pune", "https://www.magicbricks.com/flats-in-pune-for-sale-pppfs", "Show Less" },
				{ "Hyderabad", "https://www.magicbricks.com/flats-in-hyderabad-for-sale-pppfs", "Show Less" } };
	}

	@Test(priority = 26, dataProvider = "cityUrlsBestProjectShowMore")
	public void CityBestProjectShowMore(String city, String url, String BestProjectExpectedText) throws Exception {
		{

			SRP.CityBestProjectShowMore(city, url, BestProjectExpectedText);
			Thread.sleep(1000);

		}

	}

	// ****************************************** Locality Level Test Cases
	// Execution**********************************************//

	@DataProvider(name = "LocalityHeadingData")
	public Object[][] getLocalityHeadingData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx"; // This sets the file path for your Excel data file.
		return ExcelUtil.readExcelData(filePath, "LocalityH1");
	}

	@Test(priority = 27, dataProvider = "LocalityHeadingData")
	public void LocalitySRPTitleH1(String city, String locality) {
		SRP.localityLevelTitle(city, locality);
	}

	@DataProvider(name = "LocalityHeadingDatawithBHK")
	public Object[][] getLocalityHeadingDatawithBHK() throws Exception {
		String filePath = "TestData/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityH1withBHK");
	}

	@Test(priority = 28, dataProvider = "LocalityHeadingDatawithBHK")
	public void LocalityTitleH1(String city, String locality, String url, String expectedTextLocalityHeading)
			throws Exception {

		SRP.localityLevelH1(city, locality, url, expectedTextLocalityHeading);

	}

	@DataProvider(name = "TopLocalityData")
	public Object[][] getTopLocalityData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "TopLocality");
	}

	@Test(priority = 29, dataProvider = "TopLocalityData")
	public void TopLocalityofLocality(String city, String locality, String url, String expectedTextTopLocality)
			throws Exception {

		SRP.LocalityLevelTopLocality(city, locality, url, expectedTextTopLocality);
		Thread.sleep(1000);

	}

	@DataProvider(name = "LocalityPropTypeFilterData")
	public Object[][] getLocalityPropTypeFilterData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityPropType");
	}

	@Test(priority = 30, dataProvider = "LocalityPropTypeFilterData")
	public void LocalityLevelPropTypeFilter(String city, String locality, String url, String expectedTextPropertyType)
			throws Exception {

		SRP.LocalityLevelPropType(city, locality, url, expectedTextPropertyType);

	}

	@DataProvider(name = "AboutLocalityTypeData")
	public Object[][] getAboutLocalityTypeData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "AboutLocality");
	}

	@Test(priority = 31, dataProvider = "AboutLocalityTypeData")
	public void AboutLocalitySection(String city, String locality, String url, String expectedTextAboutLocality)
			throws Exception {

		SRP.AboutLocality(city, locality, url, expectedTextAboutLocality);

	}

	@DataProvider(name = "AboutLocalityImageGalleryData")
	public Object[][] getAboutLocalityImageGalleryData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "AboutLocalityImageGallery");
	}

	@Test(priority = 32, dataProvider = "AboutLocalityImageGalleryData")
	public void AboutLocalityImageGalleryValidation(String city, String locality, String url,
			String AboutLocalityImageGalleryValidation) throws Exception {

		SRP.AboutLocalityImageGallery(city, locality, url, AboutLocalityImageGalleryValidation);
		Thread.sleep(2000);

	}

	@DataProvider(name = "AboutLocalityRate&TrendData")
	public Object[][] getAboutLocalityRate() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityRate&Trend");
	}

	@Test(priority = 33, dataProvider = "AboutLocalityRate&TrendData")
	public void LocalityPriceTrend(String city, String locality, String url, String expectedTextofPriceTrend)
			throws Exception {

		SRP.LocalityLevelPriceTrend(city, locality, url, expectedTextofPriceTrend);

	}

	@DataProvider(name = "LocalityFreshPropertyData")
	public Object[][] getALocalityFreshPropertyData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityFreshProperty");
	}

	@Test(priority = 34, dataProvider = "LocalityFreshPropertyData")
	public void LocalityNewPostedProperty(String city, String locality, String url, String expectedTextForPreshProp)
			throws Exception {

		SRP.LocalityLevelFreshProperty(city, locality, url, expectedTextForPreshProp);

	}

	@DataProvider(name = "LocalityFAQsData")
	public Object[][] getLocalityFAQsData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityFAQs");
	}

	@Test(priority = 35, dataProvider = "LocalityFAQsData")
	public void LocalitySRPFAQs(String city, String locality, String url, String expectedTextForFAQs) throws Exception {

		SRP.LocalityLevelFAQ(city, locality, url, expectedTextForFAQs);

	}

	@DataProvider(name = "cityUrlsRichContent")
	public Object[][] getcityUrlsRichContent() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "CitySaleRichContent");
	}

	@Test(priority = 36, dataProvider = "cityUrlsRichContent")
	public void CityRichContent(String city, String url) throws Exception {

		SRP.SaleCityRichContentHeader(city, url);
		Thread.sleep(2000);
		// driver.quit();

	}

	@DataProvider(name = "CityRentHeadingData")
	public Object[][] getCityRentHeadingData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityHeading");
	}

	@Test(priority = 37, dataProvider = "CityRentHeadingData")
	public void RentCityHeading(String city, String url, String expectedTextHeading) throws Exception {

		SRP.RentCityTitle(city, url, expectedTextHeading);

	}

	@DataProvider(name = "CityRentPropertyTypeData")
	public Object[][] getCityRentPropertyTypeData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityPropType");
	}

	@Test(priority = 38, dataProvider = "CityRentPropertyTypeData")
	public void RentCityPropertyType(String city, String url, String expectedTextforPropertyType) throws Exception {

		// String Url = config.getProperty("RentCityURL");
		SRP.RentCityPropType(city, url, expectedTextforPropertyType);

	}

	@DataProvider(name = "CityRentFreshPropertyData")
	public Object[][] CityRentFreshPropertyData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentNewFreshProperty");
	}

	@Test(priority = 39, dataProvider = "CityRentFreshPropertyData")
	public void RentCityFreshProperty(String city, String url, String expectedTextforNewProperty) throws Exception {

		SRP.RentCityNewProperty(city, url, expectedTextforNewProperty);

	}

	@DataProvider(name = "CityRentPopularLocalityData")
	public Object[][] getCityRentPopularLocalityData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "CityRentPopLocality");
	}

	@Test(priority = 40, dataProvider = "CityRentPopularLocalityData")
	public void RentCityTopLocality(String city, String url, String expectedTextforPopularLocality) throws Exception {

		SRP.RentCityPopularLocality(city, url, expectedTextforPopularLocality);

	}

	@DataProvider(name = "CityRentFAQData")
	public Object[][] getCityRentFAQData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "CityRentFAQ");
	}

	@Test(priority = 41, dataProvider = "CityRentFAQData")
	public void RentCityFAQs(String city, String url, String expectedTextforRentFAQs) throws Exception {

		SRP.RentCityFAQ(city, url, expectedTextforRentFAQs);

	}

	@DataProvider(name = "CityRentRichContentData")
	public Object[][] getCityRentRichContentData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "CityRentRichText");
	}

	@Test(priority = 42, dataProvider = "CityRentRichContentData")
	public void RentCityRichContent(String city, String url) throws Exception {

		SRP.RentCityHeaderRicContent(city, url);

	}

	@DataProvider(name = "CityRentBHKData")
	public Object[][] getCityRentBHKData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityBHKFilter");
	}

	@Test(priority = 43, dataProvider = "CityRentBHKData")
	public void RentCityBHKPage(String city, String url, String expectedTextforBHKtText) throws Exception {

		SRP.RentCityBHK(city, url, expectedTextforBHKtText);

	}

	@DataProvider(name = "CityRentPaginationData")
	public Object[][] getCityRentPaginationData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityPagination");
	}

	@Test(priority = 44, dataProvider = "CityRentPaginationData")
	public void RentCityPageTwoValidation(String city, String url, String expectedTextforPageTwoText) throws Exception {

		// String Url = config.getProperty("RentCityURL");
		SRP.RentCityPagination(city, url, expectedTextforPageTwoText);

	}

	@DataProvider(name = "CityRentReadMoreFunctionalityData")
	public Object[][] getCityRentReadMoreFunctionalityData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityReadMore");
	}

	@Test(priority = 45, dataProvider = "CityRentReadMoreFunctionalityData")
	public void RentCityCardReadMore(String city, String url, String expectedText) throws Exception {

		SRP.RentCityReadMore(city, url, expectedText);

	}

	@DataProvider(name = "LocalityRentHeadingData")
	public Object[][] getLocalityRentHeadingData() throws Exception {
		String filePath = "src/test/resources/testdata/RentLocality.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentLocalityHeading");
	}

	@Test(priority = 46, dataProvider = "LocalityRentHeadingData")
	public void RentLocalityHeading(String city, String locality, String url, String expectedTextforH1Heading)
			throws Exception {

		SRP.RentLocalityh1(city, locality, url, expectedTextforH1Heading);

	}

	@DataProvider(name = "LocalityRentPropTypeData")
	public Object[][] getLocalityRentPropTypeData() throws Exception {
		String filePath = "src/test/resources/testdata/RentLocality.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentLocalityPropType");
	}

	@Test(priority = 47, dataProvider = "LocalityRentPropTypeData")
	public void RentLocalityPropertyType(String city, String locality, String url, String expectedTextforPropType)
			throws Exception {

		SRP.RentLocalityPropType(city, locality, url, expectedTextforPropType);

	}

	@Test(priority = 48)
	public void RentLocalityFreshProperty() throws Exception {

		String Url = prop.getProperty("RentLocalityURL");
		SRP.RentLocalityNewProperty(Url);
		Thread.sleep(5000);
	//	driver.quit();

	}

	@Test(priority = 49)
	public void RentLocalityFreshPropertyShowMore() throws Exception {

		String Url = prop.getProperty("RentLocalityURL");
		SRP.RentLocalityNewPropertyShowMore(Url);
		Thread.sleep(5000);
	//	driver.quit();

	}

	@Test(priority = 50)
	public void RentLocalityFloatingBudgetAvaliabilty() throws Exception {

		String Url = prop.getProperty("RentLocalityURL");
		SRP.RentLocalityBudgetFloatingFilterAvaliabilty(Url);
		Thread.sleep(5000);
	//	driver.quit();

	}

	@Test(priority = 51)
	public void RentLocalitybudgetFilterApplied() throws Exception {

		String Url = prop.getProperty("RentLocalityURL");
		SRP.RentLocalityBudgetFloatingFiterApplied(Url);
		Thread.sleep(5000);
	//	driver.quit();

	}

	@Test(priority = 52)
	public void RentLocalityAppliedFurnishedStatus() throws Exception {

		String Url = prop.getProperty("RentLocalityURL");
		SRP.RentCityFurnishFloatingFilter(Url);
		Thread.sleep(5000);
	//	driver.quit();

	}
	
	
	  @DataProvider(name = "RentLocalityAppliedBhkFloatingFilter")
		public Object[][] getRentLocalityAppliedBhkFloatingFilter() throws Exception {
			String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
			return ExcelUtil.readExcelData(filePath, "RentLocalityBHKApplied");
		}

	 @Test(priority = 53,dataProvider = "RentLocalityAppliedBhkFloatingFilter" )
		public void RentLocalityAppliedBHKStatus(String city,String url,String expectedText) throws Exception {

			
			SRP.RentLoalityBHKFloatingFilterApplied(city,url,expectedText);
		
		}

	

	
	
	 @DataProvider(name = "LocalityRentFaq")
		public Object[][] getLocalityRentFaq() throws Exception {
			String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
			return ExcelUtil.readExcelData(filePath, "RentLocalityFaqs");
		}

	   @Test(priority = 54, dataProvider = "LocalityRentFaq")
		public void RentLocalityFAQs(String city,String url,String expectedText) throws Exception {

		
			SRP.RentLocalityFAQsValidation(city,url,expectedText);
		

		}
	
	




	@DataProvider(name = "RentLocalityReadMore")
	public Object[][] getRentLocalityReadMore() throws Exception {

	    String filePath =
	            "src/test/resources/testdata/RentCityFlat.xlsx";

	    return ExcelUtil.readExcelData(
	            filePath,
	            "RentListingReadMore");
	}

	@Test(priority = 55,
	      dataProvider = "RentLocalityReadMore")

	public void RentLocalityListingMoreClick(
	        String city,
	        String url,
	        String expectedText) throws Exception {

	    SRP.RentLocalityListingReadMore(
	            city,
	            url,
	            expectedText);
	}
	
	
//	@Test(priority = 55)
//	public void RentLocalityListingReadMoreClick() throws Exception {
//
//		String Url = prop.getProperty("RentLocalityURL");
//		SRP.RentLocalityListingReadMore(Url);
//	//	Thread.sleep(5000);
//	//	driver.quit();
//
//	}

	@DataProvider(name = "PlotCityHeading")
	public Object[][] getPlotCityHeading() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "PlotCityH1");
	}

	@Test(priority = 56, dataProvider = "PlotCityHeading")
	public void PlotCityHeading(String city, String url, String expectedText) throws Exception {

		SRP.CityPlotHeading(city, url, expectedText);

	}

	

	
	
//********************************************************************************************************************************
	
	
	@DataProvider(name = "PlotCityTopCorridorData")
	public Object[][] getPlotCityTopCorridorData() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "PlotCityCorridor");
	}

	@Test(priority = 57, dataProvider = "PlotCityTopCorridorData")
	public void PlotCityTopCorridor(String city, String url, String expectedTextforTopInvestment) throws Exception {

		SRP.CityPlotTopCorridor(city, url, expectedTextforTopInvestment);

	}

	
	@DataProvider(name = "PlotCityPropertyType")
	public Object[][] getPlotCityPropertyType() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "PlotCityProp");
	}

    @Test(priority = 58, dataProvider = "PlotCityPropertyType")
	public void PlotCityPropTyp(String city,String url,String expectedText) throws Exception {

		
		SRP.plotCityPropType( city, url,expectedText);
		Thread.sleep(5000);
		

	}
		

    
    @DataProvider(name = "CityPlotProject")
	public Object[][] getCityPlotProject() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "PlotProject");
	}

    @Test(priority = 59, dataProvider = "CityPlotProject")
	public void PlotCityProject(String city,String url,String expectedText) throws Exception {

		SRP.plotCityPlotProject(city,url,expectedText);
		Thread.sleep(2000);
	

	}	

    
    
    
    @DataProvider(name = "CityPlotGated")
	public Object[][] getCityPlotGated() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "GatedPlot");
	}

@Test(priority = 60, dataProvider = "CityPlotGated")
	public void PlotCityGatedCommunityPlot(String city,String url,String expectedText) throws Exception {

		
		SRP.plotCityGatedPlot(city,url,expectedText);
		Thread.sleep(2000);
	

	}
    
    
    
    

//	@Test(priority = 61)
//	public void PlotCityLegalInfraStatus() throws Exception {
//
//		String Url = prop.getProperty("CityPlotURL");
//		SRP.plotCityLegalCivicInfraStatus(Url);
//		Thread.sleep(5000);
//	//	driver.quit();
//
//	}


@DataProvider(name = "CityPlotLegalInfra")
public Object[][] getCityPlotLegalInfra() throws Exception {
	String filePath = "src/test/resources/testdata/CityCases.xlsx";
	return ExcelUtil.readExcelData(filePath, "PlotLeaglInfra");
}

@Test(priority = 61, dataProvider = "CityPlotLegalInfra")
public void PlotCityLegalInfraStatus(String city,String url,String expectedText) throws Exception {

	
	SRP.plotCityLegalCivicInfraStatus(city,url,expectedText);
	Thread.sleep(5000);

}


//	@Test(priority = 62)
//	public void CityPlotFAQ() throws Exception {
//
//		String Url = prop.getProperty("CityPlotURL");
//		SRP.plotCityFAQs(Url);
//		Thread.sleep(5000);
//	//	driver.quit();
//
//	}


@DataProvider(name = "CityPlotFAQs")
public Object[][] getCityPlotFAQs() throws Exception {
	String filePath = "src/test/resources/testdata/CityCases.xlsx";
	return ExcelUtil.readExcelData(filePath, "PlotFaqs");
}

@Test(priority = 62,dataProvider = "CityPlotFAQs")
public void CityPlotFAQSection(String city,String url,String expectedText) throws Exception {

	
	SRP.plotCityFAQs(city,url,expectedText);
	Thread.sleep(2000);


}

	

//	@Test(priority = 63)
//	public void CityPlotAuthFlotingFilter() throws Exception {
//
//		String Url = prop.getProperty("CityPlotURL");
//		SRP.plotCityAutority(Url);
//		Thread.sleep(5000);
//	//	driver.quit();
//
//	}

@DataProvider(name = "CityPlotAuthority")
	public Object[][] getCityPlotAuthority() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "PlotAuthFilter");
	}

	@Test(priority = 63,dataProvider = "CityPlotAuthority")
	public void CityPlotAuthFlotingFilter(String city,
            String url,
            String expectedAuthority) throws Exception {

		
		SRP.plotCityAutority(city,url,expectedAuthority);
		Thread.sleep(2000);
	

	}

	@DataProvider(name = "CitySEOValidationData")
	public Object[][] getCitySEOValidationData() throws Exception {
		String filePath = "src/test/resources/testdata/CityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "CityTitleMeta");
	}

	@Test(priority = 64, dataProvider = "CitySEOValidationData")
	public void CitySRPSeoValidation(String city, String listing, String propertyType) throws Exception {

		SRP.CitySEOValidation(city, listing, propertyType);
	}

	@DataProvider(name = "LocalitySEOValidationData")
	public Object[][] getLocalitySEOValidationData() throws Exception {
		String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
		return ExcelUtil.readExcelData(filePath, "LocalityTitleMeta");
	}

	@Test(priority = 65, dataProvider = "LocalitySEOValidationData")
	public void LocalitySRPSeoValidation(String city, String locality, String listingType, String propertyType)
			throws Exception {

		SRP.LocalitySEOValidation(city, locality, listingType, propertyType);
	}
	
	
	@DataProvider(name = "CityRentFaqValidationCount")
	public Object[][] getCityRentFaqValidation() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityFAQValidation");
	}

	@Test(priority = 66, dataProvider = "CityRentFaqValidationCount")
	public void CityRentFaqValidationcount(String city, String url, String expectedText)
			throws Exception {

		SRP.CityRentFaqsValidationcount(city, url,expectedText);
	}
	
	@DataProvider(name = "RentCityLevelBredcumb")
	public Object[][] getRentCityLeveleBredcumb() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityBredcumb");
	}

	@Test(priority = 67, dataProvider = "RentCityLevelBredcumb")
	public void RentCitylevelBredcumValidation(String city, String url, String ExpectedBredcumbOne,
			String ExpectedBredcumbTwo) throws Exception {
		{

			SRP.RentCityLevelBredcumbValidation(city, url, ExpectedBredcumbOne, ExpectedBredcumbTwo);

		}
	}
	
	
	@DataProvider(name = "RentCitybhkLeveleBredcumb")
	public Object[][] getRentCitybhkLeveleBredcumb() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "RentCityBhkBredcumb");
	}

	@Test(priority = 68, dataProvider = "RentCitybhkLeveleBredcumb")
	public void RentCityBhklevelBredcumValidation(String city, String url, String bhk, String ExpectedBredcumbOne,
			String ExpectedBredcumbTwo, String ExpectedBredcumbThree) throws Exception {
		{

			SRP.RentCitybhkLevelBredcumbValidation(city, url, bhk, ExpectedBredcumbOne, ExpectedBredcumbTwo,
					ExpectedBredcumbThree);

		}
	}

	@DataProvider(name = "PGCityFAQs")
	public Object[][] getPGCityFAQs() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "PGSrpFaqs");
	}

	@Test(priority = 69, dataProvider = "PGCityFAQs")
	public void PGCityFAQs(String city,  String url, String expectedTextFor) throws Exception {

		SRP.PGCityLevelFAQ(city, url, expectedTextFor);

	}
	
	
	@DataProvider(name = "PGCityPaginationData")
	public Object[][] getPGCityPaginationData() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "PGCityPagination");
	}

	@Test(priority = 70, dataProvider = "PGCityPaginationData")
	public void PGCityPagination(String city, String url, String expectedTextforPageTwoText) throws Exception {

		
		SRP.PGCityPagination(city, url, expectedTextforPageTwoText);

	}
	
	@DataProvider(name = "PGCityImageGallery")
	public Object[][] getPGCityImageGallery() throws Exception {
		String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
		return ExcelUtil.readExcelData(filePath, "PGCityGallery");
	}

	
	
	@Test(priority = 71, dataProvider = "PGCityImageGallery")
	public void PGCityImageGall(String city, String url,
			String ImageGalleryExpectedText) throws Exception {

		SRP.PGCityLevelImage(
				city,
				url,
				ImageGalleryExpectedText);
	}


		@DataProvider(name = "PGLocalityImageGallery")
		public Object[][] getPGLocalityImageGallery() throws Exception {
			String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
			return ExcelUtil.readExcelData(filePath, "PGLocalityImage");
		}

		
		
		@Test(priority = 72, dataProvider = "PGLocalityImageGallery")
		public void PGLocalityImageGall(String locality, String url, String ImageGalleryExpectedText) throws Exception {
			{

				SRP.PGLocalityLevelImage(locality, url, ImageGalleryExpectedText);
			}

		}

		@DataProvider(name = "PGLocalityPaginationData")
		public Object[][] PGLocalityPaginationData() throws Exception {
			String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
			return ExcelUtil.readExcelData(filePath, "PGLocalityPagination");
		}

		
		
			@Test(priority = 73,
					dataProvider = "PGLocalityPaginationData")
			public void PGLocalityPagination(
					String locality,
					String url,
					String expectedTextforPageThreeText)
					throws Exception {

				SRP.PGLocalityPagination(
						locality,
						url,
						expectedTextforPageThreeText);
			}
			
			
			@DataProvider(name = "PGLocalityFAQs")
			public Object[][] getPGLocalityFAQs() throws Exception {
				String filePath = "src/test/resources/testdata/RentCityFlat.xlsx";
				return ExcelUtil.readExcelData(filePath, "PGLocalityFaqs");
			}

			@Test(priority = 74, dataProvider = "PGLocalityFAQs")
			public void PGLocalityFAQs(String locality,  String url, String expectedTextFor) throws Exception {

				SRP.PGLocalityLevelFAQ(locality, url, expectedTextFor);

			}

			
			@DataProvider(name = "RentLocalityLevelBredcumb")
			public Object[][] getRentLocalityLevelBredcumb() throws Exception {
				String filePath = "src/test/resources/testdata/LocalityCases.xlsx";
				return ExcelUtil.readExcelData(filePath, "RentLocalityBredcum");
			}

			@Test(priority = 75, dataProvider = "RentLocalityLevelBredcumb")
			public void RentLocalitylevelBredcumValidation(String city, String locality, String url, String ExpectedBredcumbOne,
					String ExpectedBredcumbTwo, String ExpectedBredcumbThree) throws Exception {
				{

					SRP.RentLocalityLevelBredcumbValidation(city, locality, url, ExpectedBredcumbOne, ExpectedBredcumbTwo,
							ExpectedBredcumbThree);

				}
			}

			
			
			
			
			
}
