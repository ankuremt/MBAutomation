package postProperty;

import java.time.Duration;
import java.time.LocalDate;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;

public class loginUser extends TestBase{

	WebDriver driver;

	WebDriverWait wait;
	public static boolean currentDay;

	public loginUser() {
		currentDay = (LocalDate.now().getDayOfMonth() % 2 == 0) ? true : false;
	}

	// Constructor to initialize the driver and WebDriverWait for this page
	public loginUser(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		PageFactory.initElements(driver, this);

	}

	public void enterDetails(String cleanUrl) throws InterruptedException {

		driver.get(cleanUrl);
		Thread.sleep(5000);
		driver.navigate().refresh();

	}

}
