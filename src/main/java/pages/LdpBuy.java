package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import pages.ldp.MbLdp;

public class LdpBuy extends MbLdp {

    public LdpBuy(WebDriver driver) {
        super(driver);
    }

    @Override
    protected By getAppCTA() {
        return By.xpath("//span[text()='Get App']");    }

    @Override
    protected By getSearchIcon() {
        return By.xpath("//span[contains(@class,'search')]");    }

    @Override
    protected By getStickyContactCTA() {
        return By.xpath("//button[contains(text(),'Contact')]");   }

    @Override
    protected By getMoreDetailsCTA() {
        return By.xpath("//span[contains(text(),'View all details')]");   }

    @Override
    protected By getShowMoreCTA() {
        return By.xpath("//span[contains(text(),'Show more')]");    }

    @Override
    protected By getLandmarkViewMore() {
        return By.xpath("//span[contains(text(),'more')]");  }
    @Override
    protected By getDisclaimerReadMore() {
        return By.xpath("//span[contains(text(),'Read more')]");  }
    @Override
    protected By getPlayStoreLink() {
        return By.xpath("//a[contains(@href,'play.google')]"); }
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
        return By.xpath("//div[contains(@class,'contact-form')]"); }

    @Override
    protected By getAmenitiesContactCTA() {
        return By.xpath("//button[contains(text(),'Contact')]");    }

    @Override
    protected By getContactFormHeading() {
        return By.xpath("//div[contains(@class,'contact-form__heading')]");   }
    
    @Override
    protected By getBackButton() {
        return null;   }
    
    //-------------------------------------------Newly added ----------------------------
    
    @Override
    protected By homeLoanLinkMoredetails() {
        return By.xpath("//a[normalize-space()='Apply for Home Loan']");    }
    
    @Override
    protected By readMoreInAboutSection() {
        return By.xpath("//span[@class='readMore-text']");   }

	@Override
	public boolean isViewALLDetailsLinkFunctional() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public String clickReadmoreinAboutSectionmobile() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean isOpenAppCTAVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isCTABottomStickyCTAVisible(By Locator) throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public By whitebottmCTA() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public By redbottmCTA() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean isMobileContactWhiteCTAFuncational() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isMobileContactRedCTAFuncational() throws Exception {
		// TODO Auto-generated method stub
		return false;  }

	@Override
	public boolean isProjectNameClickableMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isDeveloperNameClickableMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isLocationNavigatedMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean openPreelsCard() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean openAllPreels() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean verifyNeighborhoodAppCTA() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean verifyLandmarksNearProjectVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isAmenitiesSectionVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean verifyAmenitiesContactCTA() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isHotspotSectionVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public void clickViewAllProjectsLink() throws Exception {
		// TODO Auto-generated method stub
		}

	@Override
	public boolean compareProjectMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean verifySponsoredContactBuilderCTAMobile() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public int isOtherPropertiesVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return 0;	}

	@Override
	public int isOwnerPropertiesVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return 0;	}

	@Override
	public int isVerifiedPropertiesVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return 0;	}

	@Override
	public int isSimilarPremiumPropertiesVisible() throws Exception {
		// TODO Auto-generated method stub
		return 0;	}

	@Override
	public String isHomeInteriorsExpoCardVisible() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public String isPBLBSectionVisibleMobile() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public String clickEmiCalculatorMobile() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean isPreferredAgentsVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public String preferedAgentViewDetails() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public void preferedAgentViewProperties() throws Exception {
		// TODO Auto-generated method stub
			}
   
}