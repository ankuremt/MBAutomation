package MsitePages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import base.TestBase;
//import oldutils.WaitUtils;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;


public class Msite_PDP extends TestBase {
	private WebDriver driver;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	

//		@FindBy(xpath = "//div[@class='mb-search__tab__item']//div[text()='New Projects']")
//		WebElement MagicHomeSection;

	private By MagicHomeSection = By.xpath("//div[@class='mb-search__tab__item']//div[text()='New Projects']");
	private By MagicHome_GetApp_Button = By.xpath("//div[text()='Get App']");
	private By MagicHome_SearchBar_Button = By.xpath("//*[@id=\"projcontent\"]/div[2]/div/div/div[1]/input");
	private By MagicHome_SearchBar_Button_1 = By.xpath("//div[@class='auto-suggest']");
	private By MagicHome_Share_Icon_Button = By.xpath("(//span[contains(@class,'mghome__prjblk__share')])[1]");
	private By SharePopup = By.xpath("//div[@class='mb-dialog__box']");
	private By MagicHome_Project_detail = By.xpath("(//div[@class='mghome__prjblk__imgsec '])[1]");
	private By MagicHome_First_ProjectCard_Download_Brochure = By.xpath(
			"(//span[contains(@class,'mghome__prjblk__cta') and contains(@class,'mghome__prjblk__cta--trans')])[1]");
	private By brochurePopup = By.xpath("//div[@class='contact-form__content']");
	private By MagicHome_Contact_Button = By
			.xpath("(//span[@class='mghome__prjblk__cta mghome__prjblk__cta--solid '])[1]");
	private By MagicHome_Contact_Button_Popup = By.xpath("//div[@class='contact-form__content']");
	private By Project_Detail_View_Amenities = By
			.xpath("//span[contains(@class,'text-link') and contains(text(),'View Amenities')]");
	private By Project_Detail_View_Amenities_PopUP = By.xpath("//div[@class='popup__body allAmenties']");
	public By tabBlocks = By.xpath("//div[@class='pdp__mostcomp__infoblock']");
	private By Project_Detail_View_Amenities_Back = By.xpath("(//div[contains(@class,'popup__header__back')])[3]");
	private By Project_Detail_View_Specification = By.xpath("//span[@href='#specifications']");
	private By Project_Detail_FloorPlans_Name = By.xpath("//h2[@class='pdp__florpripln--heading']");
	private By Project_Detail_FloorPlans_AllBHK_Filter = By.xpath("//span[contains(@class,'pdp__florpripln--bhkTab')]");
	private By FloorPlans_BHK3_Filter = By
			.xpath("//span[contains(@class,'pdp__florpripln--bhkTab') and text()='3 BHK']");
	private By FloorPlans_BHK4_Filter = By
			.xpath("//span[contains(@class,'pdp__florpripln--bhkTab') and text()='4 BHK']");
	private By FloorPlans_BHK2_Filter = By
			.xpath("//span[contains(@class,'pdp__florpripln--bhkTab') and text()='2 BHK']");
	private By FloorPlans_BHK1_Filter = By
			.xpath("//span[contains(@class,'pdp__florpripln--bhkTab') and text()='1 BHK']");
	public By FloorPlanInsideCard_Bhk_Text = By.xpath("//div[@class='pdp__florpripln--bhk']/span[2]");
	private By FloorPlanCard_Bhk_Text = By.xpath("//div[contains(@class,'pdp__florpripln--bhk')]/span[2]");
	private By ProjectName_Magic_Home_Page = By.xpath("(//a[contains(@class,'mghome__prjblk__prjname')])[1]");
	private By ProjectName_PDP_Page = By.xpath("(//h1[contains(@class,'pdp__name')]/text())[1]");
	private By MagicHome_Popular_Project = By
			.xpath("//div[contains(@class,'mghome__topMatch__cta-skip') and normalize-space()='Skip']");
	private By MagicHome_Popular_Project_Show_Interest = By
			.xpath("//div[contains(@class,'cta-yes') and normalize-space()='Show Interest']");
	private By MagicHome_Popular_Project_TopMatch = By.xpath("//div[@class='mghome__topMatch__card']");
	public By MagicHome_ShowAmenities_Section = By.xpath("//div[@class='pdp__maproject__amen']");
	private By MagicHome_Popular_Project1 = By
			.xpath("//div[contains(@class,'cta-yes') and normalize-space()='Show Interest']");

