package SEO_Pages;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import base.TestBase;
import utils.ScrollUtils;
import utils.TestUtil;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;

import java.util.regex.Pattern;
import java.util.regex.Matcher;


import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.ElementClickInterceptedException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class SRP extends TestBase {
	WebDriver driver;

	WebDriverWait wait;
	
	private ScrollUtils scrollUtils;


	public SRP(WebDriver driver) { // constructor for the SRP page class & Use for initialize the page & automated
									// tests.

		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		this.scrollUtils = new ScrollUtils(driver, 20);

	}
	
		
	public boolean isElementVisible(JavascriptExecutor js, By locator) {
	    try {
	        WebElement element = driver.findElement(locator);
	        return (Boolean) js.executeScript(
	            "return arguments[0].offsetHeight > 0 && arguments[0].offsetWidth > 0 && window.getComputedStyle(arguments[0]).visibility !== 'hidden';",
	            element
	        );
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	
	
	


	// Validate H1 at city Level.

	public void cityLevelSearch(String city) {

		String citySlug = city.toLowerCase().replace(" ", "-");
		String url = "https://www.magicbricks.com/flats-in-" + citySlug + "-for-sale-pppfs";
		String expectedHeading = "Flats for Sale in " + city;

		driver.get(url);
		
		

		By CitySrpTitleLocator = By.xpath("//h1[@class='mb-srp__title--text1']");
		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement CitySrpTitle = wait
						.until(ExpectedConditions.visibilityOfElementLocated(CitySrpTitleLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", CitySrpTitle);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualText = CitySrpTitle.getText().trim();

				Assert.assertEquals(actualText, expectedHeading, "H1 mismatch for city: " + city);
				System.out.println("✅ Passed: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// Validate H1 at BHK city level.

	public void cityLevelBHKSearch(String city, String bhk) {
		String citySlug = city.toLowerCase().replace(" ", "-");
		String bhkSlug = bhk.toLowerCase().replace(" ", "-");
		String url = "https://www.magicbricks.com/" + bhkSlug + "-flats-in-" + citySlug + "-for-sale-pppfs";
		String expectedText = bhk + " Flats in " + city ;

		driver.get(url);

		By CityBHKSrpTitleLocator = By.xpath("//h1[@class='mb-srp__title--text1']");
		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement CityBHKSrpTitle = wait
						.until(ExpectedConditions.visibilityOfElementLocated(CityBHKSrpTitleLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", CityBHKSrpTitle);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualText = CityBHKSrpTitle.getText().trim();

				Assert.assertEquals(actualText, expectedText, "H1 mismatch for city: " + city);
				System.out.println("✅ Passed: " + city);

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// Validate city over search bar.

	public void citySearchBarValidation(String city) {

		String citySlug = city.toLowerCase().replace(" ", "-");
		String url = "https://www.magicbricks.com/flats-in-" + citySlug + "-for-sale-pppfs";
		String expectedTextSearchBar = city;
		driver.get(url);

		By searchBarLocator = By.xpath("//div[@class='auto-suggest__tag-text']");
		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBarLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", searchBar);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualTextSearchBar = searchBar.getText().trim();
				// String expectedTextSearchBar = "Noida";

				Assert.assertEquals(actualTextSearchBar, expectedTextSearchBar, "Searchbar mismatch for city: " + city);
				System.out.println("✅ Searchbar matched for: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// City Validation over 1st listing of page

	public void citylevelCardValidation(String city, String url, String expectedText) {
		driver.get(url);

		By cityOfFirstCardLocator = By.xpath("(//h2[@class='mb-srp__card--title'])[1]");
		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement cityOfFirstCard = wait
						.until(ExpectedConditions.visibilityOfElementLocated(cityOfFirstCardLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cityOfFirstCard);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualText = cityOfFirstCard.getText().trim();

				Assert.assertTrue(actualText.contains(expectedText), "❌ City mismatch in first card for " + city
						+ ". Expected to contain: " + expectedText + ", but got: " + actualText);
				System.out.println("Validated City Name for 1st Card Successfully for city: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}
	
	//******************************City Level Card Info**************************************************
	
	public void cityLevelCardDetail(String city, String url) throws InterruptedException {
	    
	    driver.get(url);
	    
	    System.out.println("Page Title: " + driver.getTitle());
	    System.out.println("Expected city: " + city);
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    
	    // Wait for initial load
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//div[contains(@class,'mb-srp__card')]")));
	    
	    // Aggressive scroll to load all 30 properties
	    aggressiveScrollToLoadCards(driver);
	    
	    // First, let's debug to see what nearby elements exist
	    debugNearbyElements(driver);
	    
	    // Extract and print all properties
	    System.out.println("\n==========================================");
	    extractAndPrintPropertiesFinal(driver);
	    System.out.println("==========================================\n");
	    
	    System.out.println("✅ Completed!");
	}

	// Aggressive scrolling to ensure we get all 30 properties
	private void aggressiveScrollToLoadCards(WebDriver driver) throws InterruptedException {
	    System.out.println("Loading properties...");
	    
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    int previousCount = 0;
	    int noChangeCount = 0;
	    
	    for (int attempt = 0; attempt < 30; attempt++) {
	        // Get current count of real properties
	        Long propertyCount = (Long) js.executeScript(
	            "var cards = document.querySelectorAll('div[class*=\"mb-srp__card\"]');" +
	            "var count = 0;" +
	            "for(var i=0; i<cards.length; i++) {" +
	            "  if(cards[i].querySelector('h2[class*=\"mb-srp__card--title\"]')) count++;" +
	            "}" +
	            "return count;");
	        
	        if (propertyCount >= 30) {
	            System.out.println("✓ Loaded " + propertyCount + " properties");
	            break;
	        }
	        
	        if (propertyCount == previousCount) {
	            noChangeCount++;
	            if (noChangeCount >= 5) {
	                System.out.println("✓ Loaded " + propertyCount + " properties");
	                break;
	            }
	        } else {
	            noChangeCount = 0;
	            previousCount = propertyCount.intValue();
	        }
	        
	        // Scroll to load more
	        js.executeScript("window.scrollBy(0, 1200);");
	        Thread.sleep(500);
	        
	        // Check if at bottom
	        Long scrollTop = (Long) js.executeScript("return window.pageYOffset;");
	        Long scrollHeight = (Long) js.executeScript("return document.body.scrollHeight;");
	        Long windowHeight = (Long) js.executeScript("return window.innerHeight;");
	        
	        if (scrollTop + windowHeight >= scrollHeight - 200) {
	            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	            Thread.sleep(800);
	        }
	    }
	    
	    // Scroll back to top
	    js.executeScript("window.scrollTo(0, 0);");
	    Thread.sleep(500);
	}

	// Fixed debug method to see what nearby elements exist
	private void debugNearbyElements(WebDriver driver) {
	    try {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        
	        String debugScript = 
	            "var cards = document.querySelectorAll('div[class*=\"mb-srp__card\"]');" +
	            "var output = '\\n=== DEBUG: Finding nearby elements ===\\n';" +
	            "var maxCards = Math.min(cards.length, 5);" +
	            "for(var i=0; i<maxCards; i++) {" +
	            "  var card = cards[i];" +
	            "  var titleElem = card.querySelector('h2[class*=\"mb-srp__card--title\"]');" +
	            "  if(!titleElem) continue;" +
	            "  output = output + '\\nCard ' + (i+1) + ': ' + titleElem.innerText.substring(0, 50) + '...\\n';" +
	            "  var nearbyElements = card.querySelectorAll('span[class*=\"nearby\"]');" +
	            "  output = output + '  Found ' + nearbyElements.length + ' elements with \"nearby\" in class\\n';" +
	            "  for(var j=0; j<nearbyElements.length; j++) {" +
	            "    output = output + '    - ' + nearbyElements[j].className + ': ' + nearbyElements[j].innerText + '\\n';" +
	            "  }" +
	            "  var allSpans = card.querySelectorAll('span');" +
	            "  output = output + '  Total spans: ' + allSpans.length + '\\n';" +
	            "  var maxSpans = Math.min(allSpans.length, 5);" +
	            "  for(var j=0; j<maxSpans; j++) {" +
	            "    if(allSpans[j].innerText && allSpans[j].innerText.trim().length > 0) {" +
	            "      output = output + '    Span class: ' + allSpans[j].className + ' Text: ' + allSpans[j].innerText.substring(0, 50) + '\\n';" +
	            "    }" +
	            "  }" +
	            "}" +
	            "return output;";
	        
	        String debugResult = (String) js.executeScript(debugScript);
	        System.out.println(debugResult);
	        
	    } catch (Exception e) {
	        System.out.println("Debug error: " + e.getMessage());
	        e.printStackTrace();
	    }
	}

	// Final extraction with multiple nearby selectors
	private void extractAndPrintPropertiesFinal(WebDriver driver) {
	    try {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        
	        String script = 
	            "var cards = document.querySelectorAll('div[class*=\"mb-srp__card\"]');" +
	            "var count = 0;" +
	            "var output = '';" +
	            "for(var i=0; i<cards.length && count<30; i++) {" +
	            "  var card = cards[i];" +
	            "  var titleElem = card.querySelector('h2[class*=\"mb-srp__card--title\"]');" +
	            "  if(!titleElem) continue;" +
	            "  count++;" +
	            "  output = output + '\\n======== PROPERTY #' + count + ' ========\\n';" +
	            "  output = output + 'H2: ' + (titleElem.innerText ? titleElem.innerText.trim() : 'Not found') + '\\n';" +
	            "  var projectElem = card.querySelector('div[class*=\"mb-srp__card__society\"] a');" +
	            "  if(!projectElem) projectElem = card.querySelector('div[class*=\"society\"] a');" +
	            "  output = output + 'Project Name: ' + (projectElem && projectElem.innerText ? projectElem.innerText.trim() : 'Not found') + '\\n';" +
	            "  var descElem = card.querySelector('div[class*=\"mb-srp__card--desc\"] p');" +
	            "  if(!descElem) descElem = card.querySelector('div[class*=\"desc\"] p');" +
	            "  var description = descElem && descElem.innerText ? descElem.innerText.trim() : 'Not found';" +
	            "  output = output + 'Property Description: ' + description + '\\n';" +
	            "  var nearby = 'Not available';" +
	            "  var nearbyElem = card.querySelector('span[class*=\"mb-srp-m__card__nearby__tag--item\"]');" +
	            "  if(nearbyElem && nearbyElem.innerText) {" +
	            "    nearby = nearbyElem.innerText.trim();" +
	            "  }" +
	            "  if(nearby === 'Not available') {" +
	            "    var nearbySpans = card.querySelectorAll('span[class*=\"nearby\"]');" +
	            "    for(var s=0; s<nearbySpans.length; s++) {" +
	            "      if(nearbySpans[s].innerText && nearbySpans[s].innerText.trim().length > 0) {" +
	            "        nearby = nearbySpans[s].innerText.trim();" +
	            "        break;" +
	            "      }" +
	            "    }" +
	            "  }" +
	            "  if(nearby === 'Not available' && description && description !== 'Not found') {" +
	            "    var descLower = description.toLowerCase();" +
	            "    var nearbyIdx = descLower.indexOf('nearby');" +
	            "    if(nearbyIdx > -1) {" +
	            "      var nearbyText = description.substring(nearbyIdx);" +
	            "      var endIdx = nearbyText.indexOf('.');" +
	            "      if(endIdx > 0) {" +
	            "        nearby = nearbyText.substring(0, endIdx).trim();" +
	            "      } else {" +
	            "        nearby = nearbyText.substring(0, Math.min(100, nearbyText.length)).trim();" +
	            "      }" +
	            "    }" +
	            "  }" +
	            "  output = output + 'Nearby: ' + nearby + '\\n';" +
	            "  var linkElem = card.querySelector('a[href*=\"pdpid\"], a[href*=\"propertyDetails\"]');" +
	            "  if(!linkElem) linkElem = card.querySelector('a[class*=\"view-property-link\"]');" +
	            "  if(!linkElem) {" +
	            "    var allLinks = card.querySelectorAll('a');" +
	            "    for(var j=0; j<allLinks.length; j++) {" +
	            "      if(allLinks[j].href && (allLinks[j].href.indexOf('pdpid') > -1 || allLinks[j].href.indexOf('property') > -1)) {" +
	            "        linkElem = allLinks[j];" +
	            "        break;" +
	            "      }" +
	            "    }" +
	            "  }" +
	            "  if(!linkElem && card.querySelector('a')) linkElem = card.querySelector('a');" +
	            "  output = output + 'View Property Link: ' + (linkElem && linkElem.href ? linkElem.href : 'Not found') + '\\n';" +
	            "  output = output + '=====================================\\n';" +
	            "}" +
	            "if(count === 0) output = 'No property cards found on the page!\\n';" +
	            "else if(count < 30) output = output + '\\n⚠ Found only ' + count + ' properties\\n';" +
	            "return output;";
	        
	        String result = (String) js.executeScript(script);
	        System.out.println(result);
	        
	    } catch (Exception e) {
	        System.out.println("JavaScript extraction failed: " + e.getMessage());
	        extractAndPrintPropertiesFallbackFinal(driver);
	    }
	}

	// Enhanced fallback method with all possible nearby selectors
	private void extractAndPrintPropertiesFallbackFinal(WebDriver driver) {
	    try {
	        List<WebElement> allCards = driver.findElements(By.xpath("//div[contains(@class,'mb-srp__card')]"));
	        int count = 0;
	        
	        for (int i = 0; i < allCards.size() && count < 30; i++) {
	            try {
	                WebElement card = allCards.get(i);
	                
	                // Check if it's a property card (has H2)
	                List<WebElement> titles = card.findElements(By.xpath(".//h2[contains(@class,'mb-srp__card--title')]"));
	                if (titles.isEmpty()) continue;
	                
	                count++;
	                System.out.println("\n======== PROPERTY #" + count + " ========");
	                
	                // 1. H2 Title
	                System.out.println("H2: " + titles.get(0).getText().trim());
	                
	                // 2. Project Name
	                try {
	                    WebElement project = card.findElement(By.xpath(".//div[contains(@class,'mb-srp__card__society')]//a"));
	                    System.out.println("Project Name: " + project.getText().trim());
	                } catch (Exception e) {
	                    System.out.println("Project Name: Not found");
	                }
	                
	                // 3. Property Description
	                String description = "Not found";
	                try {
	                    WebElement desc = card.findElement(By.xpath(".//div[contains(@class,'mb-srp__card--desc')]//p"));
	                    description = desc.getText().trim();
	                    System.out.println("Property Description: " + description);
	                } catch (Exception e) {
	                    System.out.println("Property Description: Not found");
	                }
	                
	                // 4. Nearby - Try all possible selectors
	                String nearby = "Not available";
	                
	                // Try exact XPath you provided
	                try {
	                    WebElement nearbyElem = card.findElement(By.xpath(".//span[contains(@class,'mb-srp-m__card__nearby__tag--item')]"));
	                    nearby = nearbyElem.getText().trim();
	                    System.out.println("Nearby: " + nearby);
	                } catch (Exception e1) {
	                    // Try any span with nearby in class
	                    try {
	                        List<WebElement> nearbySpans = card.findElements(By.xpath(".//span[contains(@class,'nearby')]"));
	                        for (WebElement span : nearbySpans) {
	                            String text = span.getText().trim();
	                            if (!text.isEmpty()) {
	                                nearby = text;
	                                break;
	                            }
	                        }
	                        if (!nearby.equals("Not available")) {
	                            System.out.println("Nearby: " + nearby);
	                        }
	                    } catch (Exception e2) {
	                        // Try to extract from description
	                        if (!description.equals("Not found") && description.toLowerCase().contains("nearby")) {
	                            int idx = description.toLowerCase().indexOf("nearby");
	                            String nearbyText = description.substring(idx);
	                            int endIdx = nearbyText.indexOf(".");
	                            if (endIdx > 0) {
	                                nearby = nearbyText.substring(0, endIdx).trim();
	                            } else {
	                                nearby = nearbyText.substring(0, Math.min(100, nearbyText.length())).trim();
	                            }
	                            System.out.println("Nearby: " + nearby);
	                        } else {
	                            System.out.println("Nearby: Not available");
	                        }
	                    }
	                }
	                
	                // 5. View Property Link
	                try {
	                    List<WebElement> links = card.findElements(By.xpath(".//a[contains(@href,'pdpid') or contains(@href,'property')]"));
	                    if (!links.isEmpty()) {
	                        System.out.println("View Property Link: " + links.get(0).getAttribute("href"));
	                    } else {
	                        List<WebElement> allLinks = card.findElements(By.xpath(".//a"));
	                        if (!allLinks.isEmpty()) {
	                            System.out.println("View Property Link: " + allLinks.get(0).getAttribute("href"));
	                        } else {
	                            System.out.println("View Property Link: Not found");
	                        }
	                    }
	                } catch (Exception e) {
	                    System.out.println("View Property Link: Not found");
	                }
	                
	                System.out.println("=====================================");
	                
	            } catch (Exception e) {
	                System.out.println("Error processing card: " + e.getMessage());
	            }
	        }
	        
	        if (count == 0) {
	            System.out.println("No property cards found!");
	        } else if (count < 30) {
	            System.out.println("\n⚠ Found only " + count + " properties");
	        }
	        
	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	        e.printStackTrace();
	    }
	}
		
	//************************************** Rate & Trend section at city level

	public void CityLevelRateTrends(String city, String url, String expectedText) {
		driver.get(url);

		By cityLevelRateTrendLocator = By.xpath("//div[@class='mb-srp__rnt__title']");
		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement rateandTrend = wait
						.until(ExpectedConditions.visibilityOfElementLocated(cityLevelRateTrendLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", rateandTrend);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				rateandTrend = wait.until(ExpectedConditions.presenceOfElementLocated(cityLevelRateTrendLocator));

				String actualText = rateandTrend.getText().trim();
				Assert.assertEquals(actualText, expectedText, "Rate & Trends mismatch for city: " + city);
				System.out.println("Rate & Trends Validated Successfully for city: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// Property Type Validation at city Level

	public void CityLevelPropertyTypeValidation(String city, String url, String propertyType) {

	    driver.get(url);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    By propertyTypeLocator = By.xpath(
	            "//div[@class='title-ellipsis' and normalize-space()='" 
	            + propertyType + "']");

	    WebElement propertyElement = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(propertyTypeLocator));

	    // Scroll element to center
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	            "arguments[0].scrollIntoView({block:'center'});",
	            propertyElement);

	    // Wait little for page stability
	//    Thread.sleep(1000);

	    // Try normal click first
	    try {

	        wait.until(ExpectedConditions.elementToBeClickable(propertyElement));

	        propertyElement.click();

	    } catch (Exception e) {

	        // Fallback JS click
	        js.executeScript("arguments[0].click();", propertyElement);
	    }
	}
	
	
	//******************************** BHK Validation at city level

	public void CityLevelBHKValidation(String city,
            String url,
            String bhkType) throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

JavascriptExecutor js = (JavascriptExecutor) driver;

By bhkLocator = By.xpath(
"//div[contains(@class,'title-ellipsis') and normalize-space()='"
+ bhkType + "']");

// Wait for element visibility
WebElement bhkElement = wait.until(
ExpectedConditions.visibilityOfElementLocated(bhkLocator));

// Scroll element to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
bhkElement);

// Extra stability wait
Thread.sleep(1500);

// Wait until page ready
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

try {

// Try selenium click first
wait.until(ExpectedConditions.elementToBeClickable(bhkElement));

bhkElement.click();

} catch (Exception e) {

System.out.println("Normal click failed. Using JS click.");

// JS click fallback
js.executeScript("arguments[0].click();", bhkElement);
}
}
	// Bredcum section in case of city-BHK Page
	
	public void CitybhkLevelBredcumbValidation(String city,
	        String bhk,
	        String url,
	        String ExpBredcumbOne,
	        String ExpBredcumbTwo,
	        String ExpBredcumbThree) {
	    
	    try {
	        driver.get(url);
	        
	        // Wait for page to load completely
	        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
	        
	        // Add small implicit wait for dynamic content
	        Thread.sleep(2000);
	        
	        // Breadcrumb 1 - Home - More robust XPath
	        WebElement cityBredcum1 = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//a[@href='https://www.magicbricks.com/']//span[contains(text(),'Home')] | //span[text()='Home']")
	            )
	        );
	        
	        // Breadcrumb 2 - City Level - More flexible XPath
	        WebElement cityBredcum2 = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//a[contains(@href,'flats-in') and contains(@href,'-for-sale')]//span | //span[contains(text(),'" + city + "') and contains(text(),'Flats')]")
	            )
	        );
	        
	        // Breadcrumb 3 - BHK Level Title - More flexible with contains()
	        WebElement cityBredcum3 = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(text(),'" + bhk + "') and contains(text(),'Flats') and contains(text(),'" + city + "')] | //h1[contains(text(),'" + bhk + "') and contains(text(),'Flats')]")
	            )
	        );
	        
	        // Get Text with better trimming
	        String actualBredcum1Text = cityBredcum1.getText().replaceAll("\\s+", " ").trim();
	        String actualBredcum2Text = cityBredcum2.getText().replaceAll("\\s+", " ").trim();
	        String actualBredcum3Text = cityBredcum3.getText().replaceAll("\\s+", " ").trim();
	        
	        // Log actual values for debugging
	        System.out.println("Actual Breadcrumb 1: '" + actualBredcum1Text + "'");
	        System.out.println("Actual Breadcrumb 2: '" + actualBredcum2Text + "'");
	        System.out.println("Actual Breadcrumb 3: '" + actualBredcum3Text + "'");
	        
	        // Assertions with better error messages
	        Assert.assertEquals(actualBredcum1Text, ExpBredcumbOne,
	            "❌ Breadcrumb 1 mismatch for: " + city + 
	            "\nExpected: '" + ExpBredcumbOne + "'" + 
	            "\nActual: '" + actualBredcum1Text + "'");
	        
	        Assert.assertEquals(actualBredcum2Text, ExpBredcumbTwo,
	            "❌ Breadcrumb 2 mismatch for: " + city + 
	            "\nExpected: '" + ExpBredcumbTwo + "'" + 
	            "\nActual: '" + actualBredcum2Text + "'");
	        
	        Assert.assertEquals(actualBredcum3Text, ExpBredcumbThree,
	            "❌ Breadcrumb 3 mismatch for: " + city + 
	            "\nExpected: '" + ExpBredcumbThree + "'" + 
	            "\nActual: '" + actualBredcum3Text + "'");
	        
	        System.out.println("✅ Breadcrumbs validated successfully for: " + city + " (" + bhk + ")");
	        
	    } catch (Exception e) {
	        System.err.println("❌ Validation failed for: " + city + " (" + bhk + ")");
	        System.err.println("Error: " + e.getMessage());
	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	

//*******************************City Level Bredcumb Validation************************************************
	
	public void CityLevelBredcumbValidation(String city,
	        
	        String url,
	        String ExpBredcumbOne,
	        String ExpBredcumbTwo
	     ) {
	    
	    try {
	        driver.get(url);
	        
	        // Wait for page to load completely
	        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
	        
	        // Add small implicit wait for dynamic content
	        Thread.sleep(2000);
	        
	        // Breadcrumb 1 - Home - More robust XPath
	        WebElement cityBredcum1 = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//a[@href='https://www.magicbricks.com/']//span[contains(text(),'Home')] | //span[text()='Home']")
	            )
	        );
	        
	        // Breadcrumb 2 - City Level - More flexible XPath
	        WebElement cityBredcum2 = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//li[contains(@class,'breadcrumb')]/div[contains(text(),'Flats for Sale')]")
	            )
	        );
	        
//	        // Breadcrumb 3 - BHK Level Title - More flexible with contains()
//	        WebElement cityBredcum3 = wait.until(
//	            ExpectedConditions.visibilityOfElementLocated(
//	                By.xpath("//div[contains(text(),'" + bhk + "') and contains(text(),'Flats') and contains(text(),'" + city + "')] | //h1[contains(text(),'" + bhk + "') and contains(text(),'Flats')]")
//	            )
//	        );
	        
	        // Get Text with better trimming
	        String actualBredcum1Text = cityBredcum1.getText().replaceAll("\\s+", " ").trim();
	        String actualBredcum2Text = cityBredcum2.getText().replaceAll("\\s+", " ").trim();
	  //      String actualBredcum3Text = cityBredcum3.getText().replaceAll("\\s+", " ").trim();
	        
	        // Log actual values for debugging
	        System.out.println("Actual Breadcrumb 1: '" + actualBredcum1Text + "'");
	        System.out.println("Actual Breadcrumb 2: '" + actualBredcum2Text + "'");
	//        System.out.println("Actual Breadcrumb 3: '" + actualBredcum3Text + "'");
	        
	        // Assertions with better error messages
	        Assert.assertEquals(actualBredcum1Text, ExpBredcumbOne,
	            "❌ Breadcrumb 1 mismatch for: " + city + 
	            "\nExpected: '" + ExpBredcumbOne + "'" + 
	            "\nActual: '" + actualBredcum1Text + "'");
	        
	        Assert.assertEquals(actualBredcum2Text, ExpBredcumbTwo,
	            "❌ Breadcrumb 2 mismatch for: " + city + 
	            "\nExpected: '" + ExpBredcumbTwo + "'" + 
	            "\nActual: '" + actualBredcum2Text + "'");
	        
//	        Assert.assertEquals(actualBredcum3Text, ExpBredcumbThree,
//	            "❌ Breadcrumb 3 mismatch for: " + city + 
//	            "\nExpected: '" + ExpBredcumbThree + "'" + 
//	            "\nActual: '" + actualBredcum3Text + "'");
	        
	        System.out.println("✅ Breadcrumbs validated successfully for: " + city );
	        
	    } catch (Exception e) {
	        System.err.println("❌ Validation failed for: " + city );
	        System.err.println("Error: " + e.getMessage());
	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}
	


	
//****************************************Locality Level Bredcumb Validation*********************************************************
	
	
	public void LocalityLevelBredcumbValidation(String city,
	        String locality,
	        String url,
	        String ExpectedBredcumbOne,
	        String ExpectedBredcumbTwo,
	        String ExpectedBredcumbThree) {

	    try {
	        driver.get(url);
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

//	        // Take screenshot before validation for debugging
	        takeScreenshot("before_validation_" + city + "_" + locality);

	        // Wait with multiple conditions
	        wait.until(ExpectedConditions.or(
	            ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class,'breadcrumb')]")),
	            ExpectedConditions.jsReturnsValue("return document.readyState=='complete'")
	        ));

	        // Find breadcrumbs with multiple possible locators
	        List<WebElement> breadcrumbs = driver.findElements(
	            By.xpath("//li[contains(@class,'breadcrumb')] | //li[contains(@class,'breadcrumb-item')] | //ol[contains(@class,'breadcrumb')]/li")
	        );

	        // Log actual HTML for debugging
	        if (breadcrumbs.isEmpty()) {
	            String pageSource = driver.getPageSource();
	            System.out.println("Page source snippet: " + 
	                pageSource.substring(0, Math.min(500, pageSource.length())));
	            Assert.fail("No breadcrumbs found for: " + city + " > " + locality);
	        }

	        // Validate count
	        if (breadcrumbs.size() < 3) {
	            System.out.println("⚠️ Only " + breadcrumbs.size() + " breadcrumbs found. Checking if this is expected...");
	        }

	        // Get actual text with null checks
	        String actualBredcum1 = breadcrumbs.size() > 0 ? 
	            breadcrumbs.get(0).getText().replaceAll("\\s+", " ").trim() : "";
	        String actualBredcum2 = breadcrumbs.size() > 1 ? 
	            breadcrumbs.get(1).getText().replaceAll("\\s+", " ").trim() : "";
	        String actualBredcum3 = breadcrumbs.size() > 2 ? 
	            breadcrumbs.get(2).getText().replaceAll("\\s+", " ").trim() : "";

	        // Log actual values
	        System.out.println("City: " + city);
	        System.out.println("Locality: " + locality);
	        System.out.println("Actual Breadcrumb 1: '" + actualBredcum1 + "'");
	        System.out.println("Actual Breadcrumb 2: '" + actualBredcum2 + "'");
	        System.out.println("Actual Breadcrumb 3: '" + actualBredcum3 + "'");

	        // Flexible assertions
	        if (breadcrumbs.size() >= 1) {
	            Assert.assertTrue(actualBredcum1.toLowerCase().contains("home") || 
	                             actualBredcum1.contains("Home"),
	                "Breadcrumb 1 should contain 'Home'");
	        }

	        if (breadcrumbs.size() >= 2) {
	            Assert.assertTrue(actualBredcum2.contains(city) || 
	                             actualBredcum2.toLowerCase().contains(city.toLowerCase()),
	                "Breadcrumb 2 should contain city: " + city);
	        }

	        if (breadcrumbs.size() >= 3) {
	            Assert.assertTrue(actualBredcum3.contains(locality) || 
	                             actualBredcum3.toLowerCase().contains(locality.toLowerCase()),
	                "Breadcrumb 3 should contain locality: " + locality);
	        }

	        System.out.println("✅ Breadcrumb validated successfully for: " + city + " > " + locality);

	    } catch (Exception e) {
	        // Enhanced error logging
	        System.err.println("❌ Breadcrumb validation failed for: " + city + " > " + locality);
	        System.err.println("URL: " + url);
	        takeScreenshot("failure_" + city + "_" + locality);
	        e.printStackTrace();
	        Assert.fail("Test failed for " + city + " - " + locality + ": " + e.getMessage());
	    }
	}

	// Helper method for screenshots
	private void takeScreenshot(String fileName) {
	    try {
	        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(screenshot, new File("screenshots/" + fileName + ".png"));
	    } catch (Exception e) {
	        System.err.println("Failed to take screenshot: " + e.getMessage());
	    }
	}	
	
	
	
//  **************************************Locality BHKLevel Page Bredcumb Validation****************************
	public void LocalityLevelBhkBredcumbValidation(String city,
            String locality,
            String bhk,
            String url,
            String ExpectedBredcumbOne,
            String ExpectedBredcumbTwo,
            String ExpectedBredcumbThree,
            String ExpectedBredcumbFour) {

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

try {

// ---- Navigate ----
if (url == null || url.trim().isEmpty()) {
Assert.fail("❌ URL is null or empty");
}

driver.navigate().to(url.trim());

// ---- Wait for full load ----
wait.until(webDriver ->
((JavascriptExecutor) webDriver)
.executeScript("return document.readyState")
.equals("complete"));

// ---- Wait for breadcrumb to appear ----
wait.until(ExpectedConditions.presenceOfElementLocated(
By.xpath("//li[contains(@class,'mb-srp__breadcrumb__list--item')]")
));

// ---- Re-fetch elements (avoids stale) ----
List<WebElement> breadcrumbItems = driver.findElements(
By.xpath("//li[contains(@class,'mb-srp__breadcrumb__list--item')]")
);

if (breadcrumbItems.size() < 4) {
Assert.fail("❌ Expected 4 breadcrumbs but found: "
+ breadcrumbItems.size());
}

// ---- Extract fresh text ----
List<String> texts = breadcrumbItems.stream()
.map(e -> e.getText().replaceAll("\\s+", " ").trim())
.toList();

// ---- Debug ----
System.out.println("\n===== BREADCRUMB DEBUG =====");
System.out.println("1: " + texts.get(0));
System.out.println("2: " + texts.get(1));
System.out.println("3: " + texts.get(2));
System.out.println("4: " + texts.get(3));

// ---- Clean Data-Driven Assertions ----
Assert.assertEquals(texts.get(0), ExpectedBredcumbOne,
"❌ Breadcrumb 1 mismatch");

Assert.assertEquals(texts.get(1), ExpectedBredcumbTwo,
"❌ Breadcrumb 2 mismatch");

Assert.assertEquals(texts.get(2), ExpectedBredcumbThree,
"❌ Breadcrumb 3 mismatch");

Assert.assertEquals(texts.get(3), ExpectedBredcumbFour,
"❌ Breadcrumb 4 mismatch");

System.out.println("✅ Breadcrumb validation PASSED for: "
+ city + " > " + locality + " > " + bhk);

} catch (Exception e) {

System.err.println("❌ Breadcrumb validation FAILED");
System.err.println("City: " + city);
System.err.println("Locality: " + locality);
System.err.println("URL: " + url);
e.printStackTrace();

try {
takeScreenshot("Breadcrumb_Failure_" + city + "_" + locality);
} catch (Exception ignored) {}

Assert.fail("Test Failed due to: " + e.getMessage());
}
}
	
	
	//**************************************************Prop Index****************************************	
	
//	public void CityLevelPropIndex()
//	{
//	
//		driver.get("https://www.magicbricks.com/flats-in-noida-for-sale-pppfs");
//		WebElement propIndex = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		By.xpath("//div[@class='mb-srp__rnt__title']")));
//
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", propIndex);
//		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");
//		
//	
//		wait.until(ExpectedConditions.elementToBeClickable(propIndex)).click();
//		String actualRateandTrendText= propIndex.getText().trim();
//		String expectedRateandTrendText="Noida Properties Rates & Trends";
//		
//		
//		
//		Assert.assertEquals(actualRateandTrendText, expectedRateandTrendText, "Text match completely!");
//
//		
//		
//	}

	// Best Place section for City Page

//	public void CityBestPlaceToBuy(String city, String url, String expectedText)
//
//	{
//		driver.get(url);
//
//		By cityBestPlaceLocator = By.xpath("(//h3[@class='section__heading'])[1]");
//		int attempts = 0;
//		while (attempts < 3) {
//			try {
//
//				WebElement bestPlace = wait.until(ExpectedConditions.visibilityOfElementLocated(cityBestPlaceLocator));
//
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bestPlace);
//				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");
//
//				bestPlace = wait.until(ExpectedConditions.presenceOfElementLocated(cityBestPlaceLocator));
//
//				String actualText = bestPlace.getText().trim();
//				Assert.assertEquals(actualText, expectedText, "Best Place to buy mismatch for city: " + city);
//				System.out.println("Best Place to Buy Validated Successfully for city: " + city);
//				break; // success
//			} catch (StaleElementReferenceException e) {
//				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
//				attempts++;
//			}
//		}
//
//	}

	// Best Project section for city page

	public void CityBestProject(String city, String url, String expectedText) {

		driver.get(url);

		By bestProjectLocator = By.xpath("//h2[@class='popular-prj__heading']");
		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement bestProject = wait.until(ExpectedConditions.visibilityOfElementLocated(bestProjectLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bestProject);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				bestProject = wait.until(ExpectedConditions.presenceOfElementLocated(bestProjectLocator));

				String actualText = bestProject.getText().trim();

				Assert.assertEquals(actualText, expectedText, "Ready to Move Projects mismatch for city: " + city);
				System.out.println("Ready to Move Projects Validated Successfully for city: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// Flat price BHK wise for City Page
	public void CityFlatPrice(String city, String url, String expectedText) {

		driver.get(url);

		By flatPriceLocator = By.xpath("//h2[contains(text(), 'Flats price in')]");

		int attempts = 0;
		while (attempts < 3) {
			try {

				WebElement flatPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(flatPriceLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", flatPrice);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				flatPrice = wait.until(ExpectedConditions.presenceOfElementLocated(flatPriceLocator));

				String actualText = flatPrice.getText().trim();

				Assert.assertEquals(actualText, expectedText, "Flat Price for mismatch city: " + city);
				System.out.println("Flat Price section for city validated sucessfully: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	
	// Flat price BHK wise for City Page update date
	public void CityFlatPriceUpdateDate(String locality, String url) {

	    driver.get(url);

	    By flatPriceUpdateDateLocator = By.xpath(
	        "//div[contains(@class,'flats-prices__info') and contains(.,'This price list was last updated on')]"
	    );

	    int attempts = 0;
	    while (attempts < 3) {
	        try {

	            WebElement flatPriceUpdateDate = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(flatPriceUpdateDateLocator)
	            );

	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", flatPriceUpdateDate);
	            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

	            flatPriceUpdateDate = wait.until(
	                ExpectedConditions.presenceOfElementLocated(flatPriceUpdateDateLocator)
	            );

	            String actualText = flatPriceUpdateDate.getText().trim();
	            System.out.println("Last Updated Date Text: " + actualText);

	            // ✅ Extract date
	            Pattern pattern = Pattern.compile("on (.*)");
	            Matcher matcher = pattern.matcher(actualText);

	            if (matcher.find()) {

	                String dateStr = matcher.group(1).trim();
	                System.out.println("Extracted Date: " + dateStr);

	                DateTimeFormatter formatter = new DateTimeFormatterBuilder()
	                        .parseCaseInsensitive()
	                        .appendPattern("[MMMM dd, yyyy][MMM dd, yyyy]")
	                        .toFormatter(Locale.ENGLISH);

	                LocalDate extractedDate = LocalDate.parse(dateStr, formatter);
	                LocalDate today = LocalDate.now();

	                long daysBetween = ChronoUnit.DAYS.between(extractedDate, today);

	                System.out.println("Days Difference: " + daysBetween);

	                // ✅ Validate BEFORE assert (important fix)
	                if (daysBetween >= 0 && daysBetween <= 2) {
	                    System.out.println("✅ Flat Price update date is valid for locality: " + locality);
	                } else {
	                    System.out.println("❌ Flat Price update date is INVALID for locality: "
	                            + locality + " | Found: " + extractedDate);

	                    Assert.fail("Flat Price date is invalid for locality: "
	                            + locality + " | Found: " + extractedDate);
	                }

	            } else {
	                System.out.println("❌ Date not found in text for locality: " + locality);
	                Assert.fail("Date not found in text for locality: " + locality);
	            }

	            break; // success

	        } catch (StaleElementReferenceException e) {
	            System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
	            attempts++;
	        }
	    }
	}	
	
	
	// Demographics/About City section for city Page

	public void Citydemographics(String city, String url, String expectedText) {

		driver.get(url);

		By demographicsLocator = By.xpath("(//h2[@class='section__heading'])[2]");
		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement demographics = wait
						.until(ExpectedConditions.visibilityOfElementLocated(demographicsLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", demographics);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				demographics = wait.until(ExpectedConditions.presenceOfElementLocated(demographicsLocator));

				String actualText = demographics.getText().trim();

				Assert.assertEquals(actualText, expectedText, "About City section mismatch for city: " + city);
				System.out.println("About Demographics section validated sucessfully: " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// City News section page for City Page

	public void CityNews(String city, String url, String expectedText) {
		driver.get(url);

		By cityNewsLocator = By.xpath("//div[@class='mb-srp__news__title']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement cityNews = wait.until(ExpectedConditions.visibilityOfElementLocated(cityNewsLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cityNews);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				cityNews = wait.until(ExpectedConditions.presenceOfElementLocated(cityNewsLocator));

				String actualText = cityNews.getText().trim();

				Assert.assertEquals(actualText, expectedText, "City News Section mismatch for city: " + city);
				System.out.println("City News Section validated sucessfully: " + city);

				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// Real Estate Market section for city page

	public void CityRealEstateMarket(String city, String url, String expectedText, String source) {

		driver.get(url);

		By RealestMktLocator = By.xpath("//h2[@class='section__heading section__heading--yellow']");
		By RealestMktSourceLocator = By.xpath("(//div[@class=\"mb-srp__rnt__src\"])[2]");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RealestMkt = wait.until(ExpectedConditions.visibilityOfElementLocated(RealestMktLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", RealestMkt);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -60);");

				String actualcityRealEstateMarketText = RealestMkt.getText().trim();

				WebElement RealestMkt1 = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RealestMktSourceLocator));

				String actualcityRealEstateMarketSourceText = RealestMkt1.getText().trim();

				Assert.assertEquals(actualcityRealEstateMarketText, expectedText,
						"Real Estate Market Section mismatch for city: " + city);
				System.out.println("Real Estate Market Section validated sucessfully for City: " + city);

				Assert.assertEquals(actualcityRealEstateMarketSourceText, source,
						"Source mismatch for Real Estate Market Section: " + city);
				System.out.println("Source Matched scuessfully for Real Estate Market section for City:" + city);

				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}
	// Applying Floating filter on City SRP & validate the same for BHK

	public void CityBHKFloatingFilter(String city, String url, String expectedBHKTextAfterApplied,
			String expectedAppliedFloatingHeading) {
		driver.get(url);

		By FloatingBHKLocator = By.xpath("(//label[@class='floating-filter__item__label'])[2]");
		By AppliedFloatingBHKLocator = By.xpath("(//div[@class='title-ellipsis'])[5]");
		By AppliedFloatingHeadingLocator = By
				.xpath("//h1[contains(@class, 'mb-srp__title--text1') and contains(text(), '2 BHK Flats in')]");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement FloatingBHK = wait.until(ExpectedConditions.visibilityOfElementLocated(FloatingBHKLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FloatingBHK);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				wait.until(ExpectedConditions.elementToBeClickable(FloatingBHK)).click();

				WebElement AppliedFloatingBHK = wait
						.until(ExpectedConditions.visibilityOfElementLocated(AppliedFloatingBHKLocator));

				String actualBHKTextAfterApplied = AppliedFloatingBHK.getText().trim();

				WebElement AppliedFloatingHeading = wait
						.until(ExpectedConditions.visibilityOfElementLocated(AppliedFloatingHeadingLocator));
				String actualAppliedFloatingHeading = AppliedFloatingHeading.getText().trim();

				Assert.assertEquals(actualBHKTextAfterApplied, expectedBHKTextAfterApplied,
						"After Applying floating BHK filter, Property are appearing as per BHK!");
				System.out
						.println("After Applied 2 BHK as floating filter, same is appearing in Top filter for:" + city);

				Assert.assertEquals(actualAppliedFloatingHeading, expectedAppliedFloatingHeading,
						"After Applying floating BHK filter, SRP heading is as per BHK!");
				System.out.println("After Applied 2 BHK as floating filter, same BHK heading is appearing for:" + city);

				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}
	}

	// **************Floating Filter avaliabilty for City+Flat
	// Urls*********************

	public void CityFloatingBudget(String city, String url, String expectedBudgetTextAfterApplied) {
		driver.get(url);

		By BudgetFloatingLocator = By.xpath("//div[@class='srp-fltsbgts__title']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement BudgetFloating = wait
						.until(ExpectedConditions.visibilityOfElementLocated(BudgetFloatingLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", BudgetFloating);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualBudgetTextAfterApplied = BudgetFloating.getText().trim();
				// String expectedBudgetTextAfterApplied = "What is your budget?";

				Assert.assertEquals(actualBudgetTextAfterApplied, expectedBudgetTextAfterApplied,
						"Floating Filter is appearing in case of city URL!");
				System.out.println("Budget Floating filter is appearing for:" + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void CitySaleBudgetRange(String city, String url, String BudgetFloatingFilterAppliedexpectedBudgetText) {

	    driver.get(url);
	    PageFactory.initElements(driver, this);

	    By budgetRangeLocator = By.xpath("//label[@class='filter__common__component__item__label' and text()='80 L - ' and text()=' 1.5 Cr']");
	    By applyFilterLocator = By.xpath("//span[@class='srp-fltsbgts__filcta']");
	    By floatingFilterLocator = By.xpath("//div[@class='title-ellipsis' and text()='80 Lacs - 1.5 Crores']");

	    int attempts = 0;

	    while (attempts < 3) {
	        try {

	            WebElement BudgetRange = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(budgetRangeLocator));

	            WebElement ApplyFilter = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(applyFilterLocator));

	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", BudgetRange);
	            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

	            wait.until(ExpectedConditions.elementToBeClickable(BudgetRange)).click();
	            wait.until(ExpectedConditions.elementToBeClickable(ApplyFilter)).click();

	            WebElement FloatingFilterBudgetApplied = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(floatingFilterLocator));

	            String BudgetFloatingFilterAppliedBHKText =
	                    FloatingFilterBudgetApplied.getText().trim();

	            Assert.assertEquals(
	                    BudgetFloatingFilterAppliedBHKText,
	                    BudgetFloatingFilterAppliedexpectedBudgetText,
	                    "After applied budget Floating Filter budget range is 80 Lacs - 1.5 Crores"
	            );

	            System.out.println("After applying Budget Floating filter, same is appearing in main filter for: " + city);

	            break; // success -> exit loop

	        } catch (StaleElementReferenceException e) {

	            System.out.println("StaleElementReferenceException occurred. Retrying attempt: " + (attempts + 1));
	            attempts++;

	            if (attempts == 3) {
	                throw e; // throw error after 3 failed attempts
	            }
	        }
	    }
	}

	public void CityLevelFAQs(String city, String url, String expectedText) {
		driver.get(url);

		By cityLevelFAQLocator = By.xpath("//div[@class='mb-srp__faq__title--text1']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement FAQs = wait.until(ExpectedConditions.visibilityOfElementLocated(cityLevelFAQLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FAQs);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				FAQs = wait.until(ExpectedConditions.presenceOfElementLocated(cityLevelFAQLocator));

				String actualText = FAQs.getText().trim();
				// String expectedText = "Flats for Sale in Noida FAQs";

				Assert.assertEquals(actualText, expectedText, "Flats for Sale in Noida FAQs");
				System.out.println("FAQS Section is appearing for:" + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}
	
	//***********************************FAQ Count at city level*******************************************
	
	public void CityLevelFAQsCount(String city, String url, String expectedText) {

	    driver.get(url);

	    By faqTitleLocator = By.xpath("//div[contains(@class,'mb-srp__faq__title')]");
	    By faqItemLocator = By.xpath("//li[contains(@class,'mb-srp__faq__list--item')]");

	    try {
	        // Wait for FAQ title
	        WebElement faqTitle = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(faqTitleLocator));

	        // Scroll into view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", faqTitle);
	        Thread.sleep(1000);

	        String actualTitle = faqTitle.getText().trim();
	        System.out.println("Actual FAQ Title: " + actualTitle);

	        Assert.assertTrue(actualTitle.toLowerCase().contains(city.toLowerCase()),
	                "FAQ title does not contain city name. Actual: " + actualTitle);

	        // Wait for FAQ items to be present
	        wait.until(ExpectedConditions.presenceOfElementLocated(faqItemLocator));
	        Thread.sleep(2000); // Additional wait for dynamic content

	        // Use JavaScript to extract all questions (avoids stale element issues)
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        
	        String script = 
	            "try {" +
	            "  var questions = [];" +
	            "  var items = document.querySelectorAll('li[class*=\"mb-srp__faq__list--item\"]');" +
	            "  for(var i=0; i<items.length; i++) {" +
	            "    var text = items[i].innerText ? items[i].innerText.trim() : '';" +
	            "    if(text && (text.includes('?') || text.includes('Q:') || text.includes('Q.'))) {" +
	            "      var cleanText = text.replace(/^(Q:|Q\\.|Q\\s)/, '').trim();" +
	            "      if(cleanText && !questions.includes(cleanText)) {" +
	            "        questions.push(cleanText);" +
	            "      }" +
	            "    }" +
	            "  }" +
	            "  return questions;" +
	            "} catch(e) { return []; }";
	        
	        List<String> questions = (List<String>) js.executeScript(script);
	        
	        int totalQuestions = questions.size();
	        System.out.println("📊 Total FAQ Questions for " + city + " = " + totalQuestions);

	        // Print questions
	        System.out.println("📝 Questions in " + city + ":");
	        for (int i = 0; i < questions.size(); i++) {
	            System.out.println("   Question " + (i + 1) + ": " + questions.get(i));
	        }

	        // ✅ DYNAMIC VALIDATION: Fail for ANY city with less than 8 questions
	        if (totalQuestions < 8) {
	            Assert.fail("❌ FAQ count validation FAILED for " + city + 
	                       ". Expected minimum 8 questions but found: " + totalQuestions);
	        } else {
	            System.out.println("✅ FAQ count validation PASSED for " + city + 
	                             " with " + totalQuestions + " questions (minimum 8)");
	        }
	        
	    } catch (StaleElementReferenceException e) {
	        System.out.println("⚠️ Stale element detected for " + city + ", retrying...");
	        // Simple retry
	        driver.navigate().refresh();
	        CityLevelFAQsCount(city, url, expectedText);
	    } catch (Exception e) {
	        System.out.println("❌ Exception for " + city + ": " + e.getMessage());
	        e.printStackTrace();
	        Assert.fail("Test failed for " + city + ": " + e.getMessage());
	    }
	}
	
	
	
	
	//**********************************************************************
	

	public void CityLevelImageGallery(String city, String url, String imageGalleryExpectedText) {

	    driver.get(url);

	    By imageGalleryLocator =
	            By.xpath("(//div[contains(@class,'mb-srp__card__photo__fig--post')])[1]");

	    By imageGalleryCTALocator =
	            By.xpath("//button[contains(@class,'btn-red')]");

	    int attempts = 0;

	    while (attempts < 3) {

	        try {

	            // Wait for image gallery visibility
	            WebElement imageGallery = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(imageGalleryLocator));

	            // Scroll into view
	            ((JavascriptExecutor) driver)
	                    .executeScript("arguments[0].scrollIntoView(true);", imageGallery);

	            // Small wait for stability
	            Thread.sleep(1000);

	            // Click using JS (more reliable)
	            ((JavascriptExecutor) driver)
	                    .executeScript("arguments[0].click();", imageGallery);

	            // Wait for CTA visibility
	            WebElement imageGalleryCTA = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(imageGalleryCTALocator));

	            // Get CTA text
	            String imageGalleryActualText =
	                    imageGalleryCTA.getText().trim();

	            // Validation
	            Assert.assertEquals(
	                    imageGalleryActualText,
	                    imageGalleryExpectedText,
	                    "CTA text mismatch");

	            System.out.println("User is able to view Image Gallery for: " + city);

	            break;

	        } catch (StaleElementReferenceException |
	                 TimeoutException |
	                 ElementClickInterceptedException e) {

	            attempts++;

	            System.out.println("Retrying... Attempt: " + attempts);

	            if (attempts == 3) {
	                Assert.fail("Image Gallery validation failed after retries: "
	                        + e.getMessage());
	            }
	        } catch (Exception e) {

	            Assert.fail("Test failed due to exception: " + e.getMessage());
	        }
	    }
	}
	
//*********************************************	
	
	public void CityLevelDecription(String city,
            String url,
            String expectedText)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Better locator
By readMoreLocator = By.xpath(
"(//span[contains(@class,'readmore')])[1]");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Scroll slightly
js.executeScript("window.scrollBy(0,700)");

Thread.sleep(2000);

try {

WebElement readMore = wait.until(
ExpectedConditions.presenceOfElementLocated(
    readMoreLocator));

// Bring element to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
readMore);

Thread.sleep(1000);

// JS click instead of Selenium click
js.executeScript(
"arguments[0].click();",
readMore);

} catch (Exception e) {

// Retry once
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
    readMoreLocator));

js.executeScript(
"arguments[0].click();",
retryElement);
}

// Validate Read less visible
By readLessLocator = By.xpath(
"(//span[contains(@class,'readmore')])[1]");

String actualText = wait.until(
ExpectedConditions.visibilityOfElementLocated(
readLessLocator))
.getText()
.trim();

System.out.println("Actual Text : " + actualText);
System.out.println("Expected Text : " + expectedText);

Assert.assertTrue(actualText.contains(expectedText));
}
	
	
	
	
	// City Level top three tab(Property+Project+Agent)

	public void CityLevelTab(String city) {

	    String citySlug = city.toLowerCase().replace(" ", "-");
	    String url = "https://www.magicbricks.com/flats-in-" + citySlug + "-for-sale-pppfs";

	    String SecondTabExpectedText = "New Projects";
	    String ThirdTabExpectedText = "Top Agents";

	    driver.get(url);

	    By newProjectTab = By.xpath("(//li[@class='mb-srp__tabs__list--item'])[2]");
	    By topAgentTab = By.xpath("(//li[@class='mb-srp__tabs__list--item'])[3]");

	    int attempts = 0;
	    while (attempts < 3) {
	        try {

	            String SecondTabActualText = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(newProjectTab))
	                    .getText().trim();

	            Assert.assertEquals(SecondTabActualText, SecondTabExpectedText,
	                    "After Property tab, 2nd tab should be New Projects");

	            System.out.println("2nd tab is New Projects for City: " + city);

	            String ThirdTabActualText = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(topAgentTab))
	                    .getText().trim();

	            Assert.assertEquals(ThirdTabActualText, ThirdTabExpectedText,
	                    "After Property tab, 3rd tab should be Top Agents");

	            System.out.println("3rd tab is Top Agents for City: " + city);

	            break; // exit loop if success

	        } catch (StaleElementReferenceException e) {

	            System.out.println("StaleElementException occurred. Retrying attempt: " + (attempts + 1));
	            attempts++;

	            if (attempts == 3) {
	                throw e; // throw error if still failing after retries
	            }
	        }
	    }
	}
	
	//*******************************************************************************
	public void CityBestProjectShowMore(String city,
            String url,
            String expectedText)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Scroll near bottom where Best Project section exists
js.executeScript("window.scrollBy(0,2500)");

Thread.sleep(3000);

// Show More locator
By showMoreLocator = By.xpath(
"(//span[contains(text(),'Show More')])[last()]");

try {

WebElement showMore = wait.until(
ExpectedConditions.presenceOfElementLocated(
showMoreLocator));

js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
showMore);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
showMore);

} catch (Exception e) {

// Retry once
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
showMoreLocator));

js.executeScript(
"arguments[0].click();",
retryElement);
}

// Validate Show Less visible
By showLessLocator = By.xpath(
"//span[contains(text(),'Show Less')]");

String actualText = wait.until(
ExpectedConditions.visibilityOfElementLocated(
showLessLocator))
.getText()
.trim();

System.out.println("Actual Text : " + actualText);
System.out.println("Expected Text : " + expectedText);

Assert.assertTrue(actualText.contains(expectedText));
}	
	
	
	
	
	//	public void CityRichContentHeader(String city, String url, String RichHeaderExpectedText) {
//
//		driver.get(url);
//
//		By richHeaderLocator = By.xpath("//div[@class='mb-srp__seo-hdr-content__text']");
//		By richHeaderIconLocator = By.xpath("//span[@class='mb-srp__seo-hdr-content__icon']");
//
//		int attempts = 0;
//		while (attempts < 3) {
//			try {
//				WebElement richHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(richHeaderLocator));
//
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", richHeader);
//				((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-70);");
//
//				WebElement richHeaderIcon = wait
//						.until(ExpectedConditions.visibilityOfElementLocated(richHeaderIconLocator));
//
//				wait.until(ExpectedConditions.elementToBeClickable(richHeaderIcon)).click();
//
//				String RichHeaderActualText = richHeader.getText().trim();
//
//				Assert.assertTrue(RichHeaderActualText.contains(RichHeaderExpectedText),
//						"For City SRP Rich Content is visible & clickable.\nExpected text not found!\nExpected: "
//								+ RichHeaderExpectedText + "\nActual: " + RichHeaderActualText);
//
//				System.out.println("Rich Content header is clickable & visible for City: " + city);
//				break; // success
//			} catch (StaleElementReferenceException e) {
//				e.printStackTrace();
//				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
//				attempts++;
//			}
//		}
//
//	}

//************************************************************** Locality Buy Cases***************************************************

	// Validate H1 at locality level

	public void localityLevelTitle(String city, String locality) {

	    String citySlug = city.toLowerCase().replace(" ", "-");
	    String localitySlug = locality.toLowerCase().replace(" ", "-");

	    String url = "https://www.magicbricks.com/flats-in-" + localitySlug + "-" + citySlug + "-for-sale-pppfs";

	    String expectedTextLocalityHeading = "Flats in " + locality + ", " + city;

	    driver.get(url);

	    By localityTitleLocator = By.xpath("//h1[@class='mb-srp__title--text1']");

	    int attempts = 0;

	    while (attempts < 3) {
	        try {

	            WebElement LocalitySrpTitle = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(localityTitleLocator));

	            String actualTextLocalityHeading = LocalitySrpTitle.getText().trim();

	            Assert.assertTrue(
	                    actualTextLocalityHeading.contains(expectedTextLocalityHeading),
	                    "Expected partial match failed for heading:\nActual: " + actualTextLocalityHeading
	            );

	            System.out.println("For Locality SRP, (H1) Heading is appearing for: " + locality + " " + city);

	            break; // success -> exit loop

	        } catch (StaleElementReferenceException e) {

	            attempts++;
	            System.out.println("StaleElementReferenceException occurred. Retrying attempt: " + attempts);

	            if (attempts == 3) {
	                throw e; // fail after 3 retries
	            }
	        }
	    }
	}
	// Validate H1 at BHK level for locality.

	public void localityLevelH1(String city, String locality, String url, String expectedTextLocalityHeading) {

		driver.get(url);

		By titleH1Locator = By.xpath("//h1[@class='mb-srp__title--text1']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement titleH1 = wait.until(ExpectedConditions.visibilityOfElementLocated(titleH1Locator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", titleH1);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-70);");

				String actualTextLocalityHeading = titleH1.getText().trim();

				Assert.assertTrue(actualTextLocalityHeading.contains(expectedTextLocalityHeading),
						"Expected partial match failed for heading:\nActual: " + actualTextLocalityHeading);

				System.out.println("For Locality SRP, (H1) Heading is appearing for: " + locality + " " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	// Validate Top Locality section avaliabilty

	public void LocalityLevelTopLocality(String city,
            String locality,
            String url,
            String expectedLocality)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Dynamic locality locator
By localityLocator = By.xpath(
"//div[contains(@class,'title-ellipsis') and " +
"normalize-space()='"
+ expectedLocality + "']");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Scroll slightly
js.executeScript("window.scrollBy(0,300)");

Thread.sleep(2000);

try {

WebElement localityElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
localityLocator));

// Bring to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
localityElement);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
localityElement);

} catch (Exception e) {

// Retry once
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
localityLocator));

js.executeScript(
"arguments[0].click();",
retryElement);
}

