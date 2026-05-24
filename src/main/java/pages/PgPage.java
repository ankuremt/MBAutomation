package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import utils.TabSwitch;
import utils.TestUtil;

public class PgPage {

	private WebDriver driver;
	private ExtentTest reportLogger;

	public static int num1;
	public static String str;
	private static FluentWait<WebDriver> wait = null;
	public static String city;

	// search bar
	private By pgTab			= By.xpath("//div[@id='tabPG']");
	private By tagLineHomePage  = By.xpath("//div[@id='home_page_msg']");
	private By occupancyType 	= By.xpath("//span[@id='pg_proertyTypeDefault']");
	private By budget 			= By.xpath("//span[@id='rent_budget_lbl']");
	private By budgetMin 		= By.xpath("//input[@id='budgetMin']");
	private By budgetMax 		= By.xpath("//input[@id='budgetMax']");
	private By slideImage 		= By.xpath("//div[@class='slide-img active']");

	private By gender(String name) {
		return By.xpath("//label[@id='" + name + "']");
	}

	private By lookingFor(String input) {
		return By.xpath("//label[@id='" + input + "']");
	}

	private By roomType(String input) {
		return By.xpath("//label[@for='occupancy_" + input + "']");

	}

	// homepage featured project

	private By contactOwnerFP = By
			.xpath("(//button[@class='com-pg__btn com-pg__btn--primary'][normalize-space()='Contact Owner'])[1]");

	// popular pg homes

	private By conatctCTAPopularPg = By
			.xpath("(//div[contains(@class,'com-pg__popular__card')]//button[contains(text(),'Contact')])[1]");

	// pg homes with wifi
	  private By wifiSection = By.xpath("//section[@id='pgWithWifi']");
	    private By wifiCards = By.xpath("//section[@id='pgWithWifi']//div[contains(@class,'com-pg__popular__card')]");

	private By contactCTAPgWifi = By
			.xpath("(//div[contains(@class,'com-pg__popular__card')]//button[contains(@onclick,'PgWithWifi')])[1]");
	
	//Find a PG & Hostel in Noida Away from Home
	
	private By studentFriendly 	= By.xpath("//div[@class='mb-home__collection__card__title' and contains(text(), 'Student Friendly')]");
	private By pgForGirls 		= By.xpath("//div[@class='mb-home__collection__card__title' and contains(text(), 'PG for Girls')]");
	private By pgForBoys 		= By.xpath("//div[@class='mb-home__collection__card__title' and contains(text(), 'PG for Boys')]");
	private By hostelForGirls 	= By.xpath("//div[@class='mb-home__collection__card__title' and contains(text(), 'Hostel for Girls')]");
	private By section			= By.xpath("//div[@class='mb-home__swiper']//div[@class='swiper-container swiper-container-initialized swiper-container-horizontal']");
	
	// featured pg
	
	private By contactfeaturedPGsection = By.xpath("//div[@id='featuredPGContent']//button[contains(@class,'com-pg__btn--primary')]");
	
	
	// popular pg 
	
	private By popularPgCard = By.xpath("//div[@id='popularPgContent']//div[contains(@class,'com-pg__popular__card')]");
	
	
	// handpicked section
	private By mealsIncluded 	= By.xpath("//div[contains(@class,'com-pg__collections__item__name') and normalize-space()='Meals Included']");
	private By budgetFriendly 	= By.xpath("//div[contains(@class,'com-pg__collections__item__name') and normalize-space()='Budget Friendly']");
	private By wifiIncluded 	= By.xpath("//div[contains(@class,'com-pg__collections__item__name') and normalize-space()='WIFI Included']");
	private By forStudent 		= By.xpath("//div[contains(@class,'com-pg__collections__item__name') and normalize-space()='For Students']");
	private By singleRooms 		= By.xpath("//div[contains(@class,'com-pg__collections__item__name') and normalize-space()='Single Rooms']");
	private By forProfessionals = By.xpath("//div[contains(@class,'com-pg__collections__item__name') and normalize-space()='For Professionals']");

	// contact popup

	private By contactIframe 	= By.xpath("//iframe[contains(@src,'pgcontact')]"); // div[@class='propContactGreyBox']//iframe
	private By contactCTA 		= By.xpath("//button[contains(text(),'Contact')]");// button[@id='showProjContactButtonText']
	private By contactUsername 	= By.xpath("//input[@id='username']");
	private By closeContactIcon = By.xpath("//div[@id='closeContact']");

	// SRP

	private By srpText 			= By.xpath("//div[@class='SRHeadingPar']");
	private By nsr				= By.xpath("//div[@id='noResult']");
	private By logo				= By.xpath("//a[@title='magicbricks.com']");
	private By enterKeyword 	= By.xpath("//input[@id='refine_keyword']");

	private By occupancyTitle 	= By.id("occupancy-title");
	private By occupancyDone 	= By.xpath("//div[@id='refineoccupancy']//a[contains(text(),'DONE')]");
	private By genderTitle 		= By.id("gender-id");
	private By clearGenderTitle	= By.xpath("//span[@id='gendertkIco']");
	private By budgetSrp 		= By.id("inputbudget");
	private By minBudgetSrp 	= By.id("rangeMinLinkbudgetinput");
	private By maxBudgetSrp 	= By.id("rangeMaxLinkbudgetinput");
	private By budgetDone 		= By.xpath("//div[@id='budget']//a[contains(text(),'DONE')]");
	private By ammenitiesSrp 	= By.id("amenities-title");

	private By ammenities(String input) {
		return By.xpath("//label[normalize-space()='" + input + "']");
	}

	private By occupancyType(String input) {
		return By.xpath("//label[normalize-space()='" + input + "']");

	}

	private By genderType(String input) {
		return By.xpath("//label[normalize-space()='" + input + "']");

	}

	// srp card

	private By pgNames		= By.xpath("//span[contains(@class,'m-srp-card__title__name')]");
	private By srpCard		= By.xpath("//div[contains(@class,'m-srp-card__container')]");
	private By mapContainer = By.xpath("//canvas[@aria-label='Map']");

	private By srpCardDynamic(int num) {
		return By.xpath("(//div[contains(@class,'m-srp-card__container')])[" + num + "]");
	}

	private By srpCardViewMapDynamic(int num) {
		return By.xpath("(//div[@class='m-srp-card__action__map'])[" + num + "]");
	}

	private By srpCardCloseMapDynamic(int num) {
		return By.xpath(
				"(//div[contains(@class, 'm-srp-card__action__map')]//a[contains(text(), 'Close Map')])[" + num + "]");
	}

	private By photoGalleryIframe 		 = By.xpath("//iframe[@id='photoMapFrame']");
	private By photoGalleryContactNowCTA = By.xpath("//div[@class='btnContactNow']");
	private By photoGalleryImage 		 = By.xpath(".//div[contains(@class,'swiper-slide')]//img");
	private By contactLHS				 = By.xpath("(//div[@class='m-srp-card__action__item relative'])[1]");
	private By contactRHS 				 = By.xpath("(//div[@class='m-srp-card__action__item'])[1]");

	// photo gallery
	private By photoGalleryImageInPopup	 	 = By.xpath("//div[@id='propertyImageSlider']//li[contains(@class,'mbPhoto')]//img");
	private By photoGalleryImageNextButton	 = By.xpath("//div[@id='btnSliderNext']//div[contains(@class,'buttonNext')]");
	private By photoGalleryImagePrevButton 	 = By.xpath("//div[@id='btnSliderPrev']//div[contains(@class,'buttonPrev')]");
	private By zoomInButton 				 = By.xpath("//div[@class='btnZoomIn']");
	private By zoomOutButton 				 = By.xpath("//div[@class='btnZoomOut']");
	private By imageContainer 				 = By.xpath("//li[contains(@class,'mbPhoto') and contains(@class,'active')]//div[contains(@class,'imageZoomScrollBound')]");
	private By imageGalleryCloseIcon 		 = By.xpath("//div[@class='photoMapCloseIcon']");

	// map

	private By mapFullScreen 		= By.xpath("//button[@title='Enter fullscreen']");
	private By mapExitFullScreen	= By.xpath("//button[@title='Exit fullscreen']");
	private By mapZoomIn 			= By.xpath("//a[normalize-space()='+']");
	private By mapZoomOut 			= By.xpath("//a[normalize-space()='-']");
	private By mapLandmark 			= By.xpath("//a[normalize-space()='Explore nearby Landmarks on map']");