	public By MagicHome_AboutProject = By.xpath("//div[@class='pdp__maproject__section']");
	private By MagicHome_AboutProject_ReadMore = By.xpath("//span[@class='read__more']");
	private By MagicHome_Detailed_Project_Plane_Amenities = By
			.xpath("//div[@class='pdp__mostcomp__infoicons amenities']");
	private By MagicHome_Detailed_Project_Plane_Landmark = By
			.xpath("//div[@class='pdp__mostcomp__infoicons landmarks']");
	private By MagicHome_Detailed_Project_Plane_Landmark_Section = By
			.xpath("//div[@class='pdp__landmarks__wrap']");
	private By MagicHome_Detailed_Project_Plane_PropWorth = By
			.xpath("//div[@class='pdp__mostcomp__infoicons propInst']");
	private By PropWorth_Content = By.xpath("//div[text()='PropWorth Insights']");
	private By MagicHome_Detailed_Project_Plane_ProjectReview = By
			.xpath("//div[@class='pdp__mostcomp__infoicons prjreview']");
	private By ProjectReview_Content = By.xpath("//div[text()='Project Reviews']");
	private By MagicHome_Detailed_Project_Plane_LegalCer = By
			.xpath("//div[@class='pdp__mostcomp__infoicons certificates']");
	private By LegalCertificates_Content = By.xpath("//div[text()='Legal Certificates']");
	private By MagicHome_Detailed_Project_Plane = By.xpath("//div[@class='pdp__mostcomp__infolblocktext']");
	private By MagicHome_Information = By.xpath("//div[@class='pdp__mostcomp__infoblocks']");
	// private By MagicHome_Contact_Sticky = By.xpath("//div[@class='pdp__contactSec
	// undefined sticky']");
	private By MagicHome_Contact_CTA_Click = By.xpath("(//span[@class='pdp__cta filled-red'])[1]");
	private By MagicHome_viewFloorPlan = By.xpath("(//span[@class='pdp__prop__vfp'])[1]");
	private By MagicHome_Properties_ViewFloor = By.xpath("//div[@class='pdp__prop pdp__section ']");
	// private By MagicHome_Properties_ViewFloor1 =
	// By.xpath("(//div[@class='pdp__prop__wrap'])[2]");
	private By MagicHome_Properties_ViewFloor1 = By.xpath("//div[@class='pdp__prop__card ']");
	private By MagicHome_FloorPlanPopup = By.xpath("(//div[@class='popup__body floorplans'])[2]");
	// private By MagicHome_Properties_ViewFloor_Emi =
	// By.xpath("(//span[@class='pdp__pricecard--data'])[1]");
	private By MagicHome_Properties_ViewFloor_Emi = By.xpath("//span[@class='pdp__pricecard--data']");
	private By MagicHome_Properties_ViewFloor_Emi_1 = By.xpath("(//span[@class='pdp__pricecard--data'])[12]");
	// private By MagicHome_Properties_ViewFloor_Price_1 =
	// By.xpath("(//span[@class='pdp__pricecard--data amount'])[12]");
	private By MagicHome_Properties_ViewFloor_Price_1 = By.xpath("//span[@class='pdp__pricecard--data amount']");
	private By MagicHome_SeeAllProperties = By.xpath("(//span[@class='text-semibold text-red'])[1]");
	private By MagicHome_SeeAllProperties_1 = By.xpath("//span[@class='text-semibold text-red']");
	private By MagicHome_SeeAllProperties_Card = By.xpath("//div[@class='pdp__florpripln__card']");
	private By MagicHome_HotSpot = By
			.xpath("//span[@class='stickyoptns__list__item__ic stickyoptns__list__item__ic--hotspot']");
	private By MagicHome_HotSpot_Title = By.xpath("//div[@class='mghome__hotspots__title']");
	private By MagicHome_Preels = By
			.xpath("//span[@class='stickyoptns__list__item__ic stickyoptns__list__item__ic--preels']");
	private By MagicHome_PopularProject = By
			.xpath("//span[@class='stickyoptns__list__item__ic stickyoptns__list__item__ic--pp']");
	private By MagicHome_Preels_Back = By.xpath("//span[@class='preeelvideo__back']");
	private By MagicHome_BuyTopAdvertiser = By.xpath("//span[@class='pdp__prop--tab ']");
	private By MagicHome_Nav_Top_Adv = By.xpath("//div[@id='nav-top-advertisers']");
	private By MagicHome_BuyTopAdvertiser1 = By.xpath("//span[@id='topAdvertisersMainSub']");
	// private By MagicHome_BuyTopAdvertiser2 =
	// By.xpath("//*[@id=\"topAdvertisersMainSub\"]");
	private By MagicHome_NameOfFirstCard = By.xpath("(//a[@class='mghome__prjblk__prjname'])[1]");
	private By MagicHome_Card_Project_Title = By.xpath("//h1[@class='pdp__name']");
	private By MagicHome_BuyTopAdvertiserLocate = By.xpath("//div[@class='pdp__prop pdp__section ']");
	private By MagicHome_HotSpots_City = By.xpath("//span[@class='mghome__hotspots__city']");
	private By MagicHome_HotSpots_SelectCity_List = By.xpath("//div[@class='selctcity']");
	private By MagicHome_HotSpots_AllCity_List = By.xpath("//div[@class='selctcity__block']");
	private By MagicHome_Filter = By.xpath("//div[@class='mghome__filters__block mghome__filters__block--filter onlyic']");
	private By Search_Filter_Section = By.xpath("//div[@class='search-filter__section']");
	private By Search_Filter_Section_SelectCity = By.xpath("//div[@class='search-filter__city']");
	private By Search_Filter_Section_HotSpots = By.xpath("//div[@class='filter__common__component__row hotspots clearfix']");
	private By Search_Filter_Section_Budget = By.xpath("//div[@class='filter-budget__fieldset']");
	private By Search_Filter_Section_City_Locality = By.xpath("(//label[@class='filter__common__component__item__label locality'])[1]");
	private By Search_Filter_Section_BHK = By.xpath("(//label[@class='filter__common__component__item__label bhk'])[1]");
	private By Search_Filter_Section_Reset = By.xpath("//div[@class='search-filter__head__reset']");
	private By Search_Filter_Section_Panel_Back = By.xpath("//div[@class='search-filter__head__back']");
	private By Search_Filter_Section_PreLaunchProject = By.xpath("//div[@class='mghome__filters__block mghome__filters__block--prelaunch']");
	private By MagicH_Share_CopyLink = By.xpath("//span[@class='mb-srp__share-prop__flex-row--link-copy']");
	private By MagicH_Share_CopyLink_ClipBoard_Container = By.xpath("//div[@class='mb-dialog__box']");
	private By MagicH_Share_CopyLink_ClipBoard = By.xpath("//span[@class='mb-srp__share-prop--copied ']");
	private By MagicH_ExpertReviewAdvice = By.xpath("(//div[@class='mghome__prjrev__videocont'])[1]");
	private By MagicH_ExpertReviewAdvice_videocardthumbnail = By.xpath("(//div[@class='mghome__videocard'])[1]");
	private By MagicH_ExpertAdvice_videoopen = By.xpath("//div[@class='videopopup__content']");
	private By MagicH_ViewAllPreels = By.xpath("//div[@class='mghome__linkblks__preelprev']");
	private By MagicH_ReraReport = By.xpath("//div[@class='mghome__linkblks__card']");
	private By MagicH_ReraBack = By.xpath("//span[@class='rera__mainheader__back']");
	private By MagicH_Preels_Section = By.xpath("(//div[@class='preels'])[1]");
	private By MagicH_Preels_Element = By.xpath("(//div[@class='preels__card'])[1]");
	private By MagicHome_JustLaunchedTopBuilders = By.xpath("//div[@class='projdis__explrproj__category']");
	private By JustLaunched_container = 
			By.xpath("//div[@class='projdis__explrproj__tab projdis__explrproj__tab--justlaunch active']");
	private By MagicHome_JustLaunched_Com_Card = By.xpath("(//div[@class='mghome__explrprojs__card'])[1]");
	private By MagicHome_TopBuilder_Container = 
			By.xpath("//div[@class='projdis__explrproj__tab projdis__explrproj__tab--topbuild ']");
	private By MagicHome_TopBuilder_ContainerCard1 = 
			By.xpath("//div[@class='projdis__explrproj__tab projdis__explrproj__tab--topbuild ']");
	private By MagicHome_Launch_Back = By.xpath("(//span[@class='pdp__headerback'])[2]");
	private By MagicHome_ProjectsByPossession = By.xpath("//div[@class='mghome__explrprojs']");
	private By MagicHome_Possession_YearId = By.xpath("//label[@for='yearid1']");
	private By MagicHome_Possession_CardList = By.xpath("//div[@class='mghome__explrprojs__card__poss']");
	private By MagicHome_Possession_currentYear = By.xpath(".//span[contains(@class,'poss__txt')]");
	private By MagicHome_Technical_Specifications = By.xpath("(//div[@class='pdp__maproject__spaecdd'])[1]");
	private By Technical_Specifications_Readmore = By.xpath("(//span[@class='pdp__maproject__contentshow'])[1]");
	private By Technical_Specifications_ReadLess = By.xpath("//span[text()='Read Less']");
	private By Usps_ReadMore = By.xpath("(//span[@class='pdp__maproject__contentshow'])[2]");
	private By MH_Usps_Section = By.xpath("(//div[@class='pdp__maproject__spaecdd'])[2]");
	private By MH_PreelsSection = By.xpath("//div[@class='preels']");
	private By MH_PreelsAllCard = By.xpath("//div[@class='preels__card']");
	private By MH_ViewAllPreels = By.xpath("//div[@class='preels__viewall']");
	private By MH_Ratings_Reviews= By.xpath("//div[@class='pdp__projreview']");
	private By MH_Ratings_ReviewsBlock= By.xpath("(//div[@class='pdp__projreview__prjdata'])[1]");
	private By MH_RatingsByFeaturesBlock= By.xpath("(//div[@class='pdp__projreview__accord'])[1]");
	private By MH_RatingsBuyerReviewBlock= By.xpath("(//div[@class='pdp__reviewsec'])[1]");
	private By MH_RatingsBuyerReviewText= By.xpath("(//div[text()='Buyer Reviews'])[1]");
	private By MH_RatingsBuyerShowMore= By.xpath("(//span[@class='showmore'])[1]");
	private By MH_RatingsBuyerViewAllReview= By.xpath("(//div[@class='pdp__reviewsec__showmsg'])[1]");
	private By MH_WriteProjectReview= By.xpath("//div[@class='pdp__projreview__rrcta']");
	private By MH_WriteProjectReview_Popup_Boady= By.xpath("//div[@class='popup__body writeReview']");
	private By MH_WriteProjectReview_Popup_Submit= By.xpath("//button[@class='mb-rev__action-btn']");
	private By MH_WriteProjectReview_Popup_Submit_Validation= By.xpath("(//div[@class='mb-rev__error'])[1]");
	private By MH_WriteProjectReview_Add_Rating= By.xpath("//label[@for='waterRt4']");
	private By MH_WriteProjectReview_Add_Option= By.xpath("//div[@class='mb-custom-select__select-box']");
	private By MH_WriteProjectReview_Add_Option1= By.xpath("(//div[@class='mb-custom-select__option'])[1]");
	private By MH_WriteProjectReview_Add_WriteTitleReviewtext= By.xpath("//input[@name='reviewTitle']");
	private By MH_WriteProjectReview_Add_WriteReviewtext= By.xpath("//textarea[@class='mb-rev__row__textarea']");
	private By MH_WriteProjectReview_WriteReviewtext_Posted= By.xpath("//div[@class='mb-rev__posted__inner']");
	private By MH_Project_CompareBlock= By.xpath("//div[@class='mb-ldp-m__compare__blocks']");
	private By MH_Project_NearBySection= By.xpath("//div[@class='pdp__nearby pdp__section']");
	private By MH_Project_NearBy_ShowMap_PinInfo= By.xpath("//span[@class='pinInfo']");
	private By MH_Project_NearBy_ShowMap_Open= By.xpath("//div[@id='map']");
	private By MH_Project_NearByLandmark= By.xpath("//div[@class='pdp__landmarks']");
	private By MH_Project_NearByLandmark_Wrapper= By.xpath("//div[@class='pdp__landmarks__wrap']");
	private By MH_MostPopularProject= By.xpath("//div[@class='mghome__topMatch']");
	private By MH_MostPopularProject_name= By.xpath("(//div[@class='mghome__topMatch__name'])[1]");
	private By MH_MostPopularProject_Skip= By.xpath("(//div[@class='mghome__topMatch__cta-skip'])[1]");
	private By MH_MostPopularProject_ShowInt= By.xpath("(//div[@class='mghome__topMatch__cta-yes'])[1]");
	private By MH_MostPopularProject_ShowInt_ClickFunction= By.xpath("(//div[@class='mghome__topMatch__cta-yes'])[2]");
	private By MH_ProjectDeatilLegalBlock= By.xpath("//div[@class='pdp__legal']");
	private By MH_ProjectDeatilLegalBlock_Card1= By.xpath("(//div[@class='pdp__legal__document'])[1]");
	private By MH_ProjectDeatilLegalBlock_Card1_viewbut= By.xpath("(//a[@class='pdp__legal__doccta'])[1]");
	private By MH_ProjectDeatilLegalBlock_Card1_viewAll= By.xpath("//div[@class='pdp__legal__viewalldocs']");
	private By MH_ProjectDeatil_HighlightSection= By.xpath("//div[@class='pdp__rerareview']");
	private By MH_ProjectDeatil_HighlightSection_ViewMore= By.xpath("//td[@class='pdp__rerareview__more viewmore']");
	private By MH_ProjectDeatil_HighlightSection_ViewLess= By.xpath("//td[@class='pdp__rerareview__more viewless']");
	private By MH_ProjectDeatil_HighlightSection_Rera= By.xpath("//a[@class='pdp__rerareview__cta']");
	private By MH_ProjectDeatil_PrjTour= By.xpath("//div[@class='pdp__prjtour']");
	private By MH_ProjectDeatil_PrjTour_seeallphotovideo= By.xpath("//div[@class='pdp__prjtour--seeAll has-arrow-right ']");
	private By MH_ProjectDeatil_seeallphotovideo_Photogallery= By.xpath("//div[@class='photogallery ']");
	private By MH_ProjectDeatil_TopAdv= By.xpath("//div[@class='pdp__topadv__agents']");
	private By MH_ProjectDeatil_TopAdv_button= By.xpath("//div[@class='pdp__topadv__callicon']");
	private By MH_ProjectDeatil_SimilarProject= By.xpath("//div[@class='pdp__similar pdp__section']");
	private By MH_ProjectDeatil_SimilarProject_contact= By.xpath("(//div[@class='pdp__similar__call'])[1]");
	private By MH_ProjectDeatil_FAQ= By.xpath("//div[@class='pdp__faq__container']");
	private By MH_ProjectDeatil_FAQ_Showmore= By.xpath("//div[@class='pdp__faq__showmore-link']");
	private By MH_ProjectDeatil_FAQ_ShowLess= By.xpath("//div[@class='pdp__faq__showmore-link expand']");
	private By MH_ProjectDeatil_StoriesAndBlog= By.xpath("//div[@id='popularstoriesmobile']");
	private By MH_ProjectDeatil_Stories_Card1= By.xpath("(//div[@class='pdp__psa__lst__itm__scrn shimmer'])[1]");
	private By MH_ProjectDeatil_Stories_Card1Heading= By.xpath("(//div[@class='pdp__psa__lst__itm__txt--title'])[1]");
	private By MH_ProjectDeatil_Stories_Card1BlogHeading= By.xpath("//h1[@class='main__title']");
	private By MH_ProjectDeatil_OtherProject= By.xpath("//div[@class='pdp__otherprj pdp__section']");
	private By MH_ProjectDeatil_OtherProject_Card1= By.xpath("(//div[@class='pdp__otherprj__item'])[1]");
	private By MH_ProjectDeatil_OtherProject_Contact= By.xpath("(//div[@class='pdp__otherprj__contact pdp__cta outlined'])[1]");
	private By MH_ExpertReview= By.xpath("(//div[@class='mghome__prjrev__title'])[1]");
	private By MH_ExpertVideo_popupClose= By.xpath("//span[@class='videopopup__close']");
	private By MagicHome_ProjectsyearPoss = By.xpath("//span[@class='mghome__explrprojs__card__poss__txt']");
	
	/*Dhiraj */
	private By NewHomesTab = By.xpath("//div[@class='tab-animate__text amnime1']");
	private By newHomesTabCityDropdown = By.xpath("(//div[@class='mghome__bannertxt__citytxt'])[1]");
	private By newHomesTabSearchProject = By.xpath("(//input[@placeholder='Enter Project Name'])[1]");
	private By newHomesTabSearchProjectSelectProject = By.xpath("//div[@class='auto-suggest__drop-down__item']");
	private By newHomesTabHotSpotCityDropdown = By.xpath("//span[@class='mghome__hotspots__city']");
	private By newHomesProjectHotSpotSrpNavigation = By.xpath("(//div[@class='mghome__hotspots__card'])[2]");
	private By newHomesProjectHotSpotSrpLanding = By.xpath("(//li[@class='projwrap__tabscont__list__item active'])[1]");
	private By budgetFilter = By.xpath("(//div[normalize-space()='Budget'])[1]");
	private By budgetFilterMin = By.xpath("(//select[contains(@class,'filter-budget__select')])[1]");
	private By budgetFilterMinSet = By.xpath("(//option[contains(@value,'1500000')][contains(text(),'₹ 15 Lac')])[1]");
	private By budgetFilterMax = By.xpath("(//select[contains(@class,'filter-budget__select')])[2]");
	private By budgetFilterMaxSet = By.xpath("(//option[contains(@value,'9000000')][contains(text(),'₹ 90 Lac')])[1]");
	private By budgetFilterApply = By.xpath("(//div[contains(@class,'filterspop__cta')])[1]");
	private By bhkFilterSelect = By.xpath("(//div[normalize-space()='BHK'])[1]");
	private By bhkFilterSelect2Bhk = By.xpath("(//label[normalize-space()='2 BHK'])[1]");
	private By bhkFilterSelect3Bhk = By.xpath("(//label[normalize-space()='3 BHK'])[1]");
	private By bhkFilterApply = By.xpath("(//div[@class='filterspop__cta'])[1]");
	private By possessionFilterSelect = By.xpath("(//div[normalize-space()='Completion Status'])[1]");
	private By possessionFilter1Year = By.xpath("(//label[normalize-space()='3 yrs+'])[1]");
	private By possessionFilterApply = By.xpath("(//div[@class='filterspop__cta'])[1]");
	private By readyToMove = By.xpath(
			"//div[contains(@class,'mghome__filters__block') and contains(@class,'noarrow') and normalize-space()='Ready To Move']");
	private By newHomesContactSeller = By.xpath("(//span[contains(text(),'Contact Seller')])[2]");
	private By newHomesContactSellerForm = By.xpath("(//div[@class='contact-continue-whatsapp__title'])[1]");
	private By newHomesSecondProjectCard = By.xpath("(//a[@class='mghome__prjblk__prjname'])[2]");
	private By exploreLocality = By.xpath("//h2[@class='pdp__abloc--locName']");
	private By ratingLocator = By.xpath("//div[@class='rating']");
	private By rankLocator = By.xpath("(//div[@class='rank__count'])[1]");
	private By descriptionLocator = By.xpath("(//div[@class='pdp__locintro'])[1]");
	private By videoThumbnailLocator = By.xpath("//img[contains(@class, 'pdp__abloc__vidcard--img')]");
	private By projectTourSection = By.cssSelector(".pdp__prjtour");
	private By videoThumbnail = By.xpath("(//img[contains(@title,'photos')])[1]");
	private By videosTab = By.xpath("//div[contains(text(),'Videos')]");
	private By videoFrame = By.xpath("(//div[@class='pdp__prjtour__reviews'])[1]");
	private By playButton = By.xpath("//button[contains(@aria-label,'Play')]");
	private By validateLocalityReadMore = By.xpath("(//span[@class='smole'])[1]");
	private By readMoreLocator = validateLocalityReadMore;
	private By readLessLocator = By.xpath("//span[contains(text(),'Read Less')]");
	private By descriptionLocatorr = By.xpath("//div[contains(@class,'locintro')]");
	private By validateExploreLocality = By.xpath(
			"//a[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'explore') and contains(@class, 'pdp__cta')]");
	By section = By.id("nav-about-builder");
	private By name = By.xpath("//div[@id='nav-about-builder']//a");
	private By experience = By.xpath("(//span[@class='experience'])[1]");
	private By exploreBuilder = By.xpath("//div[@id='nav-about-builder']//span[contains(text(),'Explore Builder')]");
	private By contactSeller = By.xpath("//div[@id='nav-about-builder']//span[normalize-space()='Contact Seller']");
	private By bookSpotCTA = By.xpath("//a[contains(@class,'hiexpo-bnr__cta')]");
	private By heading = By.xpath("//div[contains(@class,'hic__regular-expo--heading')]");
	private By bannerCTA = By.xpath("//a[contains(@href,'patabadlolifebadlo')]");
	private By banner = By.xpath("(//div[@class='pwbann__cta'])[1]");
	private By emiSection = By
			.xpath("//div[@id='emicalsec' and (contains(@class,'pdp__emiCal') or contains(@class,'pdp__section'))]");
	private By loanAmount = By.xpath("//input[@id='pamount' and not(@disabled)]");
	private By tenure = By.xpath("//label[@for='tennure']");
	private By interestRate = By.xpath("//label[@for='roi']");
	private By checkEligibilityCTA = By.xpath("//a[contains(@class,'emiElegcta')]");
	
