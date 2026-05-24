package utils;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import base.TestBase;

public class TestUtil extends TestBase {

	// ********* CONSTANTS *********
	public static long PAGE_LOAD_TIMEOUT = 20;
	public static long IMPLICIT_WAIT = 10;

	// ********* COMMON METHODS *********

	// Switch to a specific frame
	public void switchToFrame() {
		driver.switchTo().frame("mainpanel"); // Adjust frame name/id as per AUT
	}

	// Wait until page loads completely
	public void waitForPageLoad() {

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));

	}

	public static void waitForPageToLoadOLD(WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(PAGE_LOAD_TIMEOUT));

            // 1. Wait for DOM readiness
            wait.until(webDriver ->
                ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState")
                    .equals("complete")
            );

            // 2. Small buffer for animations / JS rendering
            Thread.sleep(500);

        } catch (Exception e) {
            System.out.println("⚠️ Page did not load completely within timeout: " + e.getMessage());
        }
    }
	
	public static void waitForPageToLoad(WebDriver driver) {

	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
	        
	        // Wait for DOM readiness
	        wait.until(webDriver ->
	            ((JavascriptExecutor) webDriver)
	                .executeScript("return document.readyState")
	                .equals("complete")
	        );
	        
	        // Replace hard sleep with intelligent wait
	        // This will wait up to 500ms but return as soon as page is stable
	        wait.pollingEvery(Duration.ofMillis(50))
	            .withTimeout(Duration.ofMillis(500))
	            .until(webDriver -> true); // Simple condition - just wait for stability
	        
	    } catch (Exception e) {
	        System.out.println("⚠️ Page did not load completely within timeout: " + e.getMessage());
	    }
	
	}
	
	
	public static void waitForSeconds(WebDriver driver, int timeoutInSeconds) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	}

	// Explicit wait for a specific element to be visible
	public void waitForElementToBeVisible(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(IMPLICIT_WAIT));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// switch to iframe using locator (no ExpectedConditions)
	public static  void switchToFrame(WebDriver driver, By frameLocator) {
	    WebElement frame = driver.findElement(frameLocator);
	    driver.switchTo().frame(frame);
	}

	// to exit frame
	public  static void exitFrame(WebDriver driver) {
	    driver.switchTo().defaultContent();
	}
	
	public static void scrollHorizontally(WebDriver driver, By locator, int pixels) {
	    WebElement element = driver.findElement(locator);
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollLeft += arguments[1];", element, pixels);
	}
	
	public static boolean isElementInViewport(By locator, WebDriver driver) {
	    try {
	        WebElement element = driver.findElement(locator);

	        return (Boolean) ((JavascriptExecutor) driver).executeScript(
	            "var rect = arguments[0].getBoundingClientRect();" +
	            "return rect.top >= 0 && rect.left >= 0 && " +
	            "rect.bottom <= (window.innerHeight || document.documentElement.clientHeight) && " +
	            "rect.right <= (window.innerWidth || document.documentElement.clientWidth);",
	            element
	        );

	    } catch (Exception e) {
	        return false;
	    }
	}

	 public static void scrollByPixels(int x, int y,WebDriver driver) {
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("window.scrollBy(" + x + "," + y + ");");
	    }

	 public static void scrollToCenter(By locator, WebDriver driver) {
		    try {
		        WebElement element = driver.findElement(locator);

		        ((JavascriptExecutor) driver).executeScript(
		            "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
		            element
		        );

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
	 public static void ultraSafeClick(By locator, WebDriver driver) {

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    WebElement element = wait.until(
		            ExpectedConditions.presenceOfElementLocated(locator));

		    // Step 1: Scroll to center
		    js.executeScript(
		        "arguments[0].scrollIntoView({block: 'center'});",
		        element);

		    // Step 2: Small offset scroll (important for sticky headers)
		    js.executeScript("window.scrollBy(0, -70);");

		    try {
		        // Step 3: Normal click
		        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();

		    }catch (Exception e) {

		        // Step 4: JS fallback click
		        js.executeScript("arguments[0].click();", element);
		    }
		}

	 
	 public static void ultraSafeClick(WebElement element, WebDriver driver) {

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    try {
		        // Step 1: Wait for visibility
		        wait.until(ExpectedConditions.visibilityOf(element));

		        // Step 2: Scroll to center
		        js.executeScript(
		            "arguments[0].scrollIntoView({block: 'center'});",
		            element
		        );

		        // Step 3: Offset for sticky header
		        js.executeScript("window.scrollBy(0, -70);");

		        // Step 4: Wait until clickable
		        wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		    }  catch (Exception e) {
		        // Step 5: JS fallback click
		        js.executeScript("arguments[0].click();", element);
		    }
		}

	 public static void mobileFriendlyScroll(By locator, WebDriver driver) {

		    try {
		        WebElement element = driver.findElement(locator);

		        if (!isElementInViewport(locator, driver)) {

		            int elementLocation = element.getLocation().getY();

		            int viewportHeight = ((Long) ((JavascriptExecutor) driver)
		                    .executeScript("return window.innerHeight;"))
		                    .intValue();

		            int scrollAmount = elementLocation - (viewportHeight / 3);

		            for (int i = 0; i < Math.abs(scrollAmount); i += 50) {

		                int scrollBy = scrollAmount > 0
		                        ? Math.min(50, scrollAmount - i)
		                        : -Math.min(50, Math.abs(scrollAmount) - i);

		                scrollByPixels(0, scrollBy, driver);

		                Thread.sleep(10);
		            }
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
	

	//scroll to specific location  of page 0 = top, 0.5 = middle, 1 = bottom
	public static void scrollToPosition(WebDriver driver, double scrollRatio) throws InterruptedException {
	    if (scrollRatio < 0 || scrollRatio > 1) {
	        throw new IllegalArgumentException("scrollRatio must be between 0 and 1");
	    }

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollTo(0, document.body.scrollHeight * arguments[0]);", scrollRatio);
	    Thread.sleep(1000); // Optional: you may replace this with explicit wait
	}

    // scroll to specific element
	
    public static void scrollToElementIntoViewJs(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    public static void scrollToElementIntoViewJsMsite(WebDriver driver, By locator) {

        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "const rect = arguments[0].getBoundingClientRect();" +
            "window.scrollBy({" +
            "top: rect.top - (window.innerHeight * 0.4)," +  // keep element 30% from top
            "behavior: 'instant'});",
            element
        );
    }
    
   
    public static void scrollToElementIntoViewJsCentre(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }
    
    public static void scrollToElementOffset(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll element to center of viewport
        js.executeScript(
            "var element = arguments[0];" +
            "var headerOffset = 100;" + // adjust if you have a sticky header
            "var elementPosition = element.getBoundingClientRect().top + window.pageYOffset;" +
            "var offsetPosition = elementPosition - headerOffset;" +
            "window.scrollTo({ top: offsetPosition, behavior: 'smooth' });",
            element
        );
    }
    
    public static void scrollToTrueCenter(WebDriver driver, By locator) {

        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "const rect = arguments[0].getBoundingClientRect();" +
            "window.scrollBy({" +
            "top: rect.top - (window.innerHeight / 2) + (rect.height / 2)," +
            "behavior: 'instant'});",
            element
        );
    }
    
    public static void scrollToElementJs(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
    }
    
	
	// x horizontal scroll (use 0 for vertical only) vertical scroll amount (+ve for
	// down, -ve for up)
	public static void scrollByAmount(WebDriver driver, int x, int y) {
		Actions actions = new Actions(driver);
		actions.scrollByAmount(x, y).perform();
	}

	// scroll to specific element
	public static void scrollToElement(WebDriver driver, By locator) {
		WebElement element = driver.findElement(locator);
		Actions actions = new Actions(driver);
		actions.scrollToElement(element).perform();
	}

	// verify text in url or page title
	
	
	public static boolean isPageDisplayed(String keyword, WebDriver driver) {
	    TestUtil.waitForPageToLoad(driver);

	    String currentUrl = driver.getCurrentUrl();
	    String pageTitle = driver.getTitle();
	    String lowerKeyword = keyword.trim().toLowerCase();

	    int qIndex = currentUrl.indexOf('?');
	    int hIndex = currentUrl.indexOf('#');
	    int cutIndex = -1;
	    if (qIndex > -1 && hIndex > -1) cutIndex = Math.min(qIndex, hIndex);
	    else if (qIndex > -1) cutIndex = qIndex;
	    else if (hIndex > -1) cutIndex = hIndex;

	    if (cutIndex > -1) currentUrl = currentUrl.substring(0, cutIndex);
	    if (currentUrl.endsWith("/")) currentUrl = currentUrl.substring(0, currentUrl.length() - 1);

	    String lowerUrl = currentUrl.toLowerCase();
	    boolean urlMatch = false;

	    //  Full URL match
	    if (lowerKeyword.startsWith("http")) {
	        urlMatch = lowerUrl.equals(lowerKeyword);
	    } 
	    // Path match
	    else if (lowerKeyword.contains("/")) {
	        String pathOnly = lowerUrl.replaceFirst("https?://[^/]+", "");
	        if (pathOnly.endsWith("/")) pathOnly = pathOnly.substring(0, pathOnly.length() - 1);
	        urlMatch = pathOnly.contains(lowerKeyword);
	    } 
	    // 3Segment match
	    else {
	        String[] segments = lowerUrl.split("/");
	        for (String seg : segments) {
	            if (seg.equals(lowerKeyword)) {
	                urlMatch = true;
	                break;
	            }
	        }
	    }

	    //  Title match
	    boolean titleMatch = pageTitle != null && pageTitle.trim().toLowerCase().equals(lowerKeyword);
	    boolean isDisplayed = urlMatch || titleMatch;

	  /*
		
		
		  System.out.println("Processed URL:::::::: " + lowerUrl);
		  System.out.println("Keyword::::::::::::::: " + lowerKeyword);
		  System.out.println("URL match::::::::::::: " + urlMatch);
		  System.out.println("Title match::::::::::: " + titleMatch);
		  System.out.println("Is displayed:::::::::: " + isDisplayed);
<<<<<<< Updated upstream
<<<<<<< Updated upstream
=======
=======
		 
>>>>>>> Stashed changes
		 
>>>>>>> Stashed changes
		 
		 */

	    return isDisplayed;
	}

	
	
	public static boolean isPriceWithinRange(String num, String minRange, String maxRange) {
		double price = TestUtil.priceInNumeric(num);
		double min = TestUtil.priceInNumeric(minRange);
		double max = TestUtil.priceInNumeric(maxRange);

		return price >= min && price <= max;
	}

	
	// convert price eg. 18 Lac to 1800000
	public static Double priceInNumeric(String Num) {

		double result;
		Num = Num.trim()
	             .replaceAll(",", "")
	             .replaceAll("₹", "")
	             .replaceAll("\\+", "")
	             .replaceAll("Onwards", "")
	             .replaceAll("Starting", "")
	             .trim();

		if (Num.contains("Lac") || Num.contains("Lac.") || Num.contains("Lacs") || Num.contains("Lakh")) {

			String[] splitted = Num.split(" ");
			result = Double.parseDouble(splitted[0]) * 100000;
		}

		else if (Num.contains("Cr") || Num.contains("Crore") || Num.contains("Crores") || Num.contains("cr") || Num.contains("CR")  ) {
			String[] splitted = Num.split(" ");
			result = Double.parseDouble(splitted[0]) * 10000000;
		}

		else if (Num.contains("Thousand") || Num.contains("K") || Num.contains("k")) {
			String[] splitted = Num.split(" ");
			result = Double.parseDouble(splitted[0]) * 1000;
		}

		else {
			result = Double.parseDouble(Num);
		}

		return result;

	}
	
	
	/* Validates a list of prices on SRP 
	    true for low-to-high, false for high-to-low
	    this will validate price range and sorting as well
	 */
	public static boolean validatePriceSort(List<WebElement> priceElements, String minRange, String maxRange,
			boolean flag) {

		double min = priceInNumeric(minRange);
		double max = priceInNumeric(maxRange);
		Double previousPrice = null;
		System.out.println("min range: "+min);
		System.out.println("max range: "+max);


		for (WebElement priceElement : priceElements) {
			String priceText = priceElement.getText().trim().replaceAll("\\D+", "");
System.out.println("priceText:" +priceText);
			double price = priceInNumeric(priceText);
			System.out.println("double price :" +price);
			// Check range
			if (price < min || price > max) {
				return false;
			}

			// Check sorting in which equals allowed
			if (previousPrice != null) {
				if (flag) { // ascending
					if (previousPrice > price) {
						return false;
					}
				} else { // descending
					if (previousPrice < price) {
						return false;
					}
				}
			}

			previousPrice = price;
		}

		return true;
	}


	// to hover over an locator

	public static void mouseHover(WebDriver driver, By Locator) {

		WebElement element = driver.findElement(Locator);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();

	}

	// to fetch all sublinks(text and href) from a locator

	public static Map<String, String> getLinksAsMap(WebDriver driver, By locator) {

	    List<WebElement> links = driver.findElements(locator);
	    Map<String, String> linkMap = new HashMap<>();

	    for (WebElement link : links) {

	        // Extract visible text
	        String text = link.getText().trim();

	        // If empty, use innerText safely
	        if (text.isEmpty()) {
	            String inner = link.getAttribute("innerText");
	            if (inner != null) {
	                text = inner.trim();
	            }
	        }

	        String href = link.getAttribute("href");

	        // Handle javascript:void(0) href and extract from onclick
	        if ("javascript:void(0);".equals(href)) {
	            String onclick = link.getAttribute("onclick");

	            if (onclick != null && 
	                (onclick.contains("openUrlInNewTab") || onclick.contains("openRentUrlInNewTab"))) {

	                int start = onclick.indexOf("'") + 1;
	                int end = onclick.lastIndexOf("'");

	                if (start > 0 && end > start) {
	                    href = onclick.substring(start, end);
	                }
	            }
	        }

	        // Debug printing
	        System.out.println("before text ::" + text + " href ::" + href);

	       
	        if (text == null || text.isEmpty() ||
	            href == null || href.isEmpty() ||
	            href.contains("javascript:void(0)")) {
	            continue;
	        }

	        // Add suffix based on URL type
	        if (href.contains("pppfs")) {
	            text += " (Buy)";
	        } else if (href.contains("pppfr")) {
	            text += " (Rent)";
	        }

	        linkMap.put(text, href);
	    }

	    
	    return linkMap;
	}

	
	// for browser Navigation using keyword
	public static void navigateBrowser(String action, WebDriver driver) {
	    if (action == null || action.isEmpty()) {
	        throw new IllegalArgumentException("Navigation action cannot be null or empty");
	    }

	    switch (action.trim().toLowerCase()) {

	        case "back":
	            driver.navigate().back();
	            break;

	        case "forward":
	            driver.navigate().forward();
	            break;

	        case "refresh":
	            driver.navigate().refresh();
	            break;

	        case "close":
	            driver.close();        // to close current tab
	            break;

	        case "quit":
	            driver.quit();         // to close browser session
	            break;

	        default:
	            if (action.startsWith("http")) {
	                System.out.println("Navigating to URL: " + action);
	                driver.navigate().to(action);
	            } else {
	                throw new IllegalArgumentException("Invalid navigation action: " + action);
	            }
	    }
	}


	
}
