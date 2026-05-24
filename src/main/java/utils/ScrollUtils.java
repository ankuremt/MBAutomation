package utils;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScrollUtils {

	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;

	public ScrollUtils(WebDriver driver, int timeoutSeconds) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		this.js = (JavascriptExecutor) driver;
	}

	/**
	 * Scrolls down gradually until element is found AND visible. Works for
	 * lazy-loaded elements.
	 */
	public WebElement scrollUntilVisibleOld(By locator) {

		for (int i = 0; i < 12; i++) { // scroll 12 times
			try {
				WebElement el = driver.findElement(locator);

				if (el.isDisplayed()) {
					js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
					wait.until(ExpectedConditions.elementToBeClickable(el));
					return el;
				}
			} catch (Exception ignored) {
			}

			// Scroll down chunk-by-chunk
			js.executeScript("window.scrollBy(0, 700)");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
			}
		}

		throw new NoSuchElementException("Element not found after scrolling: " + locator.toString());
	}

	public WebElement scrollUntilVisible(By locator) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (int i = 0; i < 12; i++) {

			// ✅ Avoid findElement exception loop
			if (driver.findElements(locator).size() > 0) {
				try {
					// ✅ wait small time for visibility
					WaitUtils.waitForElementVisible(driver, locator, 2);

					WebElement el = driver.findElement(locator);

					// ✅ ensure in center view
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", el);

					// ✅ wait clickable (use locator instead of element reference)
					WaitUtils.waitForElementClickable(driver, locator, 5);

					return el;

				} catch (StaleElementReferenceException e) {
					// DOM refreshed, retry in next loop
				} catch (Exception e) {
					// keep scrolling if not stable yet
				}
			}

			// ✅ scroll smaller steps for lazy load stability
			js.executeScript("window.scrollBy(0, 450);");

			// ✅ smaller sleep - enough for RHS cards to load
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
			}
		}

		throw new NoSuchElementException("Element not found after scrolling: " + locator);
	}

	// overloading the scrollUntilVisible(WebElement element) for Loop / list
	// elements {

	public WebElement scrollUntilVisible(WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (int i = 0; i < 5; i++) {
			try {
				// Scroll into view (center)
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

				// Small wait to stabilize
				Thread.sleep(300);

				return element;

			} catch (StaleElementReferenceException e) {
				// Re-find logic needed outside (caller handles it)
			} catch (Exception e) {
				// retry
			}
		}

		return element;
	}

	public void scrollToElement(By locator) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		for (int i = 0; i < 10; i++) {

			if (driver.findElements(locator).size() > 0) {

				WebElement element = driver.findElement(locator);

				js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

				return;
			}

			js.executeScript("window.scrollBy(0,600)");
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {
			}
		}

		throw new NoSuchElementException("Element not found after scrolling");
	}

	public boolean scrollUntilElementVisible(WebDriver driver, By locator, int scrollStep, int maxScroll) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		int scrolled = 0;

		while (scrolled < maxScroll) {
			js.executeScript("window.scrollBy(0, arguments[0]);", scrollStep);
			scrolled += scrollStep;

			try {
				WebElement element = driver.findElement(locator);
				if (element.isDisplayed()) {
					return true; // element found and visible
				}
			} catch (NoSuchElementException e) {
				// element not yet in DOM, continue scrolling
			}

			try {
				Thread.sleep(500); // allow lazy load
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return false;
			}
		}
		return false; // element not visible within scroll limit
	}

	public void scrollToElementCenter(By locator) {

		WebElement element = driver.findElement(locator);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
	}
}
