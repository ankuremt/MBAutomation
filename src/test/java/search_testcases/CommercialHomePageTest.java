package search_testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.TestBase;
import listeners.TestListener;
import pages.CommercialPage;

@Listeners(TestListener.class)
public class CommercialHomePageTest extends TestBase implements TestListener.WebDriverProvider {

        private CommercialPage commercialPage;
        private String commercialHomepage;

        public CommercialHomePageTest() {
                super();
        }

        @BeforeClass
        public void initializeBrowser() {
                reportLogger.info("Test class loaded. Browser will be initialized before each test.");
        }

        @Override
        public WebDriver getDriver() {
                return driver;
        }

        
        @BeforeMethod
        public void setup() {
    		super.setup("web");
                commercialHomepage = prop.getProperty("commercial_homepage");
                commercialPage = new CommercialPage(driver);
                softAssert = new SoftAssert();
        }

        @AfterMethod
        public void tearDown() {
                if (driver != null)
                        driver.quit();
        }

        private void navigateToCommercialHomepage() {
                driver.get(commercialHomepage);
                reportLogger.info("Navigated directly to Commercial homepage: " + commercialHomepage);
        }

        @Test(priority = 1, description = "Verify Commercial tab visibility and navigation", testName = "TC_01", groups = {
                        "P0" })
        public void verifyCommercialTabVisibilityAndNavigation() {
                // Navigate to main homepage first
                String url = prop.getProperty("url");
                driver.get(url);
                reportLogger.info("Navigated to main homepage: " + url);

                // Verify Commercial tab is visible
                boolean isTabVisible = commercialPage.isCommercialTabVisible();
                softAssert.assertTrue(isTabVisible, "Commercial tab is not visible in header");
                if (isTabVisible)
                        reportLogger.info("Commercial tab is visible in header section");

                // Verify Commercial tab navigation
                commercialPage.clickCommercialTab();
                boolean isNavigated = commercialPage.isCommercialTabNavigated();
                softAssert.assertTrue(isNavigated, "Failed to navigate to Commercial Page");
                if (isNavigated)
                        reportLogger.info("Successfully navigated to Commercial SRP");

                softAssert.assertAll();
        }

        @Test(priority = 2, description = "Verify search bar, property type filters, and Buy/Lease toggle on Commercial page", testName = "TC_02", groups = {
                        "P0" })
        public void verifySearchBarAndFiltersOnCommercialPage() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify all Commercial search elements are visible
                boolean searchElementsVisible = commercialPage.verifyCommercialSearchElements();
                softAssert.assertTrue(searchElementsVisible, "Commercial search elements not visible");
                if (searchElementsVisible)
                        reportLogger.info("Search bar, property type and toggle are visible");

                // Verify Buy/Lease dropdown opens and shows both options
                boolean dropdownVisible = commercialPage.verifyBuyLeaseDropdownOptions();
                softAssert.assertTrue(dropdownVisible, "Buy and Lease options are not visible in dropdown");
                if (dropdownVisible)
                        reportLogger.info("Buy and Lease options are visible in dropdown");

                // Verify property type filter options
                boolean filterOptionsVisible = commercialPage.verifyPropertyTypeFilterOptions();
                softAssert.assertTrue(filterOptionsVisible, "Property type filter options are not visible");
                if (filterOptionsVisible)
                        reportLogger.info("All property type filter options are visible");