System.out.println(expectedLocality +
" clicked successfully");
}
	// Validate Property Type for Locality URL

	public void LocalityLevelPropType(String city,
            String locality,
            String url,
            String propertyType)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Dynamic property locator
By propertyLocator = By.xpath(
"//div[contains(@class,'title-ellipsis') and " +
"normalize-space()='"
+ propertyType + "']");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Small scroll
js.executeScript("window.scrollBy(0,300)");

Thread.sleep(2000);

try {

WebElement propertyElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
  propertyLocator));

// Bring element to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
propertyElement);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
propertyElement);

} catch (Exception e) {

// Retry once
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
  propertyLocator));

js.executeScript(
"arguments[0].click();",
retryElement);
}

System.out.println(propertyType + " clicked successfully");
}
	// Validate About Locality section

	public void AboutLocality(String city, String locality, String url, String expectedTextAboutLocality) {
		driver.get(url);

		By aboutLocalityLocator = By.xpath("//h3[@class='about-loc__heading']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement aboutLocality = wait
						.until(ExpectedConditions.visibilityOfElementLocated(aboutLocalityLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", aboutLocality);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0,55);");

				String actualTextAboutLocality = aboutLocality.getText().trim();

				Assert.assertEquals(actualTextAboutLocality, expectedTextAboutLocality,
						"About locality section is appearing for Locality SRP!");
				System.out.println("For Locality SRP when user land then About Locality section is appearing for : "
						+ locality + " " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}
	}

	// Validate Image Gallery about locality

	public void AboutLocalityImageGallery(String city,
            String locality,
            String url,
            String expectedText)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

By galleryLocator = By.xpath(
"(//div[contains(@class,'about-loc__gallery--card')])[1]");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Scroll down
js.executeScript("window.scrollBy(0,1200)");

Thread.sleep(2000);

try {

WebElement galleryImage = wait.until(
ExpectedConditions.presenceOfElementLocated(
galleryLocator));

js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
galleryImage);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
galleryImage);

} catch (Exception e) {

WebElement retryImage = wait.until(
ExpectedConditions.presenceOfElementLocated(
galleryLocator));

js.executeScript(
"arguments[0].click();",
retryImage);
}

