package pages;

import java.time.Duration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.TestBase;
import utils.ContactFetchOTPNew;
import utils.DBQueryUtils;
import utils.ScrollUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class ContactPage extends TestBase {

	private WebDriver driver;
	private String environment;
	private ScrollUtils scrollUtils;

	
	public ContactPage(WebDriver driver, String environment) {
        this.driver = driver;
        this.environment = environment;
        this.scrollUtils = new ScrollUtils(driver, 20);
    }
	
	
	private By contactCTARed = By.xpath("//*[@class='mb-srp__action--btn medium btn-red']");
	private By getPhoneNoCTA = By.xpath("//span[@class='mb-srp__action--btn medium btn-white btn-black wi-whatsapp']");
	private By nameField = By.id("userName");
	private By mailFiled = By.id("userEmail");
	private By phonenum = By.id("userMobile");
	private By getContactDetailsButton = By.xpath("//button[normalize-space()='Get Contact Details']");
	private By continueButton = By.xpath("//button[normalize-space()='Continue'] | //button[@type='submit']");
	
	private By AssitantAIPopup=By.xpath("//*[@class='persrm__cta persrm__cta--solid']");
	private By buyerTagingQuestionSkip=By.xpath("//*[@class='cont_sec_ak']");
	private By broadcastNo=By.xpath("//*[@class='bro_sec_cfws']");
	private By buyerTaggingSkip=By.xpath("//*[@class='c-buyer-tagging__btn-skip']");


	
	
	
	private By topMatchesBack = By.xpath("//a[@class='top-matches__back']");
	private By srpCardList = By.xpath("//div[@class='mb-srp__card']");
	private By propertyPhoto = By.xpath("(//div[contains(@class,'mb-srp__card__photo')])[3]"); // SRP card
	private By magichomePhotos = By
			.xpath("//body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[1]/img[1]"); // pdp card
	
	private By magichomePhoto = By.xpath("//div[@class='pdp__imageGallery pdp__section false']");
	private By magichomeGetPhoneNo = By.xpath("(//span[contains(text(),'View Phone No.')])[2]");
	//private By magichomeSRPCTA = By.xpath("(//span[contains(text(),'Contact Seller')])[1]");
	//private By magichomeSRPCTA = By.xpath("private By magichomeSRPCTA = By.xpath(\"(//span[contains(text(),'Contact Seller')])[1]\");");
	private By magichomeSRPCTA = By.xpath("(//span[contains(text(),'Contact Seller')])[1]");
	private By LDPGetPhoneNoRHS = By.xpath("//button[normalize-space()='Get Phone No.']");
	private By LDPGetPhoneNo = By.xpath("//a[normalize-space()='Get Phone No.']");
	private By LDPGenericCTAOwner = By.xpath("//a[contains(@class,'mb-ldp__action--btn')][2]");

	private By phototGalleryContactAgent= By.xpath("//button[contains(@class,'clientAgent')]");

	private By LDPContactOwner = By.xpath("//div[contains(@class,'mb-ldp__dtls')]//a[contains(@class,'mb-ldp__action--btn large btn-red')][normalize-space()='Contact Owner']");
	private By LDPContactAgent = By.xpath("//div[contains(@class,'mb-ldp__dtls')]//a[contains(@class,'mb-ldp__action--btn large btn-red')][normalize-space()='Contact Agent']");


	private By getSrpCardById(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']");
	}
	

	private By getPhoneNoCtaDynamic(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']//span[normalize-space()='Get Phone No.']");
	}
	
	private By checkAvailabilty(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']//span[contains(text(),'Check Availability')]");
	}
	
	private By contactCTARedDynamic(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']//span[@class='mb-srp__action--btn medium btn-red']");
	}

	

	public void contactRedCTAclick() throws Exception {

		Thread.sleep(1000);
		driver.findElement(contactCTARed).click();

	}

	public void contactCTARedDynamicClick(String cardID) throws Exception {

		Thread.sleep(1000);
		TestUtil.scrollToElement(driver, contactCTARedDynamic(cardID));
		driver.findElement(contactCTARedDynamic(cardID)).click();

	}

	public void getPhoneNoCTAclick() throws Exception {

		Thread.sleep(1000);
		driver.findElement(getPhoneNoCTA).click();

	}

	public void fetchandSubmitOTP(String mobile) throws InterruptedException {
		   
		Thread.sleep(3000);
		String otp;
		//String otp = ContactFetchOTPNew.getOtp(mobile);
		
		switch (environment.toLowerCase()) {
        case "stg":
            otp = ContactFetchOTPNew.getOtp(mobile);
            break;
        case "prod":
            otp = DBQueryUtils.getOTPByMobile(mobile);
            break;
        default:
            throw new RuntimeException("Unknown environment: " + environment);
    }
		if (otp == null) {
	        throw new RuntimeException("OTP could not be fetched for mobile: " + mobile);
	    }

		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='otp']")).sendKeys(otp);
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[normalize-space()='Verify']")).click();
		Thread.sleep(10000);
		
		if (!driver.findElements(AssitantAIPopup).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, AssitantAIPopup, 5);
			driver.findElement(AssitantAIPopup).click();
		}
		Thread.sleep(1000);
		
		
		if (!driver.findElements(buyerTagingQuestionSkip).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, buyerTagingQuestionSkip, 5);
			driver.findElement(buyerTagingQuestionSkip).click();
		}
		Thread.sleep(1000);
		
		
		if (!driver.findElements(broadcastNo).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, broadcastNo, 5);
			driver.findElement(broadcastNo).click();
		}
		Thread.sleep(1000);
		
		
		if (!driver.findElements(buyerTaggingSkip).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, buyerTaggingSkip, 5);
			driver.findElement(buyerTaggingSkip).click();
		}

		Thread.sleep(2000);
		

	}

	public void openSrpCard(String cardId) throws InterruptedException {

		TestUtil.scrollToElement(driver, getSrpCardById(cardId));
		driver.findElement(getSrpCardById(cardId)).click();
		Thread.sleep(2000);

	}
	
	public void openSrpCardMobile(String cardId) throws InterruptedException {

		TestUtil.scrollToElement(driver, getSrpCardById(cardId));
		driver.findElement(getSrpCardById(cardId)).click();
		Thread.sleep(2000);

	}

	public void srpCardGetPhoneNoDynamicClick(String cardId) throws InterruptedException {
		
		TestUtil.waitForPageToLoad(driver);
		scrollUtils.scrollUntilVisible(getPhoneNoCtaDynamic(cardId));
		driver.findElement(getPhoneNoCtaDynamic(cardId)).click();

	}
	
	
