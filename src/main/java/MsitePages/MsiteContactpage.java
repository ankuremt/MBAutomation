package MsitePages;

import base.TestBase;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ContactFetchOTPNew;
import utils.DBQueryUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

public class MsiteContactpage extends TestBase {

	private WebDriver driver;
	private String environment;

	public MsiteContactpage(WebDriver driver, String environment) {
		this.driver = driver;
		this.environment = environment;
	}

	private By mbLogo = By.xpath("//a[@class='mb-header__logo']");
	private By contactCTARed = By.xpath("//*[@class='mb-srp-m__action--btn medium btn-red']");
	private By getPhoneNoCTA = By.xpath("//span[@class='mb-srp-m__action--btn medium btn-white']");

	private By getPhoneNoCtaDynamic(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']//span[normalize-space()='Get Phone No.']");
	}

	private By contactCTARedDynamic(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']//span[@class='mb-srp-m__action--btn medium btn-red']");
	}

	private By registerOnMBCTA = By.xpath("//div[contains(@class,'contact-continue-whatsapp__register-btn')]");

	private By nameField = By.id("userName");
	private By mailFiled = By.id("userEmail");
	private By phonenum = By.id("userMobile");
	private By getContactDetailsButton = By.xpath("//button[normalize-space()='Get Contact Details']");

	private By skipAIScreenCTA = By.xpath("//div[@class='persrm__skip']");
	private By skipCabScreen = By.xpath("//div[@class='svL3Lead__freeCab']//span[contains(text(),'No')]");
	private By skipBuyerTagQuesCTA = By.xpath("//div[@class='cont_sec_ak']");
	private By broadcastConsentNo = By.xpath("//span[contains(@class,'bro_sec_cfws')]");
	private By backCTATopMatchScreen = By
			.xpath("//div[@class='save-search-popup__close2 save-search-popup__close2--pos']");

	// contact agent or contact builder
	private By LDPContactRhs = By.xpath(
			"//a[contains(@class,'ldp-m__dtl__contact__agent') and contains(@class,'ldp-m__dtl__contact__contactAllN')]");
	private By LDPContactLhs = By
			.xpath("//div[contains(@class,'ldp-m__dtl__contact__flex')]//a[normalize-space()='Get Phone No.']"); // get
																													// phone
																													// no
	private By LDPPhoto = By.xpath("//div[@class='ldp-m__hero__photo ']");
	private By LdpMidScreenContact = By
			.xpath("(//div[@class='mb-ldp__action']//a[contains(@class,'mb-ldp__action--btn large d-block')])[1]");
	private By LDPDownloadBrochure = By.xpath("//a[normalize-space()='Download Brochure']");
	private By LDPRequestPhoto = By.xpath("//a[normalize-space()='Request Photos']");

	private By LDPStickyRhs = By.xpath("//a[@class='mb-ldp__action--btn large btn-red']");
	private By LDPStickyLhs = By.xpath("//a[contains(@class,'mb-ldp__action--btn large btn-white')]");

	private By verifyContinueLink = By.xpath("//a[normalize-space()='Verify to continue here']");

	private By srpMagicHomesCTA = By.id("newProjects");
	private By magicHomesSrpCard = By.xpath("(//div[contains(@class,'mghome__prjblk')])[1]");
	private By magicHomesRhsCTA = By.xpath("//span[contains(@class,'mghome__prjblk__cta--trans')][1]");
	private By magicHomesLhsCTA = By.xpath("//span[contains(@class,'mghome__prjblk__cta--solid')][1]");
	private By magicHomesSrpContactBuilderCard = By
			.xpath("(//div[contains(@class,'mghome__prjblk')]//span[normalize-space()='Contact Builder'])[1]");

	private By magicHomesPdpRhsCTA = By
			.xpath("(//div[contains(@class,'pdp__contactSec')]//span[contains(@class,'filled-red')])[1]");
	private By magicHomesDownloadBrochureCTA = By.xpath(
			"//div[@class='pdp__contactSec']//span[@class='pdp__cta outlined'][normalize-space()='Download Brochure']");