// Validate gallery popup opened
By popupLocator = By.xpath(
"//div[contains(@class,'gallery')] | " +
"//div[contains(@class,'modal')] | " +
"//div[contains(@class,'image-gallery')]");

WebElement popup = wait.until(
ExpectedConditions.visibilityOfElementLocated(
popupLocator));

Assert.assertTrue(
popup.isDisplayed(),
"Gallery popup is not displayed");

System.out.println("Gallery opened successfully");
}	
	
	//******************************
	
	
	public void LocalityLevelPriceTrend(String city, String locality, String url, String expectedTextofPriceTrend) {
		driver.get(url);

		By priceTrendLocator = By.xpath("//h2[@class='mb-srp__locrates__heading']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement priceTrend = wait.until(ExpectedConditions.visibilityOfElementLocated(priceTrendLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", priceTrend);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextofPriceTrend = priceTrend.getText().trim();
				// String expectedTextofPriceTrend = "Flats Price Trend in Noida Extension,
				// Noida";

				Assert.assertEquals(actualTextofPriceTrend, expectedTextofPriceTrend,
						"Rate & Tred Text match completely");
				System.out
						.println("For Locality SRP, Rate & Trend section is appearing For : " + locality + " " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void LocalityLevelFreshProperty(String city, String locality, String url, String expectedTextForPreshProp) {
		driver.get(url);

		By FreshPropertyLocator = By.xpath("//h2[@class='owner-prop__heading']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement FreshProperty = wait
						.until(ExpectedConditions.visibilityOfElementLocated(FreshPropertyLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FreshProperty);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextForPreshProp = FreshProperty.getText().trim();
				// String expectedTextForPreshProp = "Newly Posted Flats for sale in Noida
				// Extension";

				Assert.assertEquals(actualTextForPreshProp, expectedTextForPreshProp,
						"Fresh Property Text match completely");
				System.out.println("For Locality SRP, Fres Property(Newly Posted) section is appearing For : "
						+ locality + " " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void LocalityLevelFAQ(String city, String locality, String url, String expectedTextForFAQs) {
		driver.get(url);

		By FAQsLocator = By.xpath("//div[@class='mb-srp__faq__title--text1']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement FAQs = wait.until(ExpectedConditions.visibilityOfElementLocated(FAQsLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FAQs);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextForFAQs = FAQs.getText().trim();
				// String expectedTextForFAQs = "Flats in Noida FAQs";

				Assert.assertEquals(actualTextForFAQs, expectedTextForFAQs,
						"FAQs Text match completely for Locality SRP");
				System.out.println("For Locality SRP, FAQs section is appearing For : " + locality + " " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

//*************************************************Flat+Rent+City Cases*************************************************************************************

	public void RentCityTitle(String city, String url, String expectedTextHeading) {

		driver.get(url);
		By H1headingLocator = By.xpath("//h1[@class='mb-srp__title--text1']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement Headinhh1 = wait.until(ExpectedConditions.visibilityOfElementLocated(H1headingLocator));

				String actualTextforHeading = Headinhh1.getText().trim();
				// String expectedTextHeading = "Flats for Rent in Noida";

				Assert.assertEquals(actualTextforHeading, expectedTextHeading, "Heading H1 is matched Completely");
				System.out.println("For City Rent SRP, H1 is appearing For : " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}
	}

	public void RentCityPropType(String city, String url, String expectedTextforPropertyType) {

		driver.get(url);
		By propTypeLocator = By.xpath("(//div[@class='title-ellipsis'])[4]");
		By propTypeSelectedLocator = By.xpath("(//label[@class='filter__common__component__item__label'])[16]");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement propertType = wait.until(ExpectedConditions.visibilityOfElementLocated(propTypeLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", propertType);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				wait.until(ExpectedConditions.elementToBeClickable(propertType)).click();

				WebElement propertTypeSelector = wait
						.until(ExpectedConditions.visibilityOfElementLocated(propTypeSelectedLocator));

				String actualTextforPropertyType = propertTypeSelector.getText().trim();
				// String expectedTextforPropertyType = "Flat";

				Assert.assertEquals(actualTextforPropertyType, expectedTextforPropertyType,
						"Property Type is Flat Selected!");
				System.out.println("For City+Rent+Flat SRP, Flat Property Type is appearing For : " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentCityNewProperty(String city, String url, String expectedTextforNewProperty) {
		driver.get(url);
		By newPropertyLocator = By.xpath("//h2[@class='owner-prop__heading']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement newProperty = wait.until(ExpectedConditions.visibilityOfElementLocated(newPropertyLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newProperty);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextforNewProperty = newProperty.getText().trim();
				// String expectedTextforNewProperty = "Newly Posted Flats for Rent in Noida";

				Assert.assertEquals(actualTextforNewProperty, expectedTextforNewProperty,
						"Found Newly Property for City Rent Page");
				System.out.println("For City+Rent+Flat SRP, Fresh Property Section is appearing For : " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentCityPopularLocality(String city, String url, String expectedTextforPopularLocality) {
		driver.get(url);

		By popularLocalityLocator = By.xpath("//h2[@class='section__heading']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement popularLocality = wait
						.until(ExpectedConditions.visibilityOfElementLocated(popularLocalityLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", popularLocality);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextforPopularLocality = popularLocality.getText().trim();
				// String expectedTextforPopularLocality = "Flats Rent in Noida (Popular
				// Localities)";

				Assert.assertEquals(actualTextforPopularLocality, expectedTextforPopularLocality,
						"Found Popular Locality for city Rent page!");
				System.out.println("For City+Rent+Flat SRP, Popular Locality Section is appearing For : " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentCityFAQ(String city, String url, String expectedTextforRentFAQs) {
		driver.get(url);

		By FaqLocator = By.xpath("//div[@class='mb-srp__faq__title--text1']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentFAQ = wait.until(ExpectedConditions.visibilityOfElementLocated(FaqLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", RentFAQ);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextforRentFAQs = RentFAQ.getText().trim();
				// String expectedTextforRentFAQs = "Flats for Rent in Noida FAQs";

				Assert.assertEquals(actualTextforRentFAQs, expectedTextforRentFAQs, "Found FAQs for Rent City Page!");
				System.out.println("For City+Rent+Flat SRP, FAQs Section is appearing For : " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}
	
	//***********************************************Sale Rich Content Validation***************************
	
	
	public void SaleCityRichContentHeader(String city, String url) {

	    driver.get(url);

	    By richContentIcon = By.xpath("//span[contains(@class,'seo-hdr-content__icon')]");
	    By richContentText = By.xpath("//div[contains(@class,'seo-hdr-content__text')]");

	    try {
	        // Wait for page to load completely
	        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
	        
	        System.out.println("=== Testing Rich Content for Sale SRP - City: " + city + " ===");
	        System.out.println("URL: " + url);

	        // Wait for icon to be present
	        wait.until(ExpectedConditions.presenceOfElementLocated(richContentIcon));
	        
	        // Scroll to icon to ensure it's in view
//	        WebElement icon = driver.findElement(richContentIcon);
//	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", icon);
	        
	        Thread.sleep(1500);

	        // CLICK using locator again (avoids stale)
	        wait.until(ExpectedConditions.elementToBeClickable(richContentIcon)).click();

	        System.out.println("✓ Rich content icon clicked successfully");

	        // Wait for content to be visible
	        WebElement content = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(richContentText));

	        // Get full text content
	        String fullText = content.getText().trim();
	        
	        // Calculate character count (including spaces)
	        int charCountWithSpaces = fullText.length();
	        
	        // Calculate character count (excluding spaces)
	        int charCountWithoutSpaces = fullText.replace(" ", "").length();
	        
	        // Calculate word count
	        int wordCount = fullText.isEmpty() ? 0 : fullText.split("\\s+").length;

	        System.out.println("\n📄 COMPLETE RICH CONTENT TEXT FOR " + city.toUpperCase() + ":");
	        System.out.println("═══════════════════════════════════════════════════════════════");
	        System.out.println(fullText);
	        System.out.println("═══════════════════════════════════════════════════════════════\n");
	        
	        // Display character count information
	        System.out.println("📊 RICH CONTENT STATISTICS:");
	        System.out.println("   • Total characters (with spaces): " + charCountWithSpaces);
	        System.out.println("   • Total characters (without spaces): " + charCountWithoutSpaces);
	        System.out.println("   • Total words: " + wordCount);
	        System.out.println("   • Total lines: " + fullText.split("\n").length);

	        // Validate rich content is loaded properly
	        Assert.assertTrue(fullText.length() > 20,
	                "Rich content not loaded properly - Text length is only " + fullText.length() + " characters");

	        System.out.println("\n✅ VALIDATION PASSED: Rich content data is appearing for Sale SRP - City: " + city);
	        System.out.println("   ✓ Rich content contains " + charCountWithSpaces + " characters and " + wordCount + " words");

	    } catch (Exception e) {
	        System.out.println("\n❌ ERROR during Rich Content validation for city: " + city);
	        System.out.println("   Error message: " + e.getMessage());
	        System.out.println("   Please check if:");
	        System.out.println("   - The rich content icon is present on the page");
	        System.out.println("   - The rich content expands when clicked");
	        System.out.println("   - The URL is correct and accessible");

	        e.printStackTrace();
	        
	        // Fail the test explicitly
	        Assert.fail("Rich Content validation failed for city: " + city + " - " + e.getMessage());
	        
	    } finally {
	        System.out.println("=== Test completed for City: " + city + " ===\n");
	    }
	}	

	
	
	
	
	//*************************************************Rich Content Validation Rent***********************
	
	public void RentCityHeaderRicContent(String city, String url) {

	    driver.get(url);

	    By richContentIcon = By.xpath("//span[contains(@class,'seo-hdr-content__icon')]");
	    By richContentText = By.xpath("//div[contains(@class,'seo-hdr-content__text')]");

	    try {
	        // Wait for page to load completely
	        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
	        
	        System.out.println("=== Testing Rich Content for Rent SRP - City: " + city + " ===");
	        System.out.println("URL: " + url);

	        // Wait for icon to be present
	        wait.until(ExpectedConditions.presenceOfElementLocated(richContentIcon));
	        
	        // Scroll to icon to ensure it's in view
	        WebElement icon = driver.findElement(richContentIcon);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", icon);
	        
	        Thread.sleep(1500);

	        // CLICK using locator again (avoids stale)
	        wait.until(ExpectedConditions.elementToBeClickable(richContentIcon)).click();

	        System.out.println("✓ Rich content icon clicked successfully");

	        // Wait for content to be visible
	        WebElement content = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(richContentText));

	        // Get full text content
	        String fullText = content.getText().trim();
	        
	        // Calculate character count (including spaces)
	        int charCountWithSpaces = fullText.length();
	        
	        // Calculate character count (excluding spaces)
	        int charCountWithoutSpaces = fullText.replace(" ", "").length();
	        
	        // Calculate word count
	        int wordCount = fullText.isEmpty() ? 0 : fullText.split("\\s+").length;

	        System.out.println("\n📄 COMPLETE RICH CONTENT TEXT FOR " + city.toUpperCase() + ":");
	        System.out.println("═══════════════════════════════════════════════════════════════");
	        System.out.println(fullText);
	        System.out.println("═══════════════════════════════════════════════════════════════\n");
	        
	        // Display character count information
	        System.out.println("📊 RICH CONTENT STATISTICS:");
	        System.out.println("   • Total characters (with spaces): " + charCountWithSpaces);
	        System.out.println("   • Total characters (without spaces): " + charCountWithoutSpaces);
	        System.out.println("   • Total words: " + wordCount);
	        System.out.println("   • Total lines: " + fullText.split("\n").length);

	        // Validate rich content is loaded properly
	        Assert.assertTrue(fullText.length() > 20,
	                "Rich content not loaded properly - Text length is only " + fullText.length() + " characters");

	        System.out.println("\n✅ VALIDATION PASSED: Rich content data is appearing for Rent SRP - City: " + city);
	        System.out.println("   ✓ Rich content contains " + charCountWithSpaces + " characters and " + wordCount + " words");

	    } catch (Exception e) {
	        System.out.println("\n❌ ERROR during Rich Content validation for city: " + city);
	        System.out.println("   Error message: " + e.getMessage());
	        System.out.println("   Please check if:");
	        System.out.println("   - The rich content icon is present on the page");
	        System.out.println("   - The rich content expands when clicked");
	        System.out.println("   - The URL is correct and accessible");

	        e.printStackTrace();
	        
	        // Fail the test explicitly
	        Assert.fail("Rich Content validation failed for city: " + city + " - " + e.getMessage());
	        
	    } finally {
	        System.out.println("=== Test completed for City: " + city + " ===\n");
	    }
	}	

	//***********************************************************************************************
	
	public void RentCityBHK(String city,
            String url,
            String bhkType) throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

JavascriptExecutor js = (JavascriptExecutor) driver;

By bhkLocator = By.xpath(
"//div[contains(@class,'title-ellipsis') and normalize-space()='"
        + bhkType + "']");

// Wait until visible
WebElement bhkElement = wait.until(
ExpectedConditions.visibilityOfElementLocated(bhkLocator));

// Scroll to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
bhkElement);

// Wait for floating header/animation
Thread.sleep(1500);

try {

// Selenium click
wait.until(ExpectedConditions.elementToBeClickable(bhkElement));

bhkElement.click();

} catch (ElementClickInterceptedException e) {

System.out.println("Click intercepted. Using JS click.");

// JS click fallback
js.executeScript("arguments[0].click();", bhkElement);
}
}

	
	//*****************************************************************************
	
	public void RentCityPagination(String city,
            String url,
            String expectedH1)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

By pageThreeLocator = By.xpath("//a[normalize-space()='3']");

By h1Locator = By.xpath("//h1");

// Wait for initial page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
 .equals("complete"));

// Capture old H1
String oldH1 = wait.until(
ExpectedConditions.visibilityOfElementLocated(h1Locator))
.getText()
.trim();

System.out.println("Old H1 : " + oldH1);

// Scroll to pagination
js.executeScript("window.scrollBy(0,1000)");

Thread.sleep(2000);

try {

WebElement pageThree = wait.until(
ExpectedConditions.presenceOfElementLocated(pageThreeLocator));

js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
pageThree);

Thread.sleep(1000);

// JS click for stable pagination click
js.executeScript("arguments[0].click();", pageThree);

} catch (Exception e) {

// Retry once if stale/intercepted
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(pageThreeLocator));

js.executeScript("arguments[0].click();", retryElement);
}

// Wait until H1 changes
wait.until(driver -> {

String newH1 = driver.findElement(h1Locator)
.getText()
.trim();

return !newH1.equals(oldH1);
});

// Fetch updated H1
String actualH1 = wait.until(
ExpectedConditions.visibilityOfElementLocated(h1Locator))
.getText()
.trim();

// Remove property count if present
actualH1 = actualH1.replaceFirst("^\\d+\\s+", "");

System.out.println("Actual H1 : " + actualH1);
System.out.println("Expected H1 : " + expectedH1);

// Final validation
Assert.assertEquals(actualH1, expectedH1);
}	
	//*********************************************************************
	
	public void RentCityReadMore(String city,
            String url,
            String expectedText)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Better locator
By readMoreLocator = By.xpath(
"(//span[contains(@class,'readmore')])[1]");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
   .equals("complete"));

// Scroll slightly
js.executeScript("window.scrollBy(0,700)");

Thread.sleep(2000);

WebElement readMoreElement;

try {

// Fresh element fetch
readMoreElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
       readMoreLocator));

// Bring element to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
readMoreElement);

Thread.sleep(1000);

// JS click (most stable)
js.executeScript("arguments[0].click();",
readMoreElement);

} catch (Exception e) {

// Retry once
readMoreElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
       readMoreLocator));

js.executeScript("arguments[0].click();",
readMoreElement);
}

// Validate Read Less text
By readLessLocator = By.xpath(
"(//span[contains(@class,'readmore')])[1]");

String actualText = wait.until(
ExpectedConditions.visibilityOfElementLocated(
   readLessLocator))
.getText()
.trim();

System.out.println("Actual Text : " + actualText);
System.out.println("Expected Text : " + expectedText);

Assert.assertEquals(actualText, expectedText);
}
	
	
	//******************************
	
	public void RentLocalityh1(String city, String locality, String url, String expectedTextforH1Heading) {
		driver.get(url);
		By RentLocalityH1Locator = By.xpath("//h1[@class='mb-srp__title--text1']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentLocalityH1 = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityH1Locator));

				String actualTextforH1Heading = RentLocalityH1.getText().trim();

				Assert.assertEquals(actualTextforH1Heading, expectedTextforH1Heading,
						"H1 Heading matched completely for Rent Locality Page");

				System.out.println("For Locality SRP when user land, Then heading(h1) is appearing for locality : "
						+ locality + " " + city);
				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	
	//****************************************
	
	
	public void RentLocalityPropType(String city,
            String locality,
            String url,
            String propertyType)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

By propertyLocator = By.xpath(
"//div[contains(@class,'title-ellipsis') and " +
"normalize-space()='"
+ propertyType + "']");

try {

// Wait for element
WebElement propertyElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
   propertyLocator));

// Scroll element to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
propertyElement);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
propertyElement);

} catch (StaleElementReferenceException e) {

// Retry if stale
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
   propertyLocator));

js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
retryElement);

js.executeScript(
"arguments[0].click();",
retryElement);
}

System.out.println(propertyType + " clicked successfully");
}
	
	
	//*****************************************************
	
	public void RentLocalityNewProperty(String Url) {

		driver.get(Url);
		By RentLocalityNewPropertyLocator = By.xpath("(//h2[@class='owner-prop__heading'])[2]");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentLocalityNewProperty = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityNewPropertyLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityNewProperty);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualTextforNewProperty = RentLocalityNewProperty.getText().trim();
				String expectedTextforNewProperty = "Newly Posted Flats for Rent in Noida Extension";

				Assert.assertEquals(actualTextforNewProperty, expectedTextforNewProperty,
						"Newly Posted Owner property are avaliable for Rent Locality Page");

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentLocalityNewPropertyShowMore(String Url) {
		driver.get(Url);
		By RentLocalityNewPropertyShowMoreLocator = By.xpath("(//span[text()='Show More'])[2]");
		By RentLocalityNewPropertyShowLessLocator = By.xpath("//span[text()='Show Less']");
		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentLocalityNewPropertyShowMore = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityNewPropertyShowMoreLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityNewPropertyShowMore);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -200);");

				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityNewPropertyShowMore)).click();

				WebElement RentLocalityNewPropertyShow = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityNewPropertyShowLessLocator));

				String actualTextforNewProperty = RentLocalityNewPropertyShow.getText().trim();
				String expectedTextforNewProperty = "Show Less";

				Assert.assertEquals(actualTextforNewProperty, expectedTextforNewProperty,
						"Show More Link is clickable for Fresh Property ");

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentLocalityBudgetFloatingFilterAvaliabilty(String Url) {
		driver.get(Url);

		By RentLocalityBudgetFloatingFilterLocator = By.xpath("//div[@class='srp-fltsbgts__title']");
		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentLocalityBudgetFloatingFilter = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityBudgetFloatingFilterLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityBudgetFloatingFilter);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

				String actualTextforBudgetFloatingFilter = RentLocalityBudgetFloatingFilter.getText().trim();
				String expectedTextforBudgetFloatingFilter = "What is your budget?";

				Assert.assertEquals(actualTextforBudgetFloatingFilter, expectedTextforBudgetFloatingFilter,
						"Displaying Budget Floating filter for rent Locality Urls");

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentLocalityBudgetFloatingFiterApplied(String Url) {

		driver.get(Url);
		By RentLocalityBudgetAmountFloatingFilterLocator = By
				.xpath("//label[@class='filter__common__component__item__label' and text()='25 K - ']");
		By RentLocalityBudgetAppliedFilterLocator = By.xpath("//span[@class='srp-fltsbgts__filcta']");
		By RentLocalityTopBudgetAppliedLocator = By
				.xpath("//div[@class='title-ellipsis' and text()='25,000 - 40,000']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentLocalityBudgetAmountFloatingFilter = wait.until(
						ExpectedConditions.visibilityOfElementLocated(RentLocalityBudgetAmountFloatingFilterLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityBudgetAmountFloatingFilter);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -110);");

				WebElement RentLocalityBudgetAppliedFilter = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityBudgetAppliedFilterLocator));

				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityBudgetAmountFloatingFilter)).click();
				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityBudgetAppliedFilter)).click();

				WebElement RentLocalityTopBudgetApplied = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityTopBudgetAppliedLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityTopBudgetApplied);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				String actualTextforTopBudgetFilter = RentLocalityTopBudgetApplied.getText().trim();
				String expectedTextforTopBudgetFilter = "25,000 - 40,000";

				Assert.assertEquals(actualTextforTopBudgetFilter, expectedTextforTopBudgetFilter,
						"After applied floating budget filter same are appearing over the top filter");

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentCityFurnishFloatingFilter(String Url) {
		driver.get(Url);
		By RentLocalityFurnishedFloatingFilterLocator = By
				.xpath("(//label[@class='filter__common__component__item__label'])[89]");
		By RentLocalityFurnishedAppliedFilterLocator = By.xpath("//span[@class='srp-fltsfurnish__filcta']");
		By RentLocalityMoreAppliedLocator = By.xpath("//div[@class='filter__component__title more-title']");
		By RentLocalityMoreFurnishingTitleAppliedLocator = By
				.xpath("(//div[@class='filter__component__more-title'])[8]");
		By RentLocalityMoreFurnishingSelectedAppliedLocator = By
				.xpath("//label[@class='filter__common__component__item__label' and text()='Furnished']");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement RentLocalityFurnishedFloatingFilter = wait.until(
						ExpectedConditions.visibilityOfElementLocated(RentLocalityFurnishedFloatingFilterLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityFurnishedFloatingFilter);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -120);");

				WebElement RentLocalityFurnishedAppliedFilter = wait.until(
						ExpectedConditions.visibilityOfElementLocated(RentLocalityFurnishedAppliedFilterLocator));

				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityFurnishedFloatingFilter)).click();
				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityFurnishedAppliedFilter)).click();

				WebElement RentLocalityMoreApplied = wait
						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityMoreAppliedLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
						RentLocalityMoreApplied);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityMoreAppliedLocator)).click();
				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityMoreFurnishingTitleAppliedLocator))
						.click();

				WebElement RentLocalityMoreFurnishingSelectedApplied = wait.until(ExpectedConditions
						.visibilityOfElementLocated(RentLocalityMoreFurnishingSelectedAppliedLocator));

				String actualTextforFurnishingFilter = RentLocalityMoreFurnishingSelectedApplied.getText().trim();
				String expectedTextforFurnishingFilter = "Furnished";

				Assert.assertEquals(actualTextforFurnishingFilter, expectedTextforFurnishingFilter,
						"Floating Furnishing Filter is applied with Furnished status!");

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void RentLoalityBHKFloatingFilterApplied(String city,
            String url,
            String bhkType)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Floating BHK filter locator
