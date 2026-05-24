package base;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import utils.ReportLogger;

public class TestBase {

	public static WebDriver driver;
	public static Properties prop;
	public SoftAssert softAssert = new SoftAssert();
	public Logger logger = LogManager.getLogger(TestBase.class);
	// public static final Logger logger = LogManager.getLogger(HomepageTest.class);
	public ReportLogger reportLogger = new ReportLogger(logger);
	public WebDriverWait wait;

	public TestBase() {

		prop = new Properties();

		String basePath = System.getProperty("user.dir") + "/src/test/resources/config/";
		try {
			// Always load base config
			FileInputStream baseConfig = new FileInputStream(basePath + "Config.properties");
			prop.load(baseConfig);
			System.out.println("Loaded Config.properties");

			// Read env ONLY if specified (from XML or JVM)
			String env = System.getProperty("env"); // no default here

			if (env != null && !env.trim().isEmpty()) {
				env = env.toLowerCase();
				System.out.println("Running tests on environment: " + env);

				String envConfigFile;

				switch (env) {
				case "prod":
					envConfigFile = "Config-PROD.properties";
					break;
				case "stg":
					envConfigFile = "Config-STG.properties";
					break;
				default:
					throw new RuntimeException("Invalid env value: " + env);
				}

				FileInputStream envConfig = new FileInputStream(basePath + envConfigFile);
				prop.load(envConfig);

				System.out.println("Loaded environment-specific config: " + envConfigFile);
			} else {
				System.out.println("No env specified. Using default Config.properties only.");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}



	public void setup(String platform) {
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		// options.setPageLoadStrategy(PageLoadStrategy.EAGER); // ✅ Don't wait for full
		// load
		options.addArguments("--remote-allow-origins=*");
		options.addArguments("--start-maximized");
		options.addArguments("--disable-popup-blocking");
		// options.addArguments("--headless");
		// options.addArguments("--disable-notifications");

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.notifications", 2);
		prefs.put("profile.default_content_setting_values.local_network_access", 1);

		options.setExperimentalOption("prefs", prefs);

		if (platform.equalsIgnoreCase("mobile")) {

			Map<String, Object> deviceMetrics = new HashMap<>();
			deviceMetrics.put("width", 393); // Pixel 5 width
			deviceMetrics.put("height", 851); // Pixel 5 height
			deviceMetrics.put("pixelRatio", 2.5);

			Map<String, Object> mobileEmulation = new HashMap<>();
			mobileEmulation.put("deviceMetrics", deviceMetrics);
			mobileEmulation.put("userAgent", "Mozilla/5.0 (Linux; Android 11; Pixel 5) "
					+ "AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0 Mobile Safari/537.36");

			options.setExperimentalOption("mobileEmulation", mobileEmulation);

			System.out.println("Launching in Mobile Emulation Mode");

		}

		try {
			driver = new ChromeDriver(options);
			driver.manage().deleteAllCookies();
			 driver.manage().window().maximize();
			System.out.println("Driver initialized successfully");

		} catch (Exception e) {
			System.out.println("Driver initialization failed: " + e.getMessage());

			if (driver != null) {
				try {
					driver.quit();
				} catch (Exception ignored) {
				}
				driver = null;
			}
			throw new RuntimeException("Driver setup failed for this test", e);
		}
	}
	
	

	public WebDriver getDriver() {
		return driver;
	}
}