	// top macthes
	private By iframeTopMatch = By.xpath("//iframe[@class='save-search-popup']");
	private By cardTopMatch = By.xpath("//div[contains(@id,'aln-card')]");
	private By cardTopMatchFirst = By.xpath("(//div[contains(@id,'aln-card')])[1]");
	private By cardTopMatchAttr = By.xpath(".//span[contains(@id,'domcache_srp')]");
	private By topMatchYes = By.xpath("(//a[contains(text(),'Yes, Connect Me')])[1]");
	private By topMatchNo = By.xpath("(//a[text()='Not Interested'])[1]");

	private By continueButton = By.xpath("//button[normalize-space()='Continue'] | //button[@type='submit']");

	private By getSrpCardById(String dynamicId) {
		return By.xpath("//div[@id='" + dynamicId + "']");
	}

	private By srpCardList = By.xpath("//div[@class='mb-srp__card']");
	private By propertyPhoto = By.xpath("(//div[contains(@class,'mb-srp__card__photo')])[3]"); // SRP card

	private By magichomePhoto = By.xpath("//div[@class='pdp__imageGallery pdp__section false']");
	private By magichomeGetPhoneNo = By.xpath("(//span[contains(text(),'View Phone No.')])[2]");
	private By magichomeSRPCTA = By.xpath("(//span[containsLDPGetPhoneNoact')])[2]");
	private By LDPGetPhoneNoRHS = By.xpath("//button[normalize-space()='Get Phone No.']");

	private By phototGalleryContactAgent = By.xpath(
			"//div[@class='topBarMain']//button[@class='btn btnBW clientAgent clientAgent2 btn-red'][normalize-space()='Contact Agent']");

	private By LDPContactOwner = By.xpath(
			"//div[contains(@class,'mb-ldp__dtls')]//a[contains(@class,'mb-ldp__action--btn large btn-red')][normalize-space()='Contact Owner']");

	public void topMatchCardClick(String input) throws InterruptedException {

		WebElement iframe = driver.findElement(iframeTopMatch);
		driver.switchTo().frame(iframe);
		Thread.sleep(2000);

		if (input.equalsIgnoreCase("yes")) {
			WaitUtils.waitForElementVisible(driver, topMatchYes, 5);
			driver.findElement(topMatchYes).click();
		}

		if (input.equalsIgnoreCase("no"))

			WaitUtils.waitForElementVisible(driver, topMatchNo, 5);
		driver.findElement(topMatchNo).click();

	}

	public int getTopMatchCardCount() {

		WaitUtils.waitForElementClickable(driver, iframeTopMatch, 15);
		WebElement iframe = driver.findElement(iframeTopMatch);
		driver.switchTo().frame(iframe);

		List<WebElement> cards = driver.findElements(cardTopMatch);

		return cards.size();

	}

	public void openTopMatchCard() {

		WaitUtils.waitForElementClickable(driver, iframeTopMatch, 10);
		WebElement iframe = driver.findElement(iframeTopMatch);
		driver.switchTo().frame(iframe);

		WaitUtils.waitForElementClickable(driver, cardTopMatchFirst, 15);
		WebElement firstCard = driver.findElement(cardTopMatchFirst);
		String propertyUrl = firstCard.findElement(cardTopMatchAttr).getAttribute("data-url");

		driver.get(propertyUrl);

	}

	public void verifyContinueLinkClick() throws InterruptedException {

		Thread.sleep(2000);
		driver.findElement(verifyContinueLink).click();
	}

	public void photoGalleryLdpClick() throws InterruptedException {

		WaitUtils.waitForElementClickable(driver, LDPPhoto, 10);
		driver.findElement(LDPPhoto).click();
	}

	public void downloadBrochureLdpClick() throws InterruptedException {

		WaitUtils.waitForElementClickable(driver, LDPDownloadBrochure, 10);
		driver.findElement(LDPDownloadBrochure).click();
	}

