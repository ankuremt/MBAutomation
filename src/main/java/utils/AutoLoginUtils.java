package utils;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutoLoginUtils {

	public WebDriver driver;
	public WebDriverWait wait;
	public CaptchaLogin captchaUtils;

	By clickOnAgent = By.xpath("(//label[@class='filter__component__item__label'])[2]");
	By mobilenumber = By.xpath("(//input[@class='m-login__input'])[1]");
	By pswd = By.xpath("(//input[@class='m-login__input'])[2]");
	By loginButton = By.xpath("(//div[@class='m-login__fieldset'])[8]");
	By clickCross = By.xpath("//div[@class='onmodal__cross']");
	// By mbPrime = By.xpath("//a[contains(@class, 'prime-user')]/span");
	By mbPrime = By.xpath("//li[@class='bdr link-mb-prime show-prime-default']");

	public AutoLoginUtils(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.captchaUtils = new CaptchaLogin(driver);
	}

	public void loginIfRequired(String email, String password) throws Exception {
		String cookieFile = getCookieFileName(email);
		File file = new File(cookieFile);

		if (file.exists()) {
			driver.get(ConfigReader.getProperty("url"));
			TestUtil.waitForPageToLoad(driver);
			CookieUtils.loadCookies(driver, cookieFile);
			driver.navigate().refresh();
			TestUtil.waitForPageToLoad(driver);
			Thread.sleep(5000);
			if (driver.getCurrentUrl().contains("login")) {
				file.delete();
				doFreshLogin(email, password, cookieFile);
			}
		} else {
			doFreshLogin(email, password, cookieFile);
		}
	}

	public void doFreshLogin(String email, String password, String cookieFile) throws Exception {
		driver.get(ConfigReader.getProperty("loginUrl"));
		TestUtil.waitForPageToLoad(driver);

		WebElement agent = wait.until(ExpectedConditions.elementToBeClickable(clickOnAgent));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", agent);

		wait.until(ExpectedConditions.elementToBeClickable(mobilenumber)).sendKeys(email);

		captchaUtils.readCaptchaImage();

		wait.until(ExpectedConditions.elementToBeClickable(pswd)).sendKeys(password);

		wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

		handleOptionalPopup();

		Thread.sleep(3000);

		CookieUtils.saveCookies(driver, cookieFile);
		driver.navigate().refresh();
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(5000);
	}

	public void handleOptionalPopup() {
		List<WebElement> popup = driver.findElements(clickCross);

		if (!popup.isEmpty() && popup.get(0).isDisplayed()) {
			wait.until(ExpectedConditions.elementToBeClickable(clickCross)).click();
		}
	}

	public String getCookieFileName(String email) {
		return email.replace("@", "_").replace(".", "_") + ".data";
	}
}