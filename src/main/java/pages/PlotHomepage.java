
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.TestBase;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

/**
 * PlotHomepage
 *
 * Page Object Model for the Plot Home / SRP page:
 * https://www.magicbricks.com/property-for-sale-rent-in-Noida/Plots-Land-Noida
 *
 * This class is focused only on Plot SRP-specific behaviour required for
 * PlotSRP_TC-57 to PlotSRP_TC-75.
 */
public class PlotHomepage extends TestBase {

    private WebDriver driver;

    // Header area on main homepage
    private By plotTab = By.xpath("//div[@id='tabPLOT']");

    // Plot SRP URL (Noida) – preferably from config as Plot_url
    private String plotSrpUrlPropertyKey = "Plot_url";

    // ---------- Sections on Plot Home Page ----------

    // Presenting Plots and Land in Noida by Magicbricks
    private By presentingSectionHeading = By
            .xpath("//*[contains(text(),'Presenting Plots and Land in') and contains(text(),'by Magicbricks')]");

    // Category cards in Presenting section
    private By gatedCommunityCard = By
            .xpath("//*[contains(text(),'Plots in gated community') or contains(text(),'Plots in Gated Community')]");
    private By eastFacingCard = By
            .xpath("//*[contains(text(),'East facing Plots') or contains(text(),'East facing Plots')]");
    private By agricultureLandCard = By
            .xpath("//div[normalize-space()='Agriculture Land']");
    private By cornerPlotCard = By
            .xpath("//*[contains(text(),'Corner') and contains(text(),'Corner Plot')]");

    // Popular Investment Destinations section
    private By popularInvestmentSectionHeading = By
            .xpath("//*[contains(text(),'Popular Investment Destinations')]");
    private By corridorCards = By
            .xpath("//section[.//*[contains(text(),'Popular Investment Destinations')]]//div[contains(@class,'card')]");
    private By corridorNextArrow = By
            .xpath("//section[.//*[contains(text(),'Popular Investment Destinations')]]//*[contains(@class,'next') or contains(@aria-label,'Next')]");
    private By corridorSeeMoreCta = By
            .xpath("(//div[contains(@class,'investwraper__investswipcontent__contentwrap__bottomcontent')]//span[contains(@class,'investwraper__investswipcontent__contentwrap__bottomcontent__seepmore')][normalize-space()='See More'])[1]");
    private By corridorViewAllCta = By
            .xpath("//section[.//*[contains(text(),'Popular Investment Destinations')]]//a[contains(text(),'View All')]");

    // Approved by Authorities
    private By approvedByAuthoritiesSectionHeading = By
            .xpath("//*[contains(text(),'Approved by Authorities') or contains(text(),'Approved by Authority')]");
    private By approvedAuthoritySeePlotsCta = By
            .xpath("(//span[contains(@class,'approved-authorities__card__seepmore')][normalize-space()='See Plots'])[1]");

    // Featured Plot(s) section
    private By featuredPlotsSectionHeading = By
            .xpath("//*[contains(text(),'Featured') and contains(text(),'Plot')]");
    private By featuredPlotCard = By
            .xpath("//div[contains(@class,'swiper-slide swiper-slide-active')]//div[contains(@class,'fetrplotswrap__ftptContent__imgwrap lazy')]");
    private By featuredContactNowCta = By
            .xpath("//section[.//*[contains(text(),'Featured') and contains(text(),'Plot')]]//*[contains(text(),'Contact Now')]");

    // Tools and Advice section
    private By toolsAndAdviceSection = By
            .xpath("//*[contains(text(),'Tools') and contains(text(),'Advice')]/ancestor::section");
    private By toolsEmiCalculator = By
            .xpath("//div[normalize-space()='EMI Calculator']");
    private By toolsInteriorBudgetEstimator = By
            .xpath("//div[normalize-space()='Interiors Budget Estimator']");
    private By toolsRatesAndTrends = By
            .xpath("//div[normalize-space()='Rates & Trends']");
    private By toolsResearchInsight = By
            .xpath("//div[normalize-space()='Research Insights']");