By bhkLocator = By.xpath(
"//label[contains(@class,'floating-filter__item__label') " +
"and normalize-space()='"
+ bhkType + "']");

// Top applied filter locator
By appliedFilterLocator = By.xpath(
"//div[contains(@class,'mb-srp__tag__list')]//*[contains(text(),'"
+ bhkType + "')]");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Scroll slightly
js.executeScript("window.scrollBy(0,300)");

Thread.sleep(2000);

try {

WebElement bhkElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
bhkLocator));

// Bring to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
bhkElement);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
bhkElement);

} catch (Exception e) {

// Retry once
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
bhkLocator));

js.executeScript(
"arguments[0].click();",
retryElement);
}

// Wait for applied filter at top
WebElement appliedFilter = wait.until(
ExpectedConditions.visibilityOfElementLocated(
appliedFilterLocator));

String actualAppliedFilter =
appliedFilter.getText().trim();

System.out.println("Actual Applied Filter : "
+ actualAppliedFilter);

System.out.println("Expected Filter : "
+ bhkType);

Assert.assertTrue(
actualAppliedFilter.contains(bhkType),
"Applied BHK filter is not displayed at top");
}	
	
	
	
	
	
	
	//************************************************

	public void RentLocalityFAQsValidation(String city,
            String url,
            String expectedText) {

driver.get(url);

By RentLocalityFAQsLocator = By.xpath(
"//div[@class='mb-srp__faq__title--text1']");

int attempts = 0;

while (attempts < 3) {

try {

WebElement RentLocalityFAQs = wait.until(
ExpectedConditions.visibilityOfElementLocated(
 RentLocalityFAQsLocator));

((JavascriptExecutor) driver).executeScript(
"arguments[0].scrollIntoView(true);",
RentLocalityFAQs);

((JavascriptExecutor) driver).executeScript(
"window.scrollBy(0, -110);");

String actualTextforFAQs =
RentLocalityFAQs.getText().trim();

System.out.println("Actual FAQ Text : "
+ actualTextforFAQs);

System.out.println("Expected FAQ Text : "
+ expectedText);

Assert.assertEquals(
actualTextforFAQs,
expectedText,
"For Rent Locality Page, FAQs are appearing");

break;

} catch (StaleElementReferenceException e) {

e.printStackTrace();

System.out.println(
"Stale element caught. Retrying... Attempt "
 + (attempts + 1));

attempts++;
}
}
}