	public void requestPhotoLdpClick() throws InterruptedException {
		WaitUtils.waitForElementClickable(driver, LDPRequestPhoto, 10);
		driver.findElement(LDPRequestPhoto).click();
	}

	public void openMagicHomesSrpCard() throws InterruptedException {
		TestUtil.scrollToElementIntoViewJs(driver, magicHomesSrpCard);
		WaitUtils.waitForElementClickable(driver, magicHomesSrpCard, 10);
		driver.findElement(magicHomesSrpCard).click();
	}

	public void magicHomeSRPContactClick() throws Exception {

		WaitUtils.waitForElementClickable(driver, magicHomesRhsCTA, 10);
		driver.findElement(magicHomesRhsCTA).click();

	}

	public void magicHomeSRPBrochureClick() throws Exception {

		WaitUtils.waitForElementClickable(driver, magicHomesLhsCTA, 10);
		driver.findElement(magicHomesLhsCTA).click();

	}

	public void magicHomePdpContactClick() throws Exception {

		WaitUtils.waitForElementClickable(driver, magicHomesPdpRhsCTA, 10);
		driver.findElement(magicHomesPdpRhsCTA).click();
		Thread.sleep(1000);
	}

	public void magicHomePdpBrochureClick() throws Exception {

		WaitUtils.waitForElementClickable(driver, magicHomesDownloadBrochureCTA, 10);
		driver.findElement(magicHomesDownloadBrochureCTA).click();
		Thread.sleep(2000);

	}

	public void magicHomesSrpCBuilderClickandOpen() throws Exception {

		WaitUtils.waitForElementClickable(driver, magicHomesSrpContactBuilderCard, 10);
		driver.findElement(magicHomesSrpContactBuilderCard).click();
		Thread.sleep(2000);

	}

	public void clickMagicHomeSrpCTA() {
		WaitUtils.waitForElementClickable(driver, srpMagicHomesCTA, 10);
		driver.findElement(srpMagicHomesCTA).click();
	}

	public void contactRedCTAclick() throws Exception {
		WaitUtils.waitForElementClickable(driver, contactCTARed, 10);
		driver.findElement(contactCTARed).click();

	}

	public void contactCTARedDynamicClick(String cardID) throws Exception {

		Thread.sleep(1000);
		TestUtil.scrollToElementJs(driver, contactCTARedDynamic(cardID));
		driver.findElement(contactCTARedDynamic(cardID)).click();

	}

	public void registerOnMBCTA() {
		try {
			Thread.sleep(5000);
			driver.findElement(registerOnMBCTA).click();
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}

	public void clickMbLogo() {
		WaitUtils.waitForElementClickable(driver, mbLogo, 5);
		driver.findElement(mbLogo).click();
	}

	public void postContactHandle() throws InterruptedException {

		Thread.sleep(1000);
		if (!driver.findElements(skipAIScreenCTA).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, skipAIScreenCTA, 5);
			driver.findElement(skipAIScreenCTA).click();
		}
		Thread.sleep(1000);

		if (!driver.findElements(skipCabScreen).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, skipCabScreen, 5);
			driver.findElement(skipCabScreen).click();
		}

