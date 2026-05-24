package HomeLoanPages;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;
import utils.TestUtil;

public class HLCompareOffers {
	private WebDriver driver;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	
	public HLCompareOffers(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	// Select compare offer from header
	private By HomeLoanHeader=By.xpath("(//a[@class=\"mb-header__sub__tabs__link js-menu-link\"])[3]");
	private By selectEmiLink=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[3]/ul/li");
	private By compareOfferHomePageTitle=By.xpath("//div[@class='hlw__splash__content']");
	private By GetStarted =By.xpath("//div[@class=\"hlw__loanamt__cta\"]");
	//Active page
	private By activeScreen=By.xpath("//div[contains(@class, 'hlw__req__steplabel') and contains(@class, 'active')]");
	//property page
	private By cityName=By.xpath("//input[@id=\"PropertyCity\"]");
	private By selectCity=By.xpath("//div[contains(@class,'hlw__form__selecticonlabel')]");
	private By next=By.xpath("//div[@id='next']");
	// ===== Compare Offers Landing Page (Image 1) =====
    private By loanAmountInput = By.id("loanSliderValue");
    private By loanAmountWrapper = By.id("loanInputValueWrapper");
    private By getStartedCTA = By.xpath("//div[@class='hlw__loanamt__cta']");

    // ===== City Selection Page (Image 2) =====
    private By citySearchInput = By.id("PropertyCity");
    private By cityDropdownSuggestion = By.xpath("//li[@data-locality='Noida']");
    private By cityIconsList = By.xpath("//div[@class='hlw__form__selecticons']/div[@class='hlw__form__selecticon']");
    private By nextButton = By.id("next");

    // ===== Login Popup (Image 3, 4, 5) =====
    private By loginModal = By.xpath("//div[@class='hloffrs__modal__dialog']");
    private By nameInput = By.id("name");
    private By mobileInput = By.id("mobile_number");
    private By tncCheckbox = By.id("login_tnc");
    private By signUpButton = By.xpath("//div[@class='hloffrs__modal__cta']");
    private By modalCloseBtn = By.xpath("//span[@class='hloffrs__modal__close']");

    // ===== OTP Page (Image 6) =====
    private By otpPage = By.xpath("//div[@id='login_form_otp']");
    private By otpPageTitle = By.xpath("//div[text()='Enter OTP']");
    private By submitAndCloseBtn = By.xpath("//div[contains(@class,'hloffrs__modal__cta') and contains(text(),'Submit & Close')]");


	public void compareOfferPageTitle() {
		String title =driver.findElement(compareOfferHomePageTitle).getText();
		System.out.println(title);
	}
	public void clickedGetStarted() {
		driver.findElement(GetStarted).click();
	}
	
	public String getActivePage() {
		
		String title =driver.findElement(activeScreen).getText();
		System.out.println("lllllllllllllllllllll"+title);
		return title;
	}
	//---------------------------------------------------------------------------
	
	/**
     * IMAGE 1: Clear loan amount and enter random value between 40L to 60L
     */
    public void enterRandomLoanAmount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loanAmountWrapper));
        TestUtil.scrollToElementIntoViewJs(driver, loanAmountWrapper);

        Random random = new Random();
        int amount = 4000000 + random.nextInt(2000000); // 40L to 60L

        // Clear using JS and set value
        WebElement input = driver.findElement(loanAmountWrapper);
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].querySelector('#loanSliderValue').textContent = arguments[1];",
            input, String.valueOf(amount / 100000)
        );
        System.out.println("Loan amount entered: ₹" + amount);
    }

    /**
     * IMAGE 1: Click Get Started CTA
     */
    public void clickGetStarted() {
        wait.until(ExpectedConditions.elementToBeClickable(getStartedCTA));
        TestUtil.scrollToElementIntoViewJs(driver, getStartedCTA);
        driver.findElement(getStartedCTA).click();
        System.out.println("Clicked Get Started CTA");
    }

    /**
     * IMAGE 2 — CASE 1: Select city from icon list by city name
     */
    public void selectCityFromList(String cityName) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cityIconsList));
        List<WebElement> cities = driver.findElements(cityIconsList);

        for (WebElement city : cities) {
            String dataCityAttr = city.getAttribute("data-city");
            if (dataCityAttr != null && dataCityAttr.equalsIgnoreCase(cityName)) {
                ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", city);
                wait.until(ExpectedConditions.elementToBeClickable(city)).click();
                System.out.println("Selected city from list: " + cityName);
                return;
            }
        }
        throw new RuntimeException("City not found in list: " + cityName);
    }

    /**
     * IMAGE 2 — CASE 2: Select city from dropdown search input
     */
    public void selectCityFromDropdown(String cityName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(citySearchInput));
        driver.findElement(citySearchInput).clear();
        driver.findElement(citySearchInput).sendKeys(cityName);
        System.out.println("Entered city in dropdown: " + cityName);

        // Wait for dropdown suggestion and click Noida
        By suggestion = By.xpath("//li[@data-locality='" + cityName + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(suggestion));
        driver.findElement(suggestion).click();
        System.out.println("Selected city from dropdown: " + cityName);
    }

    /**
     * IMAGE 2: Get count of all city icons displayed
     */
    public int getCityListCount() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cityIconsList));
        List<WebElement> cities = driver.findElements(cityIconsList);
        System.out.println("Total cities in list: " + cities.size());
        return cities.size();
    }

    /**
     * IMAGE 2: Click Next button after city selection
     */
    public void clickNextAfterCitySelection() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        driver.findElement(nextButton).click();
        System.out.println("Clicked Next after city selection");
    }

    /**
     * IMAGE 3: Check login modal is displayed
     */
    public boolean isLoginModalDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginModal));
            System.out.println("Login modal is displayed");
            return true;
        } catch (Exception e) {
            System.out.println("Login modal NOT displayed");
            return false;
        }
    }

    /**
     * IMAGE 3: Enter name in login modal
     */
    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        driver.findElement(nameInput).clear();
        driver.findElement(nameInput).sendKeys(name);
        System.out.println("Name entered: " + name);
    }

    /**
     * IMAGE 3: Enter mobile number
     */
    public void enterMobileNumber(String mobile) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput));
        driver.findElement(mobileInput).clear();
        driver.findElement(mobileInput).sendKeys(mobile);
        System.out.println("Mobile entered: " + mobile);
    }

    /**
     * IMAGE 4: Click Terms & Conditions checkbox
     */
    public void clickTnCCheckbox() {
        WebElement checkbox = wait.until(
            ExpectedConditions.presenceOfElementLocated(tncCheckbox)
        );
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", checkbox);
        System.out.println("T&C checkbox clicked. Checked: " + checkbox.isSelected());
    }

    /**
     * IMAGE 5: Click Sign Up button
     */
    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpButton));
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", driver.findElement(signUpButton));
        System.out.println("Clicked Sign Up button");
    }

    /**
     * IMAGE 6: Verify OTP page is displayed
     */
    public boolean isOtpPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(otpPageTitle));
            System.out.println("OTP page is displayed");
            return true;
        } catch (Exception e) {
            System.out.println("OTP page NOT displayed");
            return false;
        }
    }

	
	//----------------------------------------------------------------------------
	
	public String compareOfferApplicationForm(int i) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    String cityText = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(cityName)
	    ).getText();
	    if (cityText == null || cityText.trim().isEmpty()) {
	        // Open dropdown
	        WebElement dropdown = wait.until(
	                ExpectedConditions.elementToBeClickable(selectCity)
	        );
	        dropdown.click();
	        // Wait for options to appear
	        By cityOptionsLocator = By.xpath("//div[contains(@class,'hlw__form__selecticonlabel')]");
	        List<WebElement> cityList = wait.until(
	                ExpectedConditions.visibilityOfAllElementsLocatedBy(cityOptionsLocator)
	        );
	        System.out.println("Total cities found: " + cityList.size());
	        if (i <= 0 || i > cityList.size()) {
	            throw new RuntimeException("Invalid index: " + i);
	        }
	        WebElement selectedCity = cityList.get(i - 1);
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].scrollIntoView(true);", selectedCity);
	        String citySelected = selectedCity.getText().trim();
	        selectedCity.click();
	        // Click NEXT button safely
	        By nextBtn = By.xpath("//*[@id='next']");
	        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
	        return citySelected;
	    }
	    // If city already selected → still click NEXT
	    By nextBtn = By.xpath("//*[@id='next']");
	    wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
	    return cityText;
	
	}
	

	  // ---------------- LOCATORS ----------------
    private By step1Progress = By.id("progress-bar1");
    private By step2Progress = By.id("progress-bar2");
    private By step3Progress = By.id("progress-bar3");

    private By nextBtn = By.xpath("//*[@id='next']");

    // ---------------- CORE METHOD ----------------

    // Get progress percentage from any progress bar
    public int getProgressPercentage(By progressBar) {

    	try {
            List<WebElement> elements = driver.findElements(progressBar);

            if (elements.isEmpty()) {
                return 0; // Element not present yet
            }

            WebElement bar = wait.until(
                    ExpectedConditions.visibilityOf(elements.get(0))
            );

            String styleValue = bar.getAttribute("style");  
            return Integer.parseInt(styleValue.replaceAll("[^0-9]", ""));

        } catch (Exception e) {
            return 0; // Fail-safe
        }
    }

    // Detect active form based on progress
    public String getActiveForm() {

        int step1 = getProgressPercentage(step1Progress);
        int step2 = getProgressPercentage(step2Progress);
        int step3 = getProgressPercentage(step3Progress);
        
        System.out.println("Step1: " + step1 + " Step2: " + step2 + " Step3: " + step3);
        
        if (step3 == 100) {
            return "STEP_3_COMPLETED";
        }
        else if (step2 > 0 && step2 < 100) {
            return "STEP_2_ACTIVE";
        }
        else if (step1 == 100) {
            return "STEP_1_COMPLETED";
        }

        return "UNKNOWN_STATE";
    }

    // Click NEXT button safely
    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
    }

    // ---------------- SMART NAVIGATION ----------------

    public void handleCurrentForm() {

        String state = getActiveForm();
        System.out.println("Current Form State: " + state);

        switch (state) {

            case "STEP_2_ACTIVE":
                System.out.println("Handling Step 2 Form...");
                break;

            case "STEP_1_COMPLETED":
                System.out.println("Move to Step 2...");
                clickNext();
                break;

            case "STEP_3_COMPLETED":
                System.out.println("Flow completed");
                break;

            default:
                System.out.println("Unknown state");
        }
    }
	}


























		
	
		
		
		
	
//		if(getActivePage().contains("Profile")) {
			
			
		


//			}
			

		
		
//if(getActivePage().contains("Loans")) {
//			
//			prfile steps
//			

		//}*/
		
	//}
	