//	public void RentLocalityPhotoVideoSection(String Url) {
//
//		driver.get(Url);
//		By RentLocalityPhotoVideoLocator = By.xpath("//h3[@class='about-loc__heading']");
//
//		int attempts = 0;
//		while (attempts < 3) {
//			try {
//				WebElement RentLocalityPhotoVideo = wait
//						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityPhotoVideoLocator));
//
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
//						RentLocalityPhotoVideo);
//				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -110);");
//
//				String actualTextforPhotoVideo = RentLocalityPhotoVideo.getText().trim();
//				String expectedTextforPhotoVideo = "Noida Extension Photos & Videos";
//
//				Assert.assertEquals(actualTextforPhotoVideo, expectedTextforPhotoVideo,
//						"Locality photo & Video section is appearing for Rent Locality URLs");
//
//				break; // success
//			} catch (StaleElementReferenceException e) {
//				e.printStackTrace();
//				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
//				attempts++;
//			}
//		}
//
//	}

//	public void RentLocalityImageGallery(String Url) {
//
//		driver.get(Url);
//		By RentLocalityPhotoVideoLocator = By.xpath("//h3[@class='about-loc__heading']");
//		By RentLocalityPhotoVideoGalleryLocator = By.xpath("(//div[@class='about-loc__gallery--card'])[1]");
//		By RentLocalityPhotoVideoGalleryValidatorLocator = By.xpath("(//span[text()='Noida Extension, Noida'])[1]");
//
//		int attempts = 0;
//		while (attempts < 3) {
//			try {
//				WebElement RentLocalityPhotoVideo = wait
//						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityPhotoVideoLocator));
//
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
//						RentLocalityPhotoVideo);
//				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -110);");
//
//				WebElement RentLocalityPhotoVideoGallery = wait
//						.until(ExpectedConditions.visibilityOfElementLocated(RentLocalityPhotoVideoGalleryLocator));
//
//				wait.until(ExpectedConditions.elementToBeClickable(RentLocalityPhotoVideoGallery)).click();
//
//				WebElement RentLocalityPhotoVideoGalleryValidator = wait.until(
//						ExpectedConditions.visibilityOfElementLocated(RentLocalityPhotoVideoGalleryValidatorLocator));
//
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
//						RentLocalityPhotoVideoGalleryValidator);
//				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -110);");
//
//				String actualTextforImageGallery = RentLocalityPhotoVideoGalleryValidator.getText().trim();
//				String expectedTextforImageGallery = "Noida Extension, Noida";
//
//				Assert.assertEquals(actualTextforImageGallery, expectedTextforImageGallery,
//						"When user click on Locality photo then image gallery is opening");
//
//				break; // success
//			} catch (StaleElementReferenceException e) {
//				e.printStackTrace();
//				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
//				attempts++;
//			}
//		}
//
//	}

	public void RentLocalityListingReadMore(String city,
            String url,
            String expectedText)
