package HomeLoanPages;

import static org.testng.Assert.assertEquals;

import java.text.DecimalFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class HLHomePage {
	private WebDriver driver;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	
	public HLHomePage(WebDriver driver) {
		this.driver = driver;
	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
		PageFactory.initElements(driver, this);
	}
	
	/*// Generic method to hover over a menu and click a dropdown option
    public void mouseHoverAndClick(WebElement menu, WebElement dropdownOption) {
        Actions actions = new Actions(driver);
        actions.moveToElement(menu).perform(); // hover
        dropdownOption.click(); // click the option
         scrollUtils=new ScrollUtils(driver, 10);
    }*/

//Login Test  
    private By loginclick1 = By.xpath("(//a[contains(@class, 'js-menu-link')])[1]");
    private By login = By.xpath("(//a[text()='Login'])[1]");
    private By loginButton = By.xpath("//a[normalize-space()='Login/Sign Up']");
    private By agent = By.xpath("//label[text()='Agent/Builder']");
    private By userid = By.xpath("//input[@class='m-login__input']");
    private By capche = By.xpath("//div[@id='captchaCodeSignIn']");
    private By capcharror = By.xpath("//div[@id='commentCaptchaErrSignIn']");
    private By nextbutton = By.xpath("//button[@id='btnStep1']");
    private By password = By.xpath("//input[@id='password']");
    private By pagelogin = By.xpath("//button[@id='btnLogin']");
    private By closepopup = By.xpath("//div[@class='mbB2cPS__close']");
    private By crossbutton = By.xpath("//span[@class='close-btn']");

//HL Home page
    private By loanamount = By.xpath("//input[@id='loanAmount']");
    private By city = By.xpath("//input[@id='PropertyCity']");
    private By citydropdown = By.xpath("//li[@data-locality='Noida']");
    private By propfinalized = By.xpath("(//label[text()='No'])[1]");
    private By tokenamountY = By.xpath("//label[@for='tokenAmountPaidYes']");
    private By tokenamountN = By.xpath("//label[@for='tokenAmountPaidNo']");
    private By profinY = By.xpath("//label[@for='PropFinalizedYes']");
    private By propfinN = By.xpath("//label[text()='30 days']");
    private By clcikcheckoffersCTA = By.xpath("//div[@class='mb-form__button primary']");
    private By topBankPartnerText = By.xpath("//h2[@class='home-loan__section--title--text1'])[2]");

//HL Form 1    
    private By fullname = By.xpath("//input[@id='hlname']");
    private By loantype = By.xpath("//input[@id='loantype21250']");
    private By income = By.xpath("//input[@id='monthlyIncome']");
    private By nextpage = By.xpath("//a[text()='Next']");
    private By salaried = By.xpath("//input[@id='empType16121']");


//HL Form 2
    private By finalpage = By.xpath("//a[text()='Continue']");
    private By loyaltyscreen = By.xpath("//div[@class='mb-hl__elite__box']");
    private By thankyoupage = By.xpath("//div[contains(text(), 'Your reference no. is')]");
    private By bankrefnumber = By.xpath("//div[contains(@class, 'mb-hl__revamp-form__thanks--text')]//span[@class='bold']");
    private By compareone = By.xpath("(//label[@class='hloffrs__bank__compare__label'])[1]");
    private By comparetwo = By.xpath("(//label[@class='hloffrs__bank__compare__label'])[2]");
    private By comparethree = By.xpath("(//label[@class='hloffrs__bank__compare__label'])[3]");
    private By compareCTA = By.xpath("//div[@class='hloffrs__compareloan__cta']");
    private By claim = By.xpath("((//div[@class='hloffrs__claim__cta'])[2])");
    private By offersuccesspage = By.xpath("//div[@class='hloffrs__checkcredit__dialog']");
    private By hlrefnumber = By.xpath("//div[contains(text(),'Reference No. ')][1]");   
    private By userloggedin= By.xpath("//div[text()='Welcome back!']");
    
//HL Home page all calculator section
    
    //Emi calculator
    private By headerHomeLoan =By.xpath("(//a[@class='mb-header__sub__tabs__link js-menu-link'])[3]");
    private By emiClick = By.xpath("//li[@id='emiCalcId']");
    private By emiloanAmount = By.xpath("//input[@id='amountRequiredEmiCal']");
    private By tenureClick = By.xpath("//*[@id='emiCalculator']/div/div[1]/form/div[2]/div[1]/div");
    private By tenure = By.xpath("//li[text()=' 10 yrs']");
    private By interestRate = By.xpath("//input[@id='interestRateEmiCal']");
    private By calculateEMI = By.xpath("(//a[@class='hl__calc--btn'])[1]");
    public By monthlyEmiAmount = By.xpath("//span[@id='perMonthEmi']");
    private By principalAmount = By.xpath("//span[@id='principalAmount']");
    private By interestAmount = By.xpath("//span[@id='InterestAmount']");
    //Eligibility Calculator
    private By scrollEligibility = By.xpath("(//h2[@class='home-loan__section--title--text1'])[3]");
    private By eligibilityCheck = By.xpath("//li[@id='eligId']");
    private By monthlyIncome = By.xpath("//input[@id='incomePerMonthEliCal']");
    private By tenureEligible = By.xpath("(//div[@class='hl__calc__form__input-row select'])[2]");
    private By eligibleTenure = By.xpath("(//li[text()='10 yrs'])[1]");
    private By eligibleInterestRate = By.xpath("//input[@id='interestRateEliCal']");
    private By eligibleCalcBox = By.xpath("//div[@class='hl__calc__rt__box ']");
  //Balance Transfer Calculator
    private By balanceTransfer = By.xpath("//li[@id='loantransId']");
    private By loanValue = By.xpath("//input[@id='laltc']");
    private By interestRateTransfer = By.xpath("//input[@id='rltc']");
    private By installmentPaid = By.xpath("//input[@id='ipltc']");
    private By clickOnCompare = By.xpath("(//input[@class='hl-btn--btn btn-red btn-xlarge'])[1]");
    private By btSaveInterest = By.xpath("(//div[@class='home-loan__calc__preview__emi'])[1]");
    private By btHeaderLink= By.xpath("//*[@id=\"homeloanDrop\"]/div/div[1]/ul/li");
    //Prepayment calculator
    private By prepaymentCal = By.xpath("//li[@id='prepayId']");
    private By prelanamount =By.xpath("//input[@id='lalpc']");
    private By prepaymentInstallmentPaid =By.xpath("//input[@id='iplpc']");
    private By outstangTenure=By.xpath("//div[@class='hl__calc__form__input-row home-loan__calc-prepay__form select']");
    private By listOfTenure=By.xpath("//ul[@id='os-tenure_Emi']//li");
    private By currInterestRate=By.xpath("//input[@id='rlpc']");
    private By paymentOption=By.xpath("//label[@class='radio__label']");
    private By chooseAmount=By.xpath("//input[@id='palpc']");
    private By calculateprepayment=By.xpath("//div[@class='hl-btn--btn btn-red btn-xlarge']");
    private By bankPartnerList=By.xpath("//ul[@id='bank_partner_list']//li");
    private By topBanktext=By.xpath("//h2[text()='Top Home Loan Bank Partners']");
    //Select Bank page from header
    private By homeLoanHeader=By.xpath("(//a[@class=\"mb-header__sub__tabs__link js-menu-link\"])[3]");
    private By selectBankList=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[2]/ul/li");
    //Check home loan offers section is displaying on the HL home page
    private By hlOffersSection=By.xpath("//div[@class='hl-ofr hl '] ");
    private By bankOffersCart= By.xpath("//div[contains(@class,'hl-ofr__offr__bank--itm swiper-slide')]");
    private By exploreOffersCTA =By.xpath("//div[@class='hl-ofr__offr__claim--cta']");
  //  private By exploreOffersCTA =By.xpath("//div[@class='hl-btn--btn btn-red btn-medium']");
    private By clickExploreOffer = By.xpath("//div[@class='hl-btn--btn btn-white btn-large']");
    private By claimedOfferPopup=By.xpath("//div[@class='hl-ofr__checkcredit__textblk']");
    private By claimedOfferPopupClose=By.xpath("//*[@id=\"offer_claimed\"]/div/span[1]");
    private By claimedOfferText=By.xpath("//div[@class='hl-btn--btn custom-green2 btn-medium']");
  //Rate change calculator
    private By clickRateChangeCal=By.xpath("//li[@id='rtChangeId']");
    private By rateChangeLoanAmount=By.xpath("//input[@id='larcc']");
    private By rateChangeTenure= By.xpath("//input[@id='ltrcc']");
    private By rateChangeROI= By.xpath("//input[@id='rrcc']");
    private By loanTakenOn = By.xpath("//input[@id='lsdrcc']");
    private By newRateOfInterest = By.xpath("//input[@id='nrrcc']");
    private By rateOfInterestChangeOn =By.xpath("//input[@id='nrdrcc']");
    private By clickoncompareCTA =By.xpath("(//input[@class='hl-btn--btn btn-red btn-xlarge'])[2]");
    private By saveAmountAfterCalculate = By.xpath("(//div[@class='home-loan__calc__preview__emi--amount'])[2]");
    private By scrollToResult=By.xpath("//*[@id=\"resultSectionDiv\"]/div");
  //Monthly Loan Repayment
    private By clickRepaymentCalculator=By.xpath("//li[@id='ammorId']");
    private By repaymentLoanAmount=By.xpath("//input[@id='lalac']");
    private By repaymentTenure = By.xpath("//input[@id='ltlac']");
    private By repaymentInterest=By.xpath("//input[@id='rlac']");
    private By repaymentInstallmentsPaid=By.xpath("//input[@id='iplac']");
    private By repaymentCalculateButton=By.xpath("(//input[@class='hl-btn--btn btn-red btn-xlarge'])[3]");
    private By calculatePrincipalpaid=By.xpath("//*[@id='ammortizationResultDiv']/div/div[1]/div[2]");
    private By calculatePrincipalOutstanding =By.xpath("//*[@id=\"ammortizationResultDiv\"]/div/div[2]/div[2]");
    private By calculateInterestPaid =By.xpath("//*[@id=\"ammortizationResultDiv\"]/div/div[3]/div[2]");
    private By calculateInterestOutstanding =By.xpath("//*[@id=\"ammortizationResultDiv\"]/div/div[4]/div[2]");
    private By calculateLastInstallment =By.xpath("//*[@id=\"ammortizationResultDiv\"]/div/div[5]/div[2]");
    private By calculateEMIResult =By.xpath("//*[@id=\"ammortizationResultDiv\"]/div/div[6]/div[2]");
  // Check header links
    private By applynowheaderlinks =By.xpath("//*[@id=\"homeloanDrop\"]/div/div[1]/ul/li");
    private By partnersheaderlinks=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[2]/ul/li");
    private By exploreheaderlinks=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[3]/ul/li");
    private By emiheaderlinks=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[4]/ul/li");
    private By InterestRatessheaderlinks=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[5]/ul/li");
   // ===== Calculator Tabs Section =====
    private By calculatorNavTabs = By.xpath("//ul[@id='hLoanNavSlider']//li");
    private By calculatorSectionScroll = By.xpath("(//h2[@class='home-loan__section--title--text1'])[3]");
 // ===== Matching Properties Section =====
    private By matchingPropertiesSection = By.xpath("//div[@class='home-loan__mp show']");
    private By matchingPropertiesTitle = By.xpath("//div[@class='home-loan__mp__head__lt']");
    private By matchingPropertyCards = By.xpath("//div[contains(@class,'advice-finance swiper-slide')]");
    private By matchingPropSwiperWrapper = By.id("matching-prop-swiper-card");
    private By seeAllPropertiesCTA = By.id("seeAllPropId");
    

    
    
    public void clickLoginButton() {
    	Actions actions = new Actions(driver);
    	TestUtil.scrollToElementJs(driver, login);
    	actions.click(driver.findElement(login)).perform();
    actions.click(driver.findElement(loginButton)).build().perform();
        
    	 }  
    public void agent() throws InterruptedException {
    	 wait.until(ExpectedConditions.elementToBeClickable(agent)).click();	
    }
    //Login Test
    	public void userLogin() throws InterruptedException {
    		 wait.until(ExpectedConditions.elementToBeClickable(agent)).click();
    		  driver.findElement(userid).sendKeys("8212211111@gmail.com");
    		  while (driver.findElement(capcharror).isDisplayed()) {
    	    		driver.findElement(capche).click();
    	    		Thread.sleep(10000);
    	    		driver.findElement(nextbutton).click();
    	    	}
    		  driver.findElement(password).sendKeys("times@123");
    		  driver.findElement(pagelogin).click();
    	}
    	public String verifyLogin(){
    	return	driver.findElement(userloggedin).getText();    			
    	}
    	public void packagepopup() {
    	driver.findElement(closepopup).click();
    }
    public void closebutton() {
    	 wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(crossbutton));
    	driver.findElement(crossbutton).click();
    }
    public void loanamount() {
    	Random random= new Random();
		int amount = 4234567 + random.nextInt(500000);
		driver.findElement(loanamount).sendKeys(String.valueOf(amount));
		System.out.println(amount);

    }
    public void city() throws InterruptedException {
    	driver.findElement(city).sendKeys("noid");
    	Thread.sleep(1000);
    	driver.findElement(citydropdown).click();
    }
    public void propfinalized() {
    	driver.findElement(propfinalized).click();
    }
    
    public void propfin() throws InterruptedException {
        Thread.sleep(2000);

        if (driver.findElement(profinY).isDisplayed()) {
            driver.findElement(profinY).click();
            System.out.println("Property Finalized YES selected");
        } 
        else if (driver.findElement(propfinN).isDisplayed()) {
            driver.findElement(propfinN).click();
            System.out.println("Property Finalized NO selected");
        } 
        else {
            System.out.println("Property Finalized option not visible");
        }
    }
    public void tokenamount() {
    	if (driver.findElement(tokenamountY).isDisplayed()) {
    		driver.findElement(tokenamountY).click();
    		System.out.println("Token amount paid YES");
    	}
    	else if(driver.findElement(tokenamountN).isDisplayed()) {
    		driver.findElement(tokenamountN).click();
    		System.out.println("Token amount paid NO");
    	}
    	else {
    		System.out.println("Token amount field is not displaying");
    	}	
    }
    
    public void checkOfferCTA() {
    	driver.findElement(clcikcheckoffersCTA).click();
    }

    public void fullname() throws InterruptedException {
    	Thread.sleep(2000);
    	if(driver.findElement(fullname).isDisplayed()) {
    		System.out.println(driver.findElement(fullname).getText());
    	}
    	else{
    		driver.findElement(fullname).sendKeys("test live");
    	}
    }
    public void loantype() {
    	if (driver.findElement(loantype).isSelected()) {
    		System.out.println(driver.findElement(loantype).getText());
    	}
    	else {
    		driver.findElement(loantype).click();
    	}
    }
    public void salaried() throws InterruptedException {
    	driver.findElement(salaried).click();
    }
    
    public void enterincome() {
        Random random = new Random();
        long amount = 50000 + random.nextLong(50000); // random value between 50000 and 99999
        driver.findElement(income).clear();
        driver.findElement(income).sendKeys(String.valueOf(amount));
      //  String enteredAmount = income.getAttribute("value");
   // send the random amount
        System.out.println("Amount entered in text field: " + amount);
    }
    public void nextpage() {
    	driver.findElement(nextpage).click();
    }
