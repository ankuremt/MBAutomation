package MsitePages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import oldutils.JavaScriptExecutorUtils;
import pages.ldp.MbLdp;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class MobileLdp extends MbLdp {
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	private By viewAllLinkMoreDetail = By.xpath("//span[@class='mb-ldp__more-dtl--viewall']");
	private By openAppCTA= By.xpath("//a[normalize-space()='Open App']");
	private By contactCTAWhiteMobile=By.xpath("//a[contains(text(),'Get Phone No.')]");
	private By contactCTARedMobile=By.xpath("(//a[contains(text(),'Contact')])[1]");
	private By registerScreen=By.xpath("//div[@class='contact-continue-whatsapp__register-btn']");
	private By redCTABottom= By.xpath("//a[@class='mb-ldp__action--btn large btn-red']");
	private By whiteCTABottom=By.xpath("//a[contains(@class,'mb-ldp__action--btn large btn-white')]");
	private By toolsandtipSection=By.xpath("//div[contains(text(),'Tools to Help You Decide Better')]");
	private By aboutProject=By.xpath("//div[contains(@class,'ldp-m__abtProj__blocks--title')]");
	private By projectTitle=By.xpath("//h1[@class='pdp__name']");
	private By builderTitle=By.xpath("//span[normalize-space()='Builder']");
	private By localityTitle=By.xpath("//div[@id='localityDetailTabId']//div[@class='ldp-m__abtProj__blocks--right-arrow']");
	private By preelVideo=By.xpath("//img[@class='preels__card__img']");
	private By preelContactCTA=By.xpath("//div[@class='preeelvideo__cta preeelvideo__cta--prmry']");
	private By ViewAllPreel=By.xpath("//div[@class='preels__viewall__arrow']");
	private By openAppCTANeighborhood=By.xpath("//div[@class='ldp-m__prjmap__openappcta']");
	private By landmarkTitle=By.xpath("//div[@class='ldp-m__landmarks__title']");
	private By ammenitiesTitle=By.xpath("//div[@class='mb-ldp__section__title--text1'][normalize-space()='Amenities']");
	private By ammenitiesViewallLink=By.xpath("//span[@class='ldp-m__amenities__action--view-all']");
	private By ammenitiesItem=By.xpath("//span[@class='amenities__item__text']");
	private By ammenitiesContactCTA=By.xpath("//div[@class='mb-ldp__action mt24 amenities-cta']//a[@class='mb-ldp__action--btn large d-block btn-red']");
	private By projectHotspotcard=By.xpath("(//img[@class='ldp-m__prjhotspt__fig__img'])[1]");
	public By viewALlLinkMagichomes= By.xpath("//span[@class='ldp-m__prjhotspt__link']");
	public By compareProjects= By.xpath("//div[@class='mb-ldp-m__compare__cta']");
	public By contactbuliderCTA= By.xpath("//span[@class='mb-ldp__action--btn btn-gray medium']");
	public By otherProjectTitle= By.xpath("//div[contains(text(),'Other Properties in this Project and Nearby')]");
	public By otherProjectfirstproperty= By.xpath("//img[@class='ldp-m__mbProps__card--graphicImg img-lazy']");
	public By ownerProjectTitle= By.xpath("//div[contains(text(),'Owner Properties Available Only on MB')]");
	public By ownerProjectfirstproperty= By.xpath("(//div[contains(text(),'Owner Properties Available Only on MB')]/following::div[@class='ldp-m__mbProps__card--detail'])[1]");
	public By verifiedProjectTitle= By.xpath("//div[contains(text(),'Verified on Magicbricks')]")	;
	public By verifiedProjectfirstproperty= By.xpath("(//div[contains(text(),'Verified on Magicbricks')]/following::div[@class='ldp-m__mbProps__card--graphic'])[2]");
	public By similarPremiumPropertiesTitle= By.xpath("//div[contains(text(),'Premium Properties in Similar Projects')]");
	public By similarPremiumPropertiesfirstproperty= By.xpath("(//div[contains(text(),'Premium Properties in Similar Projects')]/following::div[@class='ldp-m__mbProps__card--graphic'])[2]");
	public By interirorExpoBanner= By.xpath("//div[@class='hiexpo-bnr__content']");
	public By PBLBBanner= By.xpath("//img[@class='pdp__hibnr--img pdp__hibnr--img--patabadlo customLazy']");
	public By emiCalculatorToolsSection= By.xpath("//div[normalize-space()='Home Loan Calculator']");
	public By preferedAgentsection= By.xpath("//div[@class='ldp-m__agent__card--content']");
	public By preferedAgentViewDetailLink= By.xpath("//span[@class='ldp-m__agent--actbtn lined-btn']");	
	public By preferedAgentViewPropertiesLink= By.xpath("//span[@class='ldp-m__agent--actbtn btn-red medium']");	
	
	
	
    public MobileLdp(WebDriver driver) {
        super(driver);
      
    }

    // ===============================
    // MOBILE LOCATOR OVERRIDES ONLY
    // ===============================

    
    @Override
    protected By getAppCTA() {
        return By.xpath("//div[contains(@class,'mb-getapp--action')]");
    }

    @Override
    protected By getSearchIcon() {
        return By.xpath("//div[@class='ldp-m__hero__icon search-icon']");
    }

    @Override
    protected By getStickyContactCTA() {
        return By.xpath("//button[contains(text(),'Contact')]");
    }

    @Override
    protected By getMoreDetailsCTA() {
        return By.xpath("//span[contains(text(),'View all details')]");
    }

    @Override
    protected By getShowMoreCTA() {
        return By.xpath("//span[contains(text(),'Show more')]");
    }


    @Override
    protected By getLandmarkViewMore() {
        return By.xpath("//span[contains(text(),'more')]");
    }

    @Override
    protected By getDisclaimerReadMore() {
        return By.xpath("//span[@class='footer-m-discmailer--text']");
    }

    @Override
    protected By getPlayStoreLink() {
        return By.xpath("//a[contains(@href,'play.google')]");
    }

    @Override
    protected By getSocialIcons() {
        return By.xpath(
            "//a[contains(@href,'facebook') or " +
            "contains(@href,'instagram') or " +
            "contains(@href,'twitter')]"
        );
    }

    @Override
    protected By getContactForm() {
        return By.xpath("//div[contains(@class,'contact-form')]");
    }

    @Override
    protected By getAmenitiesViewAll() {
        return By.xpath("//span[text()='View all Amenities']");
    }

    @Override
    protected By getAmenitiesContactCTA() {
        return By.xpath("//button[contains(text(),'Contact')]");
    }

    @Override
    protected By getContactFormHeading() {
        return By.xpath("//div[contains(@class,'contact-form')]");
    }
    
    @Override
    protected By getBackButton() {
        return By.xpath("//span[@class='ldp-m__hero__back']");
    }
    
 //-------------------------------------------Newly added ----------------------------
    
    @Override
    protected By homeLoanLinkMoredetails() {
        return By.xpath("(//a[normalize-space()='Grab best Home Loan Deal'])[1]");
    }
   
    @Override
    protected By readMoreInAboutSection() {
        return By.xpath("(//span[contains(@class,'ldp-m__description__readMore-text')])[1]");
    }

	public boolean isViewALLDetailsLinkFunctional()throws Exception
	{
		Thread.sleep(3000);
		scrollUtils.scrollUntilVisible(viewAllLinkMoreDetail);
		scrollUtils.scrollUntilVisible(viewAllLinkMoreDetail);
		 
		WebElement element = driver.findElement(viewAllLinkMoreDetail);		  
		  js.executeScript("arguments[0].click();", element);
		 		
		return driver.findElement(viewAllLinkMoreDetail).isDisplayed();
		
	}
	
	public String clickReadmoreinAboutSectionmobile() throws Exception {
		
		logger.info("Verifying Read more Link...");

	//	ScrollUtils scrollUtils = new ScrollUtils(driver, 8);		
		scrollUtils.scrollUntilVisible(readMoreInAboutSection());
		//scrollUtils.scrollUntilVisible(readMoreInAboutSection());
		WebElement element = driver.findElement(readMoreInAboutSection());		  
		  js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);
		String text = driver.findElement(readMoreInAboutSection()).getText();
		Thread.sleep(3000);
		return text;
}
	public boolean isOpenAppCTAVisible() throws Exception
	{
		//JavaScriptExecutorUtils.scrollbottom(driver);
		scrollUtils.scrollUntilVisible(openAppCTA);
		WaitUtils.waitForElementVisible(driver, openAppCTA, 10);
		WebElement element = driver.findElement(openAppCTA);		  
		  js.executeScript("arguments[0].click();", element);
		//Thread.sleep(3000);
		
		Thread.sleep(2000);
		return driver.getCurrentUrl().contains("deferredDeepLinkApp.html");
		
	}
	
	public boolean isMobileContactWhiteCTAFuncational() throws InterruptedException {
		
		Thread.sleep(2000);
		logger.info("Verifying Primary Contact CTA...");	
		//waitForVisibility(contactCTAWhiteMobile);
		driver.findElement(contactCTAWhiteMobile).click();
		Thread.sleep(4000);
		//clickElement(contactCTAWhiteMobile);	
		WaitUtils.waitForElementVisible(driver, contactFormHeading, 10);
		//waitForVisibility(contactFormHeading);
		Boolean textpresent =registerscreen();
		return textpresent;
	}
    