		Thread.sleep(1000);
		if (!driver.findElements(skipBuyerTagQuesCTA).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, skipBuyerTagQuesCTA, 5);
			driver.findElement(skipBuyerTagQuesCTA).click();
		}

		Thread.sleep(1000);
		if (!driver.findElements(broadcastConsentNo).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, broadcastConsentNo, 5);
			driver.findElement(broadcastConsentNo).click();
		}

		Thread.sleep(3000);

		if (!driver.findElements(backCTATopMatchScreen).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, backCTATopMatchScreen, 5);
			driver.findElement(backCTATopMatchScreen).click();
		}

	}

	public void postContactHandleWithoutTopmMatchCTAback() throws InterruptedException {

		Thread.sleep(1000);
		if (!driver.findElements(skipAIScreenCTA).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, skipAIScreenCTA, 5);
			driver.findElement(skipAIScreenCTA).click();
		}

		Thread.sleep(1000);
		if (!driver.findElements(skipBuyerTagQuesCTA).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, skipBuyerTagQuesCTA, 5);
			driver.findElement(skipBuyerTagQuesCTA).click();
		}

		Thread.sleep(1000);
		if (!driver.findElements(broadcastConsentNo).isEmpty()) {

			WaitUtils.waitForElementClickable(driver, broadcastConsentNo, 5);
			driver.findElement(broadcastConsentNo).click();
		}

		Thread.sleep(1000);

	}

	public void contactPopup(String userName, String mobile, String email, String userType) throws Exception {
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

		if (userType.equalsIgnoreCase("owners") || userType.equalsIgnoreCase("buyer")
				|| userType.equalsIgnoreCase("individual")) {
			TestUtil.scrollToElementIntoViewJs(driver, continueButton);
			driver.findElement(continueButton).click();
		}

		else if (userType.equalsIgnoreCase("agent") || userType.equalsIgnoreCase("builder")
				|| userType.equalsIgnoreCase("agents") || userType.equalsIgnoreCase("builders")) {
			TestUtil.scrollToElementIntoViewJs(driver, getContactDetailsButton);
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

	public void getPhoneNoCTAclick() throws Exception {

		Thread.sleep(1000);
		driver.findElement(getPhoneNoCTA).click();

	}

	public void fetchandSubmitOTP(String mobile) throws InterruptedException {

		Thread.sleep(3000);
		String otp;
		// String otp = ContactFetchOTPNew.getOtp(mobile);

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
		driver.findElement(By.xpath("//input[@name='otp'] | //input[@id='smsNo']")).sendKeys(otp);
		driver.findElement(By.xpath("//button[normalize-space()='Verify'] | //a[contains(text(),'Verify')]")).click();
	}

	public void fetchandSubmitOTPNew(String mobile) throws InterruptedException {

		Thread.sleep(3000);
		String otp;
		// String otp = ContactFetchOTPNew.getOtp(mobile);

		switch (environment.toLowerCase()) {
		case "stg":
			otp = ContactFetchOTPNew.getOtp(mobile);
			break;
		case "prod":
			otp = null;
			for (int i = 0; i < 5; i++) {
				otp = DBQueryUtils.getOTPByMobileSafe(mobile);
				if (otp != null && !otp.isEmpty()) {
					break;
				}
				Thread.sleep(2000);
			}
			if (otp == null || otp.isEmpty()) {
				otp = ContactFetchOTPNew.getOtp(mobile);
			}
			break;

		default:
			throw new RuntimeException("Unknown environment: " + environment);
		}
		if (otp == null) {
			throw new RuntimeException("OTP could not be fetched for mobile: " + mobile);
		}

		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='otp'] | //input[@id='smsNo']")).sendKeys(otp);
		driver.findElement(By.xpath("//button[normalize-space()='Verify'] | //a[contains(text(),'Verify')]")).click();
	}

	public void openSrpCard(String cardId) throws InterruptedException {
		Thread.sleep(1000);
		TestUtil.scrollToElementIntoViewJs(driver, getSrpCardById(cardId));
		TestUtil.scrollToElementJs(driver, getSrpCardById(cardId));
		driver.findElement(getSrpCardById(cardId)).click();
		Thread.sleep(2000);

	}

	public void srpCardGetPhoneNoDynamicClick(String cardId) throws InterruptedException {

		TestUtil.waitForPageToLoad(driver);
		TestUtil.scrollToElementJs(driver, getPhoneNoCtaDynamic(cardId));
		driver.findElement(getPhoneNoCtaDynamic(cardId)).click();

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
		List<WebElement> cards = driver.findElements(By.cssSelector("div.mb-srp-m__card"));
		String selectedCardId = null;

		for (int i = 0; i < cards.size(); i++) {
			WebElement card = cards.get(i);
			String cardId = card.getAttribute("id");

			String title = "";
			String price = "";

			try {
				title = card.findElement(By.cssSelector("h2.mb-srp-m__card--title")).getText();
			} catch (Exception e) {
				title = "N/A";
			}

			try {
				price = card.findElement(By.cssSelector(".mb-srp-m__card__head")).getText().replaceAll("\\s+", " ")
						.trim();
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

	public String extractSrpCardsImage(int cardIndex, int flag) throws InterruptedException {
		// flag 1 for with images , 2 for without images
		Thread.sleep(2000);
		List<WebElement> cards = driver.findElements(By.cssSelector("div.mb-srp-m__card"));
		String selectedCardId = null;

		for (int i = 0; i < cards.size(); i++) {
			WebElement card = cards.get(i);
			String cardId = card.getAttribute("id");

			String title = "";
			String price = "";
			boolean hasImage = false;
			boolean hasActionButton = false;

			try {
				title = card.findElement(By.cssSelector("h2.mb-srp-m__card--title")).getText();
			} catch (Exception e) {
				title = "N/A";
			}

			try {
				price = card.findElement(By.cssSelector(".mb-srp-m__card__head")).getText().replaceAll("\\s+", " ")
						.trim();
			} catch (Exception e) {
				price = "N/A";
			}

			// Image check
			try {
				WebElement imageElement = card.findElement(By.cssSelector("img"));
				String imgSrc = imageElement.getAttribute("src");

				if (imgSrc != null && !imgSrc.trim().isEmpty() && !imgSrc.contains("no-image")) {
					hasImage = true;
				} else {
					hasImage = false;
				}
			} catch (Exception e) {
				hasImage = false;
			}

			// Action button check
			hasActionButton = !card.findElements(By.cssSelector(".mb-srp-m__card__action")).isEmpty();

			System.out.println("Card ID : " + cardId);
			System.out.println("Title   : " + title);
			System.out.println("Price   : " + price);
			System.out.println("Has Image: " + hasImage);
			System.out.println("Has Action Button: " + hasActionButton);
			System.out.println("-----------------------------");

			if (i >= cardIndex && selectedCardId == null) {

				if (flag == 1 && hasImage && hasActionButton) {
					selectedCardId = cardId;
					break;
				}

				if (flag == 2 && !hasImage && hasActionButton) {
					selectedCardId = cardId;
					break;
				}

			}
		}

		if (selectedCardId == null) {
			System.out.println("No valid card found after index " + cardIndex);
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
			List<WebElement> signUpAlt = driver.findElements(By.xpath("//a[contains(text(),'Sign Up')]"));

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
		TestUtil.scrollToElementJs(driver, propertyPhoto);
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
			} catch (Exception ignored) {
			}

			try {
				price = card.findElement(By.cssSelector("div.mghome__prjblk__price")).getText().trim();
			} catch (Exception ignored) {
			}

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

		TestUtil.scrollToElementJs(driver, LDPContactLhs);
		WaitUtils.waitForElementClickable(driver, LDPContactLhs, 10);

		driver.findElement(LDPContactLhs).click();
		Thread.sleep(1000);

	}

	public void LDPContactOwnerClick() throws Exception {
		TestUtil.waitForPageToLoad(driver);
		Thread.sleep(2000);
		TestUtil.scrollToElement(driver, LDPContactOwner);
		driver.findElement(LDPContactOwner).click();
		Thread.sleep(1000);
	}

	public void LDPContactAgentBuilderClick() throws Exception {
		Thread.sleep(2000);

		TestUtil.scrollToElementJs(driver, LDPContactRhs);
		driver.findElement(LDPContactRhs).click();

	}

	public void LDPStickyRhsClick() throws Exception {
		Thread.sleep(1000);

		WaitUtils.waitForElementClickable(driver, LdpMidScreenContact, 10);
		TestUtil.scrollToElementJs(driver, LdpMidScreenContact);

		// TestUtil.scrollToPosition(driver, 0.15);

		TestUtil.scrollToElementJs(driver, LDPStickyRhs);
		driver.findElement(LDPStickyRhs).click();

	}

}