//HL Form page 2    
    public void dateselect(int index) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        By dateLocator = By.xpath("//input[@class='mb-hl__revamp-form__form__date--input']");
        // 1️⃣ Wait until elements are present in DOM
        List<WebElement> dateInputs = (List<WebElement>) driver.findElements(dateLocator);
        System.out.println("Date inputs found: " + dateInputs.size());
        if (index < 0 || index >= dateInputs.size()) {
            throw new RuntimeException(
                "Invalid index " + index + ", available elements: " + dateInputs.size()
            );
        }
        WebElement dateElement = dateInputs.get(index);
        // 2️⃣ Scroll into view
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", dateElement);
        // 3️⃣ Click using JavaScript (IMPORTANT)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", dateElement);
    }
    public void selecttimeSlot() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By timeSlotLocator = By.xpath("//input[@name='timeslot']");

        // Wait until timeslots are PRESENT in DOM (not visibility)
        List<WebElement> timeSlots = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(timeSlotLocator)
        );

        if (timeSlots.isEmpty()) {
            throw new NoSuchElementException("No time slots found");
        }

        // Pick a random timeslot
        Random rand = new Random();
        WebElement selectedSlot = timeSlots.get(rand.nextInt(timeSlots.size()));

        // Scroll and click using JS (radio buttons are often hidden)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", selectedSlot);
        js.executeScript("arguments[0].click();", selectedSlot);

        System.out.println("Selected timeslot: " + selectedSlot.getAttribute("value"));
    }