public void checkAvailabilityDynamicClick(String cardId) throws InterruptedException {
		
		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElement(driver, checkAvailabilty(cardId));
		driver.findElement(checkAvailabilty(cardId)).click();

	}

	public void topMatchesBack() throws InterruptedException {
		Thread.sleep(2000);
	    for (int i = 1; i <= 3; i++) {
	        try {
	            if (driver.findElement(topMatchesBack).isDisplayed()) {
	                driver.findElement(topMatchesBack).click();
	                break; // exit if clicked
	            }
	        } catch (Exception e) {
	            System.out.println("top matches not available");
	        }

	        try {
	            Thread.sleep(2000); // 2 seconds interval
	        } catch (InterruptedException ie) {
	            Thread.currentThread().interrupt();
	        }
	    }
	}

	public void extractSrpCards() {

		for (WebElement card : driver.findElements(By.cssSelector("div.mb-srp__list"))) {
			String cardId = card.getAttribute("id");
			String title = card.findElement(By.cssSelector("h2.mb-srp__card--title")).getText();

			// Get price text and remove newlines/extra spaces
			String price = card.findElement(By.cssSelector(".mb-srp__card__price--amount")).getText().replaceAll("\\s+",
					""); // removes extra spaces and newlines

			/*
			 * System.out.println("Card ID : " + cardId); System.out.println("Title   : " +
			 * title); System.out.println("Price   : " + price);
			 * System.out.println("-----------------------------");
			 */
		}

	}

	/*
	 * Pass -1 if you don't want any specific card.
	 * 
	 * @return the card ID at the given index, or null if index is out of bounds.
	 */
	public String extractSrpCards(int cardIndex) throws InterruptedException {
		Thread.sleep(2000);
		List<WebElement> cards = driver.findElements(By.cssSelector("div.mb-srp__list"));
		String selectedCardId = null;

		for (int i = 0; i < cards.size(); i++) {
			WebElement card = cards.get(i);
			String cardId = card.getAttribute("id");

			String title = "";
			String price = "";

			try {
				title = card.findElement(By.cssSelector("h2.mb-srp__card--title")).getText();
			} catch (Exception e) {
				title = "N/A";
			}

			try {
				price = card.findElement(By.cssSelector(".mb-srp__card__price--amount")).getText().replaceAll("\\s+", " ").trim();
			} catch (Exception e) {
				price = "N/A";
			}

			/*
			 * System.out.println("Card ID : " + cardId); System.out.println("Title   : " +
			 * title); System.out.println("Price   : " + price);
			 * System.out.println("-----------------------------");
			 */
			// If this is the cardIndex, store its ID
			if (i == cardIndex) {
				selectedCardId = cardId;
			}
		}

		if (cardIndex >= cards.size()) {
			System.out.println("Card index " + cardIndex + " is out of bounds!");
		}

		return selectedCardId;
	}

	// Helper to extract text safely using XPath
	private String getText(WebElement parent, String xpath) {
		try {
			return parent.findElement(By.xpath(xpath)).getText().trim();
		} catch (Exception e) {
			return "";
		}
	}

	public void getSrpCard() throws InterruptedException {

		List<WebElement> cards = driver.findElements(srpCardList);

		List<Map<String, String>> properties = new ArrayList<>();

		for (WebElement card : cards) {
			Map<String, String> map = new HashMap<>();

			map.put("title", getTextIfExists(card, By.cssSelector("h2.mb-srp__card--title")));
			map.put("owner", getTextIfExists(card, By.cssSelector("div.mb-srp__card__ads--name")));
			map.put("carpetArea", getTextIfExists(card,
					By.cssSelector("div[data-summary='carpet-area'] .mb-srp__card__summary--value")));
			map.put("status",
					getTextIfExists(card, By.cssSelector("div[data-summary='status'] .mb-srp__card__summary--value")));
			map.put("transaction", getTextIfExists(card,
					By.cssSelector("div[data-summary='transaction'] .mb-srp__card__summary--value")));
			map.put("furnishing", getTextIfExists(card,
					By.cssSelector("div[data-summary='furnishing'] .mb-srp__card__summary--value")));
			map.put("bathrooms", getTextIfExists(card,
					By.cssSelector("div[data-summary='bathroom'] .mb-srp__card__summary--value")));
			map.put("balconies",
					getTextIfExists(card, By.cssSelector("div[data-summary='balcony'] .mb-srp__card__summary--value")));
			map.put("description", getTextIfExists(card, By.cssSelector("div.mb-srp__card--desc--text p")));

			try {
				WebElement actionDiv = card.findElement(By.xpath(".//div[contains(@id,'propertiesAction')]"));
				String fullActionId = actionDiv.getAttribute("id");
				String numericId = fullActionId.replaceAll("\\D+", "");
				map.put("propertiesActionId", numericId);
			} catch (Exception e) {
				map.put("propertiesActionId", "");
			}

			properties.add(map);
		}

		for (Map<String, String> p : properties) {
			System.out.println(p);
			System.out.println("-------------------------------------------------------");
		}
	}

	// Helper method to safely get text from a WebElement
	private String getTextIfExists(WebElement parent, By locator) {
		try {
			return parent.findElement(locator).getText();
		} catch (Exception e) {
			return ""; // or "N/A"
		}
	}

	public void contactpopup(String userName, String mobile, String email, String userType) throws Exception {
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// Wait until the modal appears
		WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
		name.sendKeys(userName);

		driver.findElement(mailFiled).sendKeys(email);
		action.sendKeys(Keys.ENTER).perform();
		Thread.sleep(1000);
		// driver.findElement(continueButton).click();

		driver.findElement(phonenum).sendKeys(mobile);

		Thread.sleep(1000);

		if (userType.equalsIgnoreCase("owner") || userType.equalsIgnoreCase("buyer")
				|| userType.equalsIgnoreCase("individual")) {
			driver.findElement(continueButton).click();
		}

		else if (userType.equalsIgnoreCase("agent") || userType.equalsIgnoreCase("builder")) {
			driver.findElement(getContactDetailsButton).click();
		}

		/*
		 * //OTP has been generated
		 * 
		 * String otp = ContactFetchOTPNew.getOtp(mobile); Thread.sleep(500);
		 * driver.findElement(By.xpath("//input[@name='otp']")).sendKeys(otp); //
		 * driver.findElement(By.xpath("//button[normalize-space()='Verify']")).click();
		 */

	}
	
	public void photogalleryClickLDP() throws InterruptedException {

		boolean photoClicked = false;

		List<WebElement> firstImg = driver
				.findElements(By.xpath("//div[@class='mb-ldp__dtls__photo__fig posRel']//img"));

		if (!firstImg.isEmpty()) {
			firstImg.get(0).click();
			photoClicked = true;
		}

		if (!photoClicked) {
			List<WebElement> singlePhoto = driver
					.findElements(By.xpath("//div[@class='mb-ldp__dtls__photo__fig photo-single posRel']"));

			if (!singlePhoto.isEmpty() && singlePhoto.get(0).isDisplayed()) {
				singlePhoto.get(0).click();
				photoClicked = true;
			}
		}

		if (!photoClicked) {
			List<WebElement> fallback = driver
					.findElements(By.xpath("(//div[@class='mb-ldp__dtls__photo__fig posRel'])[1]"));

			if (!fallback.isEmpty()) {
				fallback.get(0).click();
				photoClicked = true;
			}
		}

		if (!photoClicked) {
			throw new RuntimeException("Photo gallery click failed – no elements found");
		}

		Thread.sleep(2000);

		boolean contactClicked = false;
		
		List<WebElement> contactBtn = driver
				.findElements(By.xpath("//div[@class='topBarMain']//button[contains(text(),'Contact')]"));

		if (!contactBtn.isEmpty()) {
			contactBtn.get(0).click();
			contactClicked = true;
		}
		if (!contactClicked) {
			//List<WebElement> signUpAlt = driver.findElements(By.xpath("//a[contains(text(),'Sign Up')]"));
		
			List<WebElement> signUpAlt = driver.findElements(By.xpath("//*[@class=\"glry-pop__cta\"]"));
			if (!signUpAlt.isEmpty()) {
				signUpAlt.get(0).click();
				contactClicked = true;
			}
		}
		

		if (!contactClicked) {
			throw new RuntimeException("Contact button click failed – no elements found");
		}

		Thread.sleep(1000);
	}




	public void photogalleryClickSRP() throws Exception {
		Thread.sleep(1000);
		//WaitUtils.waitForElementClickable(driver, propertyPhoto, 10);

		scrollUtils.scrollUntilVisible(propertyPhoto);
		driver.findElement(propertyPhoto).click();

	}

	// Verify Property Photo Gallery Opening
	public void openPhotoGallery() throws Exception {

		Thread.sleep(1000);
		driver.findElement(phototGalleryContactAgent).click();
		Thread.sleep(1000);
	}

	public void photogalleryClickPDPNew() throws Exception {

		Thread.sleep(1000);
		WaitUtils.waitForElementClickable(driver, magichomePhoto, 10);

		driver.findElement(magichomePhoto).click();
		TestUtil.waitForPageToLoad(driver);
		driver.findElement(By.xpath("//a[normalize-space()='Sign Up Now']")).click();

	}

	public void photogalleryClickPDP() throws Exception {

		Thread.sleep(1000);
		WaitUtils.waitForElementClickable(driver, magichomePhoto, 10);

		driver.findElement(magichomePhoto).click();
		TabSwitch.tabswitchchild();

		Thread.sleep(1000);
		driver.navigate().refresh();
		int maxRetries = 3;
		int attempt = 0;
		boolean success = false;

		while (attempt < maxRetries && !success) {
			try {
				driver.findElement(By.xpath(
						"//body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[1]/img[1]"))
						.click();

				success = true;

			} catch (Exception e) {
				attempt++;
				logger.warn("Search attempt " + attempt + " failed: " + e.getMessage());

				if (attempt < maxRetries) {
					logger.info("Retrying search (attempt " + (attempt + 1) + ")");
					Thread.sleep(3000); // give DOM time to reset
				} else {
					logger.error("All " + maxRetries + " attempts failed for search()");
					throw e; // rethrow after all retries fail
				}
			}
		}

		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Sign Up Now']")).click();

	}

	public void magicHomeSRPCTAClick() throws Exception {
		Thread.sleep(2000);
		driver.findElement(magichomeSRPCTA).click();

	}

	public void magicHomeViewPhoneNoClick() throws Exception {
		Thread.sleep(1000);
		TestUtil.scrollToElement(driver, magichomeGetPhoneNo);
		driver.findElement(magichomeGetPhoneNo).click();

	}

	public void magicHomeSRPCTAOneClick() throws Exception {
		Thread.sleep(3000);
		TestUtil.scrollToElement(driver, magichomeSRPCTA);
		driver.findElement(magichomeSRPCTA).click();

	}

	public void magicHomeSRPCardClick() throws Exception {
		Thread.sleep(3000);
		driver.findElement(
				By.xpath("//body[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[5]/div[1]/div[1]/div[1]/div[2]/div[2]"))
				.click();

	}
	public String extractAndOpenMagicHomesCard(int cardIndex) throws InterruptedException {

	    Thread.sleep(2000); // wait for cards to load

	    List<WebElement> cards = driver.findElements(By.cssSelector("div.projdis__prjcard"));

	    if (cardIndex < 0 || cardIndex >= cards.size()) {
	        System.out.println("Card index " + cardIndex + " is out of bounds!");
	        return null;
	    }

	    String selectedCardUrl = null;

	    for (int i = 0; i < cards.size(); i++) {
	        WebElement card = cards.get(i);

	        String name = "N/A";
	        String price = "N/A";
	        String url = null;

	        try {
	            WebElement nameEl = card.findElement(By.cssSelector("a.mghome__prjblk__prjname"));
	            name = nameEl.getText().trim();
	            url = nameEl.getAttribute("href");
	        } catch (Exception ignored) {}

	        try {
	            price = card.findElement(By.cssSelector("div.mghome__prjblk__price")).getText().trim();
	        } catch (Exception ignored) {}

			/*
			 * System.out.println("Name  : " + name); System.out.println("Price : " +
			 * price); System.out.println("URL   : " + url);
			 * System.out.println("-----------------------------");
			 */

	        // Select card based on index
	        if (i == cardIndex) {
	            selectedCardUrl = url;

	            if (url != null) {
	                WebElement clickableLink = card.findElement(By.cssSelector("a.mghome__prjblk__prjname"));

	                // Scroll into view to avoid ElementClickInterceptedException
	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickableLink);
	                Thread.sleep(500); // optional small pause

	                // Use JavaScript click for safety
	                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickableLink);
	            }
	        }
	    }

	    return selectedCardUrl;
	}

	public void LDPGetPhoneNoRHSClick() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		driver.findElement(LDPGetPhoneNoRHS).click();
		Thread.sleep(1000);

	}
	
	
	
	public void LDPGetPhoneNo() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, LDPGetPhoneNo);
		driver.findElement(LDPGetPhoneNo).click();
		Thread.sleep(1000);

	}
	

	public void LDPGenericCTAOwnerclick() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, LDPGenericCTAOwner);

}
/*
	public void LDPGenericCTAOwnerclick() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, LDPGetPhoneNo);

		driver.findElement(LDPGenericCTAOwner).click();
		Thread.sleep(1000);

	} 
	*/

	public void LDPContactOwnerClick() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, LDPContactOwner);
		driver.findElement(LDPContactOwner).click();
		Thread.sleep(1000);
	}

	public void LDPContactAgentClick() throws Exception {
		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, LDPContactAgent);
		driver.findElement(LDPContactAgent).click();

	}
      


	public void pDPprimaryCTAClick() throws Exception
    {
  	  TestUtil.scrollToElementJs(driver, By.xpath("(//span[@class='pdp__cta filled-red'][normalize-space()='Contact Seller'])[1]"));
  	  WaitUtils.waitForElementClickable(driver, By.xpath("(//span[@class='pdp__cta filled-red'][normalize-space()='Contact Seller'])[1]"), 10);
  	  driver.findElement(By.xpath("(//span[@class='pdp__cta filled-red'][normalize-space()='Contact Seller'])[1]")).click();
    }
     
	
	  public void pDPRHSCTAClick() throws Exception
	  { 
	    driver.findElement(By.xpath("(//button[normalize-space()='Get Contact Details'])[1]")).click(); 
	    
	  }
	 
      
	

}