	// card specific
	private By pgName 			= By.xpath(".//span[contains(@class,'m-srp-card__title__name')]");
	private By pgGender 		= By.xpath(".//span[contains(@class,'m-srp-card__info__gender')]");
	private By pgPrice			= By.xpath(".//div[contains(@class,'m-srp-card__price')]");
	private By pgRoomInfo		= By.xpath(".//div[contains(@class,'roomInfo-item')]");
	private By pgRoomLabel		= By.xpath(".//div[contains(@class,'roomInfo-item-label')]");
	private By pgRoomValue		= By.xpath(".//div[contains(@class,'roomInfo-item-value')]");
	private By pgCardImage 		= By.xpath(".//div[contains(@class,'swiper-slide')]//img");
	private By pgAmenities  	= By.xpath(".//span[contains(@class,'m-srp-card__key-f-item-info')]");
	private By contactButton	= By.xpath(".//button[starts-with(@id,'contactBtn')]");
	private By tag				= By.xpath("//div[contains(@class,'m-srp-card__tag-verified--text') and contains (text(),'Partner')]");

	// pdp

	private By propertyID 		= By.xpath("//div[@class='pg-detail__breadcrumb__propid']");
	private By pricePDP 		= By.xpath("//div[@class='pg-detail__header__info__priceblock--price']");
	private By pgNamePDP 		= By.xpath("//h1[@class='pg-detail__header__info__titleblock__pgname']");
	private By viewPhoneNoPdp 	= By.xpath("//span[contains(@class,'pg-detail__action--btn btn-red medium') and contains(text(),'View')]");
	
	private By viewPhoneNoPdpBelowCard 	= By.xpath("//div[contains(@class,'pg-detail__action action--inline')]//a[contains(text(),'View Phone No.')]");
	private By contactCTABelowCard 		= By.xpath("//div[contains(@class,'pg-detail__action action--inline')]//a[contains(text(),'Contact')]");
	
	private By occupanyPDP 					= By.xpath("//a[contains(text(),'Occupancy')]");
	private By occupanySectionPDP			= By.xpath("//section[@id='section_occupancy']");
	private By commonAmenitiesPDP 			= By.xpath("//a[normalize-space()='Common Amenities']");
	private By commonAmenitiesSectionPDP	= By.xpath("//section[@id='section_amenities']");
	private By image						= By.xpath("//section[@id='section_propDetails']//ul[contains(@class,'pg-prop-details__pics__list')]//img");
	private By imageNxt						= By.xpath("//div[@class='swiper-button-next']");
	private By imagePrv						= By.xpath("//div[@class='swiper-button-prev']");
	
	
	
    private By amenityItems =            By.xpath("//section[@id='section_amenities']//ul[contains(@class,'pg-detail__service-list')]" +
                     "/li[contains(@class,'pg-detail__service-list--item')]");

    private By amenityLabels =   By.xpath(".//div[contains(@class,'pg-detail__service-list--item--label')]");
    
    private By foodSection =
            By.xpath("//section[@id='section_food']");

    private By foodItems =
            By.xpath("//section[@id='section_food']//ul[contains(@class,'pg-detail__service-list')]" +
                     "/li[contains(@class,'pg-detail__service-list--item')]");

    private By foodItemLabels =
            By.xpath(".//div[contains(@class,'pg-detail__service-list--item--label')]");
    private By otherChargesSection =
            By.xpath("//section[@id='section_otherCharges']");

    private By chargeItems =
            By.xpath("//section[@id='section_otherCharges']//ul[contains(@class,'pg-detail__service-list')]" +
                     "/li[contains(@class,'pg-detail__service-list--item')]");

    private By chargeLabel =
            By.xpath(".//div[contains(@class,'pg-detail__service-list--item--label')]");
    
    private By houseRulesSection =
            By.xpath("//section[@id='section_houseRules']");

    private By ruleItems =
            By.xpath("//section[@id='section_houseRules']//li[contains(@class,'pg-detail__service-list--item')]");

    private By ruleLabel =
            By.xpath(".//div[contains(@class,'pg-detail__service-list--item--label')]");

    private By ruleTextValue =
            By.xpath(".//div[contains(@class,'pg-detail__service-list--item--hint') and normalize-space(text())!='']");

    private By ruleYesNoIcon =
            By.xpath(".//div[contains(@class,'pg-detail__rules--allow')]");
    
    
    private By exploreSection =
            By.xpath("//section[@id='section_explore_neighbourhood']");

    private By contactOwnerBtn =
            By.xpath("//section[@id='section_explore_neighbourhood']//a[contains(text(),'Contact Owner')]");

    private By categoryTabs =
            By.xpath("//section[@id='section_explore_neighbourhood']//div[contains(@class,'m-pg-loc__categories__item')]");
    
    // occupancy section
    
    private By occupancySection = By.xpath("//a[normalize-space()='Occupancy Options']");
    private By occupancyCards = By.xpath("//section[@id='section_occupancy']//div[contains(@class,'pg-detail__occupancy__card')]");

    
    
    //	similar section
    
    private By similarSection =
            By.xpath("//section[@id='section_detail__similar']");

    private By sectionTitle =
            By.xpath("//section[@id='section_detail__similar']//div[contains(@class,'pg-detail__section__header--title')]");

    private By similarCards =
            By.xpath("//section[@id='section_detail__similar']//div[contains(@class,'pg-detail__similar__card')]");
 
    private By rightArrow = By.xpath("//section[@id='section_detail__similar']//div[contains(@class,'swiper-button-next') and not(contains(@class,'swiper-button-disabled'))]");
    private By leftArrow = By.xpath("//section[@id='section_detail__similar']//div[contains(@class,'swiper-button-prev')]");
    private By similarPGCards = By.xpath("//section[@id='section_detail__similar']//div[contains(@class,'swiper-slide') and not(contains(@class,'swiper-slide-duplicate'))]//div[contains(@class,'pg-detail__similar__card')]");

    // more pg by seller
    
    private By morePgSectionTitle =
            By.xpath("//section[@id='section_detail__seller']//div[contains(@class,'pg-detail__section__header--title')]");
    private  By morePgBySellerSection = By.xpath("//section[@id='section_detail__seller']");
    private By morePgSimilarCards =
            By.xpath("//section[@id='section_detail__seller']//div[contains(@class,'pg-detail__similar__card')]");
    private  By morePgRightArrow = By.xpath("//section[@id='section_detail__seller']//div[contains(@class,'swiper-button-next')]");
    private By morePgLeftArrow = By.xpath("//section[@id='section_detail__seller']//div[contains(@class,'swiper-button-prev')]");
    
    
	
	private By contactCTAExploreNeighbourhood= By.xpath("//div[contains(@class,'pg-detail__section__header--neighbourhood')]//a[starts-with(normalize-space(), 'Contact')]");

	private By contactCTAOccupancy = By.xpath("//div[contains(@class,'pg-detail__occupancy__card__detail')]//span[contains(@class,'pg-detail__action--btn') and contains(text(),'View Phone')]");
	
	// Nearby Landmark section container
	private By nearbyLandmarkSection = By.id("section-nearby-landmark");
	private By nearbyLandmarkTitle = By.xpath("//section[@id='section-nearby-landmark']//div[@class='pg-detail__section__header--title']");
	private By nearbyPgLinks = By.xpath("//section[@id='section-nearby-landmark']//div[@class='pg-nearby__li']/a[@class='pg-nearby__url']");

	 public boolean isNearbyLandmarkSellerSectionDisplayed() {
	    	TestUtil.scrollToElementIntoViewJs(driver, nearbyLandmarkTitle);
	        return driver.findElement(nearbyLandmarkTitle).isDisplayed();
	    }
	 public String getSectionTitleNearbyLandmarkSection() {
	        return driver.findElement(nearbyLandmarkSection).getText().trim();
	    }
	 
	 
	 