	public Msite_PDP(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 1);
		// PageFactory.initElements(driver, this);
	}

	public void MagicHome() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(MagicHomeSection)).click();
		Thread.sleep(2000);
		System.out.println("Pass 1");
	}

	public boolean MagicHome_GetApp() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHome_GetApp_Button));
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_GetApp_Button)).click();
			Thread.sleep(2000);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public void MagicHome_SearchBar() throws InterruptedException {
		Actions actions = new Actions(driver);
		WebElement element = driver.findElement(MagicHome_SearchBar_Button_1);
		actions.moveToElement(element).click().perform();
	}

	public boolean isSearchBarClickable() {
		Actions actions = new Actions(driver);
		WebElement element = driver.findElement(MagicHome_SearchBar_Button_1);
		actions.moveToElement(element).perform();
		return element.isDisplayed() && element.isEnabled();
	}

	public void MagicHome_Share_Icon() throws InterruptedException {
		//wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHome_Share_Icon_Button));
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Share_Icon_Button)).click();

	}

	public boolean isSharePopupVisible() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(SharePopup)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void MagicHome_Project_Detail() throws InterruptedException {
		wait.until(ExpectedConditions.presenceOfElementLocated(MagicHome_Project_detail));
		scrollUtils.scrollUntilVisible(MagicHome_Project_detail);
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Project_detail)).click();
	}

	public boolean MagicHome_ProjectCard_DownloadBrochure() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MagicHome_First_ProjectCard_Download_Brochure);
		Thread.sleep(3000);
		WaitUtils.waitForElementClickable(driver, MagicHome_First_ProjectCard_Download_Brochure, 15);
		driver.findElement(MagicHome_First_ProjectCard_Download_Brochure).click();
		WaitUtils.waitForElementVisible(driver, brochurePopup, 10);
		return driver.findElement(brochurePopup).isDisplayed();
		}catch(Exception e) {
			System.out.println("Exception: DownloadBrochure click Exception" + e.getMessage());
			return false;
		}
	}

	public boolean MagicHome_ProjectCard_Contact_Button() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MagicHome_Contact_Button);
		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, MagicHome_Contact_Button, 15);
		driver.findElement(MagicHome_Contact_Button).click();
		WaitUtils.waitForElementVisible(driver, MagicHome_Contact_Button_Popup, 10);
		return driver.findElement(MagicHome_Contact_Button_Popup).isDisplayed();
		}catch(Exception e) {
			System.out.println("Exception: Contact_Button & it's Popup is not get clickable and visible");
			return false;
		}
	}

	public boolean MagicHome_PD_ProjectCard_ViewAmenities_Navigation() throws InterruptedException {
		try {
			driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
			if (driver.findElements(Project_Detail_View_Amenities).size() == 0) {
				System.out.println("View Amenities section is not available on this project card");
				return false;
			}
			scrollUtils.scrollUntilVisible(Project_Detail_View_Amenities);
			WaitUtils.waitForElementClickable(driver, Project_Detail_View_Amenities, 10);
			driver.findElement(Project_Detail_View_Amenities).click();
			WaitUtils.waitForElementClickable(driver, Project_Detail_View_Amenities_Back, 10);
			driver.findElement(Project_Detail_View_Amenities_Back).click();
			WaitUtils.waitForElementClickable(driver, Project_Detail_View_Specification, 10);
			driver.findElement(Project_Detail_View_Specification).click();
			Thread.sleep(1000);
			return true;
		} catch (Exception e) {
			System.out.println("Exception: ViewAmenities_Navigation Exception");
			return false;
		}
	}

	public boolean isAmenitiesSectionDisplayed() {
		WebElement amenities = driver.findElement(Project_Detail_View_Amenities);
		return amenities.isDisplayed() && amenities.isEnabled();
	}

	public boolean isAmenitiesPopUp_Displayed() {
		WebElement amenities_PopUp = driver.findElement(Project_Detail_View_Amenities_PopUP);
		return amenities_PopUp.isDisplayed();
	}

	public boolean isSpecificationSectionDisplayed() {
		WebElement spec = driver.findElement(Project_Detail_View_Specification);
		return spec.isDisplayed();
	}

	public String MagicHome_PD_ProjectDetailPage_Floor_BHK_Filter() throws InterruptedException {
		driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		scrollUtils.scrollUntilVisible(Project_Detail_FloorPlans_Name).isDisplayed();
		Thread.sleep(2000);
		@SuppressWarnings("unused")
		String selectedBhk = "";

		try {
			if (driver.findElements(FloorPlans_BHK4_Filter).size() > 0) {
				scrollUtils.scrollUntilVisible(FloorPlans_BHK4_Filter).click();
				selectedBhk = "4 BHK";
				Thread.sleep(2000);
			} else if (driver.findElements(FloorPlans_BHK3_Filter).size() > 0) {
				scrollUtils.scrollUntilVisible(FloorPlans_BHK3_Filter).click();
				selectedBhk = "3 BHK";
				Thread.sleep(2000);
			} else if (driver.findElements(FloorPlans_BHK2_Filter).size() > 0) {
				scrollUtils.scrollUntilVisible(FloorPlans_BHK2_Filter).click();
				selectedBhk = "2 BHK";
				Thread.sleep(2000);
			} else {
				scrollUtils.scrollUntilVisible(FloorPlans_BHK1_Filter).click();
				selectedBhk = "1 BHK";
				Thread.sleep(2000);
			}
		} catch (Exception e) {
			throw new RuntimeException("Unable to click any BHK filter", e);
		}
		return selectedBhk;
	}

	public List<WebElement> getFloorPlanInsideCards() {
		return driver.findElements(FloorPlanInsideCard_Bhk_Text);
	}
	public boolean validateBhkCards(String selectedBhk) {
		List<WebElement> cards = getFloorPlanInsideCards();
		for (WebElement card : cards) {
			String cardText = card.getText().trim();
			if (!cardText.contains(selectedBhk)) {
				System.out.println("Card BHK does not match selected filter: " + cardText);
				return false;
			}
		}

		return true;
	}

	public boolean MagicHome_Popular_Project_SKIP() throws InterruptedException {
		try {
			driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
			//Thread.sleep(4000);
			scrollUtils.scrollUntilVisible(MagicHome_Popular_Project1);
			Thread.sleep(2000);
			WaitUtils.waitForElementVisible(driver, MagicHome_Popular_Project, 10);
			if(driver.findElement(MagicHome_Popular_Project).isDisplayed() && 
					driver.findElement(MagicHome_Popular_Project).isEnabled()) {
				WaitUtils.waitForElementClickable(driver, MagicHome_Popular_Project, 10);
				driver.findElement(MagicHome_Popular_Project).click();
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			System.out.println("Exception occurred in popular projectSkip validation: " + e.getMessage());
			return false;
		}
	}

	public boolean MagicHome_Popular_Project_ShowInterest() throws InterruptedException {
		Thread.sleep(3000);
		scrollUtils.scrollUntilVisible(MagicHome_Popular_Project1);
		Thread.sleep(2000);
		WebElement Show_InterestBtn = driver.findElement(MagicHome_Popular_Project_Show_Interest);
		if (Show_InterestBtn.isDisplayed() && Show_InterestBtn.isEnabled()) {
			Show_InterestBtn.click();
			return true;
		} else {
			return false;
		}
	}

	public boolean MagicHome_AboutProject_ReadMore() throws InterruptedException {
		try {
			scrollUtils.scrollUntilVisible(MagicHome_AboutProject);
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_AboutProject)).click();
			return true;
		} catch (Exception e) {
			return false;
		}

	}

	public boolean MagicHome_Detailed_Project_Plane_Amenities() throws InterruptedException {
		try {
		driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		scrollUtils.scrollUntilVisible(MagicHome_Detailed_Project_Plane_Amenities);
		Thread.sleep(2000);
		WaitUtils.waitForElementClickable(driver, MagicHome_Detailed_Project_Plane_Amenities, 10);
		driver.findElement(MagicHome_Detailed_Project_Plane_Amenities).click();
		WaitUtils.waitForElementVisible(driver, MagicHome_ShowAmenities_Section, 10);
		return driver.findElement(MagicHome_Detailed_Project_Plane_Amenities).isDisplayed();
	    }catch(Exception e){
	    	System.out.println("Project_Plane_Amenities section is not get click and ame container not visible");
	        return false;
	    }	
	}
	public boolean MagicHome_Detailed_Project_Plane_Landmark() throws InterruptedException {
		scrollUtils.scrollUntilVisible(MagicHome_Detailed_Project_Plane_Landmark);
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Detailed_Project_Plane_Landmark)).click();
		return driver.findElement(MagicHome_Detailed_Project_Plane_Landmark_Section).isDisplayed();
		
	}

	public boolean MagicHome_Detailed_Project_Plane_Propworth() throws InterruptedException {
		driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		scrollUtils.scrollUntilVisible(MagicHome_Detailed_Project_Plane_PropWorth);
		WaitUtils.waitForElementClickable(driver, MagicHome_Detailed_Project_Plane_PropWorth, 10);
		driver.findElement(MagicHome_Detailed_Project_Plane_PropWorth).click();
		WaitUtils.waitForElementVisible(driver, PropWorth_Content, 10);
		return driver.findElement(PropWorth_Content).isDisplayed();
	}

	public boolean MagicHome_Detailed_Project_Plane_ProjectReview() throws InterruptedException {
		scrollUtils.scrollUntilVisible(MagicHome_Detailed_Project_Plane_ProjectReview);
		WaitUtils.waitForElementClickable(driver, MagicHome_Detailed_Project_Plane_ProjectReview, 10);
		driver.findElement(MagicHome_Detailed_Project_Plane_ProjectReview).click();
		WaitUtils.waitForElementVisible(driver, ProjectReview_Content, 10);
		return driver.findElement(ProjectReview_Content).isDisplayed();
	}

	public boolean MagicHome_Detailed_Project_Plane_LegalCertificate() throws InterruptedException {
		scrollUtils.scrollUntilVisible(MagicHome_Detailed_Project_Plane_LegalCer);
		WaitUtils.waitForElementClickable(driver, MagicHome_Detailed_Project_Plane_LegalCer, 10);
	    driver.findElement(MagicHome_Detailed_Project_Plane_LegalCer).click();
	    WaitUtils.waitForUrlContainsIgnoreCase(driver, "Legal", 10);
	    return driver.getCurrentUrl().toLowerCase().contains("legal");
	}

	public void MagicHome_Detailed_Project_Plane() throws InterruptedException {
		scrollUtils.scrollUntilVisible(MagicHome_Detailed_Project_Plane);
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Detailed_Project_Plane)).click();

	}

	public boolean MagicHome_Information_Section() throws InterruptedException {
		scrollUtils.scrollUntilVisible(MagicHome_Information);
		wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHome_Information));
		if (driver.findElements(MagicHome_Information).size() > 0
				&& driver.findElement(MagicHome_Information).isDisplayed()) {
			return true;
		} else {
			return false;
		}

	}

	public boolean MagicHome_Contact_CTA_Click() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Contact_CTA_Click)).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(brochurePopup));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean MagicHome_ViewFloorPlan() throws InterruptedException {
		driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		scrollUtils.scrollUntilVisible(MagicHome_Properties_ViewFloor);
		Thread.sleep(1000);
		List<WebElement> cards = driver.findElements(MagicHome_Properties_ViewFloor1);
		int Count = 0;
		for (WebElement card : cards) {
			if (card.isDisplayed() && card.getSize().height > 0) {
				List<WebElement> viewPlan = card.findElements(MagicHome_viewFloorPlan);

				if (!viewPlan.isEmpty() && viewPlan.get(0).isDisplayed()) {
					Count++;
				}
			}
		}
		 //System.out.println("Total Floor Plan Cards: " + Count);
		if (Count > 0) {
			//wait.until(ExpectedConditions.elementToBeClickable(MagicHome_viewFloorPlan)).click();
			WaitUtils.waitForElementClickable(driver, MagicHome_viewFloorPlan, 10);
			driver.findElement(MagicHome_viewFloorPlan).click();
			Thread.sleep(2000);
			return driver.findElements(MagicHome_FloorPlanPopup).size() > 0
					&& driver.findElement(MagicHome_FloorPlanPopup).isDisplayed();
		} else {
			System.out.println("No Floor Plan cards found");
			return false;
		}
	}

	public boolean MagicHome_ViewFloorPlan_Price_EMi() throws InterruptedException {
//		scrollUtils.scrollUntilVisible(MagicHome_Properties_ViewFloor);
//		scrollUtils.scrollUntilVisible(MagicHome_Properties_ViewFloor1);
//		wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHome_Properties_ViewFloor_Emi_1));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHome_Properties_ViewFloor_Price_1));

		try {
			scrollUtils.scrollUntilVisible(MagicHome_Properties_ViewFloor);
			List<WebElement> cards = driver.findElements(MagicHome_Properties_ViewFloor1);
			System.out.println("Cardvalue" + cards.size());
			boolean atLeastOneCardHavePrice = false;
			int visibleCount = 0;
			int cardsWithPrice = 0;
			for (WebElement card : cards) {
				if (card.isDisplayed() && card.getSize().height > 0) {
					visibleCount++;
					List<WebElement> CardPriceElements = card.findElements(MagicHome_Properties_ViewFloor_Price_1);
//		            if (emiElements.stream().anyMatch(WebElement::isDisplayed)) {
//		            	atLeastOneHasEmi = true;
//		            }
					if (CardPriceElements.stream().anyMatch(WebElement::isDisplayed)) {
						cardsWithPrice++;
					} else {
						System.out.println("Price missing in one card");
					}
				}
				System.out.println("Visibiecount" + visibleCount);
			}
			return visibleCount > 0 && visibleCount == cardsWithPrice;
			// return atLeastOneHasEmi; // Pass if any card has EMI
		} catch (Exception e) {
			System.out.println("Exception occurred in EMI validation: " + e.getMessage());
			return false;
		}
	}

	public boolean MagicHome_ViewFloorPlan_Emi() throws InterruptedException {
		try {
			scrollUtils.scrollUntilVisible(MagicHome_Properties_ViewFloor);
			List<WebElement> cards = driver.findElements(MagicHome_Properties_ViewFloor1);
			// System.out.println("Cardvalue"+cards.size());
			boolean atLeastOneHasEmi = false;
			int visibleCount = 0;
			int cardsWithEmi = 0;
			for (WebElement card : cards) {
				if (card.isDisplayed() && card.getSize().height > 0) {
					visibleCount++;
					List<WebElement> emiElements = card.findElements(MagicHome_Properties_ViewFloor_Emi);
//	            if (emiElements.stream().anyMatch(WebElement::isDisplayed)) {
//	            	atLeastOneHasEmi = true;
//	            }
					if (emiElements.stream().anyMatch(WebElement::isDisplayed)) {
						cardsWithEmi++;
					} else {
						System.out.println("EMI missing in one card");
					}
				}
			}
			return visibleCount > 0 && visibleCount == cardsWithEmi;
			// return atLeastOneHasEmi; // Pass if any card has EMI
		} catch (Exception e) {
			System.out.println("Exception occurred in EMI validation: " + e.getMessage());
			return false;
		}
	}

	public boolean MagicHome_SeeAllProperties() throws InterruptedException {
		try {
			driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
			scrollUtils.scrollUntilVisible(Project_Detail_FloorPlans_Name);
			List<WebElement> cards = driver.findElements(MagicHome_SeeAllProperties_Card);
			// System.out.println("Cardvalue"+cards.size());
			int visibleCount = 0;
			int cardsWithSeeAllProperties = 0;
			for (WebElement card : cards) {
				if (card.isDisplayed() && card.getSize().height > 0) {
					visibleCount++;
					List<WebElement> SeeAllPropertiesElements = card.findElements(MagicHome_SeeAllProperties_1);
					Thread.sleep(2000);
					if (SeeAllPropertiesElements.stream().anyMatch(WebElement::isDisplayed)) {
						cardsWithSeeAllProperties++;
					} else {
						System.out.println("SeeAllProperties Link missing in one card");
					}
				}
			}
//		    System.out.println("VisibleCount"+visibleCount);
//		    System.out.println("cardsWithSeeAllProperties"+cardsWithSeeAllProperties);
			if (visibleCount > 0 && visibleCount == cardsWithSeeAllProperties) {
				WaitUtils.waitForElementClickable(driver, MagicHome_SeeAllProperties_Card, 10);
	            driver.findElement(MagicHome_SeeAllProperties_Card).click();
				return true;
			} else {
				return false;
			}
			// return atLeastOneHasEmi; // Pass if any card has EMI
		} catch (Exception e) {
			System.out.println("Exception occurred in SeeAllProperties_Card Link validation: " + e.getMessage());
			return false;
		}
	}

	public boolean MagicHome_HOTSPOT() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpot)).click();
		return driver.findElement(MagicHome_HotSpot_Title).isDisplayed();
	}

	public void MagicHome_Preels() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Preels)).click();
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Preels_Back)).click();
		// Thread.sleep(2000);
	}

	public void MagicHome_PopularProject() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(MagicHome_PopularProject)).click();
		// Thread.sleep(2000);
	}

	public boolean MagicHome_PropertyCard() throws InterruptedException {

		try {
			scrollUtils.scrollUntilVisible(MagicHome_Project_detail);
			WebElement card = wait.until(ExpectedConditions.elementToBeClickable(MagicHome_NameOfFirstCard));
			Thread.sleep(2000);

			String cardName = card.getText().trim();
			// System.out.println("Card Name: " + cardName);
			card.click();
			Thread.sleep(2000);
			String newPageName = driver.findElement(MagicHome_Card_Project_Title).getText().trim();
			// System.out.println("New Page Name: " + newPageName);
			return newPageName.contains(cardName);
		} catch (Exception e) {
			System.out.println("Validation failed: " + e.getMessage());
			return false;
		}
	}

	public boolean MagicHome_Buy_TopAdvertiser() throws InterruptedException {
		try {
			scrollUtils.scrollUntilVisible(MagicHome_BuyTopAdvertiserLocate);
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_BuyTopAdvertiser1)).click();
			Thread.sleep(2000);
			return driver.findElement(MagicHome_Nav_Top_Adv).isDisplayed();
		} catch (Exception e) {
			System.out.println("Exception occurred in TopAdvertiser validation: " + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_OpenHotSpotsCityList() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpot)).click();
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpots_City)).click();
			return driver.findElement(MagicHome_HotSpots_SelectCity_List).isDisplayed();
			//return true;
		} catch (Exception e) {
			System.out.println("Exception occurred in OpenHotSpotsCityList validation: " + e.getMessage());
			return false;
		}
	}
	
	public void MagicHome_Citychange() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpot)).click();
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpots_City)).click();
			List<WebElement> Cities = driver.findElements(MagicHome_HotSpots_AllCity_List);
	        Random rand = new Random();
	        int randomIndex = rand.nextInt(Cities.size());
	        WebElement randomCity = Cities.get(randomIndex);
	        wait.until(ExpectedConditions.elementToBeClickable(randomCity)).click();
	        
		} catch (Exception e) {
			System.out.println("Exception occurred in Citychange validation: " + e.getMessage());
		}
	}
	
	public boolean MagicHome_Filter() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpot)).click();
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Filter)).click();
			 boolean Search_Filter_SectionVisible = driver.findElement(Search_Filter_Section).isDisplayed();
		     boolean Filter_Section_SelectCityVisible = driver.findElement(Search_Filter_Section_SelectCity).isDisplayed();
		     boolean Section_HotSpotsVisible = driver.findElement(Search_Filter_Section_HotSpots).isDisplayed();
		     boolean Section_BudgetVisible = driver.findElement(Search_Filter_Section_Budget).isDisplayed();
		     return Search_Filter_SectionVisible && Filter_Section_SelectCityVisible && Section_HotSpotsVisible
		    		 && Section_BudgetVisible;
		} catch (Exception e) {
			System.out.println("Exception occurred in Filter validation: " + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_Filter_Reset() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpot)).click();
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Filter)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Search_Filter_Section_City_Locality)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Search_Filter_Section_BHK)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Search_Filter_Section_Reset)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Search_Filter_Section_Panel_Back)).click();
			return true;

		} catch (Exception e) {
			System.out.println("Exception occurred in Filter,Locality,BHK,Reset,PanelBack validation: " + e.getMessage());
			return false;
		}
	}
	
	public void MagicHome_PreLaunchProject() throws InterruptedException {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_HotSpot)).click();
			wait.until(ExpectedConditions.elementToBeClickable(Search_Filter_Section_PreLaunchProject)).click();
			
		} catch (Exception e) {
			System.out.println("Exception occurred in Filter validation: " + e.getMessage());	
		}
	}
	
	public boolean MagicHome_Share_CopyLink() throws InterruptedException {
		try {
			scrollUtils.scrollUntilVisible(MagicHome_Share_Icon_Button);
			WaitUtils.waitForElementClickable(driver, MagicHome_Share_Icon_Button, 10);
			driver.findElement(MagicHome_Share_Icon_Button).click();
			WaitUtils.waitForElementClickable(driver, MagicH_Share_CopyLink, 10);
			driver.findElement(MagicH_Share_CopyLink).click();
			WaitUtils.waitForElementVisible(driver, MagicH_Share_CopyLink_ClipBoard_Container, 5);
			return driver.findElement(MagicH_Share_CopyLink_ClipBoard_Container).isDisplayed();	
		} catch (Exception e) {
			System.out.println("Exception occurred in Filter validation: " + e.getMessage());
			return false;
		}
	}
	
	/*
	public boolean MagicHome_ExpertReviewAdvice() throws InterruptedException {
		try {
			scrollUtils.scrollUntilVisible(MagicH_ExpertReviewAdvice);
			WebElement VideoThumbnail = wait.until(ExpectedConditions.elementToBeClickable(MagicH_ExpertReviewAdvice_videocardthumbnail));
			VideoThumbnail.click();
//			wait.until(ExpectedConditions.elementToBeClickable(MagicH_ExpertAdvice_videoopen)).click();
			Thread.sleep(6000);
			return true;	
		} catch (Exception e) {
			System.out.println("Exception occurred in Filter validation: " + e.getMessage());
			return false;
		}
	}
*/	
	
	public void MagicHome_ViewAllPreels() throws InterruptedException {
		try {
			List<WebElement> ViewPreels = driver.findElements(MagicH_ViewAllPreels);
	        Random rand = new Random();
	        int randomPreelsIndex = rand.nextInt(ViewPreels.size());
	        WebElement randomAnyIndexPreels = ViewPreels.get(randomPreelsIndex);
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});",
	                randomAnyIndexPreels);
	        Thread.sleep(2000);
	        wait.until(ExpectedConditions.elementToBeClickable(randomAnyIndexPreels)).click();
	        Thread.sleep(2000);     
		} catch (Exception e) {
			System.out.println("Exception occurred in Citychange validation: " + e.getMessage());
		}
	}
	
	public void MagicHome_ViewRearReport() throws InterruptedException {
		try {
		    List<WebElement> ViewReraReport = driver.findElements(MagicH_ReraReport);
	        Random rand = new Random();
	        int randomReraRepotIndex = rand.nextInt(ViewReraReport.size());
	        WebElement randomAnyIndexReraReport = ViewReraReport.get(randomReraRepotIndex);
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});",
	                randomAnyIndexReraReport);
	        Thread.sleep(2000);
	        wait.until(ExpectedConditions.elementToBeClickable(randomAnyIndexReraReport)).click();
	        Thread.sleep(2000);       
		} catch (Exception e) {
			System.out.println("Exception occurred in Citychange validation: " + e.getMessage());
		}
	}
	
	public boolean MagicHome_Brochure_Contact_CTA() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MagicHome_First_ProjectCard_Download_Brochure);
		Thread.sleep(2000);
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(MagicHome_First_ProjectCard_Download_Brochure));
		element.click();
		Thread.sleep(2000);
		return driver.findElement(brochurePopup).isDisplayed();
		}catch(Exception e) {
			return false;
		}
		
	}
	
	public boolean MagicHome_PreelsSection() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MagicH_Preels_Section);
		Thread.sleep(2000);
		WebElement Preelselement = wait.until(ExpectedConditions.elementToBeClickable(MagicH_Preels_Element));
		if(Preelselement.isDisplayed()) {
			Preelselement.click();	
		}else {
			return false;
		}
		return true;
		}catch(Exception e) {
			System.out.println("Exception occurred in PreelsSection validation: " + e.getMessage());
			return false;
		}
		
	}
	
	public boolean MagicHome_Popular_New_Projects() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MagicHome_Popular_Project1);
		List<WebElement> Popular_Project_TopMatch = driver.findElements(MagicHome_Popular_Project_TopMatch);
		Thread.sleep(2000);
		if (Popular_Project_TopMatch.size() == 0) {
            System.out.println("No Popular Projects available");
            return false;
        }
		if(Popular_Project_TopMatch.size()>0) {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Popular_Project)).click();
            WebElement secondElement = Popular_Project_TopMatch.get(1);
            return wait.until(ExpectedConditions.visibilityOf(secondElement)).isDisplayed();
		}else {
			wait.until(ExpectedConditions.elementToBeClickable(MagicHome_Popular_Project_Show_Interest)).click();
			return wait.until(ExpectedConditions.visibilityOfElementLocated(MagicHome_Contact_Button_Popup)).isDisplayed();
		}
		//return true;
		}catch(Exception e) {
			System.out.println("Exception: Popluar Project" + e.getMessage());
			return false;
		}
		
	}
	
	
	public boolean []MagicHome_JustLaunched_TopBuilders() throws InterruptedException {
		boolean JustLaunchCardClicked = false;
	    boolean TopBuilderClicked = false;
		try {
			try {
		scrollUtils.scrollUntilVisible(MagicHome_JustLaunchedTopBuilders);
		WaitUtils.waitForElementClickable(driver, JustLaunched_container, 10);
		if(driver.findElement(JustLaunched_container).isDisplayed()) {
			Thread.sleep(3000);
			WaitUtils.waitForElementClickable(driver, MagicHome_JustLaunched_Com_Card, 10);
			driver.findElement(MagicHome_JustLaunched_Com_Card).click();
			WaitUtils.waitForElementClickable(driver, MagicHome_Launch_Back, 10);
			driver.findElement(MagicHome_Launch_Back).click();
			JustLaunchCardClicked=true;
		}}catch(Exception ignored) {}
			try {
				scrollUtils.scrollUntilVisible(MagicHome_JustLaunchedTopBuilders);
				WaitUtils.waitForElementClickable(driver, MagicHome_TopBuilder_Container, 10);
				//scrollUtils.scrollUntilVisible(MH_RatingsBuyerReviewBlock);
		if(driver.findElement(MagicHome_TopBuilder_Container).isDisplayed()) {
			//System.out.println("=======");
			WaitUtils.waitForElementClickable(driver, MagicHome_TopBuilder_Container, 10);
			driver.findElement(MagicHome_TopBuilder_Container).click();
			WaitUtils.waitForElementClickable(driver, MagicHome_JustLaunched_Com_Card, 10);
			driver.findElement(MagicHome_JustLaunched_Com_Card).click();
			TopBuilderClicked=true;
		}}catch(Exception ignored) {}

		}catch(Exception e) {
			System.out.println("Exception: Just Launch,Top Builder exception" + e.getMessage());	
		}
		return new boolean[]{JustLaunchCardClicked, TopBuilderClicked};
		}
	
	
	public boolean MagicHome_Technical_Specifications() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MagicHome_Technical_Specifications);
		wait.until(ExpectedConditions.elementToBeClickable(Technical_Specifications_Readmore)).click();
		Thread.sleep(2000);
		WebElement readLess = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Technical_Specifications_ReadLess)
        );
		wait.until(ExpectedConditions.elementToBeClickable(readLess)).click();
		Thread.sleep(2000);
		return true;
		}catch(Exception e) {
			System.out.println("Exception: Technical_Specifications Read more and ReadLess Exception" + e.getMessage());
			return false;
		}}
	
	public boolean MagicHome_USPs_section() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MH_Usps_Section);
		wait.until(ExpectedConditions.elementToBeClickable(Usps_ReadMore)).click();
		Thread.sleep(2000);
		WebElement readLess = wait.until(
                ExpectedConditions.visibilityOfElementLocated(Technical_Specifications_ReadLess)
        );
		wait.until(ExpectedConditions.elementToBeClickable(readLess)).click();
		Thread.sleep(2000);
		return true;
		}catch(Exception e) {
			System.out.println("Exception: Technical_Specifications Read more and ReadLess Exception" + e.getMessage());
			return false;
		}}
	
	public void MagicHomePreelsection() throws InterruptedException {
		try {
		driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		scrollUtils.scrollUntilVisible(MH_PreelsSection);
		List<WebElement> Preels_AllCard = driver.findElements(MH_PreelsAllCard);
		WebElement firstPreelsCard = Preels_AllCard.get(0);
		Thread.sleep(2000);
         WaitUtils.waitForElementClickables(driver, firstPreelsCard, 10);
         firstPreelsCard.click();
         Thread.sleep(2000);
		}catch(Exception e) {
			System.out.println("Exception: PreelsSection Exception on project Deatils" + e.getMessage());
		}}
	
	public void MagicHomeViewAllPreelsection() throws InterruptedException {
		try {	
		scrollUtils.scrollUntilVisible(MH_PreelsSection);
		WaitUtils.waitForElementClickable(driver, MH_ViewAllPreels, 10);
		driver.findElement(MH_ViewAllPreels).click();
		}catch(Exception e) {
			System.out.println("Exception: View All PreelsSection Exception on project Deatils" + e.getMessage());
		}}
	
	public boolean MagicHome_Ratings_Reviews() throws InterruptedException {
		boolean block1 = false;
        boolean block2 = false;
        boolean block3 = false;
try {
	scrollUtils.scrollUntilVisible(MH_Ratings_Reviews);
        try {
            WaitUtils.waitForElementVisible(driver, MH_Ratings_ReviewsBlock, 6);
            block1 = driver.findElement(MH_Ratings_ReviewsBlock).isDisplayed();
        } catch (Exception ignored) {}

        try {
        	scrollUtils.scrollUntilVisible(MH_RatingsByFeaturesBlock);
            WaitUtils.waitForElementVisible(driver, MH_RatingsByFeaturesBlock, 6);
            block2 = driver.findElement(MH_RatingsByFeaturesBlock).isDisplayed();
        } catch (Exception ignored) {}

        try {
        	scrollUtils.scrollUntilVisible(MH_RatingsBuyerReviewBlock);
            WaitUtils.waitForElementVisible(driver, MH_RatingsBuyerReviewBlock, 6);
            block3 = driver.findElement(MH_RatingsBuyerReviewBlock).isDisplayed();
        } catch (Exception ignored) {}

        // OR condition → return result
        return (block1 || block2 || block3);
        //return (block1 && block2 && block3);

    }catch(Exception e) {
			System.out.println("Exception: Exception on MagicHome_Ratings_Reviews" + e.getMessage());
			return false;
		}}
	
	public boolean[] MagicHomeViewAllReviews_showMore() throws InterruptedException {
		boolean isShowMoreClicked = false;
	    boolean isViewAllClicked = false;
		try {
			driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
	scrollUtils.scrollUntilVisible(MH_RatingsBuyerReviewText);
			try {
		WaitUtils.waitForElementVisible(driver, MH_RatingsBuyerReviewBlock, 10);
		if(driver.findElement(MH_RatingsBuyerReviewBlock).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_RatingsBuyerShowMore, 10);
			driver.findElement(MH_RatingsBuyerShowMore).click();
			isShowMoreClicked=true;
		}}catch(Exception ignored) {}
			try {
				scrollUtils.scrollUntilVisible(MH_RatingsBuyerReviewBlock);
				WaitUtils.waitForElementVisible(driver, MH_RatingsBuyerReviewBlock, 10);
		if(driver.findElement(MH_RatingsBuyerReviewBlock).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_RatingsBuyerViewAllReview, 10);
			driver.findElement(MH_RatingsBuyerViewAllReview).click();
			isViewAllClicked=true;
		}}catch(Exception ignored) {}

		}catch(Exception e) {
			System.out.println("Exception: ViewAllReviews_showMore Exception on project Deatils" + e.getMessage());	
		}
		return new boolean[]{isShowMoreClicked, isViewAllClicked};
}
	

	public boolean MagicHome_validation_in_review() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MH_RatingsBuyerViewAllReview);
		WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview, 7);
		driver.findElement(MH_WriteProjectReview).click();
		if(driver.findElement(MH_WriteProjectReview_Popup_Boady).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Popup_Submit, 7);
			driver.findElement(MH_WriteProjectReview_Popup_Submit).click();
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Popup_Submit_Validation, 7);
			return driver.findElement(MH_WriteProjectReview_Popup_Submit_Validation).isDisplayed();	
		}
		}catch(Exception e) {
			System.out.println("Exception: validation_in_write review Exception" + e.getMessage());
			return false;
		}
		return false;
	}
	public boolean MagicHome_review_formsubmission() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MH_RatingsBuyerViewAllReview);
		WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview, 7);
		driver.findElement(MH_WriteProjectReview).click();
		if(driver.findElement(MH_WriteProjectReview_Popup_Boady).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Add_Rating, 7);
			driver.findElement(MH_WriteProjectReview_Add_Rating).click();
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Add_Option, 7);
			driver.findElement(MH_WriteProjectReview_Add_Option).click();
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Add_Option1, 7);
			driver.findElement(MH_WriteProjectReview_Add_Option1).click();
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Add_WriteTitleReviewtext, 7);
			driver.findElement(MH_WriteProjectReview_Add_WriteTitleReviewtext)
			.sendKeys("This is the nice project to review and visit");
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Add_WriteReviewtext, 7);
			driver.findElement(MH_WriteProjectReview_Add_WriteReviewtext)
			.sendKeys("This is the nice project to review and visit please visit come you will like it");
			WaitUtils.waitForElementClickable(driver, MH_WriteProjectReview_Popup_Submit, 7);
			driver.findElement(MH_WriteProjectReview_Popup_Submit).click();
			WaitUtils.waitForElementVisible(driver, MH_WriteProjectReview_WriteReviewtext_Posted, 7);
			return driver.findElement(MH_WriteProjectReview_WriteReviewtext_Posted).isDisplayed();	
		}
		}catch(Exception e) {
			System.out.println("Exception: validation_in_write review Submit Exception" + e.getMessage());
			return false;
		}
		return false;
	}
	
	public boolean MagicHome_CompareProjectVisibilty() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MH_Project_CompareBlock);
		WaitUtils.waitForElementVisible(driver, MH_Project_CompareBlock, 7);
		return driver.findElement(MH_Project_CompareBlock).isDisplayed();
		}
		catch(Exception e) {
			System.out.println("Exception: Comapre project block is not visible" + e.getMessage());
			return false;
		}}
	
	public boolean MagicHome_Nearbysection_Showon_Map() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MH_Project_NearBySection);
		WaitUtils.waitForElementClickable(driver, MH_Project_NearBy_ShowMap_PinInfo, 7);
		driver.findElement(MH_Project_NearBy_ShowMap_PinInfo).click();
		WaitUtils.waitForElementVisible(driver, MH_Project_NearBy_ShowMap_Open, 7);
		return driver.findElement(MH_Project_NearBy_ShowMap_Open).isDisplayed();
		}
		catch(Exception e) {
			System.out.println("Exception: Pin Info Map not visible and click" + e.getMessage());
			return false;
		}}
	
	public boolean MagicHome_Landmarks_section() throws InterruptedException {
		try {
			driver.get(prop.getProperty("MagicHome_DirectProject_PDP_Url"));
		scrollUtils.scrollUntilVisible(MH_Project_NearByLandmark);
		WaitUtils.waitForElementVisible(driver, MH_Project_NearByLandmark_Wrapper, 7);
		return driver.findElement(MH_Project_NearByLandmark_Wrapper).isDisplayed();
		}
		catch(Exception e) {
			System.out.println("Exception: Map Pin Info Exception" + e.getMessage());
			return false;
		}}
	
	public boolean MagicHome_Popular_Projects_section_visibility() throws InterruptedException {
		try {
		scrollUtils.scrollUntilVisible(MH_MostPopularProject);
		WaitUtils.waitForElementClickable(driver, MH_Project_NearByLandmark_Wrapper, 7);
		if(driver.findElement(MH_Project_NearByLandmark_Wrapper).isDisplayed()) {
            WaitUtils.waitForElementVisible(driver, MH_MostPopularProject_name, 7);
            WaitUtils.waitForElementVisible(driver, MH_MostPopularProject_Skip, 7);
            WaitUtils.waitForElementVisible(driver, MH_MostPopularProject_ShowInt, 7);
            return true;
		}
		}
		catch(Exception e) {
			System.out.println("Exception: Map Pin Info Exception" + e.getMessage());
			return false;
		}
		return false;
	}
	
	public boolean[] MagicHome_ProjectDetail_Skip_ShowIntrest() throws InterruptedException {
		boolean isSkipClicked = false;
	    boolean isShowIntrestClicked = false;
		try {
			try {
		scrollUtils.scrollUntilVisible(MH_MostPopularProject);
		WaitUtils.waitForElementVisible(driver, MH_MostPopularProject, 7);
		if(driver.findElement(MH_MostPopularProject).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_MostPopularProject_Skip, 7);
			driver.findElement(MH_MostPopularProject_Skip).click();
			isSkipClicked=true;
		}}catch(Exception ignored) {}
			try {
				//WaitUtils.waitForElementClickable(driver, MH_MostPopularProject, 7);
				//scrollUtils.scrollUntilVisible(MH_RatingsBuyerReviewBlock);
		if(driver.findElement(MH_MostPopularProject).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_MostPopularProject_ShowInt_ClickFunction, 7);
			driver.findElement(MH_MostPopularProject_ShowInt_ClickFunction).click();
			isShowIntrestClicked=true;
		}}catch(Exception ignored) {}

		}catch(Exception e) {
			System.out.println("Exception: Most Popular Project Skip and Show Intrest button Exception on project Deatils" + e.getMessage());	
		}
		return new boolean[]{isSkipClicked, isShowIntrestClicked};
		}
	
	public boolean[] MagicHome_ProjectDetail_LegalRera() throws InterruptedException {
		boolean isViewClicked = false;
	    boolean isViewAllClicked = false;
		try {
			try {
		scrollUtils.scrollUntilVisible(MH_ProjectDeatilLegalBlock);
		WaitUtils.waitForElementVisible(driver, MH_ProjectDeatilLegalBlock_Card1, 10);
		if(driver.findElement(MH_ProjectDeatilLegalBlock_Card1).isDisplayed()) {
			WaitUtils.waitForElementClickable(driver, MH_ProjectDeatilLegalBlock_Card1_viewbut, 10);
			driver.findElement(MH_ProjectDeatilLegalBlock_Card1_viewbut).click();
			WaitUtils.waitForElementClickable(driver, MagicH_ReraBack, 10);
			driver.findElement(MagicH_ReraBack).click();
			isViewClicked=true;
		}}catch(Exception ignored) {}
			try {
				WaitUtils.waitForElementClickable(driver, MH_ProjectDeatilLegalBlock_Card1, 10);
				//scrollUtils.scrollUntilVisible(MH_RatingsBuyerReviewBlock);
		if(driver.findElement(MH_ProjectDeatilLegalBlock_Card1).isDisplayed()) {
			//System.out.println("=======");
			WaitUtils.waitForElementClickable(driver, MH_ProjectDeatilLegalBlock_Card1_viewAll, 10);
			//Thread.sleep(3000);
			driver.findElement(MH_ProjectDeatilLegalBlock_Card1_viewAll).click();
			//Thread.sleep(3000);
			isViewAllClicked=true;
		}}catch(Exception ignored) {}

		}catch(Exception e) {
			System.out.println("Exception: Legal Certificate exception" + e.getMessage());	
		}
		return new boolean[]{isViewClicked, isViewAllClicked};
		}
	
	public boolean MagicHome_ProjectDeatils_Highlights_section() throws InterruptedException {
		try {
		//scrollUtils.scrollUntilVisible(MH_ProjectDeatil_HighlightSection);
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_HighlightSection);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_HighlightSection, 5);
        } catch (Exception e) {
            System.out.println("Highlights section NOT present for this project");
            return true;
        }
		//scrollUtils.scrollUntilVisible(MH_ProjectDeatil_HighlightSection);
		WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_HighlightSection, 10);
			WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_HighlightSection_ViewMore, 10);
			driver.findElement(MH_ProjectDeatil_HighlightSection_ViewMore).click();
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_HighlightSection_ViewLess, 10);
            return true;
		}
		
		catch(Exception e) {
			System.out.println("Exception: Highlights_section Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_Rera() throws InterruptedException {
		try {
		//scrollUtils.scrollUntilVisible(MH_ProjectDeatilLegalBlock);
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatilLegalBlock);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatilLegalBlock, 5);
        } catch (Exception e) {
            System.out.println("Legal Block rera not present for this project");
            return true;
        }
		//scrollUtils.scrollUntilVisible(MH_ProjectDeatilLegalBlock);
		WaitUtils.waitForElementVisible(driver, MH_ProjectDeatilLegalBlock, 10);
		String oldUrl = driver.getCurrentUrl();
			WaitUtils.waitForElementClickable(driver, MH_ProjectDeatilLegalBlock_Card1, 10);
			driver.findElement(MH_ProjectDeatilLegalBlock_Card1).click();
			String newUrl = driver.getCurrentUrl();
			return !oldUrl.equals(newUrl);
		}
		catch(Exception e) {
			System.out.println("Exception: Legal Block Rera Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_HighlightRera() {

	    try {
	        try {
	        	scrollUtils.scrollUntilVisible(MH_ProjectDeatil_HighlightSection);
	            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_HighlightSection, 5);
	        } catch (Exception e) {
	            System.out.println("Highlight rera not present for this project");
	            return true;
	        }
	        //scrollUtils.scrollUntilVisible(MH_ProjectDeatil_HighlightSection);
	        TabSwitch.setMainWindowHandle();
	        String oldUrl = driver.getCurrentUrl();
	        WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_HighlightSection_Rera, 10);
	        driver.findElement(MH_ProjectDeatil_HighlightSection_Rera).click();
            TabSwitch.switchToChildTab();
            TestUtil.waitForPageToLoad(driver);
            String newUrl = driver.getCurrentUrl();
	        return !oldUrl.equals(newUrl);
	    } catch (Exception e) {
	        System.out.println("Exception: Highlight section rear exception -> " + e.getMessage());
	        return false;
	    }
	}
	
	public boolean MagicHome_ProjectDeatils_PrjTour_SeeAll_Photos_Videos() throws InterruptedException {
		try {
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_PrjTour);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_PrjTour, 5);
        } catch (Exception e) {
            System.out.println("Prj tour not present for this project");
            return true;
        }
		//scrollUtils.scrollUntilVisible(MH_ProjectDeatil_PrjTour);
		WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_PrjTour, 10);
		WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_PrjTour_seeallphotovideo, 10);
			driver.findElement(MH_ProjectDeatil_PrjTour_seeallphotovideo).click();
			WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_seeallphotovideo_Photogallery, 10);
		return	driver.findElement(MH_ProjectDeatil_seeallphotovideo_Photogallery).isDisplayed();	
		}
		catch(Exception e) {
			System.out.println("Exception: SeeAllphoto_Photo gallery Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_Developer_insight() throws InterruptedException {
		try {
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_TopAdv);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_TopAdv, 5);
        } catch (Exception e) {
            System.out.println("Devloper section not present for this project");
            return true;
        }
		//scrollUtils.scrollUntilVisible(MH_ProjectDeatil_TopAdv);
		WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_TopAdv, 10);
		WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_TopAdv_button, 10);
			driver.findElement(MH_ProjectDeatil_TopAdv_button).click();
			WaitUtils.waitForElementVisible(driver, brochurePopup, 10);
			return driver.findElement(brochurePopup).isDisplayed();
		//return true;	
		}
		catch(Exception e) {
			System.out.println("Developer_insight Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_Developer_insight_visible() throws InterruptedException {
		try {
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_TopAdv);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_TopAdv, 5);
        } catch (Exception e) {
            System.out.println("Devloper section not present for this project");
            return true;
        }
		WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_TopAdv, 5);
			return driver.findElement(MH_ProjectDeatil_TopAdv).isDisplayed();	
		}
		catch(Exception e) {
			System.out.println("Developer_insight Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_Similar_Projects() throws InterruptedException {
		try {
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_SimilarProject);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_SimilarProject, 5);
        } catch (Exception e) {
            System.out.println("Similar project not present for this project");
            return true;
        }
		WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_SimilarProject_contact, 10);
			 driver.findElement(MH_ProjectDeatil_SimilarProject_contact).click();
			 WaitUtils.waitForElementVisible(driver, brochurePopup, 10);
				return driver.findElement(brochurePopup).isDisplayed();	 
		}
		catch(Exception e) {
			System.out.println("Similar Project contact button Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_FAQ() throws InterruptedException {
		try {
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_FAQ);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_FAQ, 5);
        } catch (Exception e) {
            System.out.println("FAQ not present for this project");
            return true;
        }
		WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_FAQ_Showmore, 10);
			 driver.findElement(MH_ProjectDeatil_FAQ_Showmore).click();
			 WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_FAQ_ShowLess, 10);
				return driver.findElement(MH_ProjectDeatil_FAQ_ShowLess).isDisplayed();	 
		}
		catch(Exception e) {
			System.out.println("FAQ Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_Stories_And_Blog() throws InterruptedException {
		try {
		try {
			scrollUtils.scrollUntilVisible(MH_ProjectDeatil_StoriesAndBlog);
            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_StoriesAndBlog, 5);
        } catch (Exception e) {
            System.out.println("Stories and blog section not present for this project");
            return false;
        }
		TabSwitch.setMainWindowHandle();
		String ParentPageUrl=driver.getCurrentUrl();
		String ParentPageHeading=driver.findElement(MH_ProjectDeatil_Stories_Card1Heading).getText();
		//System.out.println(ParentPageHeading);
		WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_Stories_Card1, 10);
		 driver.findElement(MH_ProjectDeatil_Stories_Card1).click();
        TabSwitch.switchToChildTab();
        TestUtil.waitForPageToLoad(driver);
        String ChildUrl = driver.getCurrentUrl();
        String ChildPageHeading=driver.findElement(MH_ProjectDeatil_Stories_Card1BlogHeading).getText();
        //System.out.println(ChildPageHeading);
        boolean isUrlChanged = !ParentPageUrl.equals(ChildUrl);
        boolean isHeadingMatch = ParentPageHeading.equals(ChildPageHeading);
       // boolean isHeadingMatch = ChildPageHeading.contains(ParentPageHeading);
        return isUrlChanged && isHeadingMatch;
		}
		catch(Exception e) {
			System.out.println("Stories and blog Exception" + e.getMessage());
			return false;
		}
	}
	
	public boolean MagicHome_ProjectDeatils_OtherProject() throws InterruptedException {
		try {
			try {
				scrollUtils.scrollUntilVisible(MH_ProjectDeatil_OtherProject);
	            WaitUtils.waitForElementVisible(driver, MH_ProjectDeatil_OtherProject, 5);
	        } catch (Exception e) {
	            System.out.println("Other Projects not present for this project");
	            return false;
	        }
			WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_OtherProject_Card1, 10);
				 driver.findElement(MH_ProjectDeatil_OtherProject_Card1).click();
				 driver.navigate().back();
				 scrollUtils.scrollUntilVisible(MH_ProjectDeatil_OtherProject);
				 WaitUtils.waitForElementClickable(driver, MH_ProjectDeatil_OtherProject_Contact, 15);
				 driver.findElement(MH_ProjectDeatil_OtherProject_Contact).click();
				 WaitUtils.waitForElementVisible(driver, brochurePopup, 10);
					return driver.findElement(brochurePopup).isDisplayed();
				 //return true;
			}
			catch(Exception e) {
				System.out.println("OtherProject and contact Exception" + e.getMessage());
				return false;
			}}
	public boolean MagicHome_ExpertReview_Video() throws InterruptedException {
		try {
			scrollUtils.scrollUntilVisible(MagicH_ExpertReviewAdvice_videocardthumbnail);
			WaitUtils.waitForElementVisible(driver, MagicH_ExpertReviewAdvice_videocardthumbnail, 10);
			if(driver.findElement(MagicH_ExpertReviewAdvice_videocardthumbnail).isDisplayed()) {
				WaitUtils.waitForElementVisible(driver, MH_ExpertReview, 10);
				driver.findElement(MH_ExpertReview).isDisplayed();
				WaitUtils.waitForElementClickable(driver, MagicH_ExpertReviewAdvice_videocardthumbnail, 10);
				 driver.findElement(MagicH_ExpertReviewAdvice_videocardthumbnail).click();
				 WaitUtils.waitForElementVisible(driver, MH_ExpertVideo_popupClose, 10);
					return driver.findElement(MH_ExpertVideo_popupClose).isDisplayed();
				 //return true;
			}else {
				System.out.println("Video and Expert review section is not available");
				return false;
			}
		}catch(Exception e) {
			System.out.println("Exception: ExpertReview_Video ");
			return false;
		}
			}
	
	public boolean MagicHome_ExploreProject_poss() throws InterruptedException {
	    try {
	        scrollUtils.scrollUntilVisible(MagicHome_ProjectsByPossession);
	        WaitUtils.waitForElementVisible(driver, MagicHome_ProjectsByPossession, 10);

	        if (!driver.findElement(MagicHome_ProjectsByPossession).isDisplayed()) {
	            System.out.println("Projects by Possession section not available");
	            return false;
	        }
	        List<WebElement> possessionCards = driver.findElements(MagicHome_ProjectsyearPoss);
	        if (possessionCards.isEmpty()) {
	            System.out.println("No possession cards found");
	            return false;
	        }
	        int currentYear = java.time.Year.now().getValue();
	        //System.out.println("Current Year: " + currentYear);
	        for (WebElement card : possessionCards) {
	            String yearText = card.findElement(MagicHome_ProjectsyearPoss).getText();
	            String yearOnly = yearText.replaceAll("[^0-9]", "");
	            int cardYear = Integer.parseInt(yearOnly);
//	            System.out.println("Card Year: " + cardYear);
	            if (cardYear < currentYear) {
//	                System.out.println("❌ Past year found: " + cardYear);
	                return false;
	            }}
	        return true;
	    } catch (Exception e) {
	        System.out.println("Exception in Possession validation: " + e.getMessage());
	        return false;
	    }
	}
	
	/*
	 
	 Dhiraj Sir Code Merge
	 
	 */
	
	private By getDynamicCityLocator(String cityName) {
		return By.xpath("//div[contains(text(),'" + cityName + "')]");
	}
	public void moveToNewHomesTab() throws InterruptedException {
		TestUtil.waitForPageToLoad(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement tab = wait.until(ExpectedConditions.presenceOfElementLocated(NewHomesTab));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", tab);
		Thread.sleep(1000);
		// driver.findElement(NewHomesTab).click();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
		logger.info("Moved to MagicHomes");
	}

	public void newHomesTabCitySelection(String cityName) throws InterruptedException {

		Thread.sleep(500);
		TestUtil.scrollToElementIntoViewJs(driver, newHomesTabCityDropdown);
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("window.scrollTo({top: 0, behavior: 'smooth'});");
		Thread.sleep(500);
		driver.findElement(newHomesTabCityDropdown).click();
		driver.findElement(getDynamicCityLocator(cityName)).click();
		TestUtil.navigateBrowser("refresh", driver);

	}

	public void newHomesTabHotSpotCityDropdown(String cityName) throws TimeoutException, InterruptedException {
		Thread.sleep(500);
		TestUtil.scrollToElementIntoViewJs(driver, newHomesTabHotSpotCityDropdown);
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("window.scrollTo({top: 0, behavior: 'smooth'});");
		Thread.sleep(500);
		driver.findElement(newHomesTabHotSpotCityDropdown).click();
		driver.findElement(getDynamicCityLocator(cityName)).click();
		TestUtil.navigateBrowser("refresh", driver);

	}

	public void newHomesTabSearchProject() throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		By noResultMsg = By.xpath("(//div[contains(@class,'mobile-autosuggest__error')])[1]");

		try {

			TestUtil.waitForPageToLoad(driver);

			WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(newHomesTabSearchProject));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", searchBox);
			Thread.sleep(500);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchBox);
			searchBox.sendKeys(Keys.CONTROL + "a");
			searchBox.sendKeys(Keys.DELETE);
			searchBox.sendKeys("M3M Capital");
			wait.until(ExpectedConditions.or(
					ExpectedConditions.visibilityOfElementLocated(newHomesTabSearchProjectSelectProject),
					ExpectedConditions.visibilityOfElementLocated(noResultMsg)));
			if (driver.findElements(noResultMsg).size() > 0) {
				logger.info("No autosuggest available.");
				return;
			}
			wait.until(ExpectedConditions.elementToBeClickable(newHomesTabSearchProjectSelectProject)).click();
			logger.info("Project selected successfully.");
		} catch (Exception e) {
			logger.error("Search failed: " + e.getMessage());
			throw e;
		}
	}

	public void newHomesTabSearchedProject(String expectedProjectName) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		By autoSuggestion = By.xpath("//div[contains(@class,'auto-suggest__drop-down__item') \r\n"
				+ "and contains(translate(normalize-space(.),\r\n" + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',\r\n"
				+ "'abcdefghijklmnopqrstuvwxyz'),\r\n" + "'m3m capital')]");
		Thread.sleep(500);
		wait.until(ExpectedConditions.elementToBeClickable(autoSuggestion)).click();
		TestUtil.waitForPageToLoad(driver);
		String actualTitle = driver.getTitle();
		if (actualTitle.contains(expectedProjectName)) {
			System.out.println("✓ Title verification passed: " + actualTitle);
		} else {
			System.out.println(
					"✗ Title verification failed. Expected: " + expectedProjectName + ", but got: " + actualTitle);
		}
	}

	public void newHomesProjectHotSpotSrpNavigation() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement hotspotCard = driver.findElement(newHomesProjectHotSpotSrpNavigation);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", hotspotCard);
		hotspotCard.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(newHomesProjectHotSpotSrpLanding));

		logger.info("✓ Hotspot SRP navigation successful, active tab displayed");
	}

	public void newHomesProjectHotSpotFilterBudget() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement budgerFilter = driver.findElement(budgetFilter);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", budgerFilter);
		budgerFilter.click();
		driver.findElement(budgetFilterMin).click();
		driver.findElement(budgetFilterMinSet).click();
		driver.findElement(budgetFilterMax).click();
		driver.findElement(budgetFilterMaxSet).click();
		driver.findElement(budgetFilterApply).click();

		wait.until(ExpectedConditions.elementToBeClickable(bhkFilterSelect)).click();
		driver.findElement(bhkFilterSelect2Bhk).click();
		driver.findElement(bhkFilterSelect3Bhk).click();
		wait.until(ExpectedConditions.elementToBeClickable(bhkFilterApply)).click();

		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(possessionFilterSelect));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});", element);
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		wait.until(ExpectedConditions.elementToBeClickable(possessionFilter1Year)).click();
		wait.until(ExpectedConditions.elementToBeClickable(possessionFilterApply)).click();

	}

	public void verifyBhkAndPossession() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// ✅ Simple & flexible locator (no index dependency)
		By bhkBlocks = By.xpath("//div[contains(@class,'mghome__prjblk__bhk')]");

		// ✅ Wait until at least 1 result appears
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(bhkBlocks, 0));

		int currentYear = java.time.Year.now().getValue();

		int size = driver.findElements(bhkBlocks).size();
		Assert.assertTrue(size > 0, "No project cards found!");

		for (int i = 0; i < size; i++) {

			// ✅ Re-fetch element every time (avoids stale issue)
			String text = driver.findElements(bhkBlocks).get(i).getText().trim();
			System.out.println("Checking -> " + text);

			// ✅ BHK validation (strict & correct)
			if (!(text.contains("2 BHK") || text.contains("3 BHK"))) {
				Assert.fail("Invalid BHK found: " + text);
			}

			if (text.contains("1 BHK") || text.contains("4 BHK") || text.contains("5 BHK")) {
				Assert.fail("Unexpected BHK found: " + text);
			}

			// ✅ Handle "Ready to Move" case (no year present)
			if (text.toLowerCase().contains("ready")) {
				continue;
			}

			// ✅ Extract correct 4-digit year
			String yearStr = text.replaceAll(".*?(\\d{4}).*", "$1");
			int possessionYear = Integer.parseInt(yearStr);

			// ✅ Validate possession year
			Assert.assertEquals(possessionYear, currentYear, "Possession year is not current year: " + text);
		}
	}

	public void verifyPriceRange() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		By priceBlocks = By.xpath(
				"(//div[contains(@class,'mghome__cardswrapper')])[1]//div[contains(@class,'mghome__prjblk__price')]");

		List<WebElement> prices = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(priceBlocks));

		Assert.assertTrue(prices.size() > 0, "No price elements found!");

		for (WebElement el : prices) {

			String text = el.getText().trim();
			System.out.println("Checking Price -> " + text);

			if (text.equalsIgnoreCase("Call For Price")) {
				continue;
			}

			String number = text.replaceAll("[^0-9]", "");

			if (number.isEmpty()) {
				Assert.fail("Invalid price format: " + text);
			}

			int price = Integer.parseInt(number);

			Assert.assertTrue(price >= 15 && price <= 60, "Price out of range: " + text);
		}
	}

	public void verifyReadyToMove() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement budgerFilter = driver.findElement(budgetFilter);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", budgerFilter);
		budgerFilter.click();
		driver.findElement(budgetFilterMin).click();
		driver.findElement(budgetFilterMinSet).click();
		driver.findElement(budgetFilterMax).click();
		driver.findElement(budgetFilterMaxSet).click();
		driver.findElement(budgetFilterApply).click();

		wait.until(ExpectedConditions.elementToBeClickable(bhkFilterSelect)).click();
		driver.findElement(bhkFilterSelect2Bhk).click();
		driver.findElement(bhkFilterSelect3Bhk).click();
		wait.until(ExpectedConditions.elementToBeClickable(bhkFilterApply)).click();

		wait.until(ExpectedConditions.elementToBeClickable(readyToMove)).click();

		By projectCards = By
				.xpath("(//div[contains(@class,'mghome__cardswrapper')])[1]//div[contains(@class,'mghome__prjblk')]");

		List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(projectCards));

		Assert.assertTrue(cards.size() > 0, "No project cards found!");

		for (WebElement card : cards) {

			WebElement statusElement = card.findElement(By.xpath(".//div[contains(@class,'mghome__prjblk__bhk')]"));

			String text = statusElement.getText().trim();

			System.out.println("Checking card text -> " + text);

			if (!text.toLowerCase().contains("ready")) {

				Assert.fail("Project is NOT Ready To Move. Found: " + text);
			}
		}

		System.out.println("All projects are Ready To Move ✅");
	}

	public void newHomesContactSeller() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		TestUtil.waitForPageToLoad(driver);

		WebElement contactBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(newHomesContactSeller));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", contactBtn);

		wait.until(ExpectedConditions.elementToBeClickable(contactBtn));

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", contactBtn);

		WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(newHomesContactSellerForm));

		String formText = form.getText().trim();

		Assert.assertEquals(formText, "To Contact, Continue on");

		logger.info("Seller Contact form Clicked");
	}

	public void newHomesSecondProjectCard() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement card = wait.until(ExpectedConditions.elementToBeClickable(newHomesSecondProjectCard));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", card);

		String expectedHref = card.getAttribute("href");
		System.out.println("Expected Href: " + expectedHref);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", card);

		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);
		}

		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(actualUrl, expectedHref);

		logger.info("Project Card Click Verified");
	}

	public void exploreLocality() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement exploreBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(exploreLocality));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", exploreBtn);

		String cityName = exploreBtn.getText().replace("Explore", "").trim();

		logger.info("City extracted: " + cityName);

		exploreBtn.click();

		logger.info("Clicked: Explore " + cityName);

		WebElement aboutLocalitySection = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//h2[@class='pdp__abloc--locName'])[1]")));

		Assert.assertTrue(aboutLocalitySection.isDisplayed(),
				"About Locality section not visible after clicking Explore");

		Boolean isInView = (Boolean) ((JavascriptExecutor) driver)
				.executeScript("var rect = arguments[0].getBoundingClientRect();"
						+ "return (rect.top >= 0 && rect.top <= window.innerHeight);", aboutLocalitySection);

		Assert.assertTrue(isInView, "About Locality section is not in viewport");

		String currentUrl = driver.getCurrentUrl();
		logger.info("Current URL after click: " + currentUrl);
		Assert.assertFalse(currentUrl.isEmpty(), "URL should not be empty");
		WebElement rating = wait.until(ExpectedConditions.visibilityOfElementLocated(ratingLocator));
		Assert.assertTrue(rating.isDisplayed(), "Rating not visible");

		WebElement rank = wait.until(ExpectedConditions.visibilityOfElementLocated(rankLocator));
		Assert.assertTrue(rank.isDisplayed(), "Rank not visible");

		WebElement videoThumbnail = wait.until(ExpectedConditions.visibilityOfElementLocated(videoThumbnailLocator));
		Assert.assertTrue(videoThumbnail.isDisplayed(), "Video thumbnail not visible");

		WebElement description = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionLocator));
		Assert.assertTrue(description.isDisplayed(), "Description not visible");

	}

	public void validateVideoThumbnailFunctionality() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement thumbnail = wait.until(ExpectedConditions.visibilityOfElementLocated(videoThumbnail));
		Assert.assertTrue(thumbnail.isDisplayed(), "Video thumbnail not visible");

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", thumbnail);

		WebElement videoSection = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Videos')]")));

		Assert.assertTrue(videoSection.isDisplayed(), "Video section not opened");

		WebElement iframe = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[contains(@src,'youtube')]")));
		String videoUrl = iframe.getAttribute("src");
		System.out.println("Video URL: " + videoUrl);

		Assert.assertTrue(videoUrl.contains("youtube"), "Video is not loaded from YouTube");
		Assert.assertTrue(videoUrl.matches(".*(embed|watch).*"), "Invalid YouTube video URL format");
	}

	public void validateLocalityReadMore() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		String shortText = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionLocatorr)).getText();
		for (int i = 0; i < 3; i++) {
			try {
				WebElement readMore = wait.until(ExpectedConditions.elementToBeClickable(readMoreLocator));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", readMore);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", readMore);
				break;
			} catch (StaleElementReferenceException e) {
				System.out.println("Retrying due to stale element...");
			}
		}
		WebElement readLess = wait.until(ExpectedConditions.visibilityOfElementLocated(readLessLocator));
		Assert.assertTrue(readLess.isDisplayed(), "Read Less not visible");
		String expandedText = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionLocatorr)).getText();
		Assert.assertTrue(expandedText.length() > shortText.length(), "Description did not expand");
		for (int i = 0; i < 3; i++) {
			try {
				WebElement readLessBtn = wait.until(ExpectedConditions.elementToBeClickable(readLessLocator));
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", readLessBtn);
				break;
			} catch (StaleElementReferenceException e) {
				System.out.println("Retrying collapse...");
			}
		}
		WebElement readMoreAgain = wait.until(ExpectedConditions.visibilityOfElementLocated(readMoreLocator));
		Assert.assertTrue(readMoreAgain.isDisplayed(), "Read More not visible after collapse");
		String collapsedText = wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionLocatorr)).getText();
		Assert.assertTrue(collapsedText.length() <= expandedText.length(), "Description did not collapse properly");
	}

	public void validateExploreLocality() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    By exploreLocator = validateExploreLocality;
	    wait.until(ExpectedConditions.presenceOfElementLocated(exploreLocator));
	    String locality = driver.findElement(exploreLocator)
	            .getText().replace("Explore", "").trim();

	    String originalWindow = driver.getWindowHandle();

	    WebElement exploreBtn = wait.until(ExpectedConditions.elementToBeClickable(exploreLocator));

	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", exploreBtn);
	    js.executeScript("arguments[0].click();", exploreBtn);

	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));

	    for (String window : driver.getWindowHandles()) {
	        if (!window.equals(originalWindow)) {
	            driver.switchTo().window(window);
	            break;
	        }
	    }

	    String currentUrl = driver.getCurrentUrl().toLowerCase();

	    Assert.assertTrue(currentUrl.contains("overview"),
	            "Overview page not opened. URL: " + currentUrl);

	    Assert.assertTrue(currentUrl.contains(locality.toLowerCase().replace(" ", "-")),
	            "Locality not found in URL. URL: " + currentUrl);
	}

	public void validateDeveloperSection() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement sec = wait.until(ExpectedConditions.visibilityOfElementLocated(section));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", sec);

		Assert.assertTrue(driver.findElement(name).isDisplayed(), "Developer name missing");
		Assert.assertTrue(driver.findElement(experience).isDisplayed(), "Experience missing");
		Assert.assertTrue(driver.findElement(exploreBuilder).isDisplayed(), "Explore Builder missing");
		Assert.assertTrue(driver.findElement(contactSeller).isDisplayed(), "Contact Seller missing");

		String devName = driver.findElement(name).getText();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();",
				wait.until(ExpectedConditions.elementToBeClickable(name)));

		wait.until(d -> !d.getCurrentUrl().isEmpty());

		Assert.assertTrue(
				driver.getCurrentUrl().toLowerCase().contains("builder")
						|| driver.getPageSource().toLowerCase().contains(devName.toLowerCase()),
				"Developer page not opened");
	}

	public void validateBookYourSpotCTA() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 6; i++) {
			js.executeScript("window.scrollBy(0, 500)");
			try {
				if (driver.findElement(bookSpotCTA).isDisplayed())
					break;
			} catch (Exception ignored) {
			}
		}

		WebElement cta = wait.until(ExpectedConditions.visibilityOfElementLocated(bookSpotCTA));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", cta);
		js.executeScript("window.scrollBy(0, -100)");
		js.executeScript("arguments[0].removeAttribute('target');", cta);
		cta.click();
		wait.until(ExpectedConditions.urlContains("home-interior"));
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("home_int_lp_expo"), "Incorrect landing URL: " + currentUrl);
		WebElement pageHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(heading));

		Assert.assertTrue(pageHeading.isDisplayed(), "Heading not visible");
		String headingText = pageHeading.getText().toLowerCase();

		Assert.assertTrue(headingText.contains("spot") || headingText.contains("event"),
				"Unexpected heading: " + headingText);
	}

	public void validatePatabadloBannerCTA() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 6; i++) {
			js.executeScript("window.scrollBy(0, 500)");
			try {
				if (driver.findElement(bannerCTA).isDisplayed())
					break;
			} catch (Exception ignored) {
			}
		}

		WebElement cta = wait.until(ExpectedConditions.visibilityOfElementLocated(bannerCTA));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", cta);
		js.executeScript("window.scrollBy(0, -200)");
		js.executeScript("arguments[0].removeAttribute('target');", cta);
		js.executeScript("arguments[0].click();", cta);
		wait.until(ExpectedConditions.urlContains("patabadlolifebadlo"));
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("patabadlolifebadlo"), "Incorrect landing page. URL: " + currentUrl

		);
		Assert.assertTrue(currentUrl.contains("patabadlolifebadlo"));
		wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
		Assert.assertFalse(driver.getTitle().isEmpty());
		Assert.assertTrue(driver.getPageSource().toLowerCase().contains("pata"));
		Assert.assertTrue(driver.getPageSource().toLowerCase().contains("mobile"));
		Assert.assertFalse(driver.getTitle().toLowerCase().contains("error"));
	}

	public void validatePropWorthBannerCTA(String cityName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String oldUrl = driver.getCurrentUrl();
		String expectedCity = cityName.toLowerCase().replace(" ", "-");
		for (int i = 0; i < 3; i++) {
			js.executeScript("window.scrollBy(0, 500)");
			try {
				if (driver.findElement(banner).isDisplayed())
					break;
			} catch (Exception ignored) {
			}
		}
		WebElement cta = wait.until(ExpectedConditions.visibilityOfElementLocated(banner));
//	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", cta);
//	    js.executeScript("window.scrollBy(0, -200)");

		js.executeScript("arguments[0].click();", cta);
		wait.until(d -> !d.getCurrentUrl().equals(oldUrl));
		String newUrl = driver.getCurrentUrl();
		Assert.assertTrue(newUrl.contains("propworth"), "Propworth page not opened: " + newUrl);
		Assert.assertTrue(newUrl.toLowerCase().contains(expectedCity),
				"City mismatch in URL. Expected: " + expectedCity + " | Actual URL: " + newUrl);
		Assert.assertTrue(newUrl.matches(".*propworth/" + expectedCity + ".*"), "URL pattern mismatch: " + newUrl);
	}

	public void validateHomeLoanEligibilityCTA() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    String oldUrl = driver.getCurrentUrl();

	    WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(emiSection));

	    // 🔥 Scroll section to center (avoid footer overlap)
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", section);

	    // 🔥 Extra upward scroll to escape sticky footer
	    js.executeScript("window.scrollBy(0, -200)");

	    // ✅ Validate fields
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(loanAmount)).isDisplayed());
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(tenure)).isDisplayed());
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(interestRate)).isDisplayed());

	    String amountValue = driver.findElement(loanAmount).getAttribute("value");
	    System.out.println("Loan Amount: " + amountValue);

	    WebElement cta = wait.until(ExpectedConditions.visibilityOfElementLocated(checkEligibilityCTA));

	    // 🔥 Scroll CTA to center again (important)
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", cta);
	    js.executeScript("window.scrollBy(0, -150)");

	    // 🔥 Use JS click (fix for intercepted click)
	    js.executeScript("arguments[0].click();", cta);

	    // ✅ Wait for navigation
	    wait.until(d -> !d.getCurrentUrl().equals(oldUrl));
	    wait.until(ExpectedConditions.urlContains("homeloan/eligibility-calculator"));

	    String newUrl = driver.getCurrentUrl();
	    Assert.assertTrue(newUrl.contains("homeloan/eligibility-calculator"),
	            "Incorrect landing URL: " + newUrl);

	    wait.until(d -> ((JavascriptExecutor) d)
	            .executeScript("return document.readyState").equals("complete"));
	}