    // Your Real Estate Guide
    private By realEstateGuideSection = By
            .xpath("//*[contains(text(),'Your Real Estate Guide')]");

    // Owner Plot section
    private By ownerPlotsSectionHeading = By
            .xpath("//*[contains(text(),'Owner Plot') or contains(text(),'Owner Plots')]");
    private By ownerPlotCard = By
            .xpath("(//a[contains(@class,'link__card')]//div[contains(@class,'fetrplotswrap__ftptContent__imgwrap')])[1]");
    private By ownerContactNowCta = By
            .xpath("//section[.//*[contains(text(),'Owner Plot') or contains(text(),'Owner Plots')]]//*[contains(text(),'Contact Now')]");

    // Plot Investment Guide
    private By plotInvestmentGuideSection = By
            .xpath("//*[contains(text(),'Plot Investment Guide')]");

    public PlotHomepage(WebDriver driver) {
        this.driver = driver;
    }

    // ---------- Common helpers ----------

    public void navigateToPlotHomePage() {
        String urlFromProp = null;
        if (prop != null) {
            urlFromProp = prop.getProperty(plotSrpUrlPropertyKey);
        }
        String finalUrl;
        if (urlFromProp != null && urlFromProp.trim().length() > 0) {
            finalUrl = urlFromProp.trim();
        } else {
            finalUrl = "https://www.magicbricks.com/property-for-sale-rent-in-Noida/Plots-Land-Noida";
        }
        driver.get(finalUrl);
        TestUtil.waitForPageToLoad(driver);
    }

    public boolean isOnPlotHomePage() {
        TestUtil.waitForPageToLoad(driver);
        return TestUtil.isPageDisplayed("Plots-Land-Noida", driver);
    }

    // ---------- TC-57: Plot tab visible on homepage ----------

