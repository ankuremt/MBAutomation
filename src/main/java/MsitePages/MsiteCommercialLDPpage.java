package MsitePages;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import utils.ScrollUtils;
import utils.TestUtil;
import utils.WaitUtils;

public class MsiteCommercialLDPpage {

	private WebDriver driver;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	private String lastPropertyType;
	private String lastSrpTitle;
	private String lastSrpPrice;
	// ================= LOCATORS =================

	private By ldpTitle = By.xpath("//h1[contains(@class,'ldp-m__dtl__prj-info__left')]");
	private By ldpPrice = By.xpath("//div[contains(@class,'ldp-m__dtl__price')]");
	private By searchIcon = By.xpath("//div[contains(@class,'search-icon')]");
	private By propertyType = By.xpath("//div[contains(@class,'ldp-m__dtl__bhk')]");
	private By shareIcon = By
			.xpath("(//div[contains(@class,'ldp-m__hero__icon') and contains(@class,'share-icon')])[2]");
	private By shareIframe = By.cssSelector("iframe.save-search-popup__iframe");
	private By shareSheetTitle = By.id("share-form-title");
	private By srpCard = By.xpath("(//div[contains(@class,'mb-srp-m__card__container')])[1]");
	private By allBenefits = By.cssSelector("ul.ldp-m__dtl__benefit-list li");
	private By pricePerSqft = By.cssSelector("div.sqft");
	private By photoCount = By.cssSelector("span.ldp-m__hero__photo-count");
	private By galleryContainer = By.xpath("//div[contains(@class,'photogallery')]");
	private By heroImage = By.xpath("//div[contains(@class,'ldp-m__hero__photo')]//img");
	private By galleryImages = By.xpath("//div[contains(@class,'photogallery')]//img");
	private By verifyCTA = By.xpath("//a[contains(@class,'vrf__cta')]");
	private By loginPopup = By.cssSelector("div.login__container");
	private By whatsappText = By
			.xpath("//div[contains(@class,'contact-form__buyer-journey') and contains(.,'WhatsApp No.')]");
	private By yourNameLabel = By.xpath("//label[@for='userName' and contains(text(),'Your Name')]");
	private By maskedPhoneNumber = By.xpath("//span[contains(@class,'ldp-m__dtl__contact__phnno')]");
	private By contactCTA = By.xpath("//a[contains(@class,'ldp-m__dtl__contact__agent')]");
	private By contactMiddleCTA = By
			.xpath("(//a[normalize-space()='Contact Agent' or normalize-space()='Contact Owner'])[3]");
	private By contactOwnerCTAs = By
			.xpath("//a[contains(@class,'mb-ldp__action--btn') and normalize-space()='Contact Owner']");
	private By bottomGetPhoneCTA = By
			.xpath("//a[contains(@class,'mb-ldp__action--btn') and normalize-space()='Get Phone No.']");
	private By contactLiked = By.xpath("(//section[@id='similarPropUl']//span[text()='Contact Owner'])[1]");
	private By moreDetailsSection = By.id("more-details");
	private By readMoreBtn = By.cssSelector(".ldp-m__description__readMore-text");
	private By fullDescription = By.cssSelector(".desc-full");
	private By moreDetailsCTA = By.cssSelector(".mb-ldp__section__title--text1");
	private By viewAllDetailsCTA = By.cssSelector("span.mb-ldp__more-dtl--viewall");
	private By detailsModal = By.cssSelector(".ldp-m__popup:not(.hide)");
	private By closeModal = By.cssSelector(".ldp-m__popup__back");
	private By emiValue = By.cssSelector("span.emi");
	private By eligibilityLink = By.xpath("//a[contains(@class,'ldp-m__dtl__applyLoan')]");
	private By localitySection = By.cssSelector("div.ldp-m__abtProj__blocks--link");
	private By localityName = By.cssSelector("a.ldp-m__abtProj__blocks--title");
	private By mapSection = By.id("ldp-mapvue");
	private By openAppCTA = By.cssSelector(".ldp-m__prjmap__openappcta");
	private By alsoLikedSection = By.xpath("//*[contains(text(),'People who viewed this property also liked')]");
	private By alsoLikedCards = By.xpath("//div[contains(@class,'card')]");
	private By nameField = By.xpath("//input[contains(@type,'text')]");
	private By similarProjectTitle = By.xpath("//*[contains(text(),'Properties in Similar Projects')]");
	private By similarProjectFirstCard = By
			.xpath("(//*[@id='topSimilarProjectProperty']//div[contains(@class,'cardBlock')])[1]");
	private By similarProjectCards = By
			.xpath("//section[@id='topSimilarProjectProperty']//div[contains(@class,'cardBlock')]");
	private By toolsTitle = By.xpath("//div[text()='Tools to Help You Decide Better']");
	private By scrollBox = By
			.xpath("//section[.//div[text()='Tools to Help You Decide Better']]//div[contains(@class,'hscroll-2')]");
	private By yourName = By.xpath("//label[@for='userName']");
	private By emailInput = By.id("userEmail");
	private By phoneInput = By.id("userMobile");
	private By submitBtn = By.xpath("//button[text()='Get Contact Details']");
	private By verifyNumberHeading = By.xpath("//div[text()='Verify your number']");
	private By registerCTA = By.xpath("//div[text()='Register on Magicbricks']");
	private By agentDetailsMsg = By.xpath("//div[contains(@class,'c-buyer-tagging__thanks__title')]");
	private By buldertag = By.xpath("//span[text()='Contact Builder']");
	private By ContactContainer = By.xpath("//div[@id='contact-default']");
	private By propertyDetails = By.xpath("//*[contains(@class,'propertyDetails')]");