//	public void validatePropWorthInsightsSection() {
//
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//	By propWorthInsightsSection = By.xpath("(//div[@id='propworthinsights'])[1]");
//	By propWorthInsightsSection = By.xpath("(//div[@id='project'])[3]");
//	
//		driver.findElement(propWorthInsightsSection);
//		
//		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//	
//	}

	public void verifyPropWorthInsights() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		By section = By.xpath("(//div[@id='propworthinsights'])[1]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(section));

		By projectTab = By.xpath("(//div[@id='project'])[3]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(projectTab));

		By graph = By.xpath("(//canvas[@id='myChart'])[1]");

		By filter3M = By.xpath("(//span[normalize-space()='3M'])[1]");
		By filter6M = By.xpath("(//span[normalize-space()='6M'])[1]");
		By filter1Y = By.xpath("(//span[normalize-space()='1Y'])[1]");

//FILTERS
		validateGraphChange(wait, filter3M, graph);
		validateGraphChange(wait, filter6M, graph);
		validateGraphChange(wait, filter1Y, graph);
//SWITCH TABS
		By localityTab = By.xpath("//div[@id='propworthinsights']//div[@id='locality']");
		wait.until(ExpectedConditions.elementToBeClickable(localityTab)).click();

//VALIDATE FILTERS
		validateGraphChange(wait, filter3M, graph);
		validateGraphChange(wait, filter6M, graph);
		validateGraphChange(wait, filter1Y, graph);
	}

	private void validateGraphChange(WebDriverWait wait, By filter, By graph) {

		WebElement filterEl = wait.until(ExpectedConditions.visibilityOfElementLocated(filter));

//SCROLL
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", filterEl);
		try {
			Thread.sleep(300);
		} catch (InterruptedException e) {
		}

//GRAPH VALIDATE
		WebElement graphBefore = wait.until(ExpectedConditions.visibilityOfElementLocated(graph));
		String beforeHTML = graphBefore.getAttribute("outerHTML");
		String filterName = filterEl.getText();

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", filterEl);

//GRAPH UPDATE
		wait.until(driver -> {
			String afterHTML = driver.findElement(graph).getAttribute("outerHTML");
			return !afterHTML.equals(beforeHTML);
		});

		Assert.assertTrue(driver.findElement(graph).isDisplayed(), "Graph not updated for filter: " + filterName);

		System.out.println("✔ Graph updated for: " + filterName);
	}
		
}