public boolean isMobileContactRedCTAFuncational() throws InterruptedException {
		
		Thread.sleep(2000);
		logger.info("Verifying Primary Contact CTA...");	
		driver.findElement(contactCTARedMobile).click();
		Thread.sleep(4000);		
		 WaitUtils.waitForElementVisible(driver, contactFormHeading, 10);
		Boolean textpresent =registerscreen();
		return textpresent;
	}
public Boolean registerscreen()
{
	String text =driver.findElement(registerScreen).getText();
	Boolean iSTextPresent= text.equals("Register on Magicbricks");
	return iSTextPresent ;
}


	public By whitebottmCTA()throws Exception
	{
		return whiteCTABottom;
	}
	
	public By redbottmCTA()throws Exception
	{
		return redCTABottom;
	}
	
	
	public boolean isCTABottomStickyCTAVisible(By Locator)throws Exception
	{
		//scrollthe till the tool section just to enable the bottom Contact CTA
		scrollUtils.scrollUntilVisible(toolsandtipSection);// just to enable the scroll
		//JavaScriptExecutorUtils.scrollbottom(driver);
		scrollUtils.scrollUntilVisible(Locator);
		WaitUtils.waitForElementVisible(driver, Locator, 10);
		WebElement element = driver.findElement(Locator);		  
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);
		Boolean textpresent =registerscreen();
		return textpresent;
		
	}
	
	public String projectname()
	{
		String text =driver.findElement(projectTitle).getText();
		return text ;
	}

	public boolean isProjectNameClickableMobile()throws Exception
	{
		    scrollUtils.scrollUntilVisible(aboutProject);
		    WaitUtils.waitForElementVisible(driver, aboutProject, 10);

		    WebElement element = driver.findElement(aboutProject);
		    String projectnamesrp = element.getText();

		    // ✅ Correct click
		    try {
		        element.click();
		    } catch (Exception e) {
		        js.executeScript("arguments[0].click();", element);
		    }

		    Thread.sleep(3000);
			/*
			 * WaitUtils.waitForElementVisible(driver, projectTitle, 10); String textpresent
			 * = projectname(); System.out.println("SRP: " + projectnamesrp + " | LDP: " +
			 * textpresent);
			 */
		    return driver.getCurrentUrl().contains("pdpid");
		
	}
	
	public boolean isDeveloperNameClickableMobile()throws Exception
	{
		    scrollUtils.scrollUntilVisible(builderTitle);
		    WaitUtils.waitForElementVisible(driver, builderTitle, 10);
		    WebElement element = driver.findElement(builderTitle);
		    try {
		        element.click();
		    } catch (Exception e) {
		        js.executeScript("arguments[0].click();", element);
		    }
		    Thread.sleep(3000);	    
		    return driver.getCurrentUrl().contains("buid");	
	}
	
	public boolean isLocationNavigatedMobile()throws Exception
	{
		    scrollUtils.scrollUntilVisible(localityTitle);
		    WaitUtils.waitForElementVisible(driver, localityTitle, 10);
		    WebElement element = driver.findElement(localityTitle);

		    try {
		        element.click();
		    } catch (Exception e) {
		        js.executeScript("arguments[0].click();", element);
		    }		   
		    return driver.getCurrentUrl().contains("Overview");		
	}

	public  boolean openPreelsCard()throws Exception
	{
		scrollUtils.scrollUntilVisible(preelVideo);
	    WaitUtils.waitForElementVisible(driver, preelVideo, 10);
	    WebElement element = driver.findElement(preelVideo);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element);
	    }
	    
	    WaitUtils.waitForElementVisible(driver, preelContactCTA, 10);
	    WebElement element1 = driver.findElement(preelContactCTA);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element1);
	    }
	    
	    Thread.sleep(3000);
		Boolean textpresent =registerscreen();
		return textpresent;		
	}
	
	public  boolean openAllPreels()throws Exception
	{
		scrollUtils.scrollUntilVisible(ViewAllPreel);
	    WaitUtils.waitForElementVisible(driver, ViewAllPreel, 10);
	    WebElement element = driver.findElement(ViewAllPreel);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element);
	    }
	    
	    WaitUtils.waitForElementVisible(driver, preelContactCTA, 10);
	    WebElement element1 = driver.findElement(preelContactCTA);
	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element1);
	    }	    
	    Thread.sleep(3000);
		Boolean textpresent =registerscreen();
		return textpresent;		
	}
	
	public  boolean verifyNeighborhoodAppCTA()throws Exception
	{
		scrollUtils.scrollUntilVisible(openAppCTANeighborhood);
	    WaitUtils.waitForElementVisible(driver, openAppCTANeighborhood, 10);
	    WebElement element = driver.findElement(openAppCTANeighborhood);
	 
	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element);
	    }	    
	    Thread.sleep(2000);
		return driver.getCurrentUrl().contains("deferredDeepLinkApp.html");
	}

	public  boolean verifyLandmarksNearProjectVisibleMobile()throws Exception
	{
		scrollUtils.scrollUntilVisible(landmarkTitle);
	    WaitUtils.waitForElementVisible(driver, landmarkTitle, 10);
	    WebElement element = driver.findElement(landmarkTitle);
	 
		return element.isDisplayed();
	}

	public  boolean isAmenitiesSectionVisibleMobile()throws Exception
	{
		scrollUtils.scrollUntilVisible(ammenitiesTitle);
	    WaitUtils.waitForElementVisible(driver, ammenitiesTitle, 10);
	    WebElement element = driver.findElement(ammenitiesViewallLink);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element);
	    }	   	    
		 Thread.sleep(2000);
			int size=driver.findElements(ammenitiesItem).size();
			List <WebElement> amenities = driver.findElements(ammenitiesItem);

			for (WebElement str : amenities)
			{
				// Use the getText() method to extract the visible text of the element
				logger.info("The amenity is: " + str.getText());
			}
			logger.info("the size of Amenitis section is "+ size);
			return driver.findElements(ammenitiesItem).size() > 0; 
	}
	
	public boolean verifyAmenitiesContactCTA()throws Exception
	{
	scrollUtils.scrollUntilVisible(projectHotspotcard);
    WaitUtils.waitForElementVisible(driver, projectHotspotcard, 10);
    WebElement element = driver.findElement(projectHotspotcard);

    try {
        element.click();
    } catch (Exception e) {
        js.executeScript("arguments[0].click();", element);
    }	   	    
	 Thread.sleep(2000);
	 
	   scrollUtils.scrollUntilVisible(ammenitiesContactCTA);
	    WaitUtils.waitForElementVisible(driver, ammenitiesContactCTA, 10);
	    WebElement element1 = driver.findElement(ammenitiesContactCTA);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element1);
	    }
	    
	    WaitUtils.waitForElementVisible(driver, contactFormHeading, 10);
		Boolean textpresent =registerscreen();
		return textpresent;
	}

	public boolean isHotspotSectionVisibleMobile()throws Exception
	{
	scrollUtils.scrollUntilVisible(projectHotspotcard);
    WaitUtils.waitForElementVisible(driver, projectHotspotcard, 10);
    WebElement element = driver.findElement(projectHotspotcard);

    try {
        element.click();
    } catch (Exception e) {
        js.executeScript("arguments[0].click();", element);
    }
    return driver.getCurrentUrl().contains("pdpid");	   	    
	
	}
	
	public void clickViewAllProjectsLink()throws Exception
	{	
		scrollUtils.scrollUntilVisible(viewALlLinkMagichomes);
	    WaitUtils.waitForElementVisible(driver, viewALlLinkMagichomes, 10);
	    WebElement element = driver.findElement(viewALlLinkMagichomes);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element);
	    }		
	}
	
	public boolean compareProjectMobile()throws Exception
	{	
		scrollUtils.scrollUntilVisible(compareProjects);
	    WaitUtils.waitForElementVisible(driver, compareProjects, 10);
	    WebElement element = driver.findElement(compareProjects);

	    try {
	        element.click();
	    } catch (Exception e) {
	        js.executeScript("arguments[0].click();", element);
	    }		
	    Thread.sleep(2000);
		return driver.getCurrentUrl().contains("deferredDeepLinkApp.html");
	}
	
	public boolean verifySponsoredContactBuilderCTAMobile()throws Exception
	{	
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		scrollUtils.scrollUntilVisible(contactbuliderCTA);
		WaitUtils.waitForElementVisible(driver, contactbuliderCTA, 10);
		WebElement element = driver.findElement(contactbuliderCTA);

		try {
			element.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", element);
		}		
		WaitUtils.waitForElementVisible(driver, contactFormHeading, 10);
		Boolean textpresent =registerscreen();
		return textpresent;
	}
	
	public int isOtherPropertiesVisibleMobile()throws Exception
	{	
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		scrollUtils.scrollUntilVisible(otherProjectTitle);
		scrollUtils.scrollUntilVisible(otherProjectfirstproperty);
		WaitUtils.waitForElementVisible(driver, otherProjectfirstproperty, 10);
		WebElement element = driver.findElement(otherProjectfirstproperty);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		Thread.sleep(2000);
		int price=propertyPrice();
		return price;

	}
	
	public int isOwnerPropertiesVisibleMobile()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		scrollUtils.scrollUntilVisible(ownerProjectTitle);
		scrollUtils.scrollUntilVisible(ownerProjectfirstproperty);
		WaitUtils.waitForElementVisible(driver, ownerProjectfirstproperty, 10);
		WebElement element = driver.findElement(ownerProjectfirstproperty);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		Thread.sleep(2000);
		int price=propertyPrice();
		return price;
	}
	

	public int isVerifiedPropertiesVisibleMobile()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		scrollUtils.scrollUntilVisible(ownerProjectTitle);
		scrollUtils.scrollUntilVisible(verifiedProjectTitle);
		WaitUtils.waitForElementVisible(driver, verifiedProjectfirstproperty, 10);
		WebElement element = driver.findElement(verifiedProjectfirstproperty);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		driver.navigate().refresh();
		Thread.sleep(2000);
		int price=propertyPrice();
		return price;
	}
	
	public int isSimilarPremiumPropertiesVisible()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		//scrollUtils.scrollUntilVisible(verifiedProjectTitle);
		scrollUtils.scrollUntilVisible(similarPremiumPropertiesfirstproperty);
		WaitUtils.waitForElementVisible(driver, similarPremiumPropertiesfirstproperty, 10);
		WebElement element = driver.findElement(similarPremiumPropertiesfirstproperty);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		driver.navigate().refresh();
		Thread.sleep(2000);
		int price=propertyPrice();
		return price;
	}
	
	public String isHomeInteriorsExpoCardVisible()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		//scrollUtils.scrollUntilVisible(verifiedProjectTitle);
		scrollUtils.scrollUntilVisible(interirorExpoBanner);
		WaitUtils.waitForElementVisible(driver, interirorExpoBanner, 10);
		WebElement element = driver.findElement(interirorExpoBanner);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		
		Thread.sleep(2000);
		TabSwitch.tabswitchchild();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl();
	}
	
	public String isPBLBSectionVisibleMobile()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		//scrollUtils.scrollUntilVisible(verifiedProjectTitle);
		scrollUtils.scrollUntilVisible(PBLBBanner);
		WaitUtils.waitForElementVisible(driver, PBLBBanner, 10);
		WebElement element = driver.findElement(PBLBBanner);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		
		Thread.sleep(2000);
		TabSwitch.tabswitchchild();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl();
	}
	
	public  String clickEmiCalculatorMobile()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);//just to enable the scroll
		//scrollUtils.scrollUntilVisible(verifiedProjectTitle);
		scrollUtils.scrollUntilVisible(emiCalculatorToolsSection);
		WaitUtils.waitForElementVisible(driver, emiCalculatorToolsSection, 10);
		WebElement element = driver.findElement(emiCalculatorToolsSection);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		
		Thread.sleep(2000);
		TabSwitch.tabswitchchild();
		System.out.println(driver.getCurrentUrl());
		return driver.getCurrentUrl();
	}
	
	public boolean isPreferredAgentsVisible() {
		scrollUtils.scrollUntilVisible(toolsandtipSection);
		scrollUtils.scrollUntilVisible(preferedAgentsection);
		WaitUtils.waitForElementVisible(driver, preferedAgentsection, 10);
		List <WebElement> element = driver.findElements(preferedAgentsection);		
		return element.size()>=1;

	}
	
	public String preferedAgentViewDetails()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);
		scrollUtils.scrollUntilVisible(preferedAgentsection);
		WaitUtils.waitForElementVisible(driver, preferedAgentViewDetailLink, 10);
		WebElement element = driver.findElement(preferedAgentViewDetailLink);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		TabSwitch.tabswitchchild();
		return driver.getCurrentUrl();		
	}

	public void preferedAgentViewProperties()throws Exception
	{
		scrollUtils.scrollUntilVisible(toolsandtipSection);
		scrollUtils.scrollUntilVisible(preferedAgentsection);
		WaitUtils.waitForElementVisible(driver, preferedAgentViewPropertiesLink, 10);
		WebElement element = driver.findElement(preferedAgentViewPropertiesLink);

		try {
			element.click();
		} catch (Exception e) {
			//js.executeScript("arguments[0].click();", element);
		}		
		TabSwitch.tabswitchchild();
		//return  driver.getCurrentUrl();	
		
	}
	
}