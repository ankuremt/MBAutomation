package utils;

import java.awt.image.BufferedImage;
import java.io.File;
import java.time.Duration;
import java.util.List;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;

public class CaptchaLogin {

	public WebDriverWait wait;
	public WebDriver driver;

	public CaptchaLogin(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	public void readCaptchaImage() throws Exception {

		int maxRetries = 100;

		for (int attempt = 1; attempt <= maxRetries; attempt++) {

			System.out.println("Captcha attempt: " + attempt);

			WebElement captchaImage = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//div[@class='signup__captcha--graphic capta'])[1]")));

			File src = captchaImage.getScreenshotAs(OutputType.FILE);

			BufferedImage image = ImageIO.read(src);

			ITesseract tesseract = new Tesseract();

			String tessPath = System.getProperty("user.dir") + "/src/test/resources/testdata/tessdata";

			System.out.println("Tessdata Path : " + tessPath);

			tesseract.setDatapath(tessPath);

			tesseract.setLanguage("eng");

			String text = tesseract.doOCR(image).replaceAll("[^a-zA-Z0-9]", "").trim();

			System.out.println("OCR Captcha text: " + text);

			if (text.length() < 4) {

				System.out.println("OCR text invalid, refreshing captcha...");

				wait.until(ExpectedConditions
						.elementToBeClickable(By.xpath("//div[@class='signup__captcha--ico-refresh']"))).click();

				Thread.sleep(1500);

				continue;
			}

			WebElement captchaInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("captchaCodeSignIn")));

			captchaInput.clear();
			captchaInput.click();

			Thread.sleep(300);

			captchaInput.sendKeys(text);

			driver.findElement(By.xpath("(//div[@class='m-login__fieldset'])[2]")).click();

			Thread.sleep(2000);

			List<WebElement> errorMessages = driver
					.findElements(By.xpath("//*[contains(text(),'Please enter valid captcha')]"));

			if (errorMessages.isEmpty()) {

				System.out.println("Captcha verified successfully!");

				return;
			}

			System.out.println("Captcha invalid, refreshing and retrying...");

			captchaImage.click();

			Thread.sleep(1500);
		}

		throw new Exception("Captcha verification failed after retries");
	}
}