    public boolean isPlotTabVisibleOnHome() {
        try {
            WaitUtils.explicit_wait(driver, plotTab);
            return driver.findElement(plotTab).isDisplayed();
        } catch (Exception e) {
            logger.error("Plot tab not visible: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-58: Click Plot tab from home ----------

    public void clickPlotTabFromHome() throws InterruptedException {
        TestUtil.waitForPageToLoad(driver);
        driver.findElement(plotTab).click();
        Thread.sleep(1000);
    }

    // ---------- TC-59: Presenting Plots and Land in Noida by Magicbricks ----------

    public boolean isPresentingSectionVisible() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, presentingSectionHeading);
            return driver.findElement(presentingSectionHeading).isDisplayed();
        } catch (Exception e) {
            logger.error("Presenting Plots section not visible: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-60: Category cards in Presenting section ----------

    private boolean clickCardAndVerify(By cardLocator, String expectedKeywordInTitle) {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElementJs(driver, cardLocator);
         
         boolean TextMatch= driver.findElement(cardLocator).getText().toLowerCase().contains(expectedKeywordInTitle);
            
            driver.findElement(cardLocator).click();
            TestUtil.waitForPageToLoad(driver);

            return TextMatch;
        } catch (Exception e) {
            logger.error("Error clicking category card: " + e.getMessage());
            return false;
        }
    }
    
    private void clickLink(By locator) {
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, locator);
		driver.findElement(locator).click();
	}
    
    public String verifyCardText(By cardLocator) {
	 TestUtil.scrollToElementJs(driver, cardLocator);
	
	 return driver.findElement(cardLocator).getText();
}
    
    public boolean openGatedCommunityPlots() {
    
    	
        return clickCardAndVerify(gatedCommunityCard, "plots in gated community");
    }

    public boolean openEastFacingPlots() {
        return clickCardAndVerify(eastFacingCard, "east facing");
    }

    public boolean openAgricultureLandPlots() {
        return clickCardAndVerify(agricultureLandCard, "agriculture");
    }

    public boolean openCornerPlots() {
        return clickCardAndVerify(cornerPlotCard, "corner");
    }

    // ---------- TC-61 / TC-62: Popular Investment Destinations ----------

    public boolean isPopularInvestmentSectionVisible() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, popularInvestmentSectionHeading);
            return driver.findElement(popularInvestmentSectionHeading).isDisplayed();
        } catch (Exception e) {
            logger.error("Popular Investment Destinations section not visible: " + e.getMessage());
            return false;
        }
    }

    public boolean areCorridorCardsInteractive() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, popularInvestmentSectionHeading);
            java.util.List<WebElement> cards = driver.findElements(corridorCards);
            if (cards == null || cards.isEmpty()) {
                logger.warn("No corridor cards found");
                return false;
            }
            WebElement anyCard = cards.get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", anyCard);
            anyCard.click();

            boolean canScroll = false;
            try {
                WebElement next = driver.findElement(corridorNextArrow);
                next.click();
                canScroll = true;
            } catch (Exception e) {
                logger.warn("Next arrow not clickable: " + e.getMessage());
            }

            return canScroll;
        } catch (Exception e) {
            logger.error("Error verifying corridor cards: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-63 / TC-64: See More / View All ----------

    public boolean clickSeeMoreInvestmentCorridor() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, popularInvestmentSectionHeading);
            driver.findElement(corridorSeeMoreCta).click();
            TestUtil.waitForPageToLoad(driver);
            TabSwitch.tabswitchchild();
            return TestUtil.isPageDisplayed("/investment-corridors", driver);
        } catch (Exception e) {
            logger.error("Error clicking See More CTA: " + e.getMessage());
            return false;
        }
    }

    public boolean clickViewAllInvestmentCorridor() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, popularInvestmentSectionHeading);
            driver.findElement(corridorViewAllCta).click();
            TestUtil.waitForPageToLoad(driver);
            TabSwitch.tabswitchchild();
            return TestUtil.isPageDisplayed("investment-corridor", driver)
                    || TestUtil.isPageDisplayed("investment-corridors", driver);
        } catch (Exception e) {
            logger.error("Error clicking View All CTA: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-65 / TC-66: Approved by Authorities ----------

    public boolean isApprovedByAuthoritiesSectionVisible() {
        try {
            TestUtil.waitForPageToLoad(driver);
           TestUtil.scrollToPosition(driver, 0.20);
            TestUtil.scrollToElementJs(driver, approvedByAuthoritiesSectionHeading);
            return driver.findElement(approvedByAuthoritiesSectionHeading).isDisplayed();
        } catch (Exception e) {
            logger.error("Approved by Authorities section not visible: " + e.getMessage());
            return false;
        }
    }

    public boolean clickSeePlotsInApprovedSection() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToPosition(driver, 0.20);
            TestUtil.scrollToElementJs(driver, approvedByAuthoritiesSectionHeading);
            driver.findElement(approvedAuthoritySeePlotsCta).click();
            TabSwitch.tabswitchchild();
            TestUtil.waitForPageToLoad(driver);
            return TestUtil.isPageDisplayed("/property-for-sale/residential-real-estate", driver);
        } catch (Exception e) {
            logger.error("Error clicking See Plot CTA: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-67 / TC-68 / TC-69: Featured Plots ----------

    public boolean isFeaturedPlotsSectionVisible() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, featuredPlotsSectionHeading);
            return driver.findElement(featuredPlotsSectionHeading).isDisplayed();
        } catch (Exception e) {
            logger.error("Featured Plot section not visible: " + e.getMessage());
            return false;
        }
    }

    public boolean openFirstFeaturedPlotLdp() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, featuredPlotsSectionHeading);
            TestUtil.scrollToElementJs(driver, featuredPlotCard);
            driver.findElement(featuredPlotCard).click();
            TestUtil.waitForPageToLoad(driver);
            TabSwitch.tabswitchchild();
            return TestUtil.isPageDisplayed("/propertyDetails", driver)
                    || TestUtil.isPageDisplayed("/project", driver);
        } catch (Exception e) {
            logger.error("Error opening Featured Plot card: " + e.getMessage());
            return false;
        }
    }

    public boolean clickFeaturedContactNow() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, featuredPlotsSectionHeading);
            WebElement cta = driver.findElement(featuredContactNowCta);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cta);
            cta.click();
            TestUtil.waitForPageToLoad(driver);
            return true;
        } catch (Exception e) {
            logger.error("Error clicking Contact Now in Featured Plots: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-70: Tools and Advice section ----------

    private boolean clickToolsWidget(By widgetLocator, String expectedKeyword) {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToPosition(driver, 0.58);
            TestUtil.scrollToElementJs(driver, widgetLocator);
            
            driver.findElement(widgetLocator).click();
            TestUtil.waitForPageToLoad(driver);
            TabSwitch.tabswitchchild();
            return TestUtil.isPageDisplayed(expectedKeyword, driver);
        } catch (Exception e) {
            logger.error("Error clicking tool widget: " + e.getMessage());
            return false;
        }
    }

    public boolean openEmiCalculatorFromTools() {
        return clickToolsWidget(toolsEmiCalculator, "/homeloan/emi-calculator");
    }

    public boolean openInteriorBudgetEstimatorFromTools() {
        return clickToolsWidget(toolsInteriorBudgetEstimator, "/home-interior/requirments");
    }

    public boolean openRatesAndTrendsFromTools() {
        return clickToolsWidget(toolsRatesAndTrends, "/advice/trends");
    }

    public boolean openResearchInsightFromTools() {
        return clickToolsWidget(toolsResearchInsight, "research-insights");
    }

    // ---------- TC-71: Your Real Estate Guide ----------

    public boolean isRealEstateGuideSectionVisible() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToPosition(driver, 0.65);
            TestUtil.scrollToElementJs(driver, realEstateGuideSection);
            return driver.findElement(realEstateGuideSection).isDisplayed();
        } catch (Exception e) {
            logger.error("\"Your Real Estate Guide\" section not visible: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-72 / TC-73 / TC-74: Owner Plot section ----------

    public boolean isOwnerPlotsSectionVisible() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToPosition(driver, 0.68);
            TestUtil.scrollToElement(driver, ownerPlotsSectionHeading);
            return driver.findElement(ownerPlotsSectionHeading).isDisplayed();
        } catch (Exception e) {
            logger.error("Owner Plot section not visible: " + e.getMessage());
            return false;
        }
    }

    public boolean openFirstOwnerPlotLdp() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToPosition(driver, 0.70);
            TestUtil.scrollToElementJs(driver, ownerPlotsSectionHeading);
            WebElement card = driver.findElement(ownerPlotCard);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", card);
            card.click();
            TabSwitch.tabswitchchild();
            TestUtil.waitForPageToLoad(driver);
            return TestUtil.isPageDisplayed("/propertyDetails", driver)
                    || TestUtil.isPageDisplayed("/project", driver);
        } catch (Exception e) {
            logger.error("Error opening Owner Plot card: " + e.getMessage());
            return false;
        }
    }

    public boolean clickOwnerContactNow() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, ownerPlotsSectionHeading);
            WebElement cta = driver.findElement(ownerContactNowCta);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cta);
            cta.click();
            TestUtil.waitForPageToLoad(driver);
            return true;
        } catch (Exception e) {
            logger.error("Error clicking Contact Now in Owner Plot section: " + e.getMessage());
            return false;
        }
    }

    // ---------- TC-75: Plot Investment Guide ----------

    public boolean isPlotInvestmentGuideScrollableAndClickable() {
        try {
            TestUtil.waitForPageToLoad(driver);
            TestUtil.scrollToElement(driver, plotInvestmentGuideSection);
            WebElement section = driver.findElement(plotInvestmentGuideSection);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", section);
            section.click();
            TestUtil.waitForPageToLoad(driver);
            return TestUtil.isPageDisplayed("investment", driver)
                    || TestUtil.isPageDisplayed("plot", driver);
        } catch (Exception e) {
            logger.error("Error interacting with Plot Investment Guide section: " + e.getMessage());
            return false;
        }
    }
}