// Success Screen
    public void finalpage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          driver.findElement(finalpage).click();
    }
    
    public void loyaltyscreen() {
    	if(driver.findElement(loyaltyscreen).isDisplayed()) {
    		System.out.println("Loyalty screen is displaying");
    	}
    	else {
    		System.out.println("Loyalty screen is not displaying");
    	}
    }
   public void thankyoupage() {	
	   if(driver.findElement(thankyoupage).isDisplayed()) {
		   System.out.println("loyalty success screen displaying");
	   }
	   else{
		   System.out.println("Loyalty success screen is not displaying");
	   }
    }
   public String bankrefnumber() {
	   return driver.findElement(bankrefnumber).getText();
   }
//Compare offer page  
   public void compare() {

	    By compareLabel = By.xpath("//label[contains(@class,'compare__label')]");
	    By blockingDiv = By.cssSelector(".hloffrs__offrdtl");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // 1️⃣ Wait until blocking overlay disappears
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(blockingDiv));

	    // 2️⃣ Get all compare labels
	    List<WebElement> compareLabels = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(compareLabel)
	    );

	    if (!compareLabels.isEmpty()) {

	        WebElement firstCompare = compareLabels.get(0);

	        // 3️⃣ Scroll + click safely
	        ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].scrollIntoView({block:'center'});", firstCompare);

	        wait.until(ExpectedConditions.elementToBeClickable(firstCompare)).click();
	        System.out.println("Clicked first compare offer card");

	        wait.until(ExpectedConditions.elementToBeClickable(comparetwo)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(comparethree)).click();

	    } else {
	        System.out.println("No compare offers available");
	    }
	}

    public void compareCTA() {
    	driver.findElement(compareCTA).click();
    }
    public void claim() {
 // 1. Find all the buttons (you can change the selector)
    List<WebElement> options = driver.findElements(By.xpath("//div[@class='hloffrs__compareloan__claimbtn']"));

    if (!options.isEmpty()) {
        Random rand = new Random();
        int index = rand.nextInt(options.size());
        options.get(index).click();
        System.out.println("Clicked compare option #" + (index + 1));
    } else {
        System.out.println("No compare options found!");
    }

   // public void claim() {
    //	claim.click();
    }
    public void offersuccesspage() {
    	driver.findElement(offersuccesspage).getText();
    }
    public void refnumber() {
    	driver.findElement(hlrefnumber).getText();
    }
    