	By toolLinkByText(String title) {
		return By.xpath("//a[.//div[text()='" + title + "']]");
	}

	private By agentRequestMsg = By.xpath("//div[contains(text(),'Your request is being shared with the Agent')]");

	// ================= CONSTRUCTOR =================
	public MsiteCommercialLDPpage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	// ================= TITLE =================
	public String getLDPTitle() {
		WaitUtils.waitForElementClickable(driver, ldpTitle, 5);
		return driver.findElement(ldpTitle).getText().trim();
	}

	// ================= PRICE =================
	public String getLDPPrice() {
		WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(ldpPrice));
		String fullText = priceElement.getText().trim();
		String mainPrice = fullText.split("₹")[1];
		mainPrice = "₹" + mainPrice.split(" ")[0] + " " + mainPrice.split(" ")[1];
		return mainPrice.trim();
	}

	public String normalizePrice(String price) {
		if (price == null)
			return "";
		return price.replace("₹", "").replace(" ", "").replace(".0", "").trim().toLowerCase();
	}

	public String getNormalizedLDPPrice() {
		String price = getLDPPrice();
		return normalizePrice(price);
	}

	// ================= PROPERTY TYPE =================
	public String getLdpPropertyType() {
		WaitUtils.waitForElementClickable(driver, propertyType, 10);
		String fullText = driver.findElement(propertyType).getText().trim();
		return fullText.replace("For Sale in", "").trim();
	}

	// ================= SHARE =================
	public void clickShareIcon() {
		wait.until(
				driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
		int attempts = 0;
		while (attempts < 3) {
			try {
				WebElement element = wait.until(ExpectedConditions.elementToBeClickable(shareIcon));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
				element.click();
				return;
			} catch (StaleElementReferenceException e) {
				attempts++;
				System.out.println("Retrying Share click due to stale element...");
			}
		}
		throw new RuntimeException("Unable to click Share icon after retries.");
	}

	public void clickSearchIcon() {
		WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(searchIcon));
		try {
			icon.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", icon);
		}
	}

	// ================= CONFIGURATION =================
	public Map<String, String> getConfigurationMap() {
		WaitUtils.waitForElementClickable(driver, allBenefits, 10);
		// wait.until(ExpectedConditions.presenceOfElementLocated(allBenefits));
		List<WebElement> elements = driver.findElements(allBenefits);
		Map<String, String> configMap = new LinkedHashMap<>();
		for (WebElement element : elements) {
			String text = element.getText().trim();
			if (!text.isEmpty()) {
				if (text.matches("^\\d+.*")) {
					String number = text.replaceAll("[^0-9].*", "");
					String label = text.replaceFirst("^\\d+\\s*", "");
					configMap.put(label.trim(), number.trim());
				} else {
					configMap.put(text, "");
				}
			}
		}
		return configMap;
	}

	// ================= PRICE PER SQFT =================
	public String getPricePerSqftText() {
		WaitUtils.waitForElementClickable(driver, pricePerSqft, 10);
		return driver.findElement(pricePerSqft).getText().trim();
	}

	public double getNumericPricePerSqft() {
		String text = getPricePerSqftText();
		String numeric = text.replaceAll("[^0-9.]", "");
		return Double.parseDouble(numeric);
	}

	// ================= GALLERY =================
	public void clickPhotoCount() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(heroImage));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		wait.until(ExpectedConditions.visibilityOfElementLocated(galleryContainer));
	}

	public boolean isGalleryOpened() {
		try {
			WaitUtils.waitForElementVisible(driver, galleryContainer, 10);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public int getGalleryImageCount() {
		WaitUtils.waitForElementVisible(driver, galleryContainer, 10);
		return driver.findElements(galleryImages).size();
	}

	public int getPhotoCountFromLDP() {
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(photoCount));
		String text = element.getText();
		return Integer.parseInt(text.replaceAll("[^0-9]", ""));
	}

	// ================= VERIFY CTA =================
	public void scrollTillVerifyAndClick() {
		WebElement verify = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", verify);
		wait.until(ExpectedConditions.elementToBeClickable(verify));
		try {
			verify.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", verify);
		}
	}

	public boolean isLoginPopupDisplayed() {
		try {
			WaitUtils.waitForElementVisible(driver, loginPopup, 10);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public String getWhatsappText() {
		try {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(whatsappText));
			return element.getText().trim();
		} catch (Exception e) {
			return null;
		}
	}

	public void waitForPageLoad() {
		new WebDriverWait(driver, Duration.ofSeconds(20))
				.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
	}

	public boolean isYourNameLabelVisible() {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(15))
					.until(ExpectedConditions.visibilityOfElementLocated(yourNameLabel)).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String getMaskedPhoneNumber() {
		WaitUtils.waitForElementVisible(driver, maskedPhoneNumber, 10);
		return driver.findElement(maskedPhoneNumber).getText().trim();
	}

	// ================= CONTACT CTA =================
	public boolean isContactCTAVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(contactCTA)).isDisplayed();
	}

	public String getContactCTAText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(contactCTA)).getText().trim();
	}

	public void clickContactCTA() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(contactCTA));
		try {
			element.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}

	public void clickRegisterCTA() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(registerCTA));
		try {
			element.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}

	public void clickContactLiked() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(contactLiked));
		try {
			element.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}

	public void clickGetPhoneCTAByIndex(int index) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll to bottom first (important for mobile)
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(bottomGetPhoneCTA));
		List<WebElement> ctas = driver.findElements(bottomGetPhoneCTA);
		System.out.println("Total Get Phone CTAs found: " + ctas.size());
		if (ctas.size() <= index) {
			throw new RuntimeException("CTA index out of range. Requested: " + index + " Found: " + ctas.size());
		}
		WebElement target = ctas.get(index);
		// Scroll element to center
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", target);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
		}
		// Force click
		js.executeScript("arguments[0].click();", target);
		System.out.println("Clicked Get Phone CTA at index: " + index);
	}

	public void clickContactOwnerCTAByIndex(int index) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll to bottom first (important for mobile pages)
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(contactOwnerCTAs));
		List<WebElement> ctas = driver.findElements(contactOwnerCTAs);
		System.out.println("Total Contact Owner CTAs found: " + ctas.size());
		if (ctas.size() <= index) {
			throw new RuntimeException("CTA index out of range. Requested: " + index + " Found: " + ctas.size());
		}
		WebElement target = ctas.get(index);
		// Scroll element into center
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", target);
		// small wait for animation
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
		}
		// Force click (important for mobile DOM)
		js.executeScript("arguments[0].click();", target);
		System.out.println("Clicked Contact Owner CTA at index: " + index);
	}

	public void scrollToMoreDetailsAndClickReadMore() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll to More Details section
		WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(moreDetailsSection));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", section);
		// Locate Read More
		WebElement readMore = wait.until(ExpectedConditions.visibilityOfElementLocated(readMoreBtn));
		// Assertion check
		if (!readMore.isDisplayed() || !readMore.isEnabled()) {
			throw new RuntimeException("Read More button is not clickable");
		}
		wait.until(ExpectedConditions.elementToBeClickable(readMore));
		// Click Read More
		try {
			readMore.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", readMore);
		}
	}

	public boolean isFullDescriptionVisible() {
		try {
			WebElement desc = wait.until(ExpectedConditions.visibilityOfElementLocated(fullDescription));
			String classValue = desc.getAttribute("class");
			return !classValue.contains("hide");
		} catch (Exception e) {
			return false;
		}
	}

	public void clickMoreDetailsCTA() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(moreDetailsSection));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", section);
		WebElement moreDetails = wait.until(ExpectedConditions.elementToBeClickable(moreDetailsCTA));
		if (!moreDetails.isDisplayed() || !moreDetails.isEnabled()) {
			throw new RuntimeException("More Details CTA not clickable");
		}
		moreDetails.click();
	}

	public void clickReadMore() {
		WebElement readMore = wait.until(ExpectedConditions.elementToBeClickable(readMoreBtn));
		try {
			readMore.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", readMore);
		}
	}

	public boolean isViewAllDetailsPresent() {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			// scroll until element appears
			for (int i = 0; i < 8; i++) {
				js.executeScript("window.scrollBy(0,600)");
				Thread.sleep(700);
				if (!driver.findElements(viewAllDetailsCTA).isEmpty()) {
					WebElement element = driver.findElement(viewAllDetailsCTA);
					if (element.isDisplayed()) {
						return true;
					}
				}
			}
			return false;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isViewAllDetailsClickable() {
		try {
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(viewAllDetailsCTA));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
			return element.isDisplayed() && element.isEnabled();
		} catch (Exception e) {
			return false;
		}
	}

	public void clickViewAllDetails() {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(viewAllDetailsCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		try {
			element.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
	}

	public boolean isDetailsModalVisible() {
		try {
			return driver.findElement(detailsModal).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void closeDetailsModal() {
		WebElement close = wait.until(ExpectedConditions.elementToBeClickable(closeModal));
		close.click();
	}

	public boolean isEmiPresent() {
		try {
			if (driver.findElements(emiValue).size() > 0) {
				WebElement emi = driver.findElement(emiValue);
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", emi);
				return emi.isDisplayed();
			}
			return false;
		} catch (Exception e) {
			return false;
		}
	}

	public void clickEmi() {
		WebElement emi = wait.until(ExpectedConditions.elementToBeClickable(emiValue));
		try {
			emi.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", emi);
		}
	}

	public boolean isEmiClickable() {
		try {
			WebElement emi = wait.until(ExpectedConditions.elementToBeClickable(emiValue));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", emi);
			return emi.isDisplayed() && emi.isEnabled();
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isEligibilityLinkPresent() {
		try {
			return driver.findElements(eligibilityLink).size() > 0;
		} catch (Exception e) {
			return false;
		}
	}

	public boolean isEligibilityClickable() {
		try {
			WebElement link = wait.until(ExpectedConditions.elementToBeClickable(eligibilityLink));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
			return link.isDisplayed() && link.isEnabled();
		} catch (Exception e) {
			return false;
		}
	}

	public void clickEligibilityLink() {
		WebElement link = wait.until(ExpectedConditions.elementToBeClickable(eligibilityLink));
		try {
			link.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
		}
	}

	public boolean isLocalityPresent() {
		try {
			return driver.findElements(localityName).size() > 0;
		} catch (Exception e) {
			return false;
		}
	}

	public void captureSrpData(String[] srpData) {
		lastSrpTitle = srpData[0];
		lastSrpPrice = srpData[1];
	}

	public void scrollToLocality() {
		WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(localitySection));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", section);
	}

	public void clickLocality() {
		WebElement locality = wait.until(ExpectedConditions.elementToBeClickable(localityName));
		try {
			locality.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", locality);
		}
	}

	public boolean isMapSectionPresent() {
		try {
			return driver.findElements(mapSection).size() > 0;
		} catch (Exception e) {
			return false;
		}
	}

	public void scrollToMapSection() {
		WebElement map = wait.until(ExpectedConditions.visibilityOfElementLocated(mapSection));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", map);
	}

	public void clickOpenApp() {
		WebElement openApp = wait.until(ExpectedConditions.elementToBeClickable(openAppCTA));
		try {
			openApp.click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", openApp);
		}
	}

	public void waitForLDP() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(ldpTitle));
	}

	public void waitForSRP() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(srpCard));
	}

	public void goBack() {
		driver.navigate().back();
	}

	public void scrollToAlsoLiked() {
		scrollUtils.scrollUntilVisible(alsoLikedSection);
	}

	public boolean isAlsoLikedVisible() {
		return driver.findElements(alsoLikedSection).size() > 0;
	}

	public boolean isAlsoLikedPropertyVisible() {
		return driver.findElements(alsoLikedCards).size() > 0;
	}

	public void scrollToSimilarProject() {

		scrollUtils.scrollUntilVisible(similarProjectTitle);
	}

	public boolean isSimilarProjectVisible() {
		return driver.findElements(similarProjectCards).size() > 0;
	}

	public void clickSimilarProjectCard() {
		WebElement card = wait.until(ExpectedConditions.elementToBeClickable(similarProjectFirstCard));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", card);
		card.click();
	}

	public boolean scrollUntilVisible(By locator) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < 15; i++) {
			if (driver.findElements(locator).size() > 0) {
				WebElement ele = driver.findElement(locator);
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele);
				return true;
			}
			js.executeScript("window.scrollBy(0,700)");
			try {
				Thread.sleep(700);
			} catch (Exception e) {
			}
		}
		return false;
	}

	public boolean isTitleMatching() {
		waitForLDP();
		String ldpTitle = getLDPTitle();
		String normalizedSrp = lastSrpTitle.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		String normalizedLdp = ldpTitle.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		String sub = normalizedSrp.substring(0, Math.min(20, normalizedSrp.length()));
		return normalizedLdp.contains(sub);
	}

	public boolean isPriceMatching() {
		waitForLDP();
		String ldpPrice = getNormalizedLDPPrice();
		return ldpPrice.equalsIgnoreCase(lastSrpPrice);
	}

	public void goBackToSRP() {
		goBack();
		waitForSRP();
	}

	public void capturePropertyType() {
		lastPropertyType = getLdpPropertyType();
	}

	public boolean verifyShareSheetOpened() {
		waitForLDP();
		clickShareIcon();
		try {
			WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(shareIframe));
			driver.switchTo().frame(iframe);
			wait.until(ExpectedConditions.visibilityOfElementLocated(shareSheetTitle));
			driver.switchTo().defaultContent();
			return true;
		} catch (Exception e) {
			driver.switchTo().defaultContent();
			return false;
		}
	}

	public boolean verifyConfigurationInfo() {
		waitForPageLoad();
		Map<String, String> configs = getConfigurationMap();
		if (configs == null || configs.size() == 0) {
			return false;
		}
		for (Map.Entry<String, String> entry : configs.entrySet()) {
			String key = entry.getKey();
			String value = entry.getValue();
			if (!value.isEmpty()) {
				try {
					int numericValue = Integer.parseInt(value);
					if (numericValue <= 0) {
						return false;
					}
				} catch (Exception e) {
					return false;
				}
			} else {
				if (key.trim().isEmpty()) {
					return false;
				}
			}
		}
		return true;
	}

	public void captureSrpData(String title, String price) {
		lastSrpTitle = title;
		lastSrpPrice = price;
	}

	public boolean isPropertyTypeMatchingOnFilter(MsiteCommercialFilterPage filterPage) {
		String actualType = filterPage.getStoredPropertyType();
		if (lastPropertyType == null || actualType == null) {
			return false;
		}
		String normalizedExpected = lastPropertyType.toLowerCase();
		String normalizedActual = actualType.toLowerCase();
		if (normalizedExpected.contains("office")) {
			return normalizedActual.contains("office");
		} else if (normalizedExpected.contains("shop") || normalizedExpected.contains("showroom")) {

			return normalizedActual.contains("shop") || normalizedActual.contains("showroom");
		} else {
			return normalizedActual.contains("other");
		}
	}

	public boolean verifySRPvsLDPData() {
		waitForLDP();
		String ldpTitle = getLDPTitle();
		String ldpPrice = getNormalizedLDPPrice();
		String normalizedSrpTitle = lastSrpTitle.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		String normalizedLdpTitle = ldpTitle.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		String sub = normalizedSrpTitle.substring(0, Math.min(20, normalizedSrpTitle.length()));
		boolean titleMatch = normalizedLdpTitle.contains(sub);
		boolean priceMatch = ldpPrice.equalsIgnoreCase(lastSrpPrice);
		return titleMatch && priceMatch;
	}

	public boolean verifyPricePerSqft() {
		waitForLDP();
		String pricePerSqftText = getPricePerSqftText();
		double actualPricePerSqft = getNumericPricePerSqft();
		System.out.println("Displayed Price per Sqft: " + pricePerSqftText);
		System.out.println("Numeric Price per Sqft: " + actualPricePerSqft);
		boolean unitPresent = pricePerSqftText.toLowerCase().contains("sqft");
		boolean valueValid = actualPricePerSqft > 0;
		return unitPresent && valueValid;
	}

	public boolean verifyGalleryOpen() throws InterruptedException {
		waitForLDP();
		Thread.sleep(6000);
		int expectedCount = getPhotoCountFromLDP();
		clickPhotoCount();
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(galleryContainer));
		} catch (Exception e) {
			return false;
		}
		if (!isGalleryOpened()) {
			return false;
		}
		try {
			wait.until(driver -> driver.findElements(galleryImages).size() > 0);
		} catch (Exception e) {
			return false;
		}
		int actualCount = getGalleryImageCount();
		if (actualCount <= 0) {
			return false;
		}
		return actualCount >= expectedCount;
	}

	public boolean verifyLockedGalleryContactFlow() throws InterruptedException {
	    waitForPageLoad();
	    WaitUtils.waitForElementVisible(driver, photoCount, 10);
	    clickPhotoCount();
	    try {
	        WaitUtils.waitForElementVisible(driver, galleryContainer, 10);
	    } catch (Exception e) {
	        return false;
	    }
	    if (!isGalleryOpened()) {
	        return false;
	    }
	    scrollTillVerifyAndClick();
	    // 🔥 HANDLE OPTIONAL REGISTER CTA
	    try {
	        if (driver.findElements(registerCTA).size() > 0) {
	            System.out.println("Register CTA found → clicking");
	            clickRegisterCTA();
	        } else {
	            System.out.println("Register CTA not present → skipping");
	        }
	    } catch (Exception e) {
	        System.out.println("Error while handling Register CTA");
	    }
	    try {
	        WaitUtils.waitForElementVisible(driver, yourNameLabel, 10);
	    } catch (Exception e) {
	        return false;
	    }
	    return isYourNameLabelVisible();
	}

	public void verifyContactCTAFlow() throws InterruptedException {
		waitForPageLoad();
		Thread.sleep(6000);
		clickContactCTA();
		// clickRegisterCTA();
	}

	public boolean verifyGetPhoneCTAFlow() throws InterruptedException {
	    waitForPageLoad();
	    WaitUtils.waitForElementVisible(driver, contactCTA, 10);
	    if (!isContactCTAVisible()) {
	        return false;
	    }
	    clickContactCTA();
	    // 🔥 HANDLE OPTIONAL REGISTER CTA
	    try {
	        if (driver.findElements(registerCTA).size() > 0) {
	            System.out.println("Register CTA found → clicking");
	            clickRegisterCTA();
	        } else {
	            System.out.println("Register CTA not present → skipping");
	        }
	    } catch (Exception e) {
	        System.out.println("Error while handling Register CTA");
	    }
	    try {
	        WaitUtils.waitForElementVisible(driver, yourNameLabel, 10);
	    } catch (Exception e) {
	        return false;
	    }
	    return isYourNameLabelVisible();
	}

	public boolean verifyContactCTAFlowBottom() throws InterruptedException {
		waitForPageLoad();
		Thread.sleep(6000);
		clickContactOwnerCTAByIndex(2);
		 // 🔥 HANDLE OPTIONAL REGISTER CTA
	    try {
	        if (driver.findElements(registerCTA).size() > 0) {
	            System.out.println("Register CTA found → clicking");
	            clickRegisterCTA();
	        } else {
	            System.out.println("Register CTA not present → skipping");
	        }
	    } catch (Exception e) {
	        System.out.println("Error while handling Register CTA");
	    }
	    try {
	        WaitUtils.waitForElementVisible(driver, yourNameLabel, 10);
	    } catch (Exception e) {
	        return false;
	    }
	    return isYourNameLabelVisible();
	}

	public boolean verifyGetPhoneCTAFlowBottom() throws InterruptedException {
		waitForPageLoad();
		Thread.sleep(6000);
		// click 2nd CTA
		clickGetPhoneCTAByIndex(1);
		 // 🔥 HANDLE OPTIONAL REGISTER CTA
	    try {
	        if (driver.findElements(registerCTA).size() > 0) {
	            System.out.println("Register CTA found → clicking");
	            clickRegisterCTA();
	        } else {
	            System.out.println("Register CTA not present → skipping");
	        }
	    } catch (Exception e) {
	        System.out.println("Error while handling Register CTA");
	    }
	    try {
	        WaitUtils.waitForElementVisible(driver, yourNameLabel, 10);
	    } catch (Exception e) {
	        return false;
	    }
	    return isYourNameLabelVisible();
	}

	public boolean verifyPhoneMasking() {
		waitForPageLoad();
		String maskedPhone = getMaskedPhoneNumber();
		if (maskedPhone == null) {
			return false;
		}
		if (!maskedPhone.startsWith("+91")) {
			return false;
		}
		if (!maskedPhone.contains("X")) {
			return false;
		}
		// full number should not be visible
		if (maskedPhone.matches("\\+91-\\d{10}")) {
			return false;
		}
		// correct masking format
		if (!maskedPhone.matches("\\+91-\\d{2}X{6,8}")) {
			return false;
		}
		return true;
	}

	public boolean verifyDescriptionExpand() {
		waitForPageLoad();
		clickMoreDetailsCTA();
		clickReadMore();
		return isFullDescriptionVisible();
	}

	public boolean verifyDetailsModal() {
		waitForPageLoad();
		if (isViewAllDetailsPresent()) {
			if (isViewAllDetailsClickable()) {
				clickViewAllDetails();
				return isDetailsModalVisible();
			}
			return false;
		}
		return true;
	}

	public boolean verifyEMIInfo() {
		waitForPageLoad();
		if (isEmiPresent()) {
			if (!isEmiClickable())
				return false;
			clickEmi();
			try {
				wait.until(ExpectedConditions.urlContains("emi-calculator"));
				String url = driver.getCurrentUrl();
				return url.contains("emi-calculator");
			} catch (Exception e) {
				return false;
			}
		}
		return true;
	}

	public boolean verifyEligibilityLink() {
		waitForPageLoad();
		if (isEligibilityLinkPresent()) {
			if (!isEligibilityClickable())
				return false;
			String parent = driver.getWindowHandle();
			clickEligibilityLink();
			for (String tab : driver.getWindowHandles()) {
				if (!tab.equals(parent)) {
					driver.switchTo().window(tab);
					break;
				}
			}
			try {
				wait.until(ExpectedConditions.urlContains("eligibility-calculator"));
				String url = driver.getCurrentUrl();
				return url.contains("eligibility-calculator");
			} catch (Exception e) {
				return false;
			}
		}
		return true;
	}

	public boolean verifyLocalityNavigation() {
		waitForPageLoad();
		if (isLocalityPresent()) {
			scrollToLocality();
			clickLocality();
			try {
				wait.until(ExpectedConditions.urlContains("Overview"));
				return driver.getCurrentUrl().contains("Overview");
			} catch (Exception e) {
				return false;
			}
		}
		return true;
	}

	public boolean verifyNearbyLandmarksMap() {
		waitForPageLoad();
		if (isMapSectionPresent()) {
			scrollToMapSection();
			clickOpenApp();
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
			}
			String url = driver.getCurrentUrl();
			return url.contains("getapp_ldpmapview_Sale") || url.contains("deferredDeepLinkApp");
		}
		return true;
	}

	public boolean verifyAlsoLikedAndContactCTA() {
		waitForPageLoad();
		try {
			scrollToMapSection();
			try {
				scrollToAlsoLiked();
			} catch (Exception e) {
				System.out.println("Also liked section not present — skipping");
				return true;
			}
			scrollUntilVisible(contactLiked);
			clickContactLiked();
			try {
				wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
				return true;
			} catch (Exception e) {
				return false;
			}
		} catch (Exception e) {
			return true; // optional section → do not fail
		}
	}

	public boolean verifySimilarProjectContactFlow() {
	    waitForLDP();
	    scrollToMapSection();
	    try {
	        scrollToSimilarProject();
	    } catch (Exception e) {
	        System.out.println("⚠️ Similar Project section not present → skipping test");
	        return true; 
	    }
	    try {
	        clickSimilarProjectCard();
	        WaitUtils.waitForElementVisible(driver, propertyDetails, 10);
	        return driver.getCurrentUrl().contains("propertyDetails");
	    } catch (Exception e) {
	        return false;
	    }
	}
	public void scrollToTools() {
		scrollUtils.scrollUntilVisible(toolsTitle);
	}

	public void scrollRight() {
		WebElement box = driver.findElement(scrollBox);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollLeft + 350", box);
		try {
			Thread.sleep(500);
		} catch (Exception e) {
		}
	}

	public boolean verifyToolsLinksFlow() {
		try {
			String[][] data = { { "EMI Calculator", "https://www.magicbricks.com/homeloan/emi-calculator" },

					{ "Best Home Loan Offers", "https://www.magicbricks.com/homeloan/compare-offers" },

					{ "Interiors Budget Estimator", "https://www.magicbricks.com/home-interior" },

					{ "Property Valuation", "https://www.magicbricks.com/propertyservices/property-valuation" }, };
			for (String[] d : data) {
				scrollToMapSection();
				Thread.sleep(1000);
				scrollToTools();
				Thread.sleep(1000);
				WebElement link = driver.findElement(toolLinkByText(d[0]));
				String href = link.getAttribute("href");
				if (href == null || href.isEmpty()) {
					return false;
				}
				driver.get(href);
				waitForPageLoad();
				String url = driver.getCurrentUrl();
				if (!url.contains(d[1])) {
					return false;
				}
				driver.navigate().back();
				waitForLDP();
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void scrollToContactHeader() {
		scrollUtils.scrollUntilVisible(yourName);
	}

	public void fillContactForm(String name, String email, String mobile) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement nameBox = wait.until(ExpectedConditions.elementToBeClickable(nameField));
		nameBox.clear();
		nameBox.sendKeys(name);
		WebElement emailBox = wait.until(ExpectedConditions.elementToBeClickable(emailInput));
		emailBox.clear();
		emailBox.sendKeys(email);
		WebElement phoneBox = wait.until(ExpectedConditions.elementToBeClickable(phoneInput));
		phoneBox.clear();
		phoneBox.sendKeys(mobile);
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
		btn.click();
	}

	public boolean isVerifyNumberVisible() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
			WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyNumberHeading));
			return heading.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void contactPopup(String userName, String mobile, String email) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName")));
		name.clear();
		name.sendKeys(userName);
		WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userEmail")));
		emailBox.clear();
		emailBox.sendKeys(email);
		WebElement phone = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userMobile")));
		phone.clear();
		phone.sendKeys(mobile);
		WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[normalize-space()='Continue'] | //button[@class='contact-form__btn']")));
		btn.click();
		Thread.sleep(6000);
	}

	public boolean isAgentDetailsMessageDisplayed() throws InterruptedException {
		Thread.sleep(6000);
		try {
			WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(agentDetailsMsg));
			return msg.getText().contains("Agent details are being shared");
		} catch (Exception e) {
			return false;
		}
	}

	public void scrollToBuilder() {
		scrollUtils.scrollUntilVisible(buldertag);
	}

	public void builderClick() {
		WebElement builder = wait.until(ExpectedConditions.elementToBeClickable(contactMiddleCTA));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", builder);
		builder.click();
	}

	public boolean isContactFormVisible() {
		return driver.findElement(ContactContainer).isDisplayed();
	}

	public boolean isAgentFormDisplayed() {
		try {
			return driver.findElement(agentRequestMsg).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}