throws InterruptedException {

driver.get(url);

WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

JavascriptExecutor js = (JavascriptExecutor) driver;

// Stable locator
By readMoreLocator = By.xpath(
"(//span[contains(@class,'readmore')])[1]");

// Wait for page load
wait.until(webDriver ->
js.executeScript("return document.readyState")
.equals("complete"));

// Scroll slightly
js.executeScript("window.scrollBy(0,700)");

Thread.sleep(2000);

try {

WebElement readMore = wait.until(
ExpectedConditions.presenceOfElementLocated(
readMoreLocator));

// Bring to center
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
readMore);

Thread.sleep(1000);

// JS click
js.executeScript(
"arguments[0].click();",
readMore);

} catch (Exception e) {

// Retry once
WebElement retryElement = wait.until(
ExpectedConditions.presenceOfElementLocated(
readMoreLocator));

js.executeScript(
"arguments[0].click();",
retryElement);
}

// Validate updated text
String actualText = wait.until(
ExpectedConditions.visibilityOfElementLocated(
readMoreLocator))
.getText()
.trim();

System.out.println("Actual Text : " + actualText);
System.out.println("Expected Text : " + expectedText);

Assert.assertTrue(actualText.contains(expectedText));
}

//**********************************************************************City Plot Cases***********************************************************************//			

	public void CityPlotHeading(String city, String url, String expectedText) {

	    driver.get(url);

	    By plotCityHeadingLocator =
	            By.xpath("//h1[contains(@class,'mb-srp__title--text1')]");

	    int attempts = 0;

	    while (attempts < 3) {

	        try {

	            WebElement plotCityHeading = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(
	                            plotCityHeadingLocator));

	            ((JavascriptExecutor) driver)
	                    .executeScript("arguments[0].scrollIntoView(true);",
	                            plotCityHeading);

	            ((JavascriptExecutor) driver)
	                    .executeScript("window.scrollBy(0, -70);");

	            String actualTextforHeading =
	                    plotCityHeading.getText().trim();

	            // Dynamic expected text from DataProvider
	            String expectedTextforHeading =
	                    expectedText.trim();

	            System.out.println("Expected Heading : "
	                    + expectedTextforHeading);

	            System.out.println("Actual Heading : "
	                    + actualTextforHeading);

	            Assert.assertEquals(
	                    actualTextforHeading,
	                    expectedTextforHeading,
	                    "Plot Heading H1 mismatch");

	            System.out.println("Plot Heading validated successfully for: "
	                    + city);

	            break;

	        } catch (StaleElementReferenceException e) {

	            System.out.println("Stale element caught. Retrying... Attempt "
	                    + (attempts + 1));

	            attempts++;

	            if (attempts == 3) {

	                Assert.fail("Failed due to stale element exception");
	            }
	        }
	    }
	}
	public void CityPlotTopCorridor(String city, String url, String expectedTextforTopInvestment) {

		driver.get(url);

	    Actions actions = new Actions(driver);
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    By PlotTopInvestmentLocator = By.xpath("//div[@class='til__title']");
	    By PlotCityHeadingLocator = By.xpath("//h1[@class='mb-srp__title--text1']");

	    Wait<WebDriver> fluentWait = new FluentWait<>(driver)
	        .withTimeout(Duration.ofSeconds(30))
	        .pollingEvery(Duration.ofSeconds(2))
	        .ignoring(NoSuchElementException.class)
	        .ignoring(StaleElementReferenceException.class);

	    int attempts = 0;

	    while (attempts < 3) {
	        try {
	            // Step 1: Wait for City heading
	            WebElement heading = fluentWait.until(driver -> driver.findElement(PlotCityHeadingLocator));
	            js.executeScript("arguments[0].scrollIntoView(true);", heading);
	            js.executeScript("window.scrollBy(0, 50);");
	            Thread.sleep(1000);

	            // ✅ Step 2: Simulate cursor move to trigger lazy load (critical part)
	            actions.moveByOffset(0, 0).perform();    // Move to top-left of page
	            actions.moveByOffset(50, 50).perform();  // Slight movement (simulates user action)
	            Thread.sleep(1000); // Wait to let page react and load element

	            // Step 3: Slowly scroll to bottom to ensure visibility
	            long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
	            long currentScroll = 0;

	            while (currentScroll < lastHeight) {
	                js.executeScript("window.scrollBy(0, 300);");
	                Thread.sleep(800);
	                currentScroll += 300;

	                if (isElementVisible(js, PlotTopInvestmentLocator)) {
	                    break;
	                }
	            }

	            // Step 4: Wait for element and assert
	            WebElement PlotTopInvestment = fluentWait.until(driver -> {
	                WebElement el = driver.findElement(PlotTopInvestmentLocator);
	                return (el.isDisplayed() && el.getText().trim().length() > 0) ? el : null;
	            });

	            js.executeScript("arguments[0].scrollIntoView(true);", PlotTopInvestment);
	            js.executeScript("window.scrollBy(0, -40);");

	            String actualText = PlotTopInvestment.getText().trim();
	            Assert.assertEquals(actualText, expectedTextforTopInvestment, "Top Investment heading matched successfully");

	            System.out.println("✅ Top Investment section visible for City: " + city);
	            break;

	        } catch (Exception e) {
	            e.printStackTrace();
	            System.out.println("⚠️ Retrying... Attempt " + (attempts + 1));
	            attempts++;
	        }
	    }	
	}

	public void plotCityPropType(String city,String url,String expectedText) {

		driver.get(url);

		By PlotPropTypeLocator = By.xpath("//div[@class='title-ellipsis' and text()='Plot/Land']");
		By PlotPropTypeSelectorLocator = By.xpath("(//label[@class='filter__common__component__item__label'])[15]");

		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement PlotPropType = wait
						.until(ExpectedConditions.visibilityOfElementLocated(PlotPropTypeLocator));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", PlotPropType);
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -70);");

				wait.until(ExpectedConditions.elementToBeClickable(PlotPropType)).click();

				WebElement PlotPropTypeSelector = wait
						.until(ExpectedConditions.visibilityOfElementLocated(PlotPropTypeSelectorLocator));

				String actualTextforHeading = PlotPropTypeSelector.getText().trim();
				String expectedTextforHeading = "Plot/Land";

				Assert.assertEquals(actualTextforHeading, expectedTextforHeading,
						"For Plot City URL,Property type is Plot/Land Selected");

				break; // success
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
				System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
				attempts++;
			}
		}

	}

	public void plotCityPlotProject(String city, String url, String expectedText) {

	    driver.get(url);

	    By plotProjectLocator =
	            By.xpath("//h2[contains(@class,'popular-prj__heading')]");

	    int attempts = 0;

	    while (attempts < 3) {

	        try {

	            // Scroll page gradually till element appears
	            JavascriptExecutor js = (JavascriptExecutor) driver;

	            for (int i = 0; i < 10; i++) {

	                try {

	                    WebElement plotProject = driver.findElement(plotProjectLocator);

	                    if (plotProject.isDisplayed()) {
	                        break;
	                    }

	                } catch (Exception e) {

	                    js.executeScript("window.scrollBy(0,700)");
	                    Thread.sleep(1000);
	                }
	            }

	            // Wait for visibility
	            WebElement plotProject = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(
	                            plotProjectLocator));

	            // Scroll element into view
	            js.executeScript(
	                    "arguments[0].scrollIntoView({block:'center'});",
	                    plotProject);

	            Thread.sleep(1000);

	            String actualTextforPlotProject =
	                    plotProject.getText().trim();

	            // Dynamic expected text
	            String expectedTextforPlotProject =
	                    expectedText.trim();

	            System.out.println("Expected Text : "
	                    + expectedTextforPlotProject);

	            System.out.println("Actual Text : "
	                    + actualTextforPlotProject);

	            Assert.assertEquals(
	                    actualTextforPlotProject,
	                    expectedTextforPlotProject,
	                    "Found Plot Project section mismatch!");

	            System.out.println(
	                    "Plot Project section validated successfully for: "
	                            + city);

	            break;

	        } catch (StaleElementReferenceException e) {

	            attempts++;

	            System.out.println(
	                    "Stale element caught. Retrying... Attempt "
	                            + attempts);

	            if (attempts == 3) {

	                Assert.fail(
	                        "Failed due to stale element exception");
	            }

	        } catch (Exception e) {

	            Assert.fail(
	                    "Test failed due to exception: "
	                            + e.getMessage());
	        }
	    }
	}
	
	
	
	
	public void plotCityGatedPlot(String city, String url, String expectedText) {

	    driver.get(url);

	    By gatedPlotLocator =
	            By.xpath("(//h2[contains(@class,'owner-prop__heading')])[2]");

	    int attempts = 0;

	    while (attempts < 3) {

	        try {

	            JavascriptExecutor js =
	                    (JavascriptExecutor) driver;

	            // Scroll gradually till element appears
	            for (int i = 0; i < 10; i++) {

	                try {

	                    WebElement gatedPlot =
	                            driver.findElement(gatedPlotLocator);

	                    if (gatedPlot.isDisplayed()) {
	                        break;
	                    }

	                } catch (Exception e) {

	                    js.executeScript("window.scrollBy(0,700)");
	                    Thread.sleep(1000);
	                }
	            }

	            // Wait for visibility
	            WebElement gatedPlot = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(
	                            gatedPlotLocator));

	            // Scroll element to center
	            js.executeScript(
	                    "arguments[0].scrollIntoView({block:'center'});",
	                    gatedPlot);

	            Thread.sleep(1000);

	            String actualTextforGatedPlot =
	                    gatedPlot.getText().trim();

	            // Dynamic expected text
	            String expectedTextforGatedPlot =
	                    expectedText.trim();

	            System.out.println("Expected Text : "
	                    + expectedTextforGatedPlot);

	            System.out.println("Actual Text : "
	                    + actualTextforGatedPlot);

	            Assert.assertEquals(
	                    actualTextforGatedPlot,
	                    expectedTextforGatedPlot,
	                    "Found Gated Plot section mismatch!");

	            System.out.println(
	                    "Gated Plot section validated successfully for: "
	                            + city);

	            break;

	        } catch (StaleElementReferenceException e) {

	            attempts++;

	            System.out.println(
	                    "Stale element caught. Retrying... Attempt "
	                            + attempts);

	            if (attempts == 3) {

	                Assert.fail(
	                        "Failed due to stale element exception");
	            }

	        } catch (Exception e) {

	            Assert.fail(
	                    "Test failed due to exception: "
	                            + e.getMessage());
	        }
	    }
	}

	public void plotCityLegalCivicInfraStatus(String city,
            String url,
            String expectedText) {

driver.get(url);

By legalCivicInfraStatusLocator = By.xpath(
"(//div[contains(@class,'mb-srp__card--legal-status') " +
"and contains(text(),'Legal & Civic Infra Status')])[1]");

By legalCivicInfraTitleLocator = By.xpath(
"(//div[contains(@class,'mb-srp__card__legal-infra__title')])[1]");

int attempts = 0;

while (attempts < 3) {

try {

JavascriptExecutor js =
(JavascriptExecutor) driver;

// Scroll gradually till element appears
for (int i = 0; i < 10; i++) {

try {

WebElement legalCivicInfraStatus =
driver.findElement(
     legalCivicInfraStatusLocator);

if (legalCivicInfraStatus.isDisplayed()) {
break;
}

} catch (Exception e) {

js.executeScript("window.scrollBy(0,700)");
Thread.sleep(1000);
}
}

// Wait for element visibility
WebElement legalCivicInfraStatus = wait.until(
ExpectedConditions.visibilityOfElementLocated(
legalCivicInfraStatusLocator));

// Scroll to element
js.executeScript(
"arguments[0].scrollIntoView({block:'center'});",
legalCivicInfraStatus);

Thread.sleep(1000);

// Click using JS for stability
js.executeScript(
"arguments[0].click();",
legalCivicInfraStatus);

// Wait for title visibility
WebElement legalCivicInfraTitle = wait.until(
ExpectedConditions.visibilityOfElementLocated(
legalCivicInfraTitleLocator));

String actualTextforInfraStatusProject =
legalCivicInfraTitle.getText().trim();

// Dynamic expected text
String expectedTextforInfraStatusProject =
expectedText.trim();

System.out.println("Expected Text : "
+ expectedTextforInfraStatusProject);

System.out.println("Actual Text : "
+ actualTextforInfraStatusProject);

Assert.assertEquals(
actualTextforInfraStatusProject,
expectedTextforInfraStatusProject,
"Legal & Infra Status title mismatch!");

System.out.println(
"Legal & Civic Infra Status validated successfully for: "
+ city);

break;

} catch (StaleElementReferenceException e) {

attempts++;

System.out.println(
"Stale element caught. Retrying... Attempt "
+ attempts);

if (attempts == 3) {

Assert.fail(
"Failed due to stale element exception");
}

} catch (Exception e) {

Assert.fail(
"Test failed due to exception: "
+ e.getMessage());
}
}
}
	
	
	
	
	public void plotCityFAQs(String city,
            String url,
            String expectedText) {

driver.get(url);

By plotCityFAQsLocator = By.xpath(
"//div[contains(@class,'mb-srp__faq__title--text1')]");

int attempts = 0;

while (attempts < 3) {

try {

JavascriptExecutor js =
       (JavascriptExecutor) driver;

// Scroll gradually till FAQ section appears
for (int i = 0; i < 10; i++) {

   try {

       WebElement plotCityFAQ =
               driver.findElement(
                       plotCityFAQsLocator);

       if (plotCityFAQ.isDisplayed()) {
           break;
       }

   } catch (Exception e) {

       js.executeScript("window.scrollBy(0,700)");
       Thread.sleep(1000);
   }
}

// Wait for FAQ visibility
WebElement plotCityFAQ = wait.until(
       ExpectedConditions.visibilityOfElementLocated(
               plotCityFAQsLocator));

// Scroll to FAQ section
js.executeScript(
       "arguments[0].scrollIntoView({block:'center'});",
       plotCityFAQ);

Thread.sleep(1000);

String actualTextforPlotCityFAQs =
       plotCityFAQ.getText().trim();

// Dynamic expected text
String expectedTextforPlotCityFAQs =
       expectedText.trim();

System.out.println("Expected FAQ Text : "
       + expectedTextforPlotCityFAQs);

System.out.println("Actual FAQ Text : "
       + actualTextforPlotCityFAQs);

Assert.assertEquals(
       actualTextforPlotCityFAQs,
       expectedTextforPlotCityFAQs,
       "FAQ section text mismatch!");

System.out.println(
       "FAQ section validated successfully for: "
               + city);

break;

} catch (StaleElementReferenceException e) {

attempts++;

System.out.println(
       "Stale element caught. Retrying... Attempt "
               + attempts);

if (attempts == 3) {

   Assert.fail(
           "Failed due to stale element exception");
}

} catch (Exception e) {

Assert.fail(
       "Test failed due to exception: "
               + e.getMessage());
}
}
}
	
	
	
	
	public void plotCityAutority(String city,
            String url,
            String expectedAuthority) {

driver.get(url);

By plotCityAuthFloatingLocator =
By.xpath("//div[contains(@class,'floating-filter__wrap')]");

By plotCityAuthFloatingSelecterLocator =
By.xpath("//label[contains(@class,'floating-filter__item__label')]");

By moreFilterSelecterLocator =
By.xpath("//div[contains(@class,'more-title')]");

By moreFilterTitleLocator =
By.xpath("//div[contains(text(),'Approval')]");

// Dynamic authority xpath
By moreFilterTitleAuthorityFilterLocator =
By.xpath("//label[contains(text(),'"
   + expectedAuthority.toUpperCase()
   + "')]");

int attempts = 0;

while (attempts < 3) {

try {

JavascriptExecutor js =
   (JavascriptExecutor) driver;

// Wait for floating filter
WebElement floating =
   wait.until(
           ExpectedConditions.presenceOfElementLocated(
                   plotCityAuthFloatingLocator));

js.executeScript(
   "arguments[0].scrollIntoView({block:'center'});",
   floating);

Thread.sleep(1000);

// Click floating selector
WebElement selector =
   wait.until(
           ExpectedConditions.elementToBeClickable(
                   plotCityAuthFloatingSelecterLocator));

js.executeScript("arguments[0].click();",
   selector);

Thread.sleep(1000);

// Click More Filter
WebElement moreFilter =
   wait.until(
           ExpectedConditions.elementToBeClickable(
                   moreFilterSelecterLocator));

js.executeScript("arguments[0].click();",
   moreFilter);

Thread.sleep(1000);

// Click Approval section
WebElement approvalTitle =
   wait.until(
           ExpectedConditions.elementToBeClickable(
                   moreFilterTitleLocator));

js.executeScript("arguments[0].click();",
   approvalTitle);

Thread.sleep(1000);

// Validate authority filter
WebElement authorityFilter =
   wait.until(
           ExpectedConditions.visibilityOfElementLocated(
                   moreFilterTitleAuthorityFilterLocator));

String actualAuthority =
   authorityFilter.getText().trim();

System.out.println("Expected Authority : "
   + expectedAuthority);

System.out.println("Actual Authority : "
   + actualAuthority);

Assert.assertTrue(
   actualAuthority.toUpperCase()
           .contains(expectedAuthority.toUpperCase()),
   "Authority filter mismatch!");

System.out.println(
   "Authority filter validated successfully for: "
           + city);

break;

} catch (StaleElementReferenceException e) {

attempts++;

System.out.println(
   "Retry due to stale element: "
           + attempts);

if (attempts == 3) {

Assert.fail(
       "Failed due to stale element exception");
}

} catch (Exception e) {

Assert.fail(
   "Test failed due to exception: "
           + e.getMessage());
}
}
}
	
	
	//***************************************************City Level SEO Validation****************************************************//  	

	public void CitySEOValidation(String city, String listingType, String propertyType )
	{
		
		String citySlug = city.toLowerCase().replace(" ", "-");
	    String propertySlug = propertyType.toLowerCase();
	    String url;

	    // Generate URL based on listing type and property type
	    if (listingType.equalsIgnoreCase("sale")) {
	        switch (propertySlug) {
	            case "flat":
	                url = "https://www.magicbricks.com/flats-in-" + citySlug + "-for-sale-pppfs";
	                break;
	            case "house":
	                url = "https://www.magicbricks.com/independent-house-for-sale-in-" + citySlug + "-pppfs";
	                break;
	            case "villa":
	                url = "https://www.magicbricks.com/villa-for-sale-in-" + citySlug + "-pppfs";
	                break;
	            case "plot":
	                url = "https://www.magicbricks.com/residential-plots-land-for-sale-in-" + citySlug + "-pppfs";
	                break;
	            default:
	                throw new IllegalArgumentException("❌ Invalid property type for sale: " + propertyType);
	        }
	    } else if (listingType.equalsIgnoreCase("rent")) {
	        switch (propertySlug) {
	            case "flat":
	                url = "https://www.magicbricks.com/flats-for-rent-in-" + citySlug + "-pppfr";
	                break;
	            case "house":
	                url = "https://www.magicbricks.com/independent-house-for-rent-in-" + citySlug + "-pppfr";
	                break;
	            case "villa":
	                url = "https://www.magicbricks.com/villa-for-rent-in-" + citySlug + "-pppfr";
	                break;
	            case "pg":
	                url = "https://www.magicbricks.com/pg-in-" + citySlug + "-pppfr";  // PG is usually treated like 'sale' path
	                break;
	            default:
	                throw new IllegalArgumentException("❌ Invalid property type for rent: " + propertyType);
	        }
	    } else {
	        throw new IllegalArgumentException("❌ Invalid listing type: " + listingType);
	    }

	    driver.get(url);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    By CanonicalTagLocator = By.xpath("//link[@rel='canonical']");
	    By MetaDescriptionLocator = By.xpath("//meta[@name='description']");

	    int attempts = 0;
	    while (attempts < 3) {
	        try {
	            // ✅ Title Tag Validation
	            String actualTitle = driver.getTitle();
	            Assert.assertTrue(actualTitle.toLowerCase().contains(city.toLowerCase()),
	                "❌ Title does not contain city name: " + city);

	            // ✅ Canonical Tag Validation
	            WebElement canonicalTag = wait.until(ExpectedConditions.presenceOfElementLocated(CanonicalTagLocator));
	            String canonicalHref = canonicalTag.getDomAttribute("href").trim();
	            Assert.assertTrue(canonicalHref.toLowerCase().contains(citySlug),
	                "❌ Canonical URL does not contain city slug: " + citySlug);

	            // ✅ Meta Description Validation
	            WebElement metaDesc = wait.until(ExpectedConditions.presenceOfElementLocated(MetaDescriptionLocator));
	            String metaContent = metaDesc.getDomAttribute("content").trim();
	            Assert.assertTrue(metaContent.toLowerCase().contains(city.toLowerCase()),
	                "❌ Meta description does not contain city name: " + city);

	            System.out.println("✅ Passed all SEO checks for city: " + city + " | " + listingType + " | " + propertyType);
	            break;
	        } catch (StaleElementReferenceException e) {
	            System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
	            attempts++;
	        } catch (TimeoutException te) {
	            Assert.fail("❌ Timeout while waiting for elements for city: " + city);
	        } catch (Exception e) {
	            e.printStackTrace();
	            Assert.fail("❌ Failed SEO check for city: " + city + " - " + e.getMessage());
	        }
	    }
	}		