	  public boolean isWifiSectionDisplayed() throws InterruptedException {
		  TestUtil.scrollToPosition(driver, 0.40);
		  TestUtil.scrollToElementIntoViewJs(driver, wifiSection);
		  return driver.findElement(wifiSection).isDisplayed();
	     
	    }

	   
	    public boolean hasWifiCards() {
	        try {
	            List<WebElement> cards = driver.findElements(wifiCards);
	            return cards.size() > 0;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	 
	 public boolean isOccupancySectionDisplayed() {
		 TestUtil.scrollToElementJs(driver, occupancySection);
	      
	        return driver.findElement(occupancySection).isDisplayed();
	    }
	    public boolean hasOccupancyCards() {
	        try {
	            List<WebElement> cards = driver.findElements(occupancyCards);
	            return cards.size() > 0;
	        } catch (Exception e) {
	            return false;
	        }
	    }
	 
	 public boolean verifyNearbyPgLinks() {
		    boolean allLinksWorking = true;

		    List<WebElement> pgLinks = driver.findElements(nearbyPgLinks);

		    for (WebElement link : pgLinks) {
		        try {
		            String href = link.getAttribute("href");   
		            if (!link.isDisplayed()) {
		                allLinksWorking = false;
		                continue;
		            }

		            link.click();  
		        	TestUtil.waitForPageToLoad(driver);
		            String currentUrl = driver.getCurrentUrl();
		            if (!currentUrl.contains(href)) {
		                allLinksWorking = false;
		            }
		            
		            TestUtil.navigateBrowser("back", driver);
		            TestUtil.navigateBrowser("back", driver);
		        	TestUtil.waitForPageToLoad(driver);

		        } catch (Exception e) {
		            allLinksWorking = false; 
		        }
		    }

		    return allLinksWorking;
		}

	    


    // to  Check if all cards have text and CTA
    public void verifyCardsHaveTextAndCTA() throws InterruptedException {
    	TestUtil.scrollToPosition(driver, 0.60);
        List<WebElement> cards = getSimilarPGCards();
        for (WebElement card : cards) {
          
            if (card.getText().trim().isEmpty()) {
                System.out.println("Card missing text!");
            }

            List<WebElement> ctas = card.findElements(By.xpath("//a[@class='pg-detail__action--btn btn-pink medium'][normalize-space()='View Phone No.']"));
            if (ctas.isEmpty()) {
                System.out.println("Card missing CTA!");
            }
        }
    }

    public void clickFirstCardCTA() {
        List<WebElement> cards = getSimilarPGCards();
        if (!cards.isEmpty()) {
            WebElement firstCTA = cards.get(0).findElement(By.xpath("//a[@class='pg-detail__action--btn btn-pink medium'][normalize-space()='View Phone No.']"));
            firstCTA.click();
        } else {
            System.out.println("No cards found!");
        }
    }
    
    
    public void verifyCardsHaveTextAndCTAMorePg() throws InterruptedException {
    	TestUtil.scrollToPosition(driver, 0.60);
        List<WebElement> cards = getMorePgBySellerCards();
        for (WebElement card : cards) {
          
            if (card.getText().trim().isEmpty()) {
                System.out.println("Card missing text!");
            }

            List<WebElement> ctas = card.findElements(By.xpath("//a[@class='pg-detail__action--btn btn-pink medium'][normalize-space()='View Phone No.']"));
            if (ctas.isEmpty()) {
                System.out.println("Card missing CTA!");
            }
        }
    }

    public void clickFirstCardCTAMorePg() {
        List<WebElement> cards = getMorePgBySellerCards();
        if (!cards.isEmpty()) {
            WebElement firstCTA = cards.get(0).findElement(By.xpath("//a[@class='pg-detail__action--btn btn-pink medium'][normalize-space()='View Phone No.']"));
            firstCTA.click();
        } else {
            System.out.println("No cards found!");
        }
    }
	public void scrollToSimilarSection() {
        WebElement section = driver.findElement(similarSection);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", section);
    }

    public boolean isRightArrowVisible() {
        return !driver.findElements(rightArrow).isEmpty();
    }

    public boolean isLeftArrowVisible() {
        return !driver.findElements(leftArrow).isEmpty();
    }

    public void clickRightArrow() {
    	TestUtil.scrollToElementJs(driver, rightArrow);
        if (isRightArrowVisible()) driver.findElement(rightArrow).click();
    }

    public void clickLeftArrow() {
        if (isLeftArrowVisible()) driver.findElement(leftArrow).click();
    }


    public void clickFirstPGCard() throws InterruptedException {
        if (!getSimilarPGCards().isEmpty()) {
        	
            getSimilarPGCards().get(0).click();
            TabSwitch.tabswitchchild();
        }
    }
	
    
    public boolean isMorePgBySellerSectionDisplayed() {
    	try {
			TestUtil.scrollToPosition(driver, 0.80);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	TestUtil.scrollToElementIntoViewJs(driver, morePgSectionTitle);
        return driver.findElement(morePgSectionTitle).isDisplayed();
    }

    public String getSectionTitleMorePgBySeller() {
        return driver.findElement(morePgBySellerSection).getText().trim();
    }
    

    public List<WebElement> getMorePgBySellerCards() {
    	try {
			TestUtil.scrollToPosition(driver, 0.85);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	TestUtil.scrollToElementIntoViewJs(driver, morePgSimilarCards);
    	//TestUtil.scrollToElementJs(driver, morePgSimilarCards);
        return driver.findElements(morePgSimilarCards);
    }
    
    
    public boolean isRightArrowVisibleMorePg() {
        return !driver.findElements(morePgRightArrow).isEmpty();
    }

    public boolean isLeftArrowVisibleMorePg() {
        return !driver.findElements(morePgLeftArrow).isEmpty();
    }

    public void clickRightArrowMorePg() {
    	TestUtil.scrollToElementJs(driver, morePgRightArrow);
        if (isRightArrowVisibleMorePg()) driver.findElement(morePgRightArrow).click();
    }

    public void clickLeftArrowMorePg() {
        if (isLeftArrowVisibleMorePg()) driver.findElement(morePgLeftArrow).click();
    }
    
	public boolean isSimilarSectionDisplayed() {
		try {
			TestUtil.scrollToPosition(driver, 0.75);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return driver.findElement(similarSection).isDisplayed();
    }

    public String getSectionTitle() {
        return driver.findElement(sectionTitle).getText().trim();
    }

    public List<WebElement> getSimilarPGCards() {
        return driver.findElements(similarCards);
    }
	
	 public boolean isExploreSectionDisplayed() {
		 try {
			TestUtil.scrollToPosition(driver, 0.55);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 TestUtil.scrollToElement(driver, exploreSection);
	        return driver.findElement(exploreSection).isDisplayed();
	    }

	    public boolean isContactOwnerButtonDisplayed() {
	        return driver.findElement(contactOwnerBtn).isDisplayed();
	    }

	    public int getCategoryTabsCount() {
	        return driver.findElements(categoryTabs).size();
	    }
	    
	  public boolean isHouseRulesSectionDisplayed() {
	        return driver.findElement(houseRulesSection).isDisplayed();
	    }

	    public List<WebElement> getRuleItems() {
	        return driver.findElements(ruleItems);
	    }

	    public boolean hasValidRulesData() {
	        List<WebElement> items = getRuleItems();

	        for (WebElement item : items) {

	            boolean hasLabel = !item.findElements(ruleLabel).isEmpty()
	                    && !item.findElements(ruleLabel).get(0).getText().trim().isEmpty();

	            boolean hasTextValue = !item.findElements(ruleTextValue).isEmpty();

	            boolean hasYesNoIndicator = !item.findElements(ruleYesNoIcon).isEmpty();

	            if (!(hasLabel && (hasTextValue || hasYesNoIndicator))) {
	                return false;
	            }
	        }
	        return true;
	    }
	
	    
	    public boolean isOtherChargesSectionDisplayed() {
			   TestUtil.scrollToElement(driver, otherChargesSection);
		        return driver.findElement(otherChargesSection).isDisplayed();
		    }

	   

	    public List<WebElement> getChargeItems() {
	        return driver.findElements(chargeItems);
	    }

	    public boolean hasChargeLabelAndAmount() {
	        List<WebElement> items = getChargeItems();

	        for (WebElement item : items) {
	            List<WebElement> labels = item.findElements(chargeLabel);

	            if (!labels.isEmpty()
	                    && !labels.get(0).getText().trim().isEmpty()
	                    ) {
	                return true;
	            }
	        }
	        return false;
	    }
	
	  public boolean isFoodSectionDisplayed() {
		  TestUtil.scrollToElement(driver, foodSection);
	        return driver.findElement(foodSection).isDisplayed();
	    }

	    public List<WebElement> getFoodItems() {
	        return driver.findElements(foodItems);
	    }

	    public boolean hasFoodItemData() {
	        List<WebElement> items = getFoodItems();

	        for (WebElement item : items) {
	            List<WebElement> labels = item.findElements(foodItemLabels);
	            if (!labels.isEmpty() && !labels.get(0).getText().trim().isEmpty()) {
	                return true;
	            }
	        }
	        return false;
	    }
	   public boolean isAmenitiesSectionDisplayed() {
		   TestUtil.scrollToElementJs(driver, commonAmenitiesPDP);
	        return driver.findElement(commonAmenitiesPDP).isDisplayed();
	    }

	    public List<WebElement> getAmenityItems() {
	        return driver.findElements(amenityItems);
	    }

	    public boolean hasAmenityData() {
	        List<WebElement> items = getAmenityItems();

	        for (WebElement item : items) {
	            List<WebElement> labels = item.findElements(amenityLabels);
	            if (!labels.isEmpty() && !labels.get(0).getText().trim().isEmpty()) {
	                return true;
	            }
	        }
	        return false;
	    }
	    

	public void clickContactCTAOccupancy() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.20);
		

		List<WebElement> contactButtons = driver.findElements(contactCTAOccupancy);

		if (!contactButtons.isEmpty()) {
			contactButtons.get(0).click();
		} else {
			System.out.println("No Contact/Phone buttons found");
		}
	}
	
	
	
	public boolean popularPgContainer() throws InterruptedException {
		
		TestUtil.scrollToPosition(driver, 0.25);
		TestUtil.scrollToElement(driver, popularPgCard);
		
	    List<WebElement> cards = driver.findElements(popularPgCard);

	    if (cards.size() > 0) {
	        return true;
	    }
	    return false;
	}
	
		public boolean homeAwaySection() {

			TestUtil.scrollToElement(driver, section);

			List<WebElement> sections = driver.findElements(section);


			return sections.size() > 0;
		}
	
		
		public boolean featuredPGsection() throws InterruptedException {
			TestUtil.scrollToPosition(driver, 0.32);
			TestUtil.scrollToElement(driver, contactfeaturedPGsection);

			List<WebElement> sections = driver.findElements(contactfeaturedPGsection);


			return sections.size() > 0;
		}
		
		public void clickContactCTAfeaturedPGsection() {

			TestUtil.scrollToElement(driver, contactfeaturedPGsection);

			List<WebElement>  contactButtons = driver.findElements(contactfeaturedPGsection);

			contactButtons.get(0).click();
			
		}
		
	public void clickContactButtonInNeighbourhoodSection() {
	  TestUtil.scrollToElement(driver, contactCTAExploreNeighbourhood);
		driver.findElement(contactCTAExploreNeighbourhood).click();

	}
	
	public void mapLandmark() {
		 TestUtil.scrollToElement(driver, contactCTAExploreNeighbourhood);
		clickLink(mapLandmark);
		
		verifyMapboxZoomAndFullscreen(mapContainer, mapZoomIn, mapZoomOut,
				mapFullScreen, mapExitFullScreen);
	}
	
	public boolean mmverifyMapboxZoomAndFullscreenPDP () {
	return verifyMapboxZoomAndFullscreen(mapContainer, mapZoomIn, mapZoomOut,
			mapFullScreen, mapExitFullScreen);

	}
	
	public void studentFriendly() throws InterruptedException {
		Thread.sleep(500);
		clickLink(studentFriendly);
	}
	
	public void pgForGirls() throws InterruptedException {
		Thread.sleep(500);
		clickLink(pgForGirls);
	}
	public void hostelForGirls() throws InterruptedException {
		Thread.sleep(500);
		clickLink(hostelForGirls);
	}
	public void pgForBoys() throws InterruptedException {
		Thread.sleep(500);
		clickLink(pgForBoys);
	}
	
	public void wifiIncluded() throws InterruptedException {
		Thread.sleep(500);
		clickLink(wifiIncluded);
	}
	public void mealsIncluded() throws InterruptedException {
		Thread.sleep(500);
		clickLink(mealsIncluded);
	}

	public void budgetFriendly() throws InterruptedException {
		Thread.sleep(500);
		clickLink(budgetFriendly);
	}

	public void forStudent() throws InterruptedException {
		Thread.sleep(500);
		clickLink(forStudent);
	}

	public void singleRooms() throws InterruptedException {
		Thread.sleep(500);
		clickLink(singleRooms);
	}

	public void forProfessionals() throws InterruptedException {
		Thread.sleep(500);
		clickLink(forProfessionals);
	}
	
	public void viewPhoneNoPdpBelowCard() {

		driver.findElement(viewPhoneNoPdpBelowCard).click();

	}

	public void contactCTABelowCardtRHS() {
		driver.findElement(contactCTABelowCard).click();

	}
	public boolean verifyReadMoreForNthCard(int num) {
		return verifyReadMoreReadLessFunctionality(srpCardDynamic(num));
	}

	public boolean verifyMapOnSrpCard(int num) {
		return verifyViewMapToggle(srpCardViewMapDynamic(num), num);
	}

	public String getpropertyIDPDP() {
		return driver.findElement(propertyID).getText();
	}

	public String getpricePDP() {
		return driver.findElement(pricePDP).getText();
	}

	public String getpgNamePDP() {
		return driver.findElement(pgNamePDP).getText();
	}

	public void openSrpCard(int num) {
		TestUtil.scrollToElementIntoViewJs(driver, srpCardDynamic(num));
		driver.findElement(srpCardDynamic(num)).click();
	}

	public void clickViewPhoneNoPdp() {
		driver.findElement(viewPhoneNoPdp).click();
	}
	
	public void clickImagePdp() {
		TestUtil.scrollToElementIntoViewJs(driver, image);
	
		driver.findElement(image).click();
	}

	public void contactLHS() {

		driver.findElement(contactLHS).click();

	}

	public void contactRHS() {
		driver.findElement(contactRHS).click();

	}

	public void closeContactIcon() {

		driver.findElement(closeContactIcon).click();

	}

	public void imageGalleryCloseIcon() {

		driver.findElement(imageGalleryCloseIcon).click();

	}
	
	public void clearGenderTitle() {
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(clearGenderTitle).click();
	}

	public boolean verifyMapboxZoomAndFullscreen(int num) {
		return verifyMapboxZoomAndFullscreen(srpCardViewMapDynamic(num), num, mapContainer, mapZoomIn, mapZoomOut,
				mapFullScreen, mapExitFullScreen);
	}

	public boolean verifyMapboxZoomAndFullscreen(By cardLocator, int num, By mapContainer, By zoomInButton,
			By zoomOutButton, By fullscreenButton, By fullscreenButtonExit) {
		try {

			TestUtil.scrollToElement(driver, cardLocator);

			// open to View on Map
			WebElement viewMapBtn = driver.findElement(srpCardViewMapDynamic(num));
			viewMapBtn.click();
			Thread.sleep(3000);
			WebElement map = driver.findElement(mapContainer);

			// check map is present
			if (!map.isDisplayed()) {
				System.out.println("Map is not visible");
				return false;
			}

			// verify zoom in
			By mapScale = By.cssSelector(".mapboxgl-ctrl-scale");

			String scaleBefore = driver.findElement(mapScale).getText();
			// System.out.println("Scale before zoom: " + scaleBefore);

			// Zoom In
			driver.findElement(zoomInButton).click();
			Thread.sleep(800);
			String scaleAfterZoomIn = driver.findElement(mapScale).getText();
			// System.out.println("Scale after zoom in: " + scaleAfterZoomIn);

			if (scaleBefore.equals(scaleAfterZoomIn)) {
				// System.out.println("Zoom In did not change the map scale");
				return false;
			}

			// verify Zoom Out
			driver.findElement(zoomOutButton).click();
			Thread.sleep(800);
			String scaleAfterZoomOut = driver.findElement(mapScale).getText();
			// System.out.println("Scale after zoom out: " + scaleAfterZoomOut);

			if (!scaleAfterZoomOut.equals(scaleBefore)) {
				System.out.println("Zoom Out did not revert the map scale");
				return false;
			}

			System.out.println("Mapbox zoom functionality verified successfully");

			// verify full screen
			WebElement canvas = driver.findElement(By.cssSelector("canvas[aria-label='Map']"));
			int widthBefore = canvas.getSize().getWidth();
			int heightBefore = canvas.getSize().getHeight();
			// System.out.println("Canvas size before fullscreen: " + widthBefore + "x" +
			// heightBefore);

			// Enter full screen
			driver.findElement(fullscreenButton).click();
			Thread.sleep(1000); // wait for animation

			canvas = driver.findElement(By.cssSelector("canvas[aria-label='Map']"));
			int widthAfterFS = canvas.getSize().getWidth();
			int heightAfterFS = canvas.getSize().getHeight();
			// System.out.println("Canvas size after fullscreen: " + widthAfterFS + "x" +
			// heightAfterFS);

			if (widthAfterFS <= widthBefore || heightAfterFS <= heightBefore) {
				System.out.println("Fullscreen did not expand the map");
				return false;
			}

			// Exit full screen (
			driver.findElement(fullscreenButtonExit).click();
			Thread.sleep(1000);

			canvas = driver.findElement(By.cssSelector("canvas[aria-label='Map']"));
			int widthAfterExit = canvas.getSize().getWidth();
			int heightAfterExit = canvas.getSize().getHeight();
			// System.out.println("Canvas size after exiting fullscreen: " + widthAfterExit
			// + "x" + heightAfterExit);

			// System.out.println("Mapbox fullscreen functionality verified successfully");
			return true;

		} catch (Exception e) {
			System.out.println("Failed to verify Mapbox zoom/fullscreen functionality: " + e.getMessage());
			return false;
		}
	}
	
	public boolean verifyMapboxZoomAndFullscreen( By mapContainer, By zoomInButton,
			By zoomOutButton, By fullscreenButton, By fullscreenButtonExit) {
		try {
			Thread.sleep(2000);
			WebElement map = driver.findElement(mapContainer);

			// check map is present
			if (!map.isDisplayed()) {
				System.out.println("Map is not visible");
				return false;
			}

			// verify zoom in
			By mapScale = By.cssSelector(".mapboxgl-ctrl-scale");

			String scaleBefore = driver.findElement(mapScale).getText();
			// System.out.println("Scale before zoom: " + scaleBefore);

			// Zoom In
			driver.findElement(zoomInButton).click();
			Thread.sleep(800);
			String scaleAfterZoomIn = driver.findElement(mapScale).getText();
			// System.out.println("Scale after zoom in: " + scaleAfterZoomIn);

			if (scaleBefore.equals(scaleAfterZoomIn)) {
				// System.out.println("Zoom In did not change the map scale");
				return false;
			}

			// verify Zoom Out
			driver.findElement(zoomOutButton).click();
			Thread.sleep(800);
			String scaleAfterZoomOut = driver.findElement(mapScale).getText();
			// System.out.println("Scale after zoom out: " + scaleAfterZoomOut);

			if (!scaleAfterZoomOut.equals(scaleBefore)) {
				System.out.println("Zoom Out did not revert the map scale");
				return false;
			}

			System.out.println("Mapbox zoom functionality verified successfully");

			// verify full screen
			WebElement canvas = driver.findElement(By.cssSelector("canvas[aria-label='Map']"));
			int widthBefore = canvas.getSize().getWidth();
			int heightBefore = canvas.getSize().getHeight();
			// System.out.println("Canvas size before fullscreen: " + widthBefore + "x" +
			// heightBefore);

			// Enter full screen
			driver.findElement(fullscreenButton).click();
			Thread.sleep(1000); // wait for animation

			canvas = driver.findElement(By.cssSelector("canvas[aria-label='Map']"));
			int widthAfterFS = canvas.getSize().getWidth();
			int heightAfterFS = canvas.getSize().getHeight();
			// System.out.println("Canvas size after fullscreen: " + widthAfterFS + "x" +
			// heightAfterFS);

			if (widthAfterFS <= widthBefore || heightAfterFS <= heightBefore) {
				System.out.println("Fullscreen did not expand the map");
				return false;
			}

			// Exit full screen (
			driver.findElement(fullscreenButtonExit).click();
			Thread.sleep(1000);

			canvas = driver.findElement(By.cssSelector("canvas[aria-label='Map']"));
			int widthAfterExit = canvas.getSize().getWidth();
			int heightAfterExit = canvas.getSize().getHeight();
			// System.out.println("Canvas size after exiting fullscreen: " + widthAfterExit
			// + "x" + heightAfterExit);

			// System.out.println("Mapbox fullscreen functionality verified successfully");
			return true;

		} catch (Exception e) {
			System.out.println("Failed to verify Mapbox zoom/fullscreen functionality: " + e.getMessage());
			return false;
		}
	}

	public boolean verifyViewMapToggle(By cardLocator, int num) {
	    try {
	        TestUtil.scrollToElementOffset(driver, cardLocator);

	        // Click View on Map
	        WebElement viewMapBtn = driver.findElement(srpCardViewMapDynamic(num));
	        viewMapBtn.click();

	        // Wait for map to open (~6s max)
	        boolean mapOpened = false;
	        for (int i = 0; i < 12; i++) {
	            List<WebElement> maps = driver.findElements(mapContainer);
	            if (!maps.isEmpty() && maps.get(0).getRect().getHeight() > 0) {
	                mapOpened = true;
	                break;
	            }
	            Thread.sleep(500);
	        }

	        if (!mapOpened) {
	            System.out.println("Map failed to open");
	            return false;
	        }
	        System.out.println("Map opened successfully");

	        // Click Close Map
	        viewMapBtn = driver.findElement(srpCardViewMapDynamic(num));
	        viewMapBtn.click();

	        // Wait for map to close ( for 6s max)
	        boolean mapClosed = false;
	        for (int i = 0; i < 12; i++) {
	            List<WebElement> maps = driver.findElements(mapContainer);
	            if (maps.isEmpty() || maps.get(0).getRect().getHeight() == 0) {
	                mapClosed = true;
	                break;
	            }
	            Thread.sleep(500);
	        }

	        if (!mapClosed) {
	            System.out.println("Map failed to close");
	            return false;
	        }
	        System.out.println("Map closed successfully");

	        return true;

	    } catch (Exception e) {
	        System.out.println("Failed to verify View on Map toggle: " + e.getMessage());
	        return false;
	    }
	}

	
	public boolean verifyReadMoreReadLessFunctionality(By cardLocator) {
		try {
			WebElement card = driver.findElement(cardLocator);

			WebElement description = card.findElement(By.xpath(".//div[contains(@class,'m-srp-card__description')]"));

			WebElement toggleButton = card.findElement(By.xpath(".//span[contains(@class,'js-toggle-read-more')]"));

			// to check initial stage
			boolean initiallyTruncated = description.getAttribute("class").contains("truncated");
			System.out.println("Initially truncated: " + initiallyTruncated);

			if (!initiallyTruncated) {
				System.out.println("Description is already expanded.");
			}

			// expanding text
			toggleButton.click();
			Thread.sleep(500);

			boolean expandedTruncated = description.getAttribute("class").contains("truncated");
			String buttonTextAfterExpand = toggleButton.getText();

			// Validating expanded text
			if (expandedTruncated || !buttonTextAfterExpand.equalsIgnoreCase("Read Less")) {
				System.out.println("Read More did not expand description.");
				return false;
			}

			// System.out.println("Description expanded successfully.");

			// collapsing Read Less
			toggleButton.click();
			Thread.sleep(500);

			boolean collapsedTruncated = description.getAttribute("class").contains("truncated");
			String buttonTextAfterCollapse = toggleButton.getText();

			// Validate collapsed text
			if (!collapsedTruncated || !buttonTextAfterCollapse.equalsIgnoreCase("Read More")) {
				System.out.println("Read Less did not collapse description.");
				return false;
			}

			// System.out.println("Description collapsed successfully.");
			return true;

		} catch (Exception e) {
			System.out.println("Failed to verify Read More / Read Less: " + e.getMessage());
			return false;
		}
	}

	public boolean verifyZoomFunctionality() {
		try {

			// initial size
			Dimension initialSize = driver.findElement(imageContainer).getSize();
			System.out.println("Initial width: " + initialSize.getWidth() + ", height: " + initialSize.getHeight());

			driver.findElement(zoomInButton).click();
			Thread.sleep(700);

			// capturing size after zoom in
			Dimension zoomedInSize = driver.findElement(imageContainer).getSize();
			System.out.println(
					"After Zoom In width: " + zoomedInSize.getWidth() + ", height: " + zoomedInSize.getHeight());

			// Validate Zoom In
			if (zoomedInSize.getWidth() <= initialSize.getWidth()
					|| zoomedInSize.getHeight() <= initialSize.getHeight()) {
				System.out.println("Zoom In is NOT working correctly");
				return false;
			} else {
				System.out.println("Zoom In is working correctly");
			}

			driver.findElement(zoomOutButton).click();
			Thread.sleep(700); // wait for animation

			// capturing size after zoom out
			Dimension zoomedOutSize = driver.findElement(imageContainer).getSize();
			System.out.println(
					"After Zoom Out width: " + zoomedOutSize.getWidth() + ", height: " + zoomedOutSize.getHeight());

			// Validate Zoom Out
			if (zoomedOutSize.getWidth() >= zoomedInSize.getWidth()
					|| zoomedOutSize.getHeight() >= zoomedInSize.getHeight()) {
				System.out.println("Zoom Out is NOT working correctly");
				return false;
			} else {
				System.out.println("Zoom Out is working correctly");
			}

			System.out.println("Zoom functionality verified successfully.");
			return true;

		} catch (Exception e) {
			System.out.println("Failed to verify zoom functionality: " + e.getMessage());
			return false;
		}
	}

	public void chooseGenderTypeSRP(String input) throws InterruptedException {
		input = input.toLowerCase();

		driver.findElement(genderTitle).click();
		Thread.sleep(2000);

		By genderLocator = null;

		if (input.equals("boy") || input.equals("boys")) {
			genderLocator = genderType("Boys"); // pass the exact text or value matching the page
		} else if (input.equals("girl") || input.equals("girls")) {
			genderLocator = genderType("Girls");
		} else if (input.equals("both") || input.equals("all")) {
			genderLocator = genderType("Coed");
		} else {
			throw new IllegalArgumentException("Invalid gender input: " + input);
		}

		if (genderLocator != null) {
			driver.findElement(genderLocator).click();
		}
	}

	public void chooseOccupancyTypeSRP(String Input) throws InterruptedException {

		driver.findElement(occupancyTitle).click();
		Thread.sleep(2000);
		driver.findElement(occupancyType(Input)).click();
	}

	public List<WebElement> getAllCardElements() {
		return driver.findElements(srpCard);
	}

	public List<Map<String, String>> extractAllCardssOld() {

	    List<WebElement> allCards = driver.findElements(srpCard);
	    int limit = Math.min(8, allCards.size());

	    List<Map<String, String>> allCardsData = new ArrayList<>(limit);

	    for (int i = 0; i < limit; i++) {

	        WebElement card = allCards.get(i);
	        Map<String, String> cardData = new HashMap<>(8);

	        // ---- Basic Info ----
	        cardData.put("PG Name", card.findElement(pgName).getText().trim());
	        cardData.put("Gender", card.findElement(pgGender).getText().trim());
	        cardData.put("Starting Price", card.findElement(pgPrice).getText().trim());

	        // ---- Property ID ----
	        WebElement contactBtn = card.findElement(contactButton);
	        String propId = contactBtn.getAttribute("id")
	                .replaceAll("contactBtn(\\d+)grade2", "$1");
	        cardData.put("Property Id", propId);

	        // ---- Room Types ----
	        List<WebElement> roomItems = card.findElements(pgRoomInfo);
	        StringBuilder rooms = new StringBuilder();

	        for (WebElement room : roomItems) {
	            List<WebElement> labels = room.findElements(pgRoomLabel);
	            List<WebElement> values = room.findElements(pgRoomValue);

	            if (labels.isEmpty() || values.isEmpty()) continue;

	            if (rooms.length() > 0) rooms.append(" | ");
	            rooms.append(labels.get(0).getText().trim())
	                 .append(":")
	                 .append(values.get(0).getText().trim());
	        }

	        cardData.put("Room Types", rooms.length() > 0 ? rooms.toString() : "NA");

	        // ---- Amenities + Photo ----
	        List<WebElement> images = card.findElements(pgCardImage);

	        StringBuilder amnts = new StringBuilder();
	        for (WebElement img : images) {
	            String text = img.getAttribute("textContent");
	            if (text != null && !text.trim().isEmpty()) {
	                if (amnts.length() > 0) amnts.append(" | ");
	                amnts.append(text.trim());
	            }
	        }
	        cardData.put("Amenities", amnts.length() > 0 ? amnts.toString() : "NA");

	        // ---- First Photo ----
	        if (!images.isEmpty()) {
	            WebElement img = images.get(0);
	            String src = img.getAttribute("src");
	            cardData.put("Photo URL", src != null ? src : img.getAttribute("data-src"));
	        } else {
	            cardData.put("Photo URL", "NA");
	        }

	        allCardsData.add(cardData);
	    }

	    // ================= PRINT DATA =================
		/*
		 * int cardNo = 1; for (Map<String, String> card : allCardsData) {
		 * System.out.println("Card #" + cardNo++); System.out.println("PG Name : " +
		 * card.get("PG Name")); System.out.println("Gender : " + card.get("Gender"));
		 * System.out.println("Starting Price : " + card.get("Starting Price"));
		 * System.out.println("Room Types : " + card.get("Room Types"));
		 * System.out.println("Amenities : " + card.get("Amenities"));
		 * System.out.println("Photo URL : " + card.get("Photo URL"));
		 * System.out.println("Property ID : " + card.get("Property Id"));
		 * System.out.println("----------------------------------"); }
		 */

	    return allCardsData;
	}

	
	public List<Map<String, String>> extractAllCardss() {

	    List<Map<String, String>> allCardsData = new ArrayList<>();

	    // Get initial count only
	    int totalCards = driver.findElements(srpCard).size();
	    int limit = Math.min(8, totalCards);

	    for (int i = 0; i < limit; i++) {

	        // 🔁 Re-fetch cards EVERY iteration
	        WebElement card = driver.findElements(srpCard).get(i);

	        Map<String, String> cardData = new HashMap<>(8);

	        // ---- Basic Info ----
	        cardData.put("PG Name", card.findElement(pgName).getText().trim());
	        cardData.put("Gender", card.findElement(pgGender).getText().trim());
	        cardData.put("Starting Price", card.findElement(pgPrice).getText().trim());

	        // ---- Property ID ----
	        WebElement contactBtn = card.findElement(contactButton);
	        String propId = contactBtn.getAttribute("id")
	                .replaceAll("contactBtn(\\d+)grade2", "$1");
	        cardData.put("Property Id", propId);

	        // ---- Room Types ----
	        List<WebElement> roomItems = card.findElements(pgRoomInfo);
	        StringBuilder rooms = new StringBuilder();

	        for (WebElement room : roomItems) {

	            List<WebElement> labels = room.findElements(pgRoomLabel);
	            List<WebElement> values = room.findElements(pgRoomValue);

	            if (labels.isEmpty() || values.isEmpty()) continue;

	            if (rooms.length() > 0) rooms.append(" | ");
	            rooms.append(labels.get(0).getText().trim())
	                 .append(":")
	                 .append(values.get(0).getText().trim());
	        }

	        cardData.put("Room Types", rooms.length() > 0 ? rooms.toString() : "NA");

	        // amenities 
	        List<WebElement> amenities = card.findElements(pgAmenities);
	        StringBuilder amnts = new StringBuilder();

	        for (WebElement amenity : amenities) {
	            String text = amenity.getAttribute("textContent").trim();
	            if (!text.isEmpty()) {
	                if (amnts.length() > 0) amnts.append(" | ");
	                amnts.append(text);
	            }
	        }

	        cardData.put("Amenities",
	                amnts.length() > 0 ? amnts.toString() : "NA");
	        
	      
	     // ---- Photos Only ----
	        List<WebElement> images = card.findElements(pgCardImage);

	        if (!images.isEmpty()) {
	            WebElement img = images.get(0);

	            String src = img.getAttribute("src");
	            if (src == null || src.trim().isEmpty()) {
	                src = img.getAttribute("data-src"); // lazy-loaded image
	            }

	            cardData.put("Photo URL", src != null ? src : "NA");
	        } else {
	            cardData.put("Photo URL", "NA");
	        }


	        allCardsData.add(cardData);
	    }

	    // ================= PRINT DATA =================
		
		  int cardNo = 1; for (Map<String, String> card : allCardsData) {
		  System.out.println("Card #" + cardNo++); System.out.println("PG Name : " +
		  card.get("PG Name")); System.out.println("Gender : " + card.get("Gender"));
		  System.out.println("Starting Price : " + card.get("Starting Price"));
		  System.out.println("Room Types : " + card.get("Room Types"));
		  System.out.println("Amenities : " + card.get("Amenities"));
		  System.out.println("Photo URL : " + card.get("Photo URL"));
		  System.out.println("Property ID : " + card.get("Property Id"));
		  System.out.println("----------------------------------"); }
		 
	    return allCardsData;
	}

	public boolean verifyGenderType(List<Map<String, String>> cards, String type) {

	    if (cards == null || cards.isEmpty()) {
	        return false;
	    }

	    String expected = type.toLowerCase();

	    for (int i = 0; i < cards.size(); i++) {

	        Map<String, String> card = cards.get(i);
	        String gender = card.get("Gender");

	        if (gender == null) {
				/*
				 * System.out.println("Card No" + (i + 1) + " PG Name: " + card.get("PG Name")
				 * + " has no gender info");
				 */
	            return false;
	        }

	        gender = gender.toLowerCase();
	        boolean match;

	        if (expected.equals("boy") || expected.equals("boys")) {
	            match = gender.contains("boys") || gender.contains("coed");

	        } else if (expected.equals("girl") || expected.equals("girls")) {
	            match = gender.contains("girls") || gender.contains("coed");

	        } else if (expected.equals("both") || expected.equals("all")) {
	            match = gender.contains("boys") || gender.contains("girls") || gender.contains("coed");

	        } else {
	            System.out.println("❌ Invalid gender filter: " + type);
	            return false;
	        }

	        if (!match) {
				/*
				 * System.out.println("Card No" + (i + 1) + " PG Name: " + card.get("PG Name") +
				 * " | Gender: " + card.get("Gender") + " | Expected: " + type);
				 */
	            return false; // fail fast
	        }

	        /*System.out.println("Card No" + (i + 1) +
	                " PG Name: " + card.get("PG Name") +
	                " | Gender: " + card.get("Gender"));*/
	    }

	    return true;
	}


	public boolean verifyRoomType(List<Map<String, String>> cards, String type) {
	    boolean allMatch = true;
	    String checkType = type.toLowerCase();

	    for (int i = 0; i < cards.size(); i++) {
	        Map<String, String> card = cards.get(i);
	        String roomTypes = card.get("Room Types");
	        if (roomTypes == null || roomTypes.isEmpty()) {
	           // System.out.println("Card #" + (i + 1) + " PG Name: " + card.get("PG Name") + " has no room info");
	            allMatch = false;
	            continue;
	        }

	        String roomLower = roomTypes.toLowerCase();
	        boolean match;

	        if (checkType.equals("other") || checkType.equals("others")) {
	            match = true; 
	        } else if (checkType.equals("double")) {
	            match = roomLower.contains("double") || roomLower.contains("twin");
	        } else {
	            match = roomLower.contains(checkType);
	        }

	        if (match) {
	           // System.out.println("Card #" + (i + 1) + " PG Name: " + card.get("PG Name"));
	        } else {
	            //System.out.println("Card #" + (i + 1) + " PG Name: " + card.get("PG Name") + " does NOT have " + type + " room type");
	            allMatch = false;
	        }
	    }

	    return allMatch;
	}

	public boolean verifyAmenities(List<Map<String, String>> cards, String type) {
		boolean allMatch = true;
		String amenityToCheck = type.toLowerCase().trim();

		for (int i = 0; i < cards.size(); i++) {
			Map<String, String> card = cards.get(i);
			String amenities = card.get("Amenities");

			boolean match = false;

			if (amenities != null && !amenities.equalsIgnoreCase("NA")) {
				// Split amenities and normalize
				String[] cardAmenities = amenities.split("\\|");
				for (String a : cardAmenities) {
					a = a.toLowerCase().trim();
					if (a.contains(amenityToCheck)) {
						match = true;
						break;
					}
				}
			}

			if (match) {
				System.out.println(
						"Card #" + (i + 1) + " PG Name: " + card.get("PG Name") + " contains amenity: " + type);
			} else {
				System.out.println(
						"Card #" + (i + 1) + " PG Name: " + card.get("PG Name") + " does NOT contain amenity: " + type);
				allMatch = false;
			}
		}

		return allMatch;
	}

	public void searchOnSRP(String City) throws InterruptedException {

		driver.findElement(By.xpath("//div[@class='crossIcon']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='refine_keyword']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='refine_keyword']")).sendKeys(City);

		Thread.sleep(2000);
		List<WebElement> allSuggestions = driver.findElements(By.cssSelector("#keyword_suggest div"));

		for (WebElement option : allSuggestions) {
			String text = option.getText().trim();
			if (text.isEmpty() || text.equalsIgnoreCase("Locations") || text.equalsIgnoreCase("Landmark")) {
				continue;
			}

			System.out.println(text); // print all suggestions

			// Click if exact match or contains the value

			if (text.equalsIgnoreCase(City) || text.toLowerCase().equalsIgnoreCase(City.toLowerCase())) {
				option.click();
				System.out.println("done click" +text  +option );
				break;
			}

		}
	}

	public void clickPGCardByNumber(int cardNumber) {
		try {
			// Find all PG listing cards on the page
			List<WebElement> allCards = driver.findElements(srpCard);

			if (cardNumber <= 0 || cardNumber > allCards.size()) {
				System.out.println("Invalid card number: " + cardNumber);
				return;
			}

			WebElement cardToClick = allCards.get(cardNumber - 1); // 0-based index

			// Scroll the card into view
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
					cardToClick);

			// Click the first image of the card
			WebElement firstImage = cardToClick.findElement(photoGalleryImage);
			firstImage.click();

		} catch (Exception e) {
			System.out.println("Failed to click card number " + cardNumber + ": " + e.getMessage());
		}
	}

	public void clickPhotoGalleryContactNowCTA() {

		WebElement frame = driver.findElement(photoGalleryIframe);
		driver.switchTo().frame(frame);
		driver.findElement(photoGalleryContactNowCTA).click();

	}

	public void swicthToPhotoGalleryIframe() throws InterruptedException {
		Thread.sleep(2000);
		TestUtil.switchToFrame(driver, photoGalleryIframe);

	}

	public void enterContactUsernamePhotoGallery() throws InterruptedException {
		driver.findElement(contactUsername).sendKeys("PhotoGallery");

	}

	public boolean verifyImageCarouselForwardBackward(List<WebElement> cards, int size) {
		boolean allCardsWorking = true;

		for (int i = 0; i < size; i++) {
			WebElement card = cards.get(i);

			try {
				WebElement firstImage = card.findElement(By.xpath(".//div[contains(@class,'swiper-slide')][1]//img"));
				String firstSrc = firstImage.getAttribute("src");

				WebElement nextButton = card.findElement(By.xpath(".//a[contains(@class,'m-photo__next')]"));
				WebElement prevButton = card.findElement(By.xpath(".//a[contains(@class,'m-photo__prev')]"));

				boolean forwardChanged = false;
				boolean backwardChanged = false;

				// Forward scroll
				if (nextButton.isDisplayed() && nextButton.isEnabled()) {
					nextButton.click();
					Thread.sleep(1000);

					WebElement newImage = card
							.findElement(By.xpath(".//div[contains(@class,'swiper-slide-active')]//img"));
					String newSrc = newImage.getAttribute("src");

					if (!firstSrc.equals(newSrc))
						forwardChanged = true;
				}

				// Backward scroll
				if (prevButton.isDisplayed() && prevButton.isEnabled()) {
					prevButton.click();
					Thread.sleep(1000);

					WebElement backImage = card
							.findElement(By.xpath(".//div[contains(@class,'swiper-slide-active')]//img"));
					String backSrc = backImage.getAttribute("src");

					if (firstSrc.equals(backSrc))
						backwardChanged = true;
				}

				if (forwardChanged && backwardChanged) {
					System.out.println("Card #" + (i + 1) + " PG Name: " + card
							.findElement(By.xpath(".//span[contains(@class,'m-srp-card__title__name')]")).getText()
							+ " forward and backward scroll work");
				} else {
					System.out.println("Card #" + (i + 1) + " PG Name: " + card
							.findElement(By.xpath(".//span[contains(@class,'m-srp-card__title__name')]")).getText()
							+ " forward/backward scroll FAILED");
					allCardsWorking = false;
				}

			} catch (Exception e) {
				System.out.println("Card #" + (i + 1) + " PG Name: "
						+ card.findElement(By.xpath(".//span[contains(@class,'m-srp-card__title__name')]")).getText()
						+ " carousel scroll verification failed: " + e.getMessage());
				allCardsWorking = false;
			}
		}

		return allCardsWorking;
	}

	public boolean verifyCarouselImagesPhotoPopupPDP() {
	return  verifyCarouselImages(photoGalleryImageInPopup,photoGalleryImageNextButton,photoGalleryImagePrevButton);
	}
	
	public boolean verifyCarouselImagesPDP() {
		return  verifyCarouselImages(image,imageNxt,imagePrv);
		}
	
	public boolean verifyCarouselImages(By ImageLocator, By NextBtnLocator ,By PrevBtnLocator) {
	    try {
	        List<WebElement> images = driver.findElements(ImageLocator);
	        int imageCount = images.size();
	        System.out.println("Total images in carousel: " + imageCount);

	        if (imageCount < 2) {
	            System.out.println("Single image carousel is valid.");
	            return true;
	        }

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        int swipeCount = Math.min(2, imageCount - 1);

	        // -------- Forward navigation --------
	        List<WebElement> nextBtns = driver.findElements(NextBtnLocator);
	        if (nextBtns.isEmpty()) {
	            System.out.println("Next button not available");
	        } else {
	            WebElement nextBtn = nextBtns.get(0);
	            for (int i = 0; i < swipeCount; i++) {
	                js.executeScript("arguments[0].click();", nextBtn);
	                Thread.sleep(500);
	            }
	        }

	        // -------- Backward navigation --------
	        List<WebElement> prevBtns = driver.findElements(PrevBtnLocator);
	        if (prevBtns.isEmpty()) {
	            System.out.println("Prev button not available");
	        } else {
	            WebElement prevBtn = prevBtns.get(0);
	            for (int i = 0; i < swipeCount; i++) {
	                js.executeScript("arguments[0].click();", prevBtn);
	                Thread.sleep(500);
	            }
	        }

	        return true;

	    } catch (Exception e) {
	        System.out.println("Failed to verify carousel arrows: " + e.getMessage());
	        return false;
	    }
	}


	public Integer getSrpPgCount() {

		return Integer.parseInt(getsrpText().replaceAll("\\D+", ""));

	}

	public String getsrpText() {

		return driver.findElement(srpText).getText();

	}

	public void moveToPgTab() {

		driver.findElement(pgTab).click();
	}

	public void clickLogo() {
		driver.findElement(logo).click();
	}

	public void clickOccupancyType() throws InterruptedException {
		Thread.sleep(2000);
		clickLink(occupancyType);
	}

	public void clickConatctCTAPopularPg() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.50);
		Thread.sleep(1000);

		TestUtil.scrollToElement(driver, conatctCTAPopularPg);

		driver.findElement(conatctCTAPopularPg).click();

	}

	public void clickContactOwnerFP() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.40);
		Thread.sleep(1000);