                softAssert.assertAll();
        }

        @Test(priority = 3, description = "Verify promotional cards on Commercial home page and their redirection", testName = "TC_03", groups = {
                        "P0" })
        public void verifyPromotionalCardsAndRedirection() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify promotional cards section is visible
                boolean promoCardsVisible = commercialPage.isPromotionalCardsSectionVisible();
                softAssert.assertTrue(promoCardsVisible, "Promotional cards section is not visible");
                if (promoCardsVisible)
                        reportLogger.info("Promotional cards section is visible");

                // Verify "Work with best agents" card and redirection
                boolean bestAgentsRedirect = commercialPage.verifyWorkWithBestAgentsCardRedirection();
                softAssert.assertTrue(bestAgentsRedirect, "Work with best agents card redirection failed");
                if (bestAgentsRedirect)
                        reportLogger.info("Work with best agents card redirects correctly");

                // Verify "Office Spaces on Lease" card and redirection
                boolean officeSpacesRedirect = commercialPage.verifyOfficeSpacesOnLeaseCardRedirection();
                softAssert.assertTrue(officeSpacesRedirect, "Office Spaces on Lease card redirection failed");
                if (officeSpacesRedirect)
                        reportLogger.info("Office Spaces on Lease card redirects correctly");

                // Verify "Shops & Showrooms on Lease under ₹60K" card and redirection
                boolean shopsRedirect = commercialPage.verifyShopsShowroomsCardRedirection();
                softAssert.assertTrue(shopsRedirect, "Shops & Showrooms card redirection failed");
                if (shopsRedirect)
                        reportLogger.info("Shops & Showrooms card redirects correctly");

                // Verify "Coworking Space" card and redirection
                boolean coworkingRedirect = commercialPage.verifyCoworkingSpaceCardRedirection();
                softAssert.assertTrue(coworkingRedirect, "Coworking Space card redirection failed");
                if (coworkingRedirect)
                        reportLogger.info("Coworking Space card redirects correctly");

                softAssert.assertAll();
        }

        @Test(priority = 4, description = "Verify Office Spaces by Commercial Gurus property card visibility and redirection", testName = "TC_04", groups = {
                        "P0" })
        public void verifyOfficeSpacesByCommercialGurusCard() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify Office Spaces by Commercial Gurus section is visible
                boolean gurusSectionVisible = commercialPage.isCommercialGurusSectionVisible();
                softAssert.assertTrue(gurusSectionVisible, "Office Spaces by Commercial Gurus section is not visible");
                if (gurusSectionVisible)
                        reportLogger.info("Office Spaces by Commercial Gurus section is visible");

                // Verify property card is visible and click to verify redirection
                boolean cardRedirect = commercialPage.verifyCommercialGurusPropertyCardRedirection();
                softAssert.assertTrue(cardRedirect, "Property card redirection to LDP page failed");
                if (cardRedirect)
                        reportLogger.info("Property card redirects to LDP page correctly");

                softAssert.assertAll();
        }

        // @Test(priority = 5, description = "Verify Contact CTA and successful contact
        // via OTP", testName = "TC_05", groups = {
        // "P0" })
        // public void verifyContactCTAAndOTPVerification() {
        // // Navigate to Commercial page
        // commercialPage.clickCommercialTab();
        // commercialPage.selectCity(cityName);
        // reportLogger.info("Navigated to Commercial page");

        // // Scroll to Office Spaces by Commercial Gurus section
        // softAssert.assertTrue(commercialPage.isCommercialGurusSectionVisible(),
        // "Commercial Gurus section is not visible");
        // reportLogger.info("Scrolled to Commercial Gurus section");

        // // Verify Contact CTA is visible and clickable
        // softAssert.assertTrue(commercialPage.isContactCTAVisible(),
        // "Contact CTA is not visible");
        // reportLogger.info("Contact CTA is visible");

        // // Click Contact and verify form opens
        // softAssert.assertTrue(commercialPage.clickContactAndVerifyFormOpens(),
        // "Contact form did not open");
        // reportLogger.info("Contact form opened successfully");

        // // Verify form fields (Name, Mobile Number, Email)
        // softAssert.assertTrue(commercialPage.verifyContactFormFields(),
        // "Contact form fields are not visible");
        // reportLogger.info("Contact form fields are visible");

        // // Submit form with valid details and verify OTP flow
        // softAssert.assertTrue(commercialPage.submitContactFormAndVerifyOTP(),
        // "Contact form submission or OTP verification failed");
        // reportLogger.info("Contact form submitted and OTP verified successfully");

        // softAssert.assertAll();
        // }

        @Test(priority = 6, description = "Verify Shop images visibility and redirection in Shops Suitable for your Business section", testName = "TC_06", groups = {
                        "P0" })
        public void verifyShopsSuitableForBusinessSection() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify Shops Suitable for your Business section is visible
                boolean shopsSectionVisible = commercialPage.isShopsSuitableSectionVisible();
                softAssert.assertTrue(shopsSectionVisible, "Shops Suitable for your Business section is not visible");
                if (shopsSectionVisible)
                        reportLogger.info("Shops Suitable for your Business section is visible");

                // Verify shop images are visible
                boolean shopImagesVisible = commercialPage.areShopImagesVisible();
                softAssert.assertTrue(shopImagesVisible, "Shop images are not visible");
                if (shopImagesVisible)
                        reportLogger.info("Shop images are visible");

                // Verify random "See Properties for Sale" links redirection (tests 2-3 random
                // cards)
                boolean saleLinksRedirect = commercialPage.verifyRandomShopSaleLinksRedirection();
                softAssert.assertTrue(saleLinksRedirect,
                                "Random Properties for Sale links redirection failed - URL should contain /property-for-sale/commercial-real-estate, categoryC=S and businessType");
                if (saleLinksRedirect)
                        reportLogger.info(
                                        "Random Properties for Sale links redirect correctly to Commercial Properties for Sale SRP with businessType parameter");

                // Verify random "See Properties for Rent" links redirection (tests 2-3 random
                // cards)
                boolean rentLinksRedirect = commercialPage.verifyRandomShopRentLinksRedirection();
                softAssert.assertTrue(rentLinksRedirect,
                                "Random Properties for Rent links redirection failed - URL should contain /property-for-rent/commercial-real-estate, categoryC=R and businessType");
                if (rentLinksRedirect)
                        reportLogger.info(
                                        "Random Properties for Rent links redirect correctly to Commercial Properties for Rent SRP with businessType parameter");

                softAssert.assertAll();
        }

        @Test(priority = 7, description = "Verify all tools visibility and redirection in Tool section on Commercial home page", testName = "TC_07", groups = {
                        "P1" })

        public void verifyToolsSectionVisibilityAndRedirection() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify Tool section is visible
                boolean toolSectionVisible = commercialPage.isToolSectionVisible();
                softAssert.assertTrue(toolSectionVisible, "Tool section is not visible");
                if (toolSectionVisible)
                        reportLogger.info("Tool section is visible");

                // Verify EMI Calculator visibility and redirection
                boolean emiRedirect = commercialPage.verifyEMICalculatorRedirection();
                softAssert.assertTrue(emiRedirect, "EMI Calculator redirection failed");
                if (emiRedirect)
                        reportLogger.info("EMI Calculator redirects to Home Loan EMI Calculator screen");

                // Verify Interiors Budget Estimator visibility and redirection
                boolean interiorsRedirect = commercialPage.verifyInteriorsBudgetEstimatorRedirection();
                softAssert.assertTrue(interiorsRedirect, "Interiors Budget Estimator redirection failed");
                if (interiorsRedirect)
                        reportLogger.info(
                                        "Interiors Budget Estimator redirects to Home-Interior Budget Estimator screen");

                // Verify Rates and Trends visibility and redirection
                boolean ratesRedirect = commercialPage.verifyRatesAndTrendsRedirection();
                softAssert.assertTrue(ratesRedirect, "Rates and Trends redirection failed");
                if (ratesRedirect)
                        reportLogger.info("Rates and Trends redirects to Rates and Trends screen");

                // Verify Research Insights visibility and redirection
                boolean researchRedirect = commercialPage.verifyResearchInsightsRedirection();
                softAssert.assertTrue(researchRedirect, "Research Insights redirection failed");
                if (researchRedirect)
                        reportLogger.info("Research Insights redirects to Research Insights page");

                softAssert.assertAll();
        }

        @Test(priority = 8, description = "Verify Your Real Estate Guide section and cards", testName = "TC_08", groups = {
                        "P1" })
        public void verifyYourRealEstateGuideSection() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify Your Real Estate Guide section is visible
                boolean guideSectionVisible = commercialPage.isRealEstateGuideSectionVisible();
                softAssert.assertTrue(guideSectionVisible, "Your Real Estate Guide section is not visible");
                if (guideSectionVisible)
                        reportLogger.info("Your Real Estate Guide section is visible");

                // Verify Locality Videos card is visible
                boolean localityVideosVisible = commercialPage.isLocalityVideosCardVisible();
                softAssert.assertTrue(localityVideosVisible, "Locality Videos card is not visible");
                if (localityVideosVisible)
                        reportLogger.info("Locality Videos card is visible");

                // Verify Industry Insights card is visible
                boolean industryInsightsVisible = commercialPage.isIndustryInsightsCardVisible();
                softAssert.assertTrue(industryInsightsVisible, "Industry Insights card is not visible");
                if (industryInsightsVisible)
                        reportLogger.info("Industry Insights card is visible");

                // Verify Legal Updates card is visible
                boolean legalUpdatesVisible = commercialPage.isLegalUpdatesCardVisible();
                softAssert.assertTrue(legalUpdatesVisible, "Legal Updates card is not visible");
                if (legalUpdatesVisible)
                        reportLogger.info("Legal Updates card is visible");

                softAssert.assertAll();
        }

        @Test(priority = 9, description = "Verify Locality Videos functionality", testName = "TC_09", groups = { "P1" })
        public void verifyLocalityVideosFunctionality() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to Locality Videos card
                boolean localityVideosVisible = commercialPage.isLocalityVideosCardVisible();
                softAssert.assertTrue(localityVideosVisible, "Locality Videos card is not visible");
                if (localityVideosVisible)
                        reportLogger.info("Scrolled to Locality Videos card");

                // Click on a video and verify it opens in modal
                boolean videoModalOpens = commercialPage.clickVideoAndVerifyModalOpens();
                softAssert.assertTrue(videoModalOpens, "Video did not open in modal");
                if (videoModalOpens)
                        reportLogger.info("Video opens in modal successfully");

                // Click on "See all" link and verify redirection
                boolean seeAllRedirect = commercialPage.verifySeeAllLocalityVideosRedirection();
                softAssert.assertTrue(seeAllRedirect, "See all link redirection failed");
                if (seeAllRedirect)
                        reportLogger.info("See all link redirects to Locality Videos listing page");

                softAssert.assertAll();
        }

        @Test(priority = 10, description = "Verify Industry Insights functionality", testName = "TC_10", groups = {
                        "P1" })
        public void verifyIndustryInsightsFunctionality() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to Industry Insights card
                boolean industryInsightsVisible = commercialPage.isIndustryInsightsCardVisible();
                softAssert.assertTrue(industryInsightsVisible, "Industry Insights card is not visible");
                if (industryInsightsVisible)
                        reportLogger.info("Scrolled to Industry Insights card");

                // Click on an article link and verify redirection
                boolean articleRedirect = commercialPage.verifyIndustryInsightsArticleRedirection();
                softAssert.assertTrue(articleRedirect, "Article link redirection failed");
                if (articleRedirect)
                        reportLogger.info("Article link redirects to corresponding article page");

                // Click on "See all" link and verify redirection
                boolean seeAllInsightsRedirect = commercialPage.verifySeeAllIndustryInsightsRedirection();
                softAssert.assertTrue(seeAllInsightsRedirect, "See all link redirection failed");
                if (seeAllInsightsRedirect)
                        reportLogger.info("See all link redirects to Industry Insights listing page");

                softAssert.assertAll();
        }

        @Test(priority = 11, description = "Verify Legal Updates functionality", testName = "TC_11", groups = { "P1" })
        public void verifyLegalUpdatesFunctionality() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to Legal Updates card
                boolean legalUpdatesVisible = commercialPage.isLegalUpdatesCardVisible();
                softAssert.assertTrue(legalUpdatesVisible, "Legal Updates card is not visible");
                if (legalUpdatesVisible)
                        reportLogger.info("Scrolled to Legal Updates card");

                // Click on "Watch video" and verify video opens in modal
                boolean watchVideoModalOpens = commercialPage.clickWatchVideoAndVerifyModalOpens();
                softAssert.assertTrue(watchVideoModalOpens, "Watch video did not open modal");
                if (watchVideoModalOpens)
                        reportLogger.info("Watch video opens in modal successfully");

                // Click on article link and verify redirection
                boolean legalArticleRedirect = commercialPage.verifyLegalUpdatesArticleRedirection();
                softAssert.assertTrue(legalArticleRedirect, "Article link redirection failed");
                if (legalArticleRedirect)
                        reportLogger.info("Article link redirects to legal article detail page");

                // Click on "See all" link and verify redirection
                boolean seeAllLegalRedirect = commercialPage.verifySeeAllLegalUpdatesRedirection();
                softAssert.assertTrue(seeAllLegalRedirect, "See all link redirection failed");
                if (seeAllLegalRedirect)
                        reportLogger.info("See all link redirects to Legal Updates listing page");

                softAssert.assertAll();
        }

        @Test(priority = 12, description = "Verify Properties by Owners section and cards", testName = "TC_12", groups = {
                        "P0" })
        public void verifyPropertiesByOwnersSection() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify Properties by Owners section is visible
                boolean ownersSectionVisible = commercialPage.isPropertiesByOwnersSectionVisible();
                softAssert.assertTrue(ownersSectionVisible, "Properties by Owners section is not visible");
                if (ownersSectionVisible)
                        reportLogger.info("Properties by Owners section is visible");

                // Verify multiple property cards are visible
                boolean ownerCardsVisible = commercialPage.areOwnerPropertyCardsVisible();
                softAssert.assertTrue(ownerCardsVisible, "Owner property cards are not visible");
                if (ownerCardsVisible)
                        reportLogger.info("Multiple property cards are visible");

                // Verify horizontal scrolling works
                boolean scrollingWorks = commercialPage.verifyHorizontalScrollingInOwnersSection();
                softAssert.assertTrue(scrollingWorks, "Horizontal scrolling is not working");
                if (scrollingWorks)
                        reportLogger.info("Horizontal scrolling works in Properties by Owners section");

                softAssert.assertAll();
        }

        @Test(priority = 13, description = "Verify Owner property card interactions", testName = "TC_13", groups = {
                        "P0" })
        public void verifyOwnerPropertyCardInteractions() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to Properties by Owners section
                boolean ownersSectionVisible = commercialPage.isPropertiesByOwnersSectionVisible();
                softAssert.assertTrue(ownersSectionVisible, "Properties by Owners section is not visible");
                if (ownersSectionVisible)
                        reportLogger.info("Scrolled to Properties by Owners section");

                // Click on Contact CTA (random card) and verify form opens
                boolean contactFormOpens = commercialPage.clickOwnerContactCTAAndVerifyFormOpens();
                softAssert.assertTrue(contactFormOpens, "Contact form did not open");
                if (contactFormOpens)
                        reportLogger.info("Contact form opened successfully on random card");

                // Click on property image (random card) and verify redirection to Property
                // Detail Page
                boolean cardRedirect = commercialPage.verifyOwnerPropertyCardRedirection();
                softAssert.assertTrue(cardRedirect, "Property card redirection to detail page failed");
                if (cardRedirect)
                        reportLogger.info("Property card redirects to Property Detail Page");

                softAssert.assertAll();
        }

        @Test(priority = 14, description = "Verify Top Commercial Agents section and agent cards", testName = "TC_14", groups = {
                        "P0" })
        public void verifyTopCommercialAgentsSection() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Verify Top Commercial Agents section is visible
                boolean agentsSectionVisible = commercialPage.isTopCommercialAgentsSectionVisible();
                softAssert.assertTrue(agentsSectionVisible, "Top Commercial Agents section is not visible");
                if (agentsSectionVisible)
                        reportLogger.info("Top Commercial Agents section is visible");

                // Verify multiple agent cards are visible
                boolean agentCardsVisible = commercialPage.areAgentCardsVisible();
                softAssert.assertTrue(agentCardsVisible, "Agent cards are not visible");
                if (agentCardsVisible)
                        reportLogger.info("Multiple agent cards are visible");

                // Verify agent profile images display or default avatar (random cards)
                boolean profileImagesDisplayed = commercialPage.verifyAgentProfileImages();
                softAssert.assertTrue(profileImagesDisplayed, "Agent profile images are not displayed");
                if (profileImagesDisplayed)
                        reportLogger.info("Agent profile images are displayed on random cards");

                // Verify CTAs appear on hover (random card)
                boolean ctasOnHover = commercialPage.verifyAgentCardCTAsOnHover();
                softAssert.assertTrue(ctasOnHover, "View Property and Contact CTAs are not visible on hover");
                if (ctasOnHover)
                        reportLogger.info("View Property and Contact Agent CTAs appear on hover for random card");

                softAssert.assertAll();
        }

        @Test(priority = 15, description = "Verify Agent CTA functionality", testName = "TC_15", groups = { "P1" })
        public void verifyAgentCTAFunctionality() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to Top Commercial Agents section
                boolean agentsSectionVisible = commercialPage.isTopCommercialAgentsSectionVisible();
                softAssert.assertTrue(agentsSectionVisible, "Top Commercial Agents section is not visible");
                if (agentsSectionVisible)
                        reportLogger.info("Scrolled to Top Commercial Agents section");

                // Click "View Properties" (random card) and verify redirection to agent SRP
                boolean viewPropertyRedirect = commercialPage.verifyViewPropertyRedirection();
                softAssert.assertTrue(viewPropertyRedirect, "View Property redirection to agent SRP failed");
                if (viewPropertyRedirect)
                        reportLogger.info("View Properties redirects to agent SRP for random card");

                // Click "Contact Agent" and verify modal opens with "Contact Agent" title
                boolean agentModalOpens = commercialPage.clickAgentContactAndVerifyModal();
                softAssert.assertTrue(agentModalOpens,
                                "Agent contact modal did not open or 'Contact Agent' title not found");
                if (agentModalOpens)
                        reportLogger.info("Agent contact modal opened with 'Contact Agent' title");

                softAssert.assertAll();
        }

        @Test(priority = 16, description = "Verify magicInteriors banner visibility", testName = "TC_16", groups = {
                        "P1" })
        public void verifyMagicInteriorsBannerVisibility() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to magicInteriors section and verify banner is visible
                boolean bannerVisible = commercialPage.isMagicInteriorsBannerVisible();
                softAssert.assertTrue(bannerVisible, "magicInteriors banner is not visible");
                if (bannerVisible)
                        reportLogger.info("magicInteriors banner is displayed");

                softAssert.assertAll();
        }

        @Test(priority = 17, description = "Verify Social Media links", testName = "TC_17", groups = { "P1" })
        public void verifySocialMediaLinks() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to social media section
                boolean socialMediaVisible = commercialPage.isSocialMediaSectionVisible();
                softAssert.assertTrue(socialMediaVisible, "Social media section is not visible");
                if (socialMediaVisible)
                        reportLogger.info("Social media section is visible");

                // Verify Facebook icon is visible and redirects correctly
                boolean facebookRedirect = commercialPage.verifyFacebookLinkRedirection();
                softAssert.assertTrue(facebookRedirect, "Facebook link redirection failed");
                if (facebookRedirect)
                        reportLogger.info("Facebook icon redirects correctly");

                // Verify Twitter/X icon is visible and redirects correctly
                boolean twitterRedirect = commercialPage.verifyTwitterLinkRedirection();
                softAssert.assertTrue(twitterRedirect, "Twitter/X link redirection failed");
                if (twitterRedirect)
                        reportLogger.info("Twitter/X icon redirects correctly");

                // Verify LinkedIn icon is visible and redirects correctly
                boolean linkedinRedirect = commercialPage.verifyLinkedInLinkRedirection();
                softAssert.assertTrue(linkedinRedirect, "LinkedIn link redirection failed");
                if (linkedinRedirect)
                        reportLogger.info("LinkedIn icon redirects correctly");

                // Verify YouTube icon is visible and redirects correctly
                boolean youtubeRedirect = commercialPage.verifyYouTubeLinkRedirection();
                softAssert.assertTrue(youtubeRedirect, "YouTube link redirection failed");
                if (youtubeRedirect)
                        reportLogger.info("YouTube icon redirects correctly");

                // Verify Instagram icon is visible and redirects correctly
                boolean instagramRedirect = commercialPage.verifyInstagramLinkRedirection();
                softAssert.assertTrue(instagramRedirect, "Instagram link redirection failed");
                if (instagramRedirect)
                        reportLogger.info("Instagram icon redirects correctly");

                softAssert.assertAll();
        }

        @Test(priority = 18, description = "Verify Popular Commercial Searches", testName = "TC_18", groups = { "P1" })
        public void verifyPopularCommercialSearches() {
                // Navigate directly to Commercial homepage
                navigateToCommercialHomepage();

                // Scroll to Popular Commercial Searches section
                boolean popularSearchesVisible = commercialPage.isPopularCommercialSearchesSectionVisible();
                softAssert.assertTrue(popularSearchesVisible, "Popular Commercial Searches section is not visible");
                if (popularSearchesVisible)
                        reportLogger.info("Popular Commercial Searches section is visible");

                // Verify Buy section links are visible
                boolean buyLinksVisible = commercialPage.arePopularBuyLinksVisible();
                softAssert.assertTrue(buyLinksVisible, "Popular Buy links are not visible");
                if (buyLinksVisible)
                        reportLogger.info("Popular Buy links are visible");

                // Verify Lease section links are visible
                boolean leaseLinksVisible = commercialPage.arePopularLeaseLinksVisible();
                softAssert.assertTrue(leaseLinksVisible, "Popular Lease links are not visible");
                if (leaseLinksVisible)
                        reportLogger.info("Popular Lease links are visible");

                // Verify property link redirects to SRP according to locality
                boolean searchLinkRedirect = commercialPage.verifyPopularSearchLinkRedirection();
                softAssert.assertTrue(searchLinkRedirect, "Popular search link redirection failed");
                if (searchLinkRedirect)
                        reportLogger.info("Popular search link redirects to SRP according to locality");

                softAssert.assertAll();
        }
}