// All HL Home page calculator method
    
    public void scrollIntoview() {
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", emiClick);
//		//emiclick.click();
		TestUtil.scrollToElementIntoViewJs(driver, emiClick);
		//scrollUtils.scrollUntilVisible(emiClick);
	}
	
	public void emiloanamount(){
		Random random = new Random();
	    long randomNumber = 5000000 + random.nextInt(1000000); //range between (50lakh to 60lakh)
	    // Locate the input field and send the random number
	    driver.findElement(emiloanAmount).clear();
	    driver.findElement(emiloanAmount).sendKeys(String.valueOf(randomNumber));
		System.out.println(randomNumber);
	}
	public void tenureclick() throws InterruptedException {
		Thread.sleep(2000);
		if(driver.findElement(tenureClick).isDisplayed()) {
		driver.findElement(tenureClick).click(); 	 
		}
	}
	public void tenure() {
		driver.findElement(tenure).click();
	}
	public void interestrate() {
		Random ran=new Random();
		double ranNumber = 8.5 + ran.nextDouble() * 0.5; // 0.5 is the range (9.0 - 8.5)
		// Format to 2 decimal places (optional)
        DecimalFormat df = new DecimalFormat("0.00");
        String formattedValue = df.format(ranNumber);
		driver.findElement(interestRate).clear();
		driver.findElement(interestRate).sendKeys(formattedValue);
	}
	public String[] calculateemi() {
		driver.findElement(calculateEMI).click();
		System.out.println("You are Eligible for EMI Amount ₹ "+ driver.findElement(monthlyEmiAmount).getText());
		
		String emiAmount=driver.findElement(monthlyEmiAmount).getText();
		String principalValue=driver.findElement(principalAmount).getText();
		String interestRateValue=driver.findElement(interestAmount).getText();
		
		  return new String[]{emiAmount, principalValue, interestRateValue};
	}
	public String scrollerToCalculatorSection() throws InterruptedException {
		TestUtil.scrollToElementIntoViewJs(driver, scrollEligibility);
		String calculatorSectionText=driver.findElement(scrollEligibility).getText();
		return calculatorSectionText;
	}
		public void eligibilitycheck() {
		driver.findElement(eligibilityCheck).click();
	}
	public void monthlyincome() {
		Random random= new Random();
		int amount = 50000 + random.nextInt(30000);
		driver.findElement(monthlyIncome).clear();
		driver.findElement(monthlyIncome).sendKeys(String.valueOf(random));
		System.out.println(random);
	}
	public void tenureeligible() {
		driver.findElement(tenureEligible).click();
	}
	public void eligibletenure() {
		driver.findElement(eligibleTenure).click();
	}
	public void eligintrate() {
		Random ran=new Random();
		double ranNumber = 8.5 + ran.nextDouble() * 0.5; // 0.5 is the range (9.0 - 8.5)
		// Format to 2 decimal places (optional)
        DecimalFormat df = new DecimalFormat("0.00");
        String formatValue = df.format(ranNumber);
        driver.findElement(eligibleInterestRate).clear();
        driver.findElement(eligibleInterestRate).sendKeys(formatValue);
	}
	public String[] eligcalbox() {
		String eligCalculatorBox =(driver.findElement(eligibleCalcBox).getText());
		return new String[] {eligCalculatorBox};
	}
	public void balancetransfer() {
		driver.findElement(balanceTransfer).click();
	}
	public void loanvalue() {
		Random random= new Random();
		int amount = 6500000 + random.nextInt(500000);
		driver.findElement(loanValue).clear();
		driver.findElement(loanValue).sendKeys(String.valueOf(random));
		System.out.println(random);
	}
	public void intrate() {
		Random random= new Random();
		int amount = 8 + random.nextInt(2);
		driver.findElement(interestRateTransfer).clear();
		driver.findElement(interestRateTransfer).sendKeys(String.valueOf(amount));
		System.out.println("interestRateTransfer rate : "+amount);
	}
	public void installmentpaid() {
		driver.findElement(installmentPaid).clear();
		driver.findElement(installmentPaid).sendKeys("30");
	}
	public void clickoncompare() {
		driver.findElement(clickOnCompare).click();
	}
	public String[] saveInterest() {
		String saveInterestText=(driver.findElement(btSaveInterest).getText());
		return new String[] {saveInterestText};
	}
	public void prepayment() {
		driver.findElement(prepaymentCal).click();
	}
	public void prelanamount() {
		Random run=new Random();
		int number= 6500000 + run.nextInt(500000);
		driver.findElement(prelanamount).clear();
		driver.findElement(prelanamount).sendKeys(String.valueOf(number));
		System.out.println(number);		
	}
	public void InstallmentPaidValue() {
		Random run=new Random();
		int number=25 + run.nextInt(40);
		driver.findElement(prepaymentInstallmentPaid).clear();
		driver.findElement(prepaymentInstallmentPaid).sendKeys(String.valueOf(number));
		System.out.println(number);
	}
	public void outstandingTenure(int i) {
	    driver.findElement(outstangTenure).click();
	    List<WebElement> list = driver.findElements(listOfTenure);

	    if (i >= 0 && i < list.size()) {
	        list.get(i).click();
	    } else {
	        throw new IndexOutOfBoundsException("Invalid tenure index: " + i);
	    }
	}
	public void currentInterestrate() {
		driver.findElement(currInterestRate).clear();
		driver.findElement(currInterestRate).sendKeys("	7.1");
	}
	public void choosePaymentOption(String expectedValue) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    List<WebElement> options = wait.until(
	            ExpectedConditions.visibilityOfAllElementsLocatedBy(paymentOption));

	    for (WebElement option : options) {

	        String actualValue = option.getAttribute("value");

	        // Null safety check
	        if (actualValue != null &&
	                actualValue.equalsIgnoreCase(expectedValue)) {

	            if (!option.isSelected()) {

	                try {
	                    option.click();

	                } catch (ElementClickInterceptedException e) {

	                    ((JavascriptExecutor) driver)
	                            .executeScript("arguments[0].click();", option);
	                }
	            }

	            break;
	        }
	    }
	}
	public void chooseYourAmount() {
		Random run=new Random();
		int number= 100000 + run.nextInt(500000);
		driver.findElement(chooseAmount).clear();
		driver.findElement(chooseAmount).sendKeys(String.valueOf(number));
		System.out.println(number);		
	}
	public void prepaymentcalculateclick() {
		driver.findElement(calculateprepayment).click();
	}
	public String topBnakPartnerList(int i) throws InterruptedException {
		TestUtil.scrollToElementIntoViewJs(driver, topBanktext);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
	    List<WebElement> list = driver.findElements(bankPartnerList);
	         System.out.println("==========================================================="+list.size());
	  	    if (i >= 0 && i < list.size()) {
	        list.get(i).click();
			String currentPageURL=driver.getCurrentUrl();
			return currentPageURL;

	    } else {
	        throw new IndexOutOfBoundsException("No Top Bank Partner list displaying: " + i);
	    }
	}
	
	public void selectBankFromHeader(int i) {
		TestUtil.mouseHover(driver, homeLoanHeader);
		driver.findElement(homeLoanHeader).click();
		List<WebElement> list=driver.findElements(selectBankList);
		System.out.println("Bank list" + selectBankList);
		if (i>=0 && i<list.size()) {
			list.get(i).click();
		}
			else {
				throw new IndexOutOfBoundsException("Bank not clickable from header"+i);
			}
		}
	
	public int homeLoanOffers() {
	    TestUtil.scrollToElementIntoViewJs(driver, hlOffersSection);

	    List<WebElement> list = driver.findElements(hlOffersSection);
	    System.out.println("Home Loan Offers Section is displaying");

	    if (!list.isEmpty() && list.size() > 0) {
	        TestUtil.scrollToElementIntoViewJs(driver,hlOffersSection);

	        List<WebElement> listOffer = driver.findElements(bankOffersCart);
	        int count = listOffer.size();
	        return count;
	    }

	    return 0;
	}
	
	public String exploreMoreOfferCTA() throws InterruptedException {
	    
	    // Save parent window handle BEFORE clicking
	    String parentWindow = driver.getWindowHandle();
	    
	    // Click the Explore More CTA (opens new tab)
	    driver.findElement(exploreOffersCTA).click();
	    
	    // Wait for new tab to open
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	    
	    // Switch to child tab using your TabSwitch util
	    TabSwitch.tabswitchchild();
	    
	    // Get URL from new tab
	    String newTabUrl = driver.getCurrentUrl();
	    System.out.println("New tab URL: " + newTabUrl);
	    
	    // Close new tab
	    driver.close();
	    
	    // Switch back to parent directly (avoid tabswitch() — it calls getWindowHandle() on closed window)
	    driver.switchTo().window(parentWindow);
	    
	    return newTabUrl;
	}
	
	/*public void clickMoreOffer(int i) {
		TestUtil.scrollToElementIntoViewJs(driver, hlOffersSection);
		List<WebElement> offerlist=driver.findElements(exploreOffersCTA);
		if (offerlist.size() > i) {
	        String result = offerlist.get(i).getText();
	        System.out.println(result);
	        offerlist.get(i).click();
	        driver.findElement(claimedOfferPopup).getText();
	        driver.findElement(claimedOfferPopupClose).click();
		//String result=offerlist.get(i).getText();
		//System.out.println(result);
		//offerlist.get(i).click();
		List<WebElement> offerlistAfterClick=driver.findElements(claimedOfferText);
		String result1=offerlist.get(i).getText();
		System.out.println(result1);
		
	}
	
	 else {
	        System.out.println("Offer list size: " + offerlist.size());
	        throw new RuntimeException("Offer index not available");
	    }
}*/
	public String clickMoreOffer(int i) throws InterruptedException {
		TestUtil.scrollToElementIntoViewJs(driver, hlOffersSection);
		List<WebElement> offerlist = driver.findElements(exploreOffersCTA);
		System.out.println("Offer list size: " + offerlist.size());

		if (offerlist.size() > i) {

		    // Get the text of the CTA before clicking (e.g., "Explore")
		    String beforeClickText = offerlist.get(i).getText().trim();
		   
		    System.out.println("Before click (CTA text):" + beforeClickText);
		    
		    if (beforeClickText.equalsIgnoreCase("Offer Claimed")) {
		    	String offerClaimed=driver.findElement(claimedOfferText).getText();
		    	return offerClaimed;
		    	// assertion
		    }
		    
		   if (beforeClickText.equalsIgnoreCase("Explore Offers")) {
		    
		    offerlist.get(i).click();
		    // Wait briefly for DOM to update after click
		    Thread.sleep(1000); // Replace with explicit wait if possible

		    // Check if a popup appeared after clicking
		    List<WebElement> popup = driver.findElements(claimedOfferPopup);

		    if (popup.size() > 0) {
		        String popupText = popup.get(0).getText();
		        System.out.println("Popup text: " + popupText);
		        driver.findElement(claimedOfferPopupClose).click();
		        // Return offer list text + popup CTA name
		        return beforeClickText + " | " + popupText;
		    }

		    // Re-fetch the element after click to avoid StaleElementReferenceException
		    List<WebElement> claimedList = driver.findElements(claimedOfferText);

		    if (claimedList.size() > i) {
		        // Get updated CTA text (e.g., "Offer Claimed")
		        String afterClickText = claimedList.get(i).getText();
		        System.out.println("After click (CTA text): " + afterClickText);

		        // Return: list item text + updated CTA name
		        return beforeClickText + " | " + afterClickText;
		    }
		}

		return "NO_OFFER";
}
		return null;
	}
	
	public String topHomeLoanPartnerText() {
		TestUtil.scrollToElementIntoViewJs(driver, topBankPartnerText);
		String bankText = driver.findElement(topBankPartnerText).getText();
		return bankText;
	}
	
	public String balanceHeaderTransferLink(int i) {
		TestUtil.mouseHover(driver, headerHomeLoan);
		driver.findElement(headerHomeLoan).click();
		List<WebElement> applynowlist=driver.findElements(btHeaderLink);
		System.out.println("Apply now from header" +btHeaderLink );
		if(i>0 && i<applynowlist.size());
		applynowlist.get(i).click();
		return driver.getCurrentUrl();	
	}
	
	public void rateChangeCalculator() {
		TestUtil.scrollToElementIntoViewJs(driver, scrollEligibility);
		driver.findElement(clickRateChangeCal).click();
		//driver.findElement(rateChangeLoanAmount).clear();
		//driver.findElement(rateChangeLoanAmount).sendKeys("1223455");
		driver.findElement(rateChangeTenure).sendKeys("5");
		driver.findElement(rateChangeROI).clear();
		driver.findElement(rateChangeROI).sendKeys("7.9");
		driver.findElement(loanTakenOn).clear();
		driver.findElement(loanTakenOn).sendKeys("11-01-2026");
		driver.findElement(newRateOfInterest).sendKeys("7.2");
		driver.findElement(rateOfInterestChangeOn).sendKeys("7.1");
		driver.findElement(clickoncompareCTA).click();
		TestUtil.scrollToElementIntoViewJs(driver, scrollToResult);
		String result=driver.findElement(saveAmountAfterCalculate).getText();
		System.out.println("In rate change you will save rs " + result);
	}
	
	public void monthlyLoanRepayment() throws InterruptedException {
		TestUtil.scrollToElementIntoViewJs(driver, scrollEligibility);
		driver.findElement(clickRepaymentCalculator).click();
		driver.findElement(repaymentLoanAmount).clear();
		driver.findElement(repaymentLoanAmount).sendKeys("3423455");
		driver.findElement(repaymentTenure).clear();
		driver.findElement(repaymentTenure).sendKeys("5");
		driver.findElement(repaymentInterest).clear();
		driver.findElement(repaymentInterest).sendKeys("8");
		driver.findElement(repaymentInstallmentsPaid).clear();
		driver.findElement(repaymentInstallmentsPaid).sendKeys("20");
		wait.until(ExpectedConditions.elementToBeClickable(repaymentCalculateButton)).click();

	    // wait for results after DOM refresh
	    /*String principalpaid = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(calculatePrincipalpaid))
	            .getText();

	    System.out.println("principal paid amount in result " + principalpaid);*/
		driver.findElement(repaymentCalculateButton).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(calculatePrincipalpaid));
		String principalpaid =driver.findElement(calculatePrincipalpaid).getText();
		System.out.println("principal paid amount in result" +principalpaid);
		String principaloutstanding =driver.findElement(calculatePrincipalOutstanding).getText();
		System.out.println("principal outstanding amount in result" +principaloutstanding);
		String calculateInterestPaidresult =driver.findElement(calculateInterestPaid).getText();
		System.out.println("calculate Interest Paid amount in result" +calculateInterestPaidresult);
		String calculateInterestOutstandingresult =driver.findElement(calculateInterestOutstanding).getText();
		System.out.println("calculate Interest Outstanding amount in result" +calculateInterestOutstandingresult);
		String calculateLastInstallmentresult =driver.findElement(calculateLastInstallment).getText();
		System.out.println("calculate Last Installment amount in result" +calculateLastInstallmentresult);
		String calculateEMIResultresult =driver.findElement(calculateEMIResult).getText();
		System.out.println("calculate EMI Result amount in result" +calculateEMIResultresult);			
	}
	public String checkApplynowLinkFromHeader(int i) {
		TestUtil.mouseHover(driver, headerHomeLoan);
		driver.findElement(headerHomeLoan).click();
		List<WebElement> applynowlist=driver.findElements(applynowheaderlinks);
		System.out.println("Apply now from header" +applynowheaderlinks );
		if(i>0 && i<applynowlist.size());
		applynowlist.get(i).click();
		return driver.getCurrentUrl();	
	}
	public String checkPartnersLinkFromHeader(int i) {
		TestUtil.mouseHover(driver, headerHomeLoan);
		driver.findElement(headerHomeLoan).click();
		List<WebElement> partnerslist=driver.findElements(partnersheaderlinks);
		System.out.println("Apply now from header" +partnersheaderlinks );
		if(i>0 && i<partnerslist.size());
		partnerslist.get(i).click();
		return driver.getCurrentUrl();	
	}
	public String checkExploreLinkFromHeader(int i) throws InterruptedException {
		TestUtil.mouseHover(driver, headerHomeLoan);
		driver.findElement(headerHomeLoan).click();
		List<WebElement> explorelist=driver.findElements(exploreheaderlinks);
		System.out.println("Apply now from header" +applynowheaderlinks );
		if(i>0 && i<explorelist.size());
		explorelist.get(i).click();
	
	// Use your existing util — switches to child tab and STAYS there
    TabSwitch.tabswitchchild();

    System.out.println("Stayed on new tab URL: " + driver.getCurrentUrl());	
		return driver.getCurrentUrl();	
	}
	public String cheEMILinkFromHeader(int i) {
		TestUtil.mouseHover(driver, headerHomeLoan);
		driver.findElement(headerHomeLoan).click();
		List<WebElement> emilist=driver.findElements(emiheaderlinks);
		System.out.println("Apply now from header" +emiheaderlinks );
		if(i>0 && i<emilist.size());
		emilist.get(i).click();
		return driver.getCurrentUrl();	
	}
	public String checkInterestRateLinkFromHeader(int i) {
		TestUtil.mouseHover(driver, headerHomeLoan);
		driver.findElement(headerHomeLoan).click();
		List<WebElement> interestratelist=driver.findElements(InterestRatessheaderlinks);
		System.out.println("Apply now from header" +InterestRatessheaderlinks );
		if(i>0 && i<interestratelist.size());
		interestratelist.get(i).click();
		return driver.getCurrentUrl();	
	}
	public List<String> getAllCalculatorTabNames() {
	    TestUtil.scrollToElementIntoViewJs(driver, calculatorSectionScroll);
	    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calculatorNavTabs));
	    List<WebElement> tabs = driver.findElements(calculatorNavTabs);
	    List<String> tabNames = new ArrayList<>();
	    for (WebElement tab : tabs) {
	        String tabText = tab.getText().trim();
	        if (!tabText.isEmpty()) {
	            tabNames.add(tabText);
	            System.out.println("Tab Found: " + tabText);
	        }
	    }
	    System.out.println("Total Tabs: " + tabNames.size());
	    return tabNames;
	}

	/**
	 * IMAGE 1: Verify "Matching Properties in" text is displaying
	 */
	public String getMatchingPropertiesTitle() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(matchingPropertiesSection));
	    TestUtil.scrollToElementIntoViewJs(driver, matchingPropertiesSection);
	    String titleText = driver.findElement(matchingPropertiesTitle).getText().trim();
	    System.out.println("Matching Properties Title: " + titleText);
	    return titleText;
	}

	/**
	 * IMAGE 2: Get count of all visible property cards in the swiper
	 */
	public int getMatchingPropertyCardsCount() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(matchingPropSwiperWrapper));
	    List<WebElement> cards = driver.findElements(matchingPropertyCards);
	    System.out.println("Total matching property cards found: " + cards.size());
	    return cards.size();
	}

	/**
	 * IMAGE 2: Click on any one property card randomly
	 */
	public String clickOnMatchingPropertyCard() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(matchingPropSwiperWrapper));
	    List<WebElement> cards = driver.findElements(matchingPropertyCards);

	    if (cards.isEmpty()) {
	        System.out.println("No matching property cards found");
	        return null;
	    }

	    // Save parent window before click (card may open new tab)
	    String parentWindow = driver.getWindowHandle();

	    Random rand = new Random();
	    int index = rand.nextInt(cards.size());
	    WebElement selectedCard = cards.get(index);

	    System.out.println("Clicking property card at index: " + index);
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", selectedCard
	    );

	    wait.until(ExpectedConditions.elementToBeClickable(selectedCard)).click();

	    // Handle new tab if opened
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    try {
	        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	        TabSwitch.tabswitchchild();
	        String newUrl = driver.getCurrentUrl();
	        System.out.println("Property card opened URL: " + newUrl);
	        driver.close();
	        driver.switchTo().window(parentWindow);
	        return newUrl;
	    } catch (Exception e) {
	        // No new tab opened — stayed on same page
	        String currentUrl = driver.getCurrentUrl();
	        System.out.println("Stayed on same page: " + currentUrl);
	        return currentUrl;
	    }
	}
	
	 // Click "See all Properties" and verify URL opens in new tab
	public String clickSeeAllPropertiesAndGetUrl() {
	    TestUtil.scrollToElementIntoViewJs(driver, seeAllPropertiesCTA);
	    
	    wait.until(ExpectedConditions.visibilityOfElementLocated(seeAllPropertiesCTA));
	    wait.until(ExpectedConditions.elementToBeClickable(seeAllPropertiesCTA));
	    
	    // Save parent window before click
	    String parentWindow = driver.getWindowHandle();
	    System.out.println("Parent window: " + parentWindow);
	    
	    // Click See all Properties
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", driver.findElement(seeAllPropertiesCTA)
	    );
	    
	    // Wait for new tab to open
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	    
	    // Switch to new tab
	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(parentWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	    
	    // Wait for page to load and get URL
	    wait.until(ExpectedConditions.not(
	        ExpectedConditions.urlToBe("about:blank")
	    ));
	    
	    String newTabUrl = driver.getCurrentUrl();
	    System.out.println("See All Properties opened URL: " + newTabUrl);
	    
	    // Close new tab and switch back
	    driver.close();
	    driver.switchTo().window(parentWindow);
	    
	    return newTabUrl;
	}
}

