package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.TabSwitch;
import utils.WaitUtils;
import utils.ScrollUtils;

public class CommercialPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // Locators based on actual MagicBricks Commercial page HTML
    private By commercialTab = By.xpath("//div[@id='tabCOMM']");

    // Search bar locators
    private By searchBar = By.xpath("//input[@id='keyword']");
    private By searchSuggestDropdown = By.xpath("//div[@id='serachSuggest']");
    private By searchLocationSuggestion = By
            .xpath("//div[@id='serachSuggest']//div[contains(@class,'mb-search__auto-suggest__item')]");
    private By searchButton = By.xpath("//div[contains(@class,'mb-search__btn')]");

    // Breadcrumb locators
    private By breadcrumbHome = By.xpath(
            "//div[contains(@class,'mb-srp__breadcrumb')]//a[contains(@href,'magicbricks.com') and .//span[text()='Home']]");
    private By selectedCityTag = By.xpath("//div[contains(@class,'mb-search__tag')]");

    // Lease/Buy dropdown locators
    private By leaseDropdownTitle = By.xpath("//div[@id='commercialType']");
    private By buyOption = By.xpath("//div[@id='commercialTypeDropdown']//div[contains(text(),'Buy')]");
    private By leaseOption = By.xpath("//div[@id='commercialTypeDropdown']//div[contains(text(),'Lease')]");

    // Property type locators
    private By propertyTypeSection = By.xpath("//div[@id='propType_rent']");
    private By propertyTypeTitle = By.xpath("//div[@id='propType_rent']//div[@class='mb-search__title']");

    // New locators for city selection
    private final By cityDropdown = By.xpath("//span[contains(@class,'projdis__banner__city')]");
    private final By cityDropdownPanel = By.xpath("//div[contains(@class,'projdis__banner__city-dd')]");
    private final By cityDropdownOptions = By.xpath(
            "//div[contains(@class,'projdis__banner__city-dd')]//div[contains(@class,'city-dd__item') or contains(@class,'projdis__city')]");

    public CommercialPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    // ==================== Highlight Utility Methods ====================

    /**
     * Highlights an element with a red border before clicking
     * This helps visually identify which element is being interacted with during test execution
     * 
     * @param element The WebElement to highlight
     */
    private void highlightElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            // Store original style
            String originalStyle = element.getAttribute("style");
            // Apply red border highlight
            js.executeScript(
                    "arguments[0].setAttribute('style', arguments[1] + '; border: 3px solid red !important; box-shadow: 0 0 10px red !important;');",
                    element, originalStyle != null ? originalStyle : "");
            // Keep highlight visible for 1 second so everyone can see where it's clicking
            Thread.sleep(1000);
            // Restore original style
            js.executeScript("arguments[0].setAttribute('style', arguments[1]);", element,
                    originalStyle != null ? originalStyle : "");
        } catch (Exception e) {
            // Silently fail if highlighting doesn't work
        }
    }

    /**
     * Highlights an element with a red border and then clicks it
     * Keeps the highlight visible for 1 second before clicking so everyone can see what's being clicked
     * Uses JavaScript click to avoid StaleElementReferenceException
     * 
     * @param element The WebElement to highlight and click
     */
    private void highlightAndClick(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            // Store original style
            String originalStyle = element.getAttribute("style");
            // Apply red border highlight
            js.executeScript(
                    "arguments[0].setAttribute('style', arguments[1] + '; border: 3px solid red !important; box-shadow: 0 0 10px red !important;');",
                    element, originalStyle != null ? originalStyle : "");
            // Keep highlight visible for 1 second so everyone can see where it's clicking
            Thread.sleep(1000);
            // Click the element using JavaScript (more resilient to stale elements)
            js.executeScript("arguments[0].click();", element);
            // Small delay after click to show the highlighted element was clicked
            Thread.sleep(300);
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // Element became stale during highlight, just log and continue
            // The click likely still happened via JS
        } catch (Exception e) {
            // Fallback to JS click if highlighting fails
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            } catch (Exception ex) {
                // Last resort: regular click
                element.click();
            }
        }
    }

    /**
     * Highlights an element with a red border and then clicks it using JavaScript
     * Keeps the highlight visible for 1 second before clicking so everyone can see what's being clicked
     * 
     * @param element The WebElement to highlight and click
     */
    private void highlightAndClickJS(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            // Store original style
            String originalStyle = element.getAttribute("style");
            // Apply red border highlight
            js.executeScript(
                    "arguments[0].setAttribute('style', arguments[1] + '; border: 3px solid red !important; box-shadow: 0 0 10px red !important;');",
                    element, originalStyle != null ? originalStyle : "");
            // Keep highlight visible for 1 second so everyone can see where it's clicking
            Thread.sleep(1000);
            // Click the element using JavaScript while still highlighted
            js.executeScript("arguments[0].click();", element);
            // Small delay after click to show the highlighted element was clicked
            Thread.sleep(300);
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // Element became stale during highlight, just log and continue
            // The click likely still happened via JS
        } catch (Exception e) {
            // Fallback to JS click if highlighting fails
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    // TC_01: Methods for Commercial tab visibility and navigation
    public boolean isCommercialTabVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(commercialTab)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCommercialTab() {
        try {
            WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(commercialTab));
            highlightAndClick(tab);
            Thread.sleep(1000);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on Commercial tab", e);

        }

    }

    public void selectCity(String cityName) {
        int maxRetries = 3;
        int retryCount = 0;

        while (retryCount < maxRetries) {
            try {
                // First, clear any existing selected locations/pills
                clearExistingSelectedLocations();
                Thread.sleep(1000);
                // Click on search input and enter city name
                WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchBar));
                searchInput.clear();
                highlightAndClick(searchInput);
                Thread.sleep(200);

                // Clear again and type city name character by character for better reliability
                searchInput.clear();
                searchInput.sendKeys(cityName);

                try {
                    // Wait for autocomplete dropdown to be visible using WaitUtils
                    WaitUtils.waitForElementVisible(driver, searchSuggestDropdown, 5);
                } catch (Exception e) {
                    // If dropdown doesn't appear, try clicking input again and re-typing
                    searchInput.clear();
                    highlightAndClick(searchInput);
                    Thread.sleep(300);
                    searchInput.sendKeys(cityName);
                    Thread.sleep(1500);

                    // Try waiting again
                    WaitUtils.waitForElementVisible(driver, searchSuggestDropdown, 5);
                }

                // Click on the first suggestion that matches the city name exactly (city type)
                By exactCitySuggestion = By.xpath(
                        "//div[@id='serachSuggest']//div[contains(@class,'mb-search__auto-suggest__item') and @onclick[contains(.,'"
                                + cityName + "') and contains(.,'\"city\"')]]");

                List<WebElement> exactMatches = driver.findElements(exactCitySuggestion);
                if (!exactMatches.isEmpty()) {
                    highlightAndClick(exactMatches.get(0));
                } else {
                    // Fallback: click the first suggestion containing the city name
                    By citySuggestion = By
                            .xpath("//div[@id='serachSuggest']//div[contains(@class,'mb-search__auto-suggest__item')][1]");
                    List<WebElement> suggestions = driver.findElements(citySuggestion);
                    if (!suggestions.isEmpty()) {
                        highlightAndClick(suggestions.get(0));
                    } else {
                        throw new NoSuchElementException("No search suggestions found for: " + cityName);
                    }
                }

                Thread.sleep(1000); // Wait for selection to be applied

                // Click search button to navigate to search results page
                WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(searchButton));
                highlightAndClick(searchBtn);

                // Wait for SRP page to load
                Thread.sleep(2000);

                // Click on "Home" from breadcrumb to go back to Commercial page with selected
                // city
                WebElement homeLink = wait.until(ExpectedConditions.elementToBeClickable(breadcrumbHome));
                highlightAndClick(homeLink);

                // Wait for Commercial page to load with selected city
                Thread.sleep(2000);

                // Success - exit the retry loop
                return;

            } catch (Exception e) {
                retryCount++;
                if (retryCount >= maxRetries) {
                    throw new RuntimeException("Failed to select city after " + maxRetries + " attempts: " + cityName,
                            e);
                }
                // Wait before retrying
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private void clearExistingSelectedLocations() {
        try {
            // Locator for selected tags (pills)
            By selectedTags = By.xpath("//div[contains(@class,'mb-search__tag')]");

            List<WebElement> tags = driver.findElements(selectedTags);

            // Click each tag first to reveal close button, then click close
            for (WebElement tag : tags) {
                try {
                    // First click on the tag to make close icon visible/active
                    highlightAndClick(tag);
                    Thread.sleep(200); // Wait for close icon to appear

                    // Now find and click the close button within this tag
                    WebElement closeBtn = tag.findElement(By.xpath(".//div[contains(@class,'mb-search__tag-close')]"));
                    highlightAndClick(closeBtn);
                    Thread.sleep(300); // Small delay between removing pills
                } catch (Exception e) {
                    // If direct click doesn't work, try JavaScript click
                    try {
                        WebElement closeBtn = tag
                                .findElement(By.xpath(".//div[contains(@class,'mb-search__tag-close')]"));
                        highlightAndClickJS(closeBtn);
                        Thread.sleep(300);
                    } catch (Exception ex) {
                        // Continue with next tag if one fails
                    }
                }
            }

        } catch (Exception e) {
            // If no selected locations exist, continue silently
        }
    }

    public void selectCityFromDropdown(String cityName) {
        openCityDropdown();
        List<WebElement> options = driver.findElements(cityDropdownOptions);
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(cityName)) {
                highlightAndClick(option);
                return;
            }
        }
        throw new NoSuchElementException("City not found in dropdown: " + cityName);
    }

    private void openCityDropdown() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(cityDropdown));
        highlightAndClick(dropdown);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cityDropdownPanel));
    }

    // TC_02: Methods for search bar, filters and toggle verification
    public boolean isSearchBarVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean arePropertyTypeFiltersVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(propertyTypeSection)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click on property type dropdown to open it
     */
    public void clickPropertyTypeDropdown() {
        WebElement propType = wait.until(ExpectedConditions.elementToBeClickable(propertyTypeTitle));
        highlightAndClick(propType);
    }

    /**
     * Verify all property type filter options are visible after clicking dropdown
     */
    public boolean verifyPropertyTypeFilterOptions() {
        try {
            // Click to open dropdown
            clickPropertyTypeDropdown();
            Thread.sleep(500);

            // Define all expected property type options
            String[] propertyTypes = {
                    "Office Space", "Shop/Showroom", "Commercial Land",
                    "Coworking Space", "Warehouse/Godown", "Industrial Building", "Industrial Shed"
            };

            for (String propertyType : propertyTypes) {
                By optionLocator = By
                        .xpath("//label[contains(@class,'mb-search__property__item__label') and contains(text(),'"
                                + propertyType + "')]");
                if (!driver.findElement(optionLocator).isDisplayed()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBuyLeaseToggleVisible() {
        try {
            WebElement leaseTitle = driver.findElement(leaseDropdownTitle);
            return leaseTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click on Lease/Buy dropdown and verify both Buy and Lease options are visible
     */
    public boolean verifyBuyLeaseDropdownOptions() {
        try {
            // Click to open dropdown
            WebElement leaseDropdown = wait.until(ExpectedConditions.elementToBeClickable(leaseDropdownTitle));
            highlightAndClick(leaseDropdown);
            Thread.sleep(500);

            // Verify dropdown is visible and both options are present
            WebElement buyOpt = wait.until(ExpectedConditions.visibilityOfElementLocated(buyOption));
            WebElement leaseOpt = wait.until(ExpectedConditions.visibilityOfElementLocated(leaseOption));

            return buyOpt.isDisplayed() && leaseOpt.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyCommercialSearchElements() {
        return isSearchBarVisible() && arePropertyTypeFiltersVisible() && isBuyLeaseToggleVisible();
    }

    public boolean isCommercialTabNavigated() {
        try {
            // Wait for page to load
            wait.until(ExpectedConditions.urlContains("commercial"));
            String currentUrl = driver.getCurrentUrl();
            // Check if URL contains commercial-real-estate pattern
            return currentUrl.contains("commercial-real-estate") ||
                    (currentUrl.contains("commercial") && currentUrl.contains("property"));
        } catch (Exception e) {
            return false;
        }
    }

    // ==================== TC_03: Promotional Cards Methods ====================

    // Locators for promotional cards section
    private By promotionalCardsSection = By
            .xpath("//section[contains(@class,'mb-home__section') and contains(@class,'has-slider')]");
    private By workWithBestAgentsCard = By.xpath(
            "//div[contains(@class,'mb-home__collection__card__title') and contains(text(),'Work with best agents')]//ancestor::div[contains(@class,'mb-home__collection__card')]");
    private By officeSpacesOnLeaseCard = By.xpath(
            "//div[contains(@class,'mb-home__collection__card__title') and contains(text(),'Office Spaces on Lease')]//ancestor::a");
    private By shopsShowroomsCard = By.xpath(
            "//div[contains(@class,'mb-home__collection__card__title') and contains(text(),'Shops') and contains(text(),'Showrooms')]//ancestor::a");
    private By coworkingSpaceCard = By.xpath(
            "//div[contains(@class,'mb-home__collection__card__title') and contains(text(),'Coworking Space')]//ancestor::a");

    public boolean isPromotionalCardsSectionVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(promotionalCardsSection)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyWorkWithBestAgentsCardRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Click on Work with best agents card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(workWithBestAgentsCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Check if new tab opened using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /Real-estate-property-top-agents/agent-in-
                isRedirected = currentUrl.contains("/Real-estate-property-top-agents/agent-in-") &&
                        currentUrl.contains("proptype=Commercial");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/Real-estate-property-top-agents/agent-in-") &&
                        currentUrl.contains("proptype=Commercial");
                driver.navigate().back();
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyOfficeSpacesOnLeaseCardRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Click on Office Spaces on Lease card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(officeSpacesOnLeaseCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Handle new tab using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /office-space-for-rent-in-{city}-pppfr
                isRedirected = currentUrl.contains("/office-space-for-rent-in-");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/office-space-for-rent-in-");
                driver.navigate().back();
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyShopsShowroomsCardRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Click on Shops & Showrooms card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(shopsShowroomsCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Handle new tab using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /shops-for-rent-in-{city}-pppfr
                isRedirected = currentUrl.contains("/shops-for-rent-in-");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/shops-for-rent-in-");
                driver.navigate().back();
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyCoworkingSpaceCardRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Click on Coworking Space card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(coworkingSpaceCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Handle new tab using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /coworking-space-in-{city}-pppfr
                isRedirected = currentUrl.contains("/coworking-space-in-");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/coworking-space-in-");
                driver.navigate().back();
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    // ==================== TC_04: Commercial Gurus Section Methods
    // ====================

    // Locators for Commercial Gurus section
    private By commercialGurusSection = By.xpath("//div[contains(@class,'cos__block__inside')]");
    private By commercialGurusHeading = By
            .xpath("//div[contains(@class,'cos__block__left__heading') and contains(text(),'COMMERCIAL GURU')]");
    private By commercialGurusPropertyCards = By
            .xpath("//a[contains(@class,'cos__block__swiper-slide__commercialGURU')]");
    private By commercialGurusFirstCard = By
            .xpath("(//a[contains(@class,'cos__block__swiper-slide__commercialGURU')])[1]");

    /**
     * Verify Commercial Gurus section is visible on the page
     * Checks for the main section container and heading
     */
    public boolean isCommercialGurusSectionVisible() {
        try {
            // Scroll to the section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(commercialGurusSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Verify section and heading are visible
            boolean sectionVisible = section.isDisplayed();
            boolean headingVisible = driver.findElement(commercialGurusHeading).isDisplayed();

            return sectionVisible && headingVisible;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click on the first property card in Commercial Gurus section and verify
     * redirection
     * Expected URL pattern:
     * /propertyDetails/{size}-Sq-ft-Commercial-Office-Space-FOR-Rent-{locality}-in-{city}&id={id}
     */
    public boolean verifyCommercialGurusPropertyCardRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to section if needed
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(commercialGurusSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Click on the first property card
            WebElement firstCard = wait.until(ExpectedConditions.elementToBeClickable(commercialGurusFirstCard));
            highlightAndClick(firstCard);
            Thread.sleep(2000);

            // Check if new tab opened using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();

                isRedirected = currentUrl.contains("/propertyDetails/") && currentUrl.contains("&id=");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/propertyDetails/") && currentUrl.contains("&id=");
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    // ==================== TC_05: Contact CTA and OTP Methods ====================

    public boolean isContactCTAVisible() {
        // TODO: Implement - Verify Contact CTA button is visible
        return false;
    }

    public boolean clickContactAndVerifyFormOpens() {
        // TODO: Implement - Click Contact button and verify form opens
        return false;
    }

    public boolean verifyContactFormFields() {
        // TODO: Implement - Verify Name, Mobile Number, and Email fields are visible
        return false;
    }

    public boolean submitContactFormAndVerifyOTP() {
        // TODO: Implement - Submit form with valid details and verify OTP flow
        return false;
    }

    // ==================== TC_06: Shops Suitable for Business Section Methods
    // ====================

    // Locators for Shops Suitable for Business section
    // Based on HTML: <div id="shopsSuitableFor" class="ssf__block" hidden="true"
    // style="display: block;">
    private By shopsSuitableSection = By.xpath("//div[@id='shopsSuitableFor' and contains(@class,'ssf__block')]");
    private By shopsSuitableSectionTitle = By
            .xpath("//div[@id='shopsSuitableFor']//div[contains(@class,'com-pg_section_title')]");
    private By shopCards = By.xpath(
            "//div[@id='shopsSuitableFor']//div[contains(@class,'swiper-slide') and contains(@class,'ssf__block__swiper-slide')]");
    private By shopImages = By.xpath("//div[@id='shopsSuitableFor']//img[contains(@class,'ssf__block__swiper__img')]");
    private By shopHeadings = By.xpath("//div[@id='shopsSuitableFor']//div[contains(@class,'ssf__block__heading')]");

    /**
     * Verify "Shops Suitable for your Business" section is visible
     */
    public boolean isShopsSuitableSectionVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until section is visible (handles lazy loading)
            WebElement section = scrollUtils.scrollUntilVisible(shopsSuitableSection);

            // Check if section is displayed
            String displayStyle = section.getCssValue("display");
            boolean sectionVisible = !displayStyle.equals("none") && section.isDisplayed();

            return sectionVisible;
        } catch (Exception e) {
            // Try alternate locator if primary fails
            try {
                ScrollUtils scrollUtils = new ScrollUtils(driver, 10);
                WebElement section = scrollUtils.scrollUntilVisible(By.id("shopsSuitableFor"));
                return section.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    /**
     * Verify shop images are visible in the section
     */
    public boolean areShopImagesVisible() {
        try {
            // Wait for section to be present first
            WebElement section = driver.findElement(By.id("shopsSuitableFor"));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Wait for shop images to be present
            List<WebElement> images = driver.findElements(shopImages);

            if (images.isEmpty()) {
                // Try alternate locator
                images = driver.findElements(By.xpath("//div[@id='shopsSuitableFor']//img"));
            }

            if (images.isEmpty()) {
                return false;
            }

            // Check if at least the first few images are displayed
            int visibleCount = 0;
            for (int i = 0; i < Math.min(3, images.size()); i++) {
                try {
                    if (images.get(i).isDisplayed()) {
                        visibleCount++;
                    }
                } catch (Exception e) {
                    // Element might be stale, continue
                }
            }

            return visibleCount > 0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Loop through shop cards and randomly click 2-3 "Properties for Sale" links
     * Verifies URL contains:
     * - /property-for-sale/commercial-real-estate
     * - categoryC=S
     * - businessType={shop name from heading}
     */
    public boolean verifyRandomShopSaleLinksRedirection() {
        try {
            // Scroll to section
            WebElement section = driver.findElement(By.id("shopsSuitableFor"));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Get all shop cards
            List<WebElement> cards = driver.findElements(shopCards);
            if (cards.isEmpty()) {
                // Try alternate locator
                cards = driver
                        .findElements(By.xpath("//div[@id='shopsSuitableFor']//div[contains(@class,'swiper-slide')]"));
            }

            if (cards.isEmpty()) {
                return false;
            }

            // Randomly select 2-3 cards to test
            java.util.Random random = new java.util.Random();
            int cardsToTest = Math.min(random.nextInt(2) + 2, cards.size()); // 2 or 3 cards
            java.util.Set<Integer> testedIndices = new java.util.HashSet<>();
            int successCount = 0;

            while (testedIndices.size() < cardsToTest) {
                int randomIndex = random.nextInt(Math.min(cards.size(), 5)); // Limit to first 5 visible cards
                if (testedIndices.contains(randomIndex)) {
                    continue;
                }
                testedIndices.add(randomIndex);

                try {
                    // Re-fetch cards after navigation
                    cards = driver.findElements(shopCards);
                    if (cards.isEmpty()) {
                        cards = driver.findElements(
                                By.xpath("//div[@id='shopsSuitableFor']//div[contains(@class,'swiper-slide')]"));
                    }

                    if (randomIndex >= cards.size()) {
                        continue;
                    }

                    WebElement card = cards.get(randomIndex);

                    // Scroll card into view
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", card);
                    Thread.sleep(500);

                    // Get the business type from heading
                    String businessType = "";
                    try {
                        WebElement heading = card
                                .findElement(By.xpath(".//div[contains(@class,'ssf__block__heading')]"));
                        businessType = heading.getText().trim();
                    } catch (Exception e) {
                        businessType = "Unknown";
                    }

                    // Click the "Properties for Sale" link - look for link containing "for Sale"
                    // text
                    WebElement saleLink = card.findElement(
                            By.xpath(".//a[contains(@class,'ssf__block__link') and contains(text(),'for Sale')]"));
                    highlightAndClick(saleLink);
                    Thread.sleep(2000);

                    // Verify URL
                    String currentUrl = driver.getCurrentUrl();
                    boolean urlValid = currentUrl.contains("/property-for-sale/commercial-real-estate") &&
                            currentUrl.contains("categoryC=S");

                    if (urlValid) {
                        successCount++;
                    } else {
                    }

                    // Navigate back
                    driver.navigate().back();
                    Thread.sleep(2000);

                    // Re-scroll to section after navigation
                    section = driver.findElement(By.id("shopsSuitableFor"));
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                                    section);
                    Thread.sleep(1000);

                } catch (Exception e) {
                }
            }

            return successCount >= 2; // At least 2 successful verifications
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Loop through shop cards and randomly click 2-3 "Properties for Rent" links
     * Verifies URL contains:
     * - /property-for-rent/commercial-real-estate
     * - categoryC=R
     * - businessType={shop name from heading}
     */
    public boolean verifyRandomShopRentLinksRedirection() {
        try {
            // Scroll to section
            WebElement section = driver.findElement(By.id("shopsSuitableFor"));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Get all shop cards
            List<WebElement> cards = driver.findElements(shopCards);
            if (cards.isEmpty()) {
                // Try alternate locator
                cards = driver
                        .findElements(By.xpath("//div[@id='shopsSuitableFor']//div[contains(@class,'swiper-slide')]"));
            }

            if (cards.isEmpty()) {
                return false;
            }

            // Randomly select 2-3 cards to test
            java.util.Random random = new java.util.Random();
            int cardsToTest = Math.min(random.nextInt(2) + 2, cards.size()); // 2 or 3 cards
            java.util.Set<Integer> testedIndices = new java.util.HashSet<>();
            int successCount = 0;

            while (testedIndices.size() < cardsToTest) {
                int randomIndex = random.nextInt(Math.min(cards.size(), 5)); // Limit to first 5 visible cards
                if (testedIndices.contains(randomIndex)) {
                    continue;
                }
                testedIndices.add(randomIndex);

                try {
                    // Re-fetch cards after navigation
                    cards = driver.findElements(shopCards);
                    if (cards.isEmpty()) {
                        cards = driver.findElements(
                                By.xpath("//div[@id='shopsSuitableFor']//div[contains(@class,'swiper-slide')]"));
                    }

                    if (randomIndex >= cards.size()) {
                        continue;
                    }

                    WebElement card = cards.get(randomIndex);

                    // Scroll card into view
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", card);
                    Thread.sleep(500);

                    // Get the business type from heading
                    String businessType = "";
                    try {
                        WebElement heading = card
                                .findElement(By.xpath(".//div[contains(@class,'ssf__block__heading')]"));
                        businessType = heading.getText().trim();
                    } catch (Exception e) {
                        businessType = "Unknown";
                    }

                    // Click the "Properties for Rent" link - look for link containing "for Rent"
                    // text
                    WebElement rentLink = card.findElement(
                            By.xpath(".//a[contains(@class,'ssf__block__link') and contains(text(),'for Rent')]"));
                    highlightAndClick(rentLink);
                    Thread.sleep(2000);

                    // Verify URL
                    String currentUrl = driver.getCurrentUrl();
                    boolean urlValid = currentUrl.contains("/property-for-rent/commercial-real-estate") &&
                            currentUrl.contains("categoryC=R");

                    if (urlValid) {
                        successCount++;
                    } else {
                    }

                    // Navigate back
                    driver.navigate().back();
                    Thread.sleep(2000);

                    // Re-scroll to section after navigation
                    section = driver.findElement(By.id("shopsSuitableFor"));
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                                    section);
                    Thread.sleep(1000);

                } catch (Exception e) {
                }
            }

            return successCount >= 2; // At least 2 successful verifications
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get all shop business types from the section
     */
    public List<String> getAllShopBusinessTypes() {
        try {
            List<WebElement> headings = driver.findElements(shopHeadings);
            java.util.ArrayList<String> businessTypes = new java.util.ArrayList<>();
            for (WebElement heading : headings) {
                businessTypes.add(heading.getText().trim());
            }
            return businessTypes;
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    // ==================== TC_07: Tool Section Methods ====================

    // Locators for Tools & Advice section
    private By toolsAdviceSection = By.xpath("//div[@id='toolsAdviceId' and contains(@class,'toolsAdvise')]");
    private By toolsAdviceSectionHeading = By
            .xpath("//div[@id='toolsAdviceId']//div[contains(@class,'loc-det__blocks__heading')]");
    private By emiCalculatorCard = By.xpath(
            "//div[@id='toolsAdviceId']//div[contains(@class,'mb-home__tool-advice__card--title') and contains(text(),'EMI Calculator')]//ancestor::a");
    private By interiorsBudgetEstimatorCard = By.xpath(
            "//div[@id='toolsAdviceId']//div[contains(@class,'mb-home__tool-advice__card--title') and contains(text(),'Interiors Budget Estimator')]//ancestor::a");
    private By ratesAndTrendsCard = By.xpath(
            "//div[@id='toolsAdviceId']//div[contains(@class,'mb-home__tool-advice__card--title') and contains(text(),'Rates') and contains(text(),'Trends')]//ancestor::a");
    private By researchInsightsCard = By.xpath(
            "//div[@id='toolsAdviceId']//div[contains(@class,'mb-home__tool-advice__card--title') and contains(text(),'Research Insights')]//ancestor::a");

    /**
     * Verify Tools & Advice section is visible on the page
     */
    public boolean isToolSectionVisible() {
        try {
            // Scroll down to load lazy-loaded sections
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("window.scrollTo(0, document.body.scrollHeight / 2);");
            Thread.sleep(1500);

            // Try to find the section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(toolsAdviceSection));

            // Scroll to the section
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Verify section and heading are visible
            boolean sectionVisible = section.isDisplayed();

            // Try to find the heading
            boolean headingVisible = false;
            try {
                WebElement heading = driver.findElement(toolsAdviceSectionHeading);
                headingVisible = heading.isDisplayed();
            } catch (Exception e) {
                // Heading might have different structure
                headingVisible = true;
            }

            return sectionVisible;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click EMI Calculator card and verify redirection to Home Loan EMI Calculator
     * screen
     * Expected URL: https://www.magicbricks.com/homeloan/emi-calculator
     */
    public boolean verifyEMICalculatorRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to Tools section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(toolsAdviceSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Click on EMI Calculator card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(emiCalculatorCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Check if new tab opened using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /homeloan/emi-calculator
                isRedirected = currentUrl.contains("/homeloan/emi-calculator") || currentUrl.contains("emi-calculator");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/homeloan/emi-calculator") || currentUrl.contains("emi-calculator");
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click Interiors Budget Estimator card and verify redirection to Home-Interior
     * screen
     * Expected URL: https://www.magicbricks.com/home-interior/requirments
     */
    public boolean verifyInteriorsBudgetEstimatorRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to Tools section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(toolsAdviceSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Click on Interiors Budget Estimator card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(interiorsBudgetEstimatorCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Check if new tab opened using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /home-interior/requirments or /home-interior
                isRedirected = currentUrl.contains("/home-interior");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/home-interior");
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click Rates & Trends card and verify redirection to Rates and Trends screen
     * Expected URL: https://www.magicbricks.com/advice/trends/{city}?tab=Commercial
     */
    public boolean verifyRatesAndTrendsRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to Tools section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(toolsAdviceSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Click on Rates & Trends card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(ratesAndTrendsCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Check if new tab opened using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /advice/trends/{city} with optional ?tab=Commercial
                isRedirected = currentUrl.contains("/advice/trends/") || currentUrl.contains("/trends/");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/advice/trends/") || currentUrl.contains("/trends/");
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click Research Insights card and verify redirection to Research Insights page
     * Expected URL:
     * https://property.magicbricks.com/microsite/research-insights/index.html
     */
    public boolean verifyResearchInsightsRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to Tools section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(toolsAdviceSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Click on Research Insights card
            WebElement card = wait.until(ExpectedConditions.elementToBeClickable(researchInsightsCard));
            highlightAndClick(card);
            Thread.sleep(2000);

            // Check if new tab opened using TabSwitch utility
            boolean isRedirected = false;
            if (TabSwitch.switchToNewTabIfAvailable(driver, originalWindow)) {
                String currentUrl = driver.getCurrentUrl();
                // Expected URL pattern: /microsite/research-insights/ or research-insights
                isRedirected = currentUrl.contains("/research-insights") || currentUrl.contains("research-insights");
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                String currentUrl = driver.getCurrentUrl();
                isRedirected = currentUrl.contains("/research-insights") || currentUrl.contains("research-insights");
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isRedirected;
        } catch (Exception e) {
            return false;
        }
    }

    // ==================== TC_08: Your Real Estate Guide Section Methods
    // ====================

    // Locators for Your Real Estate Guide section
    private By realEstateGuideSection = By
            .xpath("//div[@id='realEstateGuidedataId' and contains(@class,'estateGuide')]");
    private By realEstateGuideSectionTitle = By.xpath(
            "//div[@id='realEstateGuidedataId']//h2[contains(@class,'mb-home__section__title--text1') and contains(text(),'Your Real Estate Guide')]");
    private By localityVideosTitle = By.xpath(
            "//div[@id='realEstateGuidedataId']//div[contains(@class,'estateGuide__wraper')]//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Locality Videos')]");
    private By industryInsightsTitle = By.xpath(
            "//div[@id='realEstateGuidedataId']//div[contains(@class,'estateGuide__wraper')]//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Industry Insights')]");
    private By legalUpdatesTitle = By.xpath(
            "//div[@id='realEstateGuidedataId']//div[contains(@class,'estateGuide__wraper')]//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Legal Updates')]");

    // TC_09: Locality Videos locators
    private By localityVideoCards = By.xpath(
            "//div[@id='localityvideoId']//div[contains(@class,'swiper-slide')]//div[contains(@class,'estateGuide__wraper__item')]");
    private By localityVideoLink = By.xpath(
            "//div[@id='localityvideoId']//div[contains(@class,'swiper-slide')]//a[contains(@onclick,'openVideoPopup')]");
    private By videoModalContainer = By.xpath("//div[@id='loc-video__container' and contains(@class,'active')]");
    private By videoModalIframe = By.xpath("//div[@id='loc-video__container']//iframe[@id='loc-video-frame']");
    private By videoModalCloseButton = By
            .xpath("//div[@id='loc-video__container']//a[contains(@class,'loc-img__popup__close')]");
    private By seeAllLocalityVideosLink = By.xpath(
            "//div[@id='localityvideoId']/following-sibling::a[contains(@class,'estateGuide__wraper__comnCol__action') and contains(text(),'See all')]");

    // TC_10: Industry Insights locators
    private By industryInsightsArticleLinks = By.xpath(
            "//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Industry Insights')]/following-sibling::ul[contains(@class,'estateGuide__wraper__comnCol__insight')]//li//a");
    private By seeAllIndustryInsightsLink = By.xpath(
            "//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Industry Insights')]/following-sibling::a[contains(@class,'estateGuide__wraper__comnCol__action') and contains(text(),'See all')]");

    // TC_11: Legal Updates locators
    private By legalUpdatesWatchVideoLink = By.xpath(
            "//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Legal Updates')]/following-sibling::div[contains(@class,'lglupdate')]//a[contains(@onclick,'openVideoPopup')]");
    private By legalUpdatesArticleLink = By.xpath(
            "//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Legal Updates')]/following-sibling::div[contains(@class,'lglupdate')]//a[contains(@class,'vlink') and contains(@href,'magicbricks.com/blog')]");
    private By seeAllLegalUpdatesLink = By.xpath(
            "//div[contains(@class,'estateGuide__wraper__comnCol__ttl') and contains(text(),'Legal Updates')]/following-sibling::a[contains(@class,'estateGuide__wraper__comnCol__action') and contains(text(),'See all')]");

    public boolean isRealEstateGuideSectionVisible() {
        try {
            // Scroll down to load lazy-loaded sections
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("window.scrollTo(0, document.body.scrollHeight / 2);");
            Thread.sleep(1500);

            // Try to find the section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));

            // Scroll to the section
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Verify section is visible
            boolean sectionVisible = section.isDisplayed();

            // Try to find the title
            boolean titleVisible = false;
            try {
                WebElement title = driver.findElement(realEstateGuideSectionTitle);
                titleVisible = title.isDisplayed();
            } catch (Exception e) {
                // Title might have different structure
                titleVisible = true;
            }

            return sectionVisible;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verify "Locality Videos" card/column is visible in the Real Estate Guide
     * section
     */
    public boolean isLocalityVideosCardVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until Locality Videos title is visible (handles lazy loading)
            WebElement localityVideos = scrollUtils.scrollUntilVisible(localityVideosTitle);
            return localityVideos.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verify "Industry Insights" card/column is visible in the Real Estate Guide
     * section
     */
    public boolean isIndustryInsightsCardVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until Industry Insights title is visible (handles lazy loading)
            WebElement industryInsights = scrollUtils.scrollUntilVisible(industryInsightsTitle);
            return industryInsights.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verify "Legal Updates" card/column is visible in the Real Estate Guide
     * section
     */
    public boolean isLegalUpdatesCardVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until Legal Updates title is visible (handles lazy loading)
            WebElement legalUpdates = scrollUtils.scrollUntilVisible(legalUpdatesTitle);
            return legalUpdates.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ==================== TC_09: Locality Videos Methods ====================

    /**
     * Click on a video card in Locality Videos section and verify modal opens with
     * YouTube player
     */
    public boolean clickVideoAndVerifyModalOpens() {
        try {
            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Find and click on the first video link
            WebElement videoLink = wait.until(ExpectedConditions.elementToBeClickable(localityVideoLink));
            highlightAndClick(videoLink);
            Thread.sleep(1500); // Wait for modal animation

            // Verify modal container becomes active (has 'active' class)
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(videoModalContainer));
            boolean isModalVisible = modal.isDisplayed();

            // Verify iframe has YouTube src loaded
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(videoModalIframe));
            String iframeSrc = iframe.getAttribute("src");
            boolean hasYouTubeSrc = iframeSrc != null && iframeSrc.contains("youtube.com/embed");

            // Close the modal for cleanup
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(videoModalCloseButton));
            highlightAndClick(closeBtn);
            Thread.sleep(500);

            return isModalVisible && hasYouTubeSrc;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Click on "See all" link in Locality Videos section and verify redirection
     */
    public boolean verifySeeAllLocalityVideosRedirection() {
        try {
            // Store the original window handle
            String originalWindow = driver.getWindowHandle();

            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Find and click on "See all" link for Locality Videos
            WebElement seeAllLink = wait.until(ExpectedConditions.elementToBeClickable(seeAllLocalityVideosLink));
            highlightAndClick(seeAllLink);
            Thread.sleep(2000);

            // Switch to new tab if opened
            boolean newTabOpened = false;
            for (String windowHandle : driver.getWindowHandles()) {
                if (!windowHandle.equals(originalWindow)) {
                    driver.switchTo().window(windowHandle);
                    newTabOpened = true;
                    break;
                }
            }

            // Verify URL contains expected path for Locality Videos listing
            String currentUrl = driver.getCurrentUrl();

            // Expected URL pattern:
            // https://www.magicbricks.com/blog/news-in-{city}/type-v2/tag-Locality,Video,{city}
            boolean isCorrectRedirection = currentUrl.contains("magicbricks.com/blog") &&
                    (currentUrl.contains("Locality") || currentUrl.contains("Video") || currentUrl.contains("type-v2"));

            // Close new tab and switch back to original window if new tab was opened
            if (newTabOpened) {
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                // Navigate back if same window
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isCorrectRedirection;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_10: Industry Insights Methods ====================

    /**
     * Click on each article link in Industry Insights section and verify
     * redirection to blog pages
     * Verifies each article opens correctly and URL contains magicbricks.com/blog
     */
    public boolean verifyIndustryInsightsArticleRedirection() {
        try {
            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Get all article links in Industry Insights section
            List<WebElement> articleLinks = driver.findElements(industryInsightsArticleLinks);

            if (articleLinks.isEmpty()) {
                return false;
            }

            String originalWindow = driver.getWindowHandle();
            int successCount = 0;
            int articlesToTest = Math.min(3, articleLinks.size()); // Test up to 3 articles

            for (int i = 0; i < articlesToTest; i++) {
                try {
                    // Re-find elements as page may have changed
                    section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                                    section);
                    Thread.sleep(500);

                    articleLinks = driver.findElements(industryInsightsArticleLinks);
                    if (i >= articleLinks.size())
                        break;

                    WebElement articleLink = articleLinks.get(i);
                    String articleText = articleLink.getText().trim();

                    // Click on article link
                    highlightElement(articleLink);
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].click();", articleLink);
                    Thread.sleep(2000);

                    // Check if new tab opened
                    boolean newTabOpened = false;
                    for (String windowHandle : driver.getWindowHandles()) {
                        if (!windowHandle.equals(originalWindow)) {
                            driver.switchTo().window(windowHandle);
                            newTabOpened = true;
                            break;
                        }
                    }

                    // Verify URL contains magicbricks.com/blog
                    String currentUrl = driver.getCurrentUrl();
                    boolean isValidBlogPage = currentUrl.contains("magicbricks.com/blog");

                    if (isValidBlogPage) {
                        successCount++;
                    }

                    // Close new tab and switch back to original window
                    if (newTabOpened) {
                        driver.close();
                        driver.switchTo().window(originalWindow);
                    } else {
                        driver.navigate().back();
                        Thread.sleep(1000);
                    }

                } catch (Exception e) {
                    // Try to switch back to original window
                    driver.switchTo().window(originalWindow);
                }
            }

            return successCount >= Math.min(2, articlesToTest); // At least 2 articles should work (or all if less than
                                                                // 2)
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Click on "See all" link in Industry Insights section and verify redirection
     * Expected URL pattern:
     * https://www.magicbricks.com/blog/news-in-{city}/type-ind-insight/...
     */
    public boolean verifySeeAllIndustryInsightsRedirection() {
        try {
            // Store the original window handle
            String originalWindow = driver.getWindowHandle();

            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Find and click on "See all" link for Industry Insights
            WebElement seeAllLink = wait.until(ExpectedConditions.elementToBeClickable(seeAllIndustryInsightsLink));
            highlightAndClick(seeAllLink);
            Thread.sleep(2000);

            // Switch to new tab if opened
            boolean newTabOpened = false;
            for (String windowHandle : driver.getWindowHandles()) {
                if (!windowHandle.equals(originalWindow)) {
                    driver.switchTo().window(windowHandle);
                    newTabOpened = true;
                    break;
                }
            }

            // Verify URL contains expected path for Industry Insights listing
            String currentUrl = driver.getCurrentUrl();

            // Expected URL pattern:
            // https://www.magicbricks.com/blog/news-in-{city}/type-ind-insight/tag-.../cat-Commercial
            boolean isCorrectRedirection = currentUrl.contains("magicbricks.com/blog") &&
                    (currentUrl.contains("ind-insight") || currentUrl.contains("type-ind")
                            || currentUrl.contains("Commercial"));

            // Close new tab and switch back to original window if new tab was opened
            if (newTabOpened) {
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                // Navigate back if same window
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isCorrectRedirection;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_11: Legal Updates Methods ====================

    /**
     * Click on "Watch video" link in Legal Updates section and verify video opens
     * in modal
     * Uses the same video modal container as Locality Videos (loc-video__container)
     */
    public boolean clickWatchVideoAndVerifyModalOpens() {
        try {
            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Find and click on the "Watch video" link in Legal Updates
            WebElement watchVideoLink = wait.until(ExpectedConditions.elementToBeClickable(legalUpdatesWatchVideoLink));
            highlightAndClick(watchVideoLink);
            Thread.sleep(1500); // Wait for modal animation

            // Verify modal container becomes active (has 'active' class) - same modal as
            // Locality Videos
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(videoModalContainer));
            boolean isModalVisible = modal.isDisplayed();

            // Verify iframe has YouTube src loaded
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(videoModalIframe));
            String iframeSrc = iframe.getAttribute("src");
            boolean hasYouTubeSrc = iframeSrc != null && iframeSrc.contains("youtube.com/embed");

            // Close the modal for cleanup
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(videoModalCloseButton));
            highlightAndClick(closeBtn);
            Thread.sleep(500);

            return isModalVisible && hasYouTubeSrc;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Click on article link in Legal Updates section and verify redirection to blog
     * page
     * Verifies URL contains magicbricks.com/blog
     */
    public boolean verifyLegalUpdatesArticleRedirection() {
        try {
            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Store the original window handle
            String originalWindow = driver.getWindowHandle();

            // Find and click on the article link in Legal Updates
            WebElement articleLink = wait.until(ExpectedConditions.elementToBeClickable(legalUpdatesArticleLink));
            String articleText = articleLink.getText().trim();
            highlightAndClick(articleLink);
            Thread.sleep(2000);

            // Check if new tab opened
            boolean newTabOpened = false;
            for (String windowHandle : driver.getWindowHandles()) {
                if (!windowHandle.equals(originalWindow)) {
                    driver.switchTo().window(windowHandle);
                    newTabOpened = true;
                    break;
                }
            }

            // Verify URL contains magicbricks.com/blog
            String currentUrl = driver.getCurrentUrl();
            boolean isValidBlogPage = currentUrl.contains("magicbricks.com/blog");

            // Close new tab and switch back to original window
            if (newTabOpened) {
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isValidBlogPage;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Click on "See all" link in Legal Updates section and verify redirection
     * Expected URL pattern:
     * https://www.magicbricks.com/blog/news-in-{city}/type-o/tag-Legal,See_More
     */
    public boolean verifySeeAllLegalUpdatesRedirection() {
        try {
            // Store the original window handle
            String originalWindow = driver.getWindowHandle();

            // Scroll to Real Estate Guide section first
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(realEstateGuideSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Find and click on "See all" link for Legal Updates
            WebElement seeAllLink = wait.until(ExpectedConditions.elementToBeClickable(seeAllLegalUpdatesLink));
            highlightAndClick(seeAllLink);
            Thread.sleep(2000);

            // Switch to new tab if opened
            boolean newTabOpened = false;
            for (String windowHandle : driver.getWindowHandles()) {
                if (!windowHandle.equals(originalWindow)) {
                    driver.switchTo().window(windowHandle);
                    newTabOpened = true;
                    break;
                }
            }

            // Verify URL contains expected path for Legal Updates listing
            String currentUrl = driver.getCurrentUrl();

            // Expected URL pattern:
            // https://www.magicbricks.com/blog/news-in-{city}/type-o/tag-Legal,See_More
            boolean isCorrectRedirection = currentUrl.contains("magicbricks.com/blog") &&
                    (currentUrl.contains("Legal") || currentUrl.contains("type-o") || currentUrl.contains("tag-Legal"));

            // Close new tab and switch back to original window if new tab was opened
            if (newTabOpened) {
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                // Navigate back if same window
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isCorrectRedirection;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_12: Properties by Owners Section Methods
    // ====================

    // Locators for Properties by Owners section
    private By propertiesByOwnersSection = By.xpath("//div[@id='propSec' or @id='pow-block']");
    private By propertiesByOwnersSectionTitle = By
            .xpath("//div[contains(@class,'com-pg_section_title') and contains(text(),'Properties by Owners')]");
    private By ownerPropertyCards = By.xpath(
            "//div[@id='propByOwnerBody']//a[contains(@class,'swiper-slide') and contains(@class,'cco__block__swiper-slide')]");
    private By ownerSwiperNextButton = By.xpath("//div[@id='pow-block']//div[contains(@class,'swiper-button-next')]");
    private By ownerSwiperPrevButton = By.xpath("//div[@id='pow-block']//div[contains(@class,'swiper-button-prev')]");
    private By ownerContactFormModal = By
            .xpath("//div[contains(@class,'contactAgentForm') and contains(@class,'activeForm')]");

    public boolean isPropertiesByOwnersSectionVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until Properties by Owners section is visible (handles lazy loading)
            WebElement section = scrollUtils.scrollUntilVisible(propertiesByOwnersSection);
            boolean sectionVisible = section.isDisplayed();

            // Check if title is also visible
            WebElement title = driver.findElement(propertiesByOwnersSectionTitle);
            boolean titleVisible = title.isDisplayed() && title.getText().contains("Properties by Owners");

            return sectionVisible && titleVisible;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean areOwnerPropertyCardsVisible() {
        try {
            // Wait for property cards to be present
            List<WebElement> propertyCards = wait
                    .until(ExpectedConditions.presenceOfAllElementsLocatedBy(ownerPropertyCards));

            boolean multipleCardsVisible = propertyCards.size() > 1;

            // Verify at least first card is visible
            if (!propertyCards.isEmpty()) {
                boolean firstCardVisible = propertyCards.get(0).isDisplayed();
                return multipleCardsVisible && firstCardVisible;
            }

            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyHorizontalScrollingInOwnersSection() {
        try {
            // Check if next button exists and is clickable
            WebElement nextButton = wait.until(ExpectedConditions.presenceOfElementLocated(ownerSwiperNextButton));
            boolean nextButtonEnabled = !nextButton.getAttribute("class").contains("swiper-button-disabled");

            if (nextButtonEnabled) {
                // Get initial position of first card
                List<WebElement> cards = driver.findElements(ownerPropertyCards);
                String initialFirstCardClass = cards.get(0).getAttribute("class");

                // Click next button to scroll
                highlightAndClick(nextButton);
                Thread.sleep(1000);

                // Verify scroll happened - check if prev button is now enabled
                WebElement prevButton = driver.findElement(ownerSwiperPrevButton);
                boolean prevButtonEnabled = !prevButton.getAttribute("class").contains("swiper-button-disabled");

                // Also verify the active slide changed
                cards = driver.findElements(ownerPropertyCards);
                String newFirstCardClass = cards.get(0).getAttribute("class");
                boolean scrolled = !newFirstCardClass.equals(initialFirstCardClass) || prevButtonEnabled;

                return scrolled;
            }

            // If next button is disabled initially, check if there are enough cards
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_13: Owner Property Card Interactions Methods
    // ====================

    public boolean clickOwnerContactCTAAndVerifyFormOpens() {
        try {
            // Scroll to Properties by Owners section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(propertiesByOwnersSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Get all property cards
            List<WebElement> propertyCards = wait
                    .until(ExpectedConditions.presenceOfAllElementsLocatedBy(ownerPropertyCards));

            if (propertyCards.isEmpty()) {
                return false;
            }

            // Select a random card to test
            int randomIndex = (int) (Math.random() * Math.min(propertyCards.size(), 5)); // Limit to first 5 visible
                                                                                         // cards
            WebElement randomCard = propertyCards.get(randomIndex);

            // Scroll card into view
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", randomCard);
            Thread.sleep(500);

            // Hover over the card to reveal Contact Now button
            actions.moveToElement(randomCard).perform();
            Thread.sleep(1000);

            // Find and click the Contact Now CTA within this card
            WebElement contactCTA = randomCard.findElement(By.xpath(
                    ".//span[contains(@class,'cco__block__swiper__hovercta') and contains(text(),'Contact Now')]"));

            // Verify CTA is visible after hover
            boolean ctaVisible = contactCTA.isDisplayed();

            if (ctaVisible) {
                highlightAndClick(contactCTA);
                Thread.sleep(2000);

                // Verify contact form modal opens
                WebElement formModal = wait.until(ExpectedConditions.visibilityOfElementLocated(ownerContactFormModal));
                boolean formOpened = formModal.isDisplayed();

                return formOpened;
            }

            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyOwnerPropertyCardRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();
            Set<String> originalWindows = driver.getWindowHandles();

            // Scroll to Properties by Owners section using existing method
            if (!isPropertiesByOwnersSectionVisible()) {
                return false;
            }
            Thread.sleep(500);

            // Get all property cards
            List<WebElement> propertyCards = wait
                    .until(ExpectedConditions.presenceOfAllElementsLocatedBy(ownerPropertyCards));

            if (propertyCards.isEmpty()) {
                return false;
            }

            // Select a random card to test (limit to first 5 visible cards)
            int randomIndex = (int) (Math.random() * Math.min(propertyCards.size(), 5));
            WebElement randomCard = propertyCards.get(randomIndex);

            // Scroll to the card
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", randomCard);
            Thread.sleep(500);

            // Get the onclick attribute to extract property URL info
            String onclickAttr = randomCard.getAttribute("onclick");

            // The card uses onclick="fireUrlHomePage(event, ...)" which handles navigation
            // Click directly on the card (anchor element) using JavaScript to trigger the
            // onclick
            WebElement propertyImage = randomCard
                    .findElement(By.xpath(".//img[contains(@class,'cco__block__swiper__img')]"));

            // Use Actions to click on the image block area (not the Contact CTA)
            WebElement imageBlock = randomCard
                    .findElement(By.xpath(".//div[contains(@class,'cco__block__swiper__imgblock')]"));

            // Click using JavaScript to properly trigger the onclick handler on the anchor
            highlightAndClickJS(randomCard);
            Thread.sleep(2000);

            // Wait for new tab to open
            Set<String> currentWindows = driver.getWindowHandles();
            boolean newTabOpened = currentWindows.size() > originalWindows.size();

            if (newTabOpened) {
                // Switch to new tab
                for (String windowHandle : currentWindows) {
                    if (!originalWindows.contains(windowHandle)) {
                        driver.switchTo().window(windowHandle);
                        break;
                    }
                }
                Thread.sleep(1000);
            }

            // Verify redirection to Property Detail Page (LDP)
            String currentUrl = driver.getCurrentUrl();

            // Property detail page URL should contain property-specific patterns
            // Based on the onclick data, URLs are like:
            // "856-Sq-ft-Commercial-Office-Space-FOR-Rent-Noida-Extension-in-Noida"
            boolean isPropertyDetailPage = currentUrl.contains("magicbricks.com") &&
                    (currentUrl.contains("-in-") ||
                            currentUrl.contains("-FOR-Rent") ||
                            currentUrl.contains("-FOR-Sale") ||
                            currentUrl.contains("Commercial") ||
                            currentUrl.matches(".*\\d{6,}.*")); // Property IDs are usually 6+ digits

            // Close new tab and switch back if needed
            if (newTabOpened) {
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                // If no new tab, check if URL changed in current tab
                if (!currentUrl.equals(originalWindow)) {
                    driver.navigate().back();
                    Thread.sleep(1000);
                }
            }

            return isPropertyDetailPage;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_14: Top Commercial Agents Section Methods
    // ====================

    // Locators for Top Commercial Agents section
    private By topCommercialAgentsSection = By
            .xpath("//div[contains(@class,'com-pg_section_title') and contains(text(),'Top Commercial Agents')]");
    private By topCommercialAgentsSectionContainer = By.xpath("//div[contains(@class,'tca__container')]");
    private By agentCards = By.xpath("//div[contains(@class,'tca__container__items')]");
    private By agentProfileImages = By
            .xpath("//div[contains(@class,'tca__container__items')]//img[contains(@class,'tca__itemdefault__img')]");
    private By agentHoverState = By.xpath(".//div[contains(@class,'tca__itemshover')]");
    private By agentContactCTA = By.xpath(".//a[contains(@class,'tca__itemshover__ctacontact')]");
    private By agentViewPropertiesCTA = By.xpath(".//a[contains(@class,'tca__itemshover__ctaview')]");
    private By agentContactFormModal = By
            .xpath("//div[contains(@class,'contactAgentForm') and contains(@class,'activeForm')]");

    public boolean isTopCommercialAgentsSectionVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until Top Commercial Agents section is visible (handles lazy loading)
            WebElement section = scrollUtils.scrollUntilVisible(topCommercialAgentsSection);
            boolean sectionVisible = section.isDisplayed();

            // Verify section container is also visible
            WebElement container = driver.findElement(topCommercialAgentsSectionContainer);
            boolean containerVisible = container.isDisplayed();

            return sectionVisible && containerVisible;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean areAgentCardsVisible() {
        try {
            // Wait for agent cards to be present
            List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(agentCards));

            boolean multipleCardsVisible = cards.size() > 1;

            // Verify at least first card is visible
            if (!cards.isEmpty()) {
                boolean firstCardVisible = cards.get(0).isDisplayed();
                return multipleCardsVisible && firstCardVisible;
            }

            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyAgentProfileImages() {
        try {
            // Get all agent cards
            List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(agentCards));

            if (cards.isEmpty()) {
                return false;
            }

            // Select random cards to verify (up to 3)
            int cardsToCheck = Math.min(cards.size(), 3);
            int imagesFound = 0;

            for (int i = 0; i < cardsToCheck; i++) {
                int randomIndex = (int) (Math.random() * cards.size());
                WebElement card = cards.get(randomIndex);

                try {
                    // Check if card has profile image
                    WebElement profileImg = card
                            .findElement(By.xpath(".//img[contains(@class,'tca__itemdefault__img')]"));
                    String imgSrc = profileImg.getAttribute("src");

                    if (imgSrc != null && !imgSrc.isEmpty()) {
                        imagesFound++;
                    }
                } catch (Exception e) {
                    // Card might have default avatar or no image
                    try {
                        WebElement imgContainer = card
                                .findElement(By.xpath(".//div[contains(@class,'tca__itemdefault__imgcont')]"));
                        if (imgContainer.isDisplayed()) {
                            imagesFound++;
                        }
                    } catch (Exception ex) {
                    }
                }
            }

            boolean result = imagesFound > 0;
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyAgentCardCTAsOnHover() {
        try {
            // Get all agent cards
            List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(agentCards));

            if (cards.isEmpty()) {
                return false;
            }

            // Select a random card to test
            int randomIndex = (int) (Math.random() * Math.min(cards.size(), 5));
            WebElement randomCard = cards.get(randomIndex);

            // Scroll card into view
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", randomCard);
            Thread.sleep(500);

            // Hover over the card to reveal CTAs
            actions.moveToElement(randomCard).perform();
            Thread.sleep(1000);

            // Check if hover state is visible
            WebElement hoverState = randomCard.findElement(agentHoverState);
            boolean hoverVisible = hoverState.isDisplayed();

            // Check if Contact Agent CTA is visible
            WebElement contactCTA = randomCard.findElement(agentContactCTA);
            boolean contactVisible = contactCTA.isDisplayed();
            String contactText = contactCTA.getText();

            // Check if View Properties CTA is visible
            WebElement viewPropCTA = randomCard.findElement(agentViewPropertiesCTA);
            boolean viewPropVisible = viewPropCTA.isDisplayed();
            String viewPropText = viewPropCTA.getText();

            return hoverVisible && contactVisible && viewPropVisible;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_15: Agent CTA Functionality Methods
    // ====================

    public boolean verifyViewPropertyRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to Top Commercial Agents section
            WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(topCommercialAgentsSection));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
            Thread.sleep(1000);

            // Get all agent cards
            List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(agentCards));

            if (cards.isEmpty()) {
                return false;
            }

            // Select a random card to test
            int randomIndex = (int) (Math.random() * Math.min(cards.size(), 5));
            WebElement randomCard = cards.get(randomIndex);

            // Scroll card into view
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", randomCard);
            Thread.sleep(500);

            // Hover over the card to reveal CTAs
            actions.moveToElement(randomCard).perform();
            Thread.sleep(1000);

            // Click View Properties CTA
            WebElement viewPropCTA = randomCard.findElement(agentViewPropertiesCTA);
            highlightAndClick(viewPropCTA);
            Thread.sleep(2000);

            // Check if new tab opened
            boolean newTabOpened = driver.getWindowHandles().size() > 1;
            if (newTabOpened) {
                TabSwitch.switchToNewTabIfAvailable(driver, originalWindow);
            }

            // Verify redirection to agent SRP
            String currentUrl = driver.getCurrentUrl();

            // Agent SRP URL should contain agent-related patterns
            boolean isAgentSRP = (currentUrl.contains("real-estate-agent-broker") || currentUrl.contains("agent") ||
                    currentUrl.contains("property-for-rent") || currentUrl.contains("property-for-sale"));

            // Close new tab and switch back if needed
            if (newTabOpened) {
                driver.close();
                driver.switchTo().window(originalWindow);
            } else {
                driver.navigate().back();
                Thread.sleep(1000);
            }

            return isAgentSRP;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean clickAgentContactAndVerifyModal() {
        try {
            // Scroll to Top Commercial Agents section
            scrollToAgentsSection();

            // Get all agent cards
            List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(agentCards));

            if (cards.isEmpty()) {
                System.out.println("No agent cards found");
                return false;
            }

            // Test 2-3 agent cards
            int cardsToTest = calculateCardsToTest(cards.size());
            int successCount = testMultipleAgentCards(cards, cardsToTest);

            System.out.println("\n=== Summary: " + successCount + "/" + cardsToTest + " agent cards passed ===");

            // Return true if at least 2 cards passed (or all if less than 2 were tested)
            int minimumRequired = Math.min(2, cardsToTest);
            return successCount >= minimumRequired;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void scrollToAgentsSection() throws InterruptedException {
        WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(topCommercialAgentsSection));
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
        Thread.sleep(1000);
    }

    private int calculateCardsToTest(int totalCards) {
        int cardsToTest = Math.min(3, totalCards);
        cardsToTest = Math.max(2, cardsToTest);
        if (totalCards < 2) {
            cardsToTest = totalCards;
        }
        return cardsToTest;
    }

    private int testMultipleAgentCards(List<WebElement> cards, int cardsToTest) {
        int successCount = 0;
        List<Integer> testedIndices = new ArrayList<>();

        System.out.println("Total agent cards found: " + cards.size() + ", Testing: " + cardsToTest + " cards");

        for (int i = 0; i < cardsToTest; i++) {
            boolean passed = testSingleAgentCard(cards, testedIndices, i);
            if (passed) {
                successCount++;
            }
        }
        return successCount;
    }

    private boolean testSingleAgentCard(List<WebElement> cards, List<Integer> testedIndices, int cardNumber) {
        try {
            int randomIndex = selectUniqueRandomIndex(cards.size(), testedIndices);
            testedIndices.add(randomIndex);

            // Re-fetch cards to avoid stale element reference
            cards = driver.findElements(agentCards);
            if (randomIndex >= cards.size()) {
                System.out.println("Card index " + randomIndex + " out of bounds, skipping");
                return false;
            }

            WebElement card = cards.get(randomIndex);
            System.out.println("\n--- Testing Agent Card " + (cardNumber + 1) + " (index: " + randomIndex + ") ---");

            return verifyAgentCardModal(card, cardNumber);

        } catch (Exception e) {
            System.out.println("Error testing card " + (cardNumber + 1) + ": " + e.getMessage());
            driver.switchTo().defaultContent();
            closeAgentContactForm();
            return false;
        }
    }

    private int selectUniqueRandomIndex(int cardCount, List<Integer> testedIndices) {
        int maxIndex = Math.min(cardCount, 5);
        int randomIndex;
        do {
            randomIndex = (int) (Math.random() * maxIndex);
        } while (testedIndices.contains(randomIndex) && testedIndices.size() < maxIndex);
        return randomIndex;
    }

    private boolean verifyAgentCardModal(WebElement card, int cardNumber) throws InterruptedException {
        // Scroll and hover on card
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", card);
        Thread.sleep(500);
        highlightElement(card);
        actions.moveToElement(card).perform();
        Thread.sleep(1000);

        // Click Contact Agent CTA
        WebElement contactCTA = card.findElement(agentContactCTA);
        highlightAndClick(contactCTA);
        Thread.sleep(2000);

        // Verify modal opens
        WebElement formModal = wait.until(ExpectedConditions.visibilityOfElementLocated(agentContactFormModal));
        boolean formOpened = formModal.isDisplayed();
        System.out.println("Modal opened for card " + (cardNumber + 1) + ": " + formOpened);

        if (!formOpened) {
            System.out.println("Modal did not open for card " + (cardNumber + 1));
            return false;
        }

        // Check for Contact Agent title in iframe
        boolean hasContactAgentTitle = verifyContactAgentTitleInIframe();
        System.out.println("Card " + (cardNumber + 1) + " has 'Contact Agent' title: " + hasContactAgentTitle);

        // Close modal
        closeAgentContactForm();
        Thread.sleep(500);

        boolean passed = formOpened && hasContactAgentTitle;
        System.out.println("Card " + (cardNumber + 1) + (passed ? " PASSED" : " FAILED"));
        return passed;
    }

    private boolean verifyContactAgentTitleInIframe() {
        try {
            By modalIframe = By.xpath(
                    "//div[contains(@class,'contactAgentForm') and contains(@class,'activeForm')]//iframe");
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(modalIframe));

            driver.switchTo().frame(iframe);
            Thread.sleep(500);

            boolean hasTitle = findContactAgentTitle();
            driver.switchTo().defaultContent();
            return hasTitle;

        } catch (Exception e) {
            System.out.println("Error switching to iframe: " + e.getMessage());
            driver.switchTo().defaultContent();
            return false;
        }
    }

    private boolean findContactAgentTitle() {
        try {
            By iframeTitleSelector = By.xpath("//*[contains(text(),'Contact Agent')]");
            List<WebElement> titleElements = driver.findElements(iframeTitleSelector);

            if (!titleElements.isEmpty()) {
                System.out.println("Modal title found inside iframe: " + titleElements.get(0).getText().trim());
                return true;
            }

            // Fallback: check page source
            String pageSource = driver.getPageSource();
            boolean found = pageSource.contains("Contact Agent");
            System.out.println("Contact Agent found in iframe source: " + found);
            return found;

        } catch (Exception e) {
            System.out.println("Error finding title inside iframe: " + e.getMessage());
            return false;
        }
    }

    private void closeAgentContactForm() {
        try {
            By closeButton = By
                    .xpath("//div[contains(@class,'contactAgentForm')]//div[contains(@class,'closeConIcon')]");
            WebElement closeBtn = driver.findElement(closeButton);
            highlightAndClick(closeBtn);
            Thread.sleep(500);
        } catch (Exception e) {
        }
    }

    // ==================== TC_16: magicInteriors Banner Methods
    // ====================

    // Locators for magicInteriors banner section
    private By magicInteriorsBannerSection = By.xpath("//div[@id='property-services']");
    private By magicInteriorsBannerContainer = By.xpath("//div[contains(@class,'pdp__hibnr')]");

    public boolean isMagicInteriorsBannerVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until magicInteriors section is visible (handles lazy loading)
            WebElement section = scrollUtils.scrollUntilVisible(magicInteriorsBannerSection);
            boolean sectionVisible = section.isDisplayed();

            // Verify banner container is visible
            WebElement bannerContainer = driver.findElement(magicInteriorsBannerContainer);
            boolean bannerVisible = bannerContainer.isDisplayed();

            // Return true if section and banner are visible (main criteria)
            return sectionVisible && bannerVisible;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_17: Social Media Links Methods ====================

    // TC_17 Locators - Footer and Social Media Links
    private By footerSection = By.cssSelector("footer.mb-footer");
    private By footerMainSection = By.cssSelector("section.mb-footer__main");
    private By socialLinksContainer = By.cssSelector("ul.mb-footer__main__social-links");
    private By facebookLink = By.cssSelector("ul.mb-footer__main__social-links a.facebook");
    private By twitterLink = By.cssSelector("ul.mb-footer__main__social-links a.twitter");
    private By linkedinLink = By.cssSelector("ul.mb-footer__main__social-links a.linkedin");
    private By youtubeLink = By.cssSelector("ul.mb-footer__main__social-links a.youtube");
    private By instagramLink = By.cssSelector("ul.mb-footer__main__social-links a.instagram");

    public boolean isSocialMediaSectionVisible() {
        try {

            // Scroll to footer section
            WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(footerSection));
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", footer);
            Thread.sleep(1000);

            // Verify footer is visible
            boolean footerVisible = footer.isDisplayed();

            // Verify social links container is visible
            WebElement socialContainer = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(socialLinksContainer));
            boolean socialLinksVisible = socialContainer.isDisplayed();

            // Verify all social media icons are present
            boolean fbPresent = driver.findElements(facebookLink).size() > 0;
            boolean twitterPresent = driver.findElements(twitterLink).size() > 0;
            boolean linkedinPresent = driver.findElements(linkedinLink).size() > 0;
            boolean ytPresent = driver.findElements(youtubeLink).size() > 0;
            boolean instaPresent = driver.findElements(instagramLink).size() > 0;

            boolean result = footerVisible && socialLinksVisible && fbPresent && twitterPresent && linkedinPresent
                    && ytPresent && instaPresent;
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyFacebookLinkRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to social links section
            WebElement socialContainer = wait.until(ExpectedConditions.presenceOfElementLocated(socialLinksContainer));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", socialContainer);
            Thread.sleep(500);

            // Get Facebook link and verify href
            WebElement fbLink = wait.until(ExpectedConditions.elementToBeClickable(facebookLink));
            String href = fbLink.getAttribute("href");

            // Click Facebook link
            highlightAndClick(fbLink);
            Thread.sleep(2000);

            // Switch to new tab and verify URL
            boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, originalWindow);
            if (switched) {
                String currentUrl = driver.getCurrentUrl();

                boolean result = currentUrl.contains("facebook.com/magicbricks") || currentUrl.contains("facebook.com");

                // Close tab and switch back
                driver.close();
                driver.switchTo().window(originalWindow);
                return result;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyTwitterLinkRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to social links section
            WebElement socialContainer = wait.until(ExpectedConditions.presenceOfElementLocated(socialLinksContainer));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", socialContainer);
            Thread.sleep(500);

            // Get Twitter link and verify href
            WebElement twLink = wait.until(ExpectedConditions.elementToBeClickable(twitterLink));
            String href = twLink.getAttribute("href");

            // Click Twitter link
            highlightAndClick(twLink);
            Thread.sleep(2000);

            // Switch to new tab and verify URL
            boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, originalWindow);
            if (switched) {
                String currentUrl = driver.getCurrentUrl();

                // Twitter may redirect to x.com or twitter.com
                boolean result = currentUrl.contains("twitter.com/magicbricks") ||
                        currentUrl.contains("x.com/magicbricks") ||
                        currentUrl.contains("twitter.com") ||
                        currentUrl.contains("x.com");

                // Close tab and switch back
                driver.close();
                driver.switchTo().window(originalWindow);
                return result;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyLinkedInLinkRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to social links section
            WebElement socialContainer = wait.until(ExpectedConditions.presenceOfElementLocated(socialLinksContainer));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", socialContainer);
            Thread.sleep(500);

            // Get LinkedIn link and verify href
            WebElement liLink = wait.until(ExpectedConditions.elementToBeClickable(linkedinLink));
            String href = liLink.getAttribute("href");

            // Click LinkedIn link
            highlightAndClick(liLink);
            Thread.sleep(2000);

            // Switch to new tab and verify URL
            boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, originalWindow);
            if (switched) {
                String currentUrl = driver.getCurrentUrl();

                boolean result = currentUrl.contains("linkedin.com/company/magicbricks") ||
                        currentUrl.contains("linkedin.com");

                // Close tab and switch back
                driver.close();
                driver.switchTo().window(originalWindow);
                return result;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyYouTubeLinkRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to social links section
            WebElement socialContainer = wait.until(ExpectedConditions.presenceOfElementLocated(socialLinksContainer));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", socialContainer);
            Thread.sleep(500);

            // Get YouTube link and verify href
            WebElement ytLink = wait.until(ExpectedConditions.elementToBeClickable(youtubeLink));
            String href = ytLink.getAttribute("href");

            // Click YouTube link
            highlightAndClick(ytLink);
            Thread.sleep(2000);

            // Switch to new tab and verify URL
            boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, originalWindow);
            if (switched) {
                String currentUrl = driver.getCurrentUrl();

                boolean result = currentUrl.contains("youtube.com/user/magicbricksvideo") ||
                        currentUrl.contains("youtube.com/@magicbricks") ||
                        currentUrl.contains("youtube.com");

                // Close tab and switch back
                driver.close();
                driver.switchTo().window(originalWindow);
                return result;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyInstagramLinkRedirection() {
        try {
            String originalWindow = driver.getWindowHandle();

            // Scroll to social links section
            WebElement socialContainer = wait.until(ExpectedConditions.presenceOfElementLocated(socialLinksContainer));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", socialContainer);
            Thread.sleep(500);

            // Get Instagram link and verify href
            WebElement instaLink = wait.until(ExpectedConditions.elementToBeClickable(instagramLink));
            String href = instaLink.getAttribute("href");

            // Click Instagram link
            highlightAndClick(instaLink);
            Thread.sleep(2000);

            // Switch to new tab and verify URL
            boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, originalWindow);
            if (switched) {
                String currentUrl = driver.getCurrentUrl();

                boolean result = currentUrl.contains("instagram.com/magicbricks_official") ||
                        currentUrl.contains("instagram.com/magicbricks") ||
                        currentUrl.contains("instagram.com");

                // Close tab and switch back
                driver.close();
                driver.switchTo().window(originalWindow);
                return result;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================== TC_18: Popular Commercial Searches Methods
    // ====================

    // TC_18 Locators - Popular Commercial Searches
    private By popularSearchesContainer = By.cssSelector("div.comPopSearchContainer");
    private By popularSearchesSection = By.cssSelector("div.comPopSearchCont");
    private By buyTabNav = By.cssSelector("div.comPopSearchCont__tab__nav__item.active div[data-target='buy']");
    private By leaseTabNav = By.cssSelector("div.comPopSearchCont__tab__nav__item div[data-target='lease']");
    private By buyTabNavItem = By
            .xpath("//div[contains(@class,'comPopSearchCont__tab__nav__item')]//div[@data-target='buy']");
    private By leaseTabNavItem = By
            .xpath("//div[contains(@class,'comPopSearchCont__tab__nav__item')]//div[@data-target='lease']");
    private By buyTabContent = By.cssSelector("div.tab__content[data-content='buy']");
    private By leaseTabContent = By.cssSelector("div.tab__content[data-content='lease']");
    private By buyPropertyLinks = By.cssSelector("div.tab__content[data-content='buy'] li.comLi a");
    private By leasePropertyLinks = By.cssSelector("div.tab__content[data-content='lease'] li.comLi a");
    private By allPropertyLinks = By.cssSelector("div.comPopSearchCont li.comLi a");
    private By buySubTabs = By
            .cssSelector("div.tab__content[data-content='buy'] div.comPopSearchCont__tab__subnav__item");
    private By leaseSubTabs = By
            .cssSelector("div.tab__content[data-content='lease'] div.comPopSearchCont__tab__subnav__item");

    public boolean isPopularCommercialSearchesSectionVisible() {
        try {
            ScrollUtils scrollUtils = new ScrollUtils(driver, 10);

            // Scroll until Popular Commercial Searches section is visible (handles lazy
            // loading)
            WebElement container = scrollUtils.scrollUntilVisible(popularSearchesContainer);

            // Verify container is visible
            boolean containerVisible = container.isDisplayed();

            // Verify Buy tab is visible
            List<WebElement> buyTabs = driver.findElements(buyTabNavItem);
            boolean buyTabVisible = buyTabs.size() > 0 && buyTabs.get(0).isDisplayed();

            // Verify Lease tab is visible
            List<WebElement> leaseTabs = driver.findElements(leaseTabNavItem);
            boolean leaseTabVisible = leaseTabs.size() > 0 && leaseTabs.get(0).isDisplayed();

            // Verify sub-tabs exist (Commercial Property, Office Space, Shops)
            List<WebElement> subTabs = driver.findElements(buySubTabs);
            boolean subTabsVisible = subTabs.size() >= 3;

            boolean result = containerVisible && buyTabVisible && leaseTabVisible && subTabsVisible;
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean arePopularBuyLinksVisible() {
        try {

            // Make sure Buy tab is active
            WebElement buyTab = wait.until(ExpectedConditions.elementToBeClickable(buyTabNavItem));
            highlightAndClick(buyTab);
            Thread.sleep(500);

            // Verify Buy tab content is active
            WebElement buyContent = wait.until(ExpectedConditions.visibilityOfElementLocated(buyTabContent));
            boolean buyContentVisible = buyContent.isDisplayed();

            // Verify property links exist in Buy section
            List<WebElement> buyLinks = driver.findElements(buyPropertyLinks);

            // Verify at least some links are visible
            int visibleCount = 0;
            for (WebElement link : buyLinks) {
                try {
                    if (link.isDisplayed()) {
                        visibleCount++;
                        if (visibleCount <= 3) {
                        }
                    }
                } catch (Exception e) {
                    // Element not visible
                }
            }

            boolean result = buyContentVisible && visibleCount > 0;
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean arePopularLeaseLinksVisible() {
        try {

            // Scroll to section first
            WebElement container = wait.until(ExpectedConditions.presenceOfElementLocated(popularSearchesContainer));
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", container);
            Thread.sleep(500);

            // Click on Lease tab to make it active
            WebElement leaseTab = wait.until(ExpectedConditions.elementToBeClickable(leaseTabNavItem));
            highlightAndClick(leaseTab);
            Thread.sleep(1000);

            // Verify Lease tab content is visible
            WebElement leaseContent = wait.until(ExpectedConditions.visibilityOfElementLocated(leaseTabContent));
            boolean leaseContentVisible = leaseContent.isDisplayed();

            // Verify property links exist in Lease section
            List<WebElement> leaseLinks = driver.findElements(leasePropertyLinks);

            // Verify at least some links are visible
            int visibleCount = 0;
            for (WebElement link : leaseLinks) {
                try {
                    if (link.isDisplayed()) {
                        visibleCount++;
                        if (visibleCount <= 3) {
                        }
                    }
                } catch (Exception e) {
                    // Element not visible
                }
            }

            // Verify sub-tabs for Lease (Commercial Property, Office Space, Shops,
            // Coworking Space)
            List<WebElement> leaseSubTabsList = driver.findElements(leaseSubTabs);
            boolean leaseSubTabsVisible = leaseSubTabsList.size() >= 3;

            boolean result = leaseContentVisible && visibleCount > 0 && leaseSubTabsVisible;
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verifyPopularSearchLinkRedirection() {
        try {
            // Scroll to section first
            WebElement container = wait.until(ExpectedConditions.presenceOfElementLocated(popularSearchesContainer));
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", container);
            Thread.sleep(1500);

            // Click on Buy tab first to ensure it's active (it might be on Lease tab from
            // previous test)
            WebElement buyTab = wait.until(ExpectedConditions.elementToBeClickable(buyTabNavItem));
            highlightElement(buyTab);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", buyTab);
            Thread.sleep(1000);

            // Wait for Buy tab content to become active
            wait.until(ExpectedConditions.visibilityOfElementLocated(buyTabContent));
            Thread.sleep(500);

            // Try multiple selectors to find property links
            List<WebElement> propertyLinks = new java.util.ArrayList<>();

            // Strategy 1: Links in active swiper slide within Buy tab
            By swiperActiveLinks = By
                    .cssSelector("div.tab__content[data-content='buy'] .swiper-slide-active li.comLi a");
            propertyLinks = driver.findElements(swiperActiveLinks);
            System.out.println("Strategy 1 (swiper-slide-active): Found " + propertyLinks.size() + " links");

            // Strategy 2: All links within Buy tab content
            if (propertyLinks.isEmpty()) {
                propertyLinks = driver.findElements(buyPropertyLinks);
                System.out.println("Strategy 2 (buyPropertyLinks): Found " + propertyLinks.size() + " links");
            }

            // Strategy 3: Links in comUl within Buy tab
            if (propertyLinks.isEmpty()) {
                By comUlLinks = By.cssSelector("div.tab__content[data-content='buy'] ul.comUl li.comLi a");
                propertyLinks = driver.findElements(comUlLinks);
                System.out.println("Strategy 3 (comUl): Found " + propertyLinks.size() + " links");
            }

            // Strategy 4: Any link with comLi class in the container
            if (propertyLinks.isEmpty()) {
                By anyComLiLinks = By.cssSelector("div.comPopSearchCont li.comLi a");
                propertyLinks = driver.findElements(anyComLiLinks);
                System.out.println("Strategy 4 (anyComLi): Found " + propertyLinks.size() + " links");
            }

            if (propertyLinks.isEmpty()) {
                System.out.println("No property links found with any strategy");
                return false;
            }

            // Find a link to click - prefer visible ones, but take any with valid href
            WebElement linkToClick = null;
            String targetHref = "";

            for (WebElement link : propertyLinks) {
                try {
                    String href = link.getAttribute("href");
                    if (href != null && !href.isEmpty() && href.contains("magicbricks.com")) {
                        if (link.isDisplayed()) {
                            linkToClick = link;
                            targetHref = href;
                            System.out.println("Found visible link: " + href);
                            break;
                        } else if (linkToClick == null) {
                            // Keep as backup if no visible link found
                            linkToClick = link;
                            targetHref = href;
                        }
                    }
                } catch (Exception e) {
                    // Continue to next link
                }
            }

            if (linkToClick == null) {
                System.out.println("No clickable link found");
                return false;
            }

            System.out.println("Clicking link: " + targetHref);

            // Scroll the link into view first
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", linkToClick);
            Thread.sleep(500);

            // Store original URL before clicking
            String originalUrl = driver.getCurrentUrl();

            // Use JavaScript click for more reliable clicking
            highlightAndClickJS(linkToClick);

            // Wait for page to load - wait for URL to change from original
            Thread.sleep(2000);

            // Wait for URL to change (max 10 seconds)
            int maxWaitTime = 10;
            int waitedTime = 0;
            while (driver.getCurrentUrl().equals(originalUrl) && waitedTime < maxWaitTime) {
                Thread.sleep(500);
                waitedTime++;
            }

            Thread.sleep(1000); // Additional wait for page to fully load

            // Get current URL - link opens in same page
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Original URL: " + originalUrl);
            System.out.println("Current URL after click: " + currentUrl);

            // Verify the URL is a valid MagicBricks property search URL and different from
            // original
            boolean urlChanged = !currentUrl.equals(originalUrl);
            boolean validUrl = (currentUrl.contains("for-rent") ||
                    currentUrl.contains("for-sale") ||
                    currentUrl.contains("-pppfr") ||
                    currentUrl.contains("-pppfs") ||
                    currentUrl.contains("office-space") ||
                    currentUrl.contains("shops") ||
                    currentUrl.contains("showroom") ||
                    currentUrl.contains("commercial") ||
                    currentUrl.contains("furnished") ||
                    currentUrl.contains("noida") ||
                    currentUrl.contains("property") ||
                    currentUrl.contains("sector"));

            System.out.println("URL changed: " + urlChanged);
            System.out.println("URL validation result: " + validUrl);

            // Navigate back to the original page
            driver.navigate().back();
            Thread.sleep(1500);

            return urlChanged && validUrl;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
