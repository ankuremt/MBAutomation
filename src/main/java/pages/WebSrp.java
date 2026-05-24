package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import pages.srp.Mb_SRP;

public class WebSrp extends Mb_SRP {

    public WebSrp(WebDriver driver) {
        super(driver);
    }

    // ===============================
    // WEB LOCATOR OVERRIDES
    // ===============================

    @Override
    protected By getContactRedCTA() {
        return By.xpath("//button[contains(text(),'Contact Agent')]");    }  
    
    @Override
    protected By contactCTA() {
        return By.xpath("//*[@class='mb-srp__action--btn medium btn-red']");    }

   // private By contactCTA =By.xpath("//*[@class='mb-srp__action--btn medium btn-red']");
    @Override
    protected By getSortDropdown() {
        return By.xpath("//div[contains(@class,'sortBy')]");    }

    @Override
    protected By getPropertyCard() {
        return By.xpath("//div[contains(@class,'srpTuple')]");   }

	@Override
	protected By getContactWhiteCTA() {
		// TODO Auto-generated method stub
		return null;	}
	
	@Override
	protected By getShortlistIcon() {
	return By.xpath("(//span[@class='mb-srp__card__sort--icon'])[1]");	}
	
	@Override
	protected By getSortLowToHigh() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getSortHighToLow() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getShareIcon() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getMoreFiltersTab() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getViewPropertiesCTA() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getProjectNameLink() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getLoanEligibilityCTA() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getViewMoreDropdown() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getPropertyTitle() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	protected By getBreadcrumb() {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public void mobilebhkFilter(String string) {
		// TODO Auto-generated method stub
		}

	@Override
	public void srpSearchOnMsite(String string) throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public void mobileBudgetFilter(String string, String string2) {
		// TODO Auto-generated method stub
			}

	@Override
	public void applyBHKBottomFilter() throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public By getpropertypelocatorflat() {
		// TODO Auto-generated method stub
		 return By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[2]/div[1]/label[1]");		 
	}
	
	@Override
	public By getpropertypelocatorVilla() {
		// TODO Auto-generated method stub
		 return By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[2]/div[2]/label[1]");
	}
	
	@Override
	public By getpropertypelocatorPlot() {
		// TODO Auto-generated method stub
		 return By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[2]/div[3]/label[1]");
	}

	@Override
	public void mobilepropertytypeFlat() throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public void mobilepropertytypeVilla() throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public void mobilepropertytypePlot() throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public void mobilepropertytypeAll() throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public List<String> mobileGetContactCTATexts() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public void mobilefilterPostedBy(String string) throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public void isMostRecentSortIconVisible() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public void isLowToHighSortIconVisible() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public void isHighToLowSortIconVisible() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public void topFilter(String string) throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public boolean magicHomesAssertion() throws Exception {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String topFilterSRPAssertion() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean mostRecent() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public void clickViewResultButton() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public void mobileCoveredAreaTopFilter(String string, String string2) {
		// TODO Auto-generated method stub
			}

	@Override
	public boolean isWhiteCTAVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isRedCTAVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public void clickBottomTrayNewProject() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public boolean isOpenAppCTAVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isGetAppCTAVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isInteriorBannerDisplayed() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean verifyPropertyDropdown() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isJustOutandViewdTagVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public void verifyProjectLDPfromSRP() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public void clickViewAllProjectsLink() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public By propertyCard() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public By sponseredCard() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean srpLDPpricecomparison(By locator) throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public String switchToRentTab() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean clickShareIcon() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isHomeLoanCTAVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public void isFloatingFilterVisible() throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public String srpHeadingText() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public boolean isTopPostPropertyCardVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isSimilarSectionVisible() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public boolean isMagicHomicCardClick() throws Exception {
		// TODO Auto-generated method stub
		return false;	}

	@Override
	public void mobileLocalityFilter(String locality) throws InterruptedException {
		// TODO Auto-generated method stub
			}

	@Override
	public String switchToBuyTab() throws Exception {
		// TODO Auto-generated method stub
		return null;	}

	@Override
	public void mobileBottomBudgetFilter(String string, String string2) throws Exception {
		// TODO Auto-generated method stub
			}

	@Override
	public String pdptext() {
		// TODO Auto-generated method stub
		return null;
	}
	
}