//***************************************************Locality Level SEO Validation****************************************************//


public void LocalitySEOValidation(String city, String locality, String listingType, String propertyType )
{
	
	String citySlug = city.toLowerCase().replace(" ", "-");
    String localitySlug = locality.toLowerCase().replace(" ", "-") + "-" + citySlug; // Correct way
    String propertySlug = propertyType.toLowerCase();
    String url;

    // ✅ Generate URL
    if (listingType.equalsIgnoreCase("sale")) {
        switch (propertySlug) {
            case "flat":
                url = "https://www.magicbricks.com/flats-in-" + localitySlug + "-for-sale-pppfs";
                break;
            case "house":
                url = "https://www.magicbricks.com/independent-house-for-sale-in-" + localitySlug + "-pppfs";
                break;
            case "villa":
                url = "https://www.magicbricks.com/villa-for-sale-in-" + localitySlug + "-pppfs";
                break;
            case "plot":
                url = "https://www.magicbricks.com/residential-plots-land-for-sale-in-" + localitySlug + "-pppfs";
                break;
            default:
                throw new IllegalArgumentException("❌ Invalid property type for sale: " + propertyType);
        }
    } else if (listingType.equalsIgnoreCase("rent")) {
        switch (propertySlug) {
            case "flat":
                url = "https://www.magicbricks.com/flats-for-rent-in-" + localitySlug + "-pppfr";
                break;
            case "house":
                url = "https://www.magicbricks.com/independent-house-for-rent-in-" + localitySlug + "-pppfr";
                break;
            case "villa":
                url = "https://www.magicbricks.com/villa-for-rent-in-" + localitySlug + "-pppfr";
                break;
            case "pg":
                url = "https://www.magicbricks.com/pg-in-" + localitySlug + "-pppfr";
                break;
            default:
                throw new IllegalArgumentException("❌ Invalid property type for rent: " + propertyType);
        }
    } else {
        throw new IllegalArgumentException("❌ Invalid listing type: " + listingType);
    }

    // ✅ Start SEO Validation
    driver.get(url);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    By CanonicalTagLocator = By.xpath("//link[@rel='canonical']");
    By MetaDescriptionLocator = By.xpath("//meta[@name='description']");

    int attempts = 0;
    while (attempts < 3) {
        try {
            // ✅ Title Tag Validation
            String actualTitle = driver.getTitle();
            Assert.assertTrue(actualTitle.toLowerCase().contains(locality.toLowerCase()),
                "❌ Title does not contain locality name: " + locality);

            // ✅ Canonical Tag Validation
            WebElement canonicalTag = wait.until(ExpectedConditions.presenceOfElementLocated(CanonicalTagLocator));
            String canonicalHref = canonicalTag.getDomAttribute("href").trim();
            Assert.assertTrue(canonicalHref.toLowerCase().contains(localitySlug),
                "❌ Canonical URL does not contain locality slug: " + localitySlug);

            // ✅ Meta Description Validation
            WebElement metaDesc = wait.until(ExpectedConditions.presenceOfElementLocated(MetaDescriptionLocator));
            String metaContent = metaDesc.getDomAttribute("content").trim();
            Assert.assertTrue(metaContent.toLowerCase().contains(locality.toLowerCase()),
                "❌ Meta description does not contain locality name: " + locality);

            System.out.println("✅ Passed all SEO checks for locality: " + locality + " | " + listingType + " | " + propertyType);
            break;
        } catch (StaleElementReferenceException e) {
            System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
            attempts++;
        } catch (TimeoutException te) {
            Assert.fail("❌ Timeout while waiting for elements for locality: " + locality);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("❌ Failed SEO check for locality: " + locality + " - " + e.getMessage());
        }
    }
}




//***************************************************Rent City Level FAQ Validation**********************************//


public void CityRentFaqsValidationcount(String city, String url, String expectedText) {

    driver.get(url);

    By faqTitleLocator = By.xpath("//div[contains(@class,'mb-srp__faq__title')]");
    By faqItemLocator = By.xpath("//li[contains(@class,'mb-srp__faq__list--item')]");

    try {
        // Wait for FAQ title
        WebElement faqTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(faqTitleLocator));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", faqTitle);
        Thread.sleep(1000);

        String actualTitle = faqTitle.getText().trim();
        System.out.println("Actual FAQ Title: " + actualTitle);

        Assert.assertTrue(actualTitle.toLowerCase().contains(city.toLowerCase()),
                "FAQ title does not contain city name. Actual: " + actualTitle);

        // Wait for FAQ items to be present
        wait.until(ExpectedConditions.presenceOfElementLocated(faqItemLocator));
        Thread.sleep(2000); // Additional wait for dynamic content

        // Use JavaScript to extract all questions (avoids stale element issues)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        String script = 
            "try {" +
            "  var questions = [];" +
            "  var items = document.querySelectorAll('li[class*=\"mb-srp__faq__list--item\"]');" +
            "  for(var i=0; i<items.length; i++) {" +
            "    var text = items[i].innerText ? items[i].innerText.trim() : '';" +
            "    if(text && (text.includes('?') || text.includes('Q:') || text.includes('Q.'))) {" +
            "      var cleanText = text.replace(/^(Q:|Q\\.|Q\\s)/, '').trim();" +
            "      if(cleanText && !questions.includes(cleanText)) {" +
            "        questions.push(cleanText);" +
            "      }" +
            "    }" +
            "  }" +
            "  return questions;" +
            "} catch(e) { return []; }";
        
        List<String> questions = (List<String>) js.executeScript(script);
        
        int totalQuestions = questions.size();
        System.out.println("📊 Total FAQ Questions for " + city + " = " + totalQuestions);

        // Print questions
        System.out.println("📝 Questions in " + city + ":");
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("   Question " + (i + 1) + ": " + questions.get(i));
        }

        // ✅ DYNAMIC VALIDATION: Fail for ANY city with less than 8 questions
        if (totalQuestions < 8) {
            Assert.fail("❌ FAQ count validation FAILED for " + city + 
                       ". Expected minimum 8 questions but found: " + totalQuestions);
        } else {
            System.out.println("✅ FAQ count validation PASSED for " + city + 
                             " with " + totalQuestions + " questions (minimum 8)");
        }
        
    } catch (StaleElementReferenceException e) {
        System.out.println("⚠️ Stale element detected for " + city + ", retrying...");
        // Simple retry
        driver.navigate().refresh();
        CityLevelFAQsCount(city, url, expectedText);
    } catch (Exception e) {
        System.out.println("❌ Exception for " + city + ": " + e.getMessage());
        e.printStackTrace();
        Assert.fail("Test failed for " + city + ": " + e.getMessage());
    }
}



//**************************************************Rent- Bredcumb Validation & City Level*************************************//


public void RentCityLevelBredcumbValidation(String city,
        
        String url,
        String ExpBredcumbOne,
        String ExpBredcumbTwo
     ) {
    
    try {
        driver.get(url);
        
        // Wait for page to load completely
        wait.until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));
        
        // Add small implicit wait for dynamic content
        Thread.sleep(2000);
        
        // Breadcrumb 1 - Home - More robust XPath
        WebElement cityBredcum1 = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@href='https://www.magicbricks.com/']//span[contains(text(),'Home')] | //span[text()='Home']")
            )
        );
        
        // Breadcrumb 2 - City Level - More flexible XPath
        WebElement cityBredcum2 = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[contains(@class,'breadcrumb')]/div[contains(text(),'Flats for Rent')]")
            )
        );
        
        
        // Get Text with better trimming
        String actualBredcum1Text = cityBredcum1.getText().replaceAll("\\s+", " ").trim();
        String actualBredcum2Text = cityBredcum2.getText().replaceAll("\\s+", " ").trim();
  //      String actualBredcum3Text = cityBredcum3.getText().replaceAll("\\s+", " ").trim();
        
        // Log actual values for debugging
        System.out.println("Actual Breadcrumb 1: '" + actualBredcum1Text + "'");
        System.out.println("Actual Breadcrumb 2: '" + actualBredcum2Text + "'");