		TestUtil.scrollToElement(driver, contactOwnerFP);

		driver.findElement(contactOwnerFP).click();

	}

	public void clickContactCTAPgWifi() throws InterruptedException {
		TestUtil.scrollToPosition(driver, 0.70);
		Thread.sleep(1000);
		// TestUtil.scrollToElementJs(driver, budget);
		TestUtil.scrollToElementJs(driver, contactCTAPgWifi);

		driver.findElement(contactCTAPgWifi).click();

	}

	public void swicthToContactIframe() throws InterruptedException {
		Thread.sleep(2000);
		TestUtil.switchToFrame(driver, contactIframe);

	}

	public String getContactUsername() {

		System.out.println("TEXT : " + driver.findElement(contactUsername).getAttribute("value"));
		return driver.findElement(contactUsername).getAttribute("value");
	}

	public void enterContactUsername() throws InterruptedException {
		driver.findElement(contactUsername).sendKeys("contact form");

	}

	public void chooseMinBudget(String min) {
		driver.findElement(budget).click();

		driver.findElement(budgetMin).sendKeys(min);

		driver.findElement(tagLineHomePage).click();

	}

	public void chooseMaxBudget(String max) {

		driver.findElement(budget).click();

		driver.findElement(budgetMax).sendKeys(max);
		driver.findElement(tagLineHomePage).click();

	}

	public void chooseMinBudgetSrp(String min) {
		driver.findElement(budgetSrp).click();

		driver.findElement(minBudgetSrp).sendKeys(min);
		driver.findElement(budgetDone).click();
		// driver.findElement(tagLineHomePage).click();

	}

	public void chooseMaxBudgetSrp(String max) {

		driver.findElement(budgetSrp).click();

		driver.findElement(maxBudgetSrp).sendKeys(max);
		driver.findElement(budgetDone).click();

	}

	public void chooseAmmentiesSrp(String amn) {

		driver.findElement(ammenitiesSrp).click();

		driver.findElement(ammenities(amn)).click();

	}

	public String tagLineHomePage() {

		String tagLineText = driver.findElement(tagLineHomePage).getText();
		return tagLineText;
	}

	private void clickLink(By locator) {
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElementJs(driver, locator);
		driver.findElement(locator).click();
	}

	public void openLinkByCity(String cityName) {
		String url = "https://www.magicbricks.com/property-for-sale-rent-in-" + cityName + "/pg-hostels-" + cityName;
		driver.get(url);
	}

	public void clickSlideImage() {

		clickLink(slideImage);
	}

	

	public boolean verifyOccupanyPDP() {

		return verifyScrollToSection(occupanyPDP, occupanySectionPDP);
	}

	public boolean verifyCommonAmenitiesPDP() {

		return verifyScrollToSection(commonAmenitiesPDP, commonAmenitiesSectionPDP);
	}

	public boolean verifyScrollToSection(By clickLocator, By sectionLocator) {
		try {

			driver.findElement(clickLocator).click();
			WebElement section = driver.findElement(sectionLocator);
			Thread.sleep(500);

			// Check if section is actually visible in viewport
			Boolean isVisible = (Boolean) ((JavascriptExecutor) driver)
					.executeScript("var elem = arguments[0], " + "    box = elem.getBoundingClientRect(), "
							+ "    cx = box.left + box.width / 2, " + "    cy = box.top + box.height / 2, "
							+ "    e = document.elementFromPoint(cx, cy); " + "for (; e; e = e.parentElement) { "
							+ "    if (e === elem) return true; " + "} " + "return false;", section);

			if (isVisible) {
				System.out.println("Scroll validation successful: Section is visible");
				return true;
			} else {
				System.out.println("Scroll failed: Section not visible in viewport");
				return false;
			}

		} catch (Exception e) {
			System.out.println("Scroll validation failed: " + e.getMessage());
			return false;
		}
	}

	public void chooseGender(String gender) throws InterruptedException {

		if (gender.equalsIgnoreCase("boy") || gender.equalsIgnoreCase("boys") || gender.equalsIgnoreCase("male")) {
			driver.findElement(gender("Male")).click();
		}

		else {
			driver.findElement(gender("Female")).click();
		}

	}

	public void chooseLookingFor(String input) {

		if (input.equalsIgnoreCase("pg")) {
			driver.findElement(lookingFor("1")).click();
		}

		else {
			driver.findElement(lookingFor("2")).click();
		}

	}

	public void chooseRoomType(String input) {

		// 16011 for single , 16014 for double , 16015 for triple

		if (input.equalsIgnoreCase("single") || input.equalsIgnoreCase("one")) {
			driver.findElement(roomType("16011")).click();
		}

		else if (input.equalsIgnoreCase("double") || input.equalsIgnoreCase("two")) {
			driver.findElement(lookingFor("16014")).click();
		}

		else {
			driver.findElement(lookingFor("16015")).click();
		}

	}

	private By sortFilter	 = By.xpath("//span[text()='sort by']");
	private By sortAsc		 = By.id("sort2");
	private By sortDesc		 = By.id("sort3");
	private By cardPrice	 = By.xpath("//div[@class='m-srp-card__price']");
	private By moreFilter	 = By.id("refineMoreTitle");
	private By postedByAgent = By.xpath("//label[normalize-space()='Agent']");
	private By contactCta	 = By.xpath("//div[@class='m-srp-card__action__item']");
	private By verfiedPG	 = By.xpath("//label[normalize-space()='Verified PG']");
	private By rateYourPG	 = By.xpath("//span[@class='pg-rating-bnr__ltsec__link']");
	
	// pg review section
	private By reviewBox	 = By.xpath("//textarea[@id='writtenReview']");
	
	public void selectPostedByAgent() {
		driver.findElement(moreFilter).click();
		
		driver.findElement(postedByAgent).click();
		
	}
	
	public void selectVerfiedPG() {
		driver.findElement(moreFilter).click();
		driver.findElement(verfiedPG).click();
	}
	
	public void clickRateYourPG() {
	
		driver.findElement(rateYourPG).click();
		
	}
	
	public void enterReview() {
		
		driver.findElement(reviewBox).sendKeys("enter review");
		
	}
	
	public String getReview() {
		
		return driver.findElement(reviewBox).getAttribute("value");
		
	}
	
	public boolean srpVerfiedPG() {
	    List<WebElement> ctaList = driver.findElements(tag);

	    if (ctaList.isEmpty()) {
	       
	        return false;
	    }

	    for (WebElement cta : ctaList) {
	        String text = cta.getText().trim();
	        System.out.println("CTA text: " + text);

	        if (!text.equalsIgnoreCase("Partner Verified")) {
	            //System.out.println("CTA does not match 'Contact Agent'");
	            return false; 
	        }
	    }

	    return true;
	}
	
	public boolean contactCTA() {
	    List<WebElement> ctaList = driver.findElements(contactCta);

	    if (ctaList.isEmpty()) {
	       
	        return false;
	    }

	    for (WebElement cta : ctaList) {
	        String text = cta.getText().trim();
	        //System.out.println("CTA text: " + text);

	        if (!text.equalsIgnoreCase("Contact Agent")) {
	            //System.out.println("CTA does not match 'Contact Agent'");
	            return false; 
	        }
	    }

	    return true;
	}


	
	public List<WebElement> cardPrices() {
	    List<WebElement> prices = driver.findElements(cardPrice);
	    return prices;
	}

	
	public void sortAscSrp() throws InterruptedException {
		
		TestUtil.mouseHover(driver, sortFilter);
		driver.findElement(sortAsc).click();
		
	}
	
	public void sortDescSrp() throws InterruptedException {
		
		TestUtil.mouseHover(driver, sortFilter);
		driver.findElement(sortDesc).click();
		
	}
	
	public boolean isStartingPriceWithinRangePgSRP(
	        List<Map<String, String>> allCardsData,
	        String minRange,
	        String maxRange) {

	    final double min = TestUtil.priceInNumeric(minRange);
	    final double max = TestUtil.priceInNumeric(maxRange);

	    for (Map<String, String> card : allCardsData) {

	        String priceText = card.get("Starting Price");
	        if (priceText == null || priceText.isEmpty()) {
	           // System.out.println("Missing Starting Price | PG: " + card.get("PG Name"));
	            return false;
	        }

	        double price = TestUtil.priceInNumeric(priceText);

	        if (price < min || price > max) {
				/*
				 * System.out.println( "Price out of range | PG: " + card.get("PG Name") +
				 * " | Price: " + priceText + " | Numeric: " + price + " | Expected: " + min +
				 * " - " + max );
				 */
	            return false; 
	        }
	    }

	    return true; // all cards valid
	}


	// constructor
	public PgPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

}