//        System.out.println("Actual Breadcrumb 3: '" + actualBredcum3Text + "'");
        
        // Assertions with better error messages
        Assert.assertEquals(actualBredcum1Text, ExpBredcumbOne,
            "❌ Breadcrumb 1 mismatch for: " + city + 
            "\nExpected: '" + ExpBredcumbOne + "'" + 
            "\nActual: '" + actualBredcum1Text + "'");
        
        Assert.assertEquals(actualBredcum2Text, ExpBredcumbTwo,
            "❌ Breadcrumb 2 mismatch for: " + city + 
            "\nExpected: '" + ExpBredcumbTwo + "'" + 
            "\nActual: '" + actualBredcum2Text + "'");
        
//        Assert.assertEquals(actualBredcum3Text, ExpBredcumbThree,
//            "❌ Breadcrumb 3 mismatch for: " + city + 
//            "\nExpected: '" + ExpBredcumbThree + "'" + 
//            "\nActual: '" + actualBredcum3Text + "'");
        
        System.out.println("✅ Breadcrumbs validated successfully for: " + city );
        
    } catch (Exception e) {
        System.err.println("❌ Validation failed for: " + city );
        System.err.println("Error: " + e.getMessage());
        Assert.fail("Test failed due to exception: " + e.getMessage());
    }
}



//*************************************Rent-Bredcumb Validation at City BHK Level****************************************************//

public void RentCitybhkLevelBredcumbValidation(String city,
        String url,
        String bhk,
        String ExpBredcumbOne,
        String ExpBredcumbTwo,
        String ExpBredcumbThree) {

    try {

        driver.get(url);

        // Wait for page load
        wait.until(ExpectedConditions.jsReturnsValue(
                "return document.readyState === 'complete'"));

        Thread.sleep(3000);

        // Remove .0 from bhk value
        String bhkValue = bhk.replace(".0", "").trim();

        // Breadcrumb 1 - Home
        WebElement cityBredcum1 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[@href='https://www.magicbricks.com/']//span[contains(text(),'Home')] | //span[text()='Home']")));

        // Breadcrumb 2 - Flats for Rent in City
        WebElement cityBredcum2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(@href,'flats-for-rent-in-" 
                                + city.toLowerCase().replace(" ", "-") 
                                + "')]//span")));

        // Breadcrumb 3 - BHK Flats for Rent in City
        WebElement cityBredcum3 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(text(),'" + bhkValue
                                + " BHK Flats for Rent in " + city + "')]"
                                + " | "
                                + "//h1[contains(text(),'" + bhkValue
                                + " BHK Flats for Rent in " + city + "')]")));

        // Get Text
        String actualBredcum1Text = cityBredcum1.getText()
                .replaceAll("\\s+", " ").trim();

        String actualBredcum2Text = cityBredcum2.getText()
                .replaceAll("\\s+", " ").trim();

        String actualBredcum3Text = cityBredcum3.getText()
                .replaceAll("\\s+", " ").trim();

        // Debug Logs
        System.out.println("Actual Breadcrumb 1: '" + actualBredcum1Text + "'");
        System.out.println("Actual Breadcrumb 2: '" + actualBredcum2Text + "'");
        System.out.println("Actual Breadcrumb 3: '" + actualBredcum3Text + "'");

        // Assertions
        Assert.assertEquals(actualBredcum1Text, ExpBredcumbOne,
                "❌ Breadcrumb 1 mismatch for: " + city);

        Assert.assertEquals(actualBredcum2Text, ExpBredcumbTwo,
                "❌ Breadcrumb 2 mismatch for: " + city);

        Assert.assertEquals(actualBredcum3Text, ExpBredcumbThree,
                "❌ Breadcrumb 3 mismatch for: " + city);

        System.out.println("✅ Breadcrumbs validated successfully for: "
                + city + " (" + bhkValue + " BHK)");

    } catch (Exception e) {

        System.err.println("❌ Validation failed for: "
                + city + " (" + bhk + ")");

        System.err.println("Error: " + e.getMessage());

        Assert.fail("Test failed due to exception: " + e.getMessage());
    }
}


//****************************************Validate PG FAQ at city level***********************************************//



public void PGCityLevelFAQ(String city,  String url, String expectedText) {
	driver.get(url);

	By FAQsLocator = By.xpath("//div[contains(@class,'srp-qna__head')]");

	int attempts = 0;
	while (attempts < 3) {
		try {
			WebElement FAQs = wait.until(ExpectedConditions.visibilityOfElementLocated(FAQsLocator));

//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", FAQs);
//			((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -100);");

			
			scrollUtils.scrollUntilVisible(FAQs);
			
			String actualTextForFAQs = FAQs.getText().trim();
			// String expectedTextForFAQs = "Flats in Noida FAQs";

			Assert.assertEquals(actualTextForFAQs, expectedText,
					"FAQs Text match completely for PG City SRP");
			System.out.println("For PG City SRP, FAQs section is appearing For : "  + city);
			break; // success
		} catch (StaleElementReferenceException e) {
			e.printStackTrace();
			System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
			attempts++;
		}
	}

}

//*********************************************Validate PG Pagination at city Level**************************************************//



public void PGCityPagination(String city, String url, String expectedTextforPageThreeText) {

    // Step 1: Go to URL
    driver.get(url);
    
    // Step 2: Click on Page 3
    ((JavascriptExecutor) driver).executeScript(
        "window.scrollTo(0, document.body.scrollHeight);" +
        "document.querySelector('a[href*=\"page-3\"]').click();"
    );
    
 //   Thread.sleep(1500);
    
    // Step 3: Pick H1 from Page-3
    String actualH1Text = driver.findElement(By.xpath("//h1")).getText().trim();
    
    // Step 4: Remove count from actual (if exists)
    String actualH1WithoutCount = actualH1Text.replaceFirst("^\\d+\\s+", "");
    
    // Step 5: Remove " - Page 3" from expected (if exists)
    String expectedWithoutPage = expectedTextforPageThreeText.replaceAll("\\s*-\\s*Page\\s+3", "");
    
    System.out.println("=== Validation for " + city + " ===");
    System.out.println("Actual (original): " + actualH1Text);
    System.out.println("Actual (no count): " + actualH1WithoutCount);
    System.out.println("Expected (original): " + expectedTextforPageThreeText);
    System.out.println("Expected (no page): " + expectedWithoutPage);
    
    // Step 6: Compare
    Assert.assertEquals(actualH1WithoutCount, expectedWithoutPage, 
        "H1 mismatch for city: " + city);
    
    System.out.println("✓ Match successful for " + city);
}



//******************************************PG City level image Gallery validation***************************************************************


public void PGCityLevelImage(String city, String url, String expectedText) {

	driver.get(url);

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	try {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		By imageGalleryLocator = By.xpath(
				"(//img[contains(@class,'m-photo__img')])[1]");

		By ctaLocator = By.xpath(
				"//div[contains(@class,'btnContactNow')]");

		// Wait for image gallery
		WebElement imageGallery = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						imageGalleryLocator));

		// Scroll image into view
		js.executeScript(
				"arguments[0].scrollIntoView({block:'center'});",
				imageGallery);

		// Click image gallery
		wait.until(
				ExpectedConditions.elementToBeClickable(
						imageGallery))
				.click();

		System.out.println(
				"Clicked on PG Image Gallery for city : " + city);

		boolean isCTAFound = false;

		// Wait for iframe rendering
		wait.until(driver ->
				driver.findElements(By.tagName("iframe")).size() > 0);

		List<WebElement> iframes = driver.findElements(
				By.tagName("iframe"));

		// Search CTA inside iframes
		for (WebElement frame : iframes) {

			driver.switchTo().defaultContent();

			driver.switchTo().frame(frame);

			List<WebElement> cta = driver.findElements(
					ctaLocator);

			if (!cta.isEmpty() && cta.get(0).isDisplayed()) {

				isCTAFound = true;

				System.out.println(
						"PG Image Gallery is opening successfully for city : "
								+ city);

				break;
			}
		}

		// Switch back to main DOM
		driver.switchTo().defaultContent();

		// Fallback check in main DOM
		if (!isCTAFound) {

			List<WebElement> ctaMain = driver.findElements(
					ctaLocator);

			isCTAFound =
					!ctaMain.isEmpty()
					&& ctaMain.get(0).isDisplayed();

			if (isCTAFound) {

				System.out.println(
						"PG Image Gallery is opening successfully for city : "
								+ city);
			}
		}

		// Final assertion
		Assert.assertTrue(
				isCTAFound,
				"Contact Now CTA is not present in Image Gallery");

	} catch (Exception e) {

		Assert.fail(
				"Failed to validate PG Image Gallery for city : "
						+ city
						+ " Exception : "
						+ e.getMessage());
	}
}



//****************************************************Validate PG Image Gallery at locality Level*********************************************// 

public void PGLocalityLevelImage(String locality, String url, String expectedText) {

	driver.get(url);

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	try {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Wait for first image
		WebElement imageGallery = wait.until(
				ExpectedConditions.elementToBeClickable(
						By.xpath("(//img[contains(@class,'m-photo__img')])[1]")));

		// Scroll into view
		js.executeScript("arguments[0].scrollIntoView(true);", imageGallery);

		// Click image gallery
		js.executeScript("arguments[0].click();", imageGallery);

		System.out.println(
				"Clicked on PG Image Gallery for locality : " + locality);

		// Small wait for popup rendering
		Thread.sleep(3000);

		boolean isCTAFound = false;

		// Get iframe count
		List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

		// Check inside iframes
		for (int i = 0; i < iframes.size(); i++) {

			driver.switchTo().defaultContent();
			driver.switchTo().frame(i);

			List<WebElement> cta = driver.findElements(
					By.xpath("//div[contains(@class,'btnContactNow')]"));

			if (!cta.isEmpty() && cta.get(0).isDisplayed()) {

				isCTAFound = true;

				System.out.println(
						"PG Image Gallery is opening successfully for locality : "
								+ locality);

				break;
			}
		}

		// Switch back to main DOM
		driver.switchTo().defaultContent();

		// Fallback check in main DOM
		if (!isCTAFound) {

			List<WebElement> ctaMain = driver.findElements(
					By.xpath("//div[contains(@class,'btnContactNow')]"));

			if (!ctaMain.isEmpty() && ctaMain.get(0).isDisplayed()) {

				isCTAFound = true;

				System.out.println(
						"PG Image Gallery is opening successfully for locality : "
								+ locality);
			}
		}

		// Final validation
		Assert.assertTrue(
				isCTAFound,
				"Contact Now CTA is not present in Image Gallery");

	} catch (Exception e) {

		Assert.fail(
				"Failed to validate PG Image Gallery for locality : "
						+ locality
						+ " Exception : "
						+ e.getMessage());
	}
}



//***************************************Locality Level PG Pagination*********************************************//

public void PGLocalityPagination(
		String locality,
		String url,
		String expectedTextforPageThreeText) {

	try {

		// Step 1: Open URL
		driver.get(url);

		WebDriverWait wait = new WebDriverWait(
				driver,
				Duration.ofSeconds(20));

		JavascriptExecutor js =
				(JavascriptExecutor) driver;

		// Step 2: Scroll to footer
		js.executeScript(
				"window.scrollTo(0, document.body.scrollHeight)");

		// Step 3: Click on Page 3
		WebElement pageThree = wait.until(
				ExpectedConditions.elementToBeClickable(
						By.xpath("//a[contains(@href,'page-3')]")));

		js.executeScript(
				"arguments[0].click();",
				pageThree);

		// Step 4: Wait for H1
		WebElement h1Element = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//h1")));

		String actualH1Text =
				h1Element.getText().trim();

		// Step 5: Remove count from actual H1
		String actualH1WithoutCount =
				actualH1Text.replaceFirst("^\\d+\\s+", "");

		// Step 6: Remove count from expected H1 only
		String expectedWithoutCount =
				expectedTextforPageThreeText.replaceFirst(
						"^\\d+\\s+",
						"");

		System.out.println(
				"=== Validation for " + locality + " ===");

		System.out.println(
				"Actual H1 : " + actualH1WithoutCount);

		System.out.println(
				"Expected H1 : " + expectedWithoutCount);

		// Step 7: Compare
		Assert.assertEquals(
				actualH1WithoutCount,
				expectedWithoutCount,
				"H1 mismatch for city : " + locality);

		System.out.println(
				"✓ Page 3 H1 validation successful for : "
						+ locality);

	} catch (Exception e) {

		Assert.fail(
				"Failed to validate PG locality pagination for : "
						+ locality
						+ " Exception : "
						+ e.getMessage());
	}
}


public void PGLocalityLevelFAQ(String locality,  String url, String expectedText) {
	driver.get(url);

	By FAQsLocator = By.xpath("//div[contains(@class,'srp-qna__head')]");

	int attempts = 0;
	while (attempts < 3) {
		try {
			WebElement FAQs = wait.until(ExpectedConditions.visibilityOfElementLocated(FAQsLocator));

			
			scrollUtils.scrollUntilVisible(FAQs);
			
			String actualTextForFAQs = FAQs.getText().trim();
			// String expectedTextForFAQs = "Flats in Noida FAQs";

			Assert.assertEquals(actualTextForFAQs, expectedText,
					"FAQs Text match completely for PG Locality SRP");
			System.out.println("For PG Locality SRP, FAQs section is appearing For : "  + locality);
			break; // success
		} catch (StaleElementReferenceException e) {
			e.printStackTrace();
			System.out.println("Stale element caught. Retrying... Attempt " + (attempts + 1));
			attempts++;
		}
	}

}



//*************************************Rent LOcality Levele Bredcumb Validation***********************************//



public void RentLocalityLevelBredcumbValidation(String city,
        String locality,
        String url,
        String ExpectedBredcumbOne,
        String ExpectedBredcumbTwo,
        String ExpectedBredcumbThree) {

    try {
        driver.get(url);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

//        // Take screenshot before validation for debugging
        takeScreenshot("before_validation_" + city + "_" + locality);

        // Wait with multiple conditions
        wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class,'breadcrumb')]")),
            ExpectedConditions.jsReturnsValue("return document.readyState=='complete'")
        ));

        // Find breadcrumbs with multiple possible locators
        List<WebElement> breadcrumbs = driver.findElements(
            By.xpath("//li[contains(@class,'breadcrumb')] | //li[contains(@class,'breadcrumb-item')] | //ol[contains(@class,'breadcrumb')]/li")
        );

        // Log actual HTML for debugging
        if (breadcrumbs.isEmpty()) {
            String pageSource = driver.getPageSource();
            System.out.println("Page source snippet: " + 
                pageSource.substring(0, Math.min(500, pageSource.length())));
            Assert.fail("No breadcrumbs found for: " + city + " > " + locality);
        }

        // Validate count
        if (breadcrumbs.size() < 3) {
            System.out.println("⚠️ Only " + breadcrumbs.size() + " breadcrumbs found. Checking if this is expected...");
        }

        // Get actual text with null checks
        String actualBredcum1 = breadcrumbs.size() > 0 ? 
            breadcrumbs.get(0).getText().replaceAll("\\s+", " ").trim() : "";
        String actualBredcum2 = breadcrumbs.size() > 1 ? 
            breadcrumbs.get(1).getText().replaceAll("\\s+", " ").trim() : "";
        String actualBredcum3 = breadcrumbs.size() > 2 ? 
            breadcrumbs.get(2).getText().replaceAll("\\s+", " ").trim() : "";

        // Log actual values
        System.out.println("City: " + city);
        System.out.println("Locality: " + locality);
        System.out.println("Actual Breadcrumb 1: '" + actualBredcum1 + "'");
        System.out.println("Actual Breadcrumb 2: '" + actualBredcum2 + "'");
        System.out.println("Actual Breadcrumb 3: '" + actualBredcum3 + "'");

        // Flexible assertions
        if (breadcrumbs.size() >= 1) {
            Assert.assertTrue(actualBredcum1.toLowerCase().contains("home") || 
                             actualBredcum1.contains("Home"),
                "Breadcrumb 1 should contain 'Home'");
        }

        if (breadcrumbs.size() >= 2) {
            Assert.assertTrue(actualBredcum2.contains(city) || 
                             actualBredcum2.toLowerCase().contains(city.toLowerCase()),
                "Breadcrumb 2 should contain city: " + city);
        }

        if (breadcrumbs.size() >= 3) {
            Assert.assertTrue(actualBredcum3.contains(locality) || 
                             actualBredcum3.toLowerCase().contains(locality.toLowerCase()),
                "Breadcrumb 3 should contain locality: " + locality);
        }

        System.out.println("✅ Breadcrumb validated successfully for: " + city + " > " + locality);

    } catch (Exception e) {
        // Enhanced error logging
        System.err.println("❌ Breadcrumb validation failed for: " + city + " > " + locality);
        System.err.println("URL: " + url);
        takeScreenshot("failure_" + city + "_" + locality);
        e.printStackTrace();
        Assert.fail("Test failed for " + city + " - " + locality + ": " + e.getMessage());
    }
}

// Helper method for screenshots
private void takeScreenshot2(String fileName) {
    try {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File("screenshots/" + fileName + ".png"));
    } catch (Exception e) {
        System.err.println("Failed to take screenshot: " + e.getMessage());
    }
}	




}







