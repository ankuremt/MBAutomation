package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Locale;

import base.TestBase;
import utils.ContactFetchOTPNew;
import utils.DBQueryUtils;
import utils.TabSwitch;
import utils.TestUtil;
import utils.WaitUtils;

/**
 * Page Object for the Magicbricks Home Interior site (https://www.magicbricks.com/home-interior/).
 *
 * Sections covered:
 *   - Homepage Landing (direct, footer, top-nav)
 *   - SRP Landing (top-nav dropdown, city selector)
 *   - Homepage Contact Form (Contact Now -> OTP -> Budget/Timeline -> MIQE -> Estimate)
 *   - Quick Estimate: Full house (BHK selection)
 *   - Quick Estimate: Kitchen & Wardrobes (kitchen type, wardrobe size/count)
 *   - Internal Expo Banner (Book Your Spot flow)
 *   - BHK pages (1/2/3/4 BHK redirection)
 */
public class HomeInteriorPage extends TestBase {

	private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(20);

	private final WebDriver driver;
	private final WebDriverWait wait;
	private final String environment;

	public HomeInteriorPage(WebDriver driver, String environment) {
		this.driver = driver;
		this.environment = environment;
		this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
	}

	/**
	 * Resilient click: waits for clickable, falls back to scroll-into-view and JS click on
	 * interception, and retries on StaleElementReferenceException (re-locates the element on
	 * each attempt instead of caching the WebElement).
	 */
	private void safeClick(By locator) {
		int attempts = 0;
		while (attempts < 3) {
			try {
				WaitUtils.waitForElementClickable(driver, locator, 10);
				driver.findElement(locator).click();
				return;
			} catch (StaleElementReferenceException sere) {
				attempts++;
				sleepQuiet(300);
			} catch (Exception e) {
				try {
					WebElement el = driver.findElement(locator);
					((JavascriptExecutor) driver)
							.executeScript("arguments[0].scrollIntoView({block:'center'});", el);
					((JavascriptExecutor) driver)
							.executeScript("arguments[0].click();", el);
					return;
				} catch (StaleElementReferenceException sere) {
					attempts++;
					sleepQuiet(300);
				}
			}
		}
		// Final attempt — let any exception propagate so the caller sees the real failure.
		driver.findElement(locator).click();
	}

	private static void sleepQuiet(long ms) {
		try { Thread.sleep(ms); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
	}

	/**
	 * Runs the given action up to {@code maxAttempts} times, retrying on transient DOM
	 * errors (StaleElementReferenceException, ElementClickInterceptedException). Pauses
	 * any Swiper carousels on the page before each attempt so auto-rotation can't re-render
	 * the DOM mid-action.
	 */
	/**
	 * Runs the given supplier up to {@code maxAttempts} times. Each attempt:
	 *  - returns immediately on {@code true}
	 *  - swallows any Exception and retries after {@code backoffMs} ms
	 *  - on the last attempt, lets the exception propagate so callers see the real cause
	 * If all attempts return false (no exception), throws RuntimeException with {@code errorContext}.
	 *
	 * Replaces hand-rolled retry loops across hover/click/form-load helpers.
	 */
	private void retryUntil(java.util.function.BooleanSupplier action, int maxAttempts,
			long backoffMs, String errorContext) {
		Exception lastError = null;
		for (int attempt = 0; attempt < maxAttempts; attempt++) {
			try {
				if (action.getAsBoolean()) {
					return;
				}
			} catch (Exception e) {
				lastError = e;
			}
			if (attempt < maxAttempts - 1) {
				sleepQuiet(backoffMs);
			}
		}
		throw new RuntimeException(errorContext + " after " + maxAttempts + " attempts", lastError);
	}

	private void runWithStaleRetry(Runnable action, int maxAttempts) {
		for (int i = 0; i < maxAttempts - 1; i++) {
			try {
				pauseSwiperCarousels();
				action.run();
				return;
			} catch (StaleElementReferenceException sere) {
				sleepQuiet(500);
			} catch (org.openqa.selenium.ElementClickInterceptedException eice) {
				sleepQuiet(500);
			}
		}
		pauseSwiperCarousels();
		action.run(); // last attempt — let exception propagate
	}

	/**
	 * Stops auto-rotation on every Swiper.js carousel on the page. Site uses Swiper for the
	 * "Our Top Interior Designers", "One Stop Shop", and Interior Design Solutions sections;
	 * auto-rotation is the root cause of most StaleElementReferenceExceptions in those areas.
	 * Safe no-op if Swiper isn't on the page or has no autoplay instance.
	 */
	private void pauseSwiperCarousels() {
		try {
			((JavascriptExecutor) driver).executeScript(
					"document.querySelectorAll('.swiper').forEach(function(el){"
					+ "  try { if (el.swiper) {"
					+ "    if (el.swiper.autoplay && el.swiper.autoplay.stop) el.swiper.autoplay.stop();"
					+ "    if (el.swiper.params && el.swiper.params.autoplay) el.swiper.params.autoplay = false;"
					+ "  } } catch(e) {}"
					+ "});");
		} catch (Exception ignored) { /* if JS fails for any reason, retry handles it */ }
	}

	// ---------------------------------------------------------------------
	// Locators - Header / Footer / Top Navigation
	// ---------------------------------------------------------------------
	// Home Interior footer link lives in the "Property Services" section of the mb-footer.
	// Scoped via the preceding 'Property Services' title to avoid matching unrelated home-interior anchors elsewhere.
	private final By homeInteriorFooterLink = By.xpath(
			"//div[contains(@class,'mb-footer__main__title') and normalize-space()='Property Services']"
			+ "/following::a[contains(@class,'mb-footer__main__right__link') and contains(@href,'/home-interior') and not(contains(@href,'homeloan'))][1]");
	// Header dropdown trigger renders as <a> on /magicbricks.com homepage and as <span> on /home-interior pages.
	// The Home Interiors entry sits inside a <li class="js-menu-container"> whose dropdown
	// has the unique class "homeinterior-drop". Anchor by that to avoid the duplicate "MB Advice"
	// and Buy/Sell dropdowns which also contain interior-designer links.
	private final By topNavInteriorEntry = By.xpath(
			"//li[contains(@class,'js-menu-container')][.//div[contains(@class,'homeinterior-drop')]]"
			+ "//a[contains(@class,'mb-header__sub__tabs__link') and normalize-space()='Home Interiors']");
	private final By topNavInteriorDesignServices = By.xpath(
			"//div[contains(@class,'homeinterior-drop')]//a[normalize-space()='Home Interior Design Services']");
	// Top-nav dropdown city link is geo-driven (e.g. 'Interior Designers in <city>'). Match by href pattern.
	// Scoped to the Home Interiors dropdown only (.homeinterior-drop), so we never click the
	// duplicate "Interior Designers" links inside the MB Advice / Buy / Sell dropdowns which
	// don't carry the inc=topnavigation query param. The Home Interiors dropdown's link does.
	private final By topNavInteriorDesignersBangalore = By.xpath(
			"//div[contains(@class,'homeinterior-drop')]//a[contains(@href,'/home-interior/interior-designers-in-')]");
	private final By citySelectorOnHomepage = By.xpath("//div[contains(@class,'int-city__item') and contains(@class,'has-dropdown')]");
	private By cityOption(String city) {
		return By.xpath("//a[contains(@class,'interior-search__city__item') and normalize-space()='" + city + "']");
	}

	// ---------------------------------------------------------------------
	// Locators - Landing markers (used to verify we're on the home-interior page)
	// ---------------------------------------------------------------------
	private final By heroHeading = By.xpath("//div[contains(@class,'interior-search__heading')]");
	private final By heroSubHeading = By.xpath("//h2[contains(@class,'interior-search__subHeading')]");
	private final By breadcrumbHomeInterior = By.xpath("//ul[contains(@class,'mbdes__breadcrumbs__list')]/li[normalize-space()='Home Interior']");
	private final By whyChooseUsHeading = By.xpath("//h2[contains(@class,'mb-interior_why-choose_label') and normalize-space()='Why choose us?']");

	// LP page (home_int_lp) markers — different layout from /home-interior/ homepage
	// Use contains() instead of strict equality so the locator survives when the heading
	// is split across child spans (e.g. <h1><span>Begin your</span> <span>dream space here</span></h1>)
	// or when the page tweaks casing / trailing punctuation.
	private final By lpBeginYourDreamSpaceHeading = By.xpath(
			"//*[contains(translate(normalize-space(.),'BEGIN YOUR DREAM SPACE HERE','begin your dream space here'),'begin your dream space')]");
	private final By lpCityDropdownValue = By.xpath("//div[@id='city' and contains(@class,'custom-dropdown__control')]//div[contains(@class,'custom-dropdown__value')]");

	// ---------------------------------------------------------------------
	// Locators - Common contact / basic-details / OTP form
	// Lead-requirements page uses ids 'user-name'/'user-email'/'phone'; older
	// modal flows use 'userName'/'userEmail'/'userMobile'. Match either.
	// ---------------------------------------------------------------------
	private final By nameField = By.xpath("//input[@id='user-name' or @id='userName' or @name='user-name']");
	private final By emailField = By.xpath("//input[@id='user-email' or @id='userEmail' or @name='user-email']");
	private final By mobileField = By.xpath("//input[@id='phone' or @id='userMobile' or @name='phone']");
	private final By continueButton = By.xpath(
			"//button[normalize-space()='Continue']"
			+ " | //button[normalize-space()='Next']"
			+ " | //button[normalize-space()='Get Free Estimate']"
			+ " | //button[@type='submit']"
			+ " | //div[contains(@class,'lead-section__form__action--button') and normalize-space()='Continue']");
	private final By otpField = By.xpath("//div[contains(@class,'otp__input')]//input | //input[@name='otp']");
	private final By verifyOtpButton = By.xpath("//button[contains(@class,'hic-contact__btn') and normalize-space()='Submit'] | //button[normalize-space()='Verify']");
	private final By leadFormHeading = By.xpath("//div[contains(@class,'lead-section__form__header--text') and normalize-space()='Please share your contact details']");
	// Header text contains an intentional typo on the live page ('Verfiy your number'). Match either spelling.
	private final By otpHeading = By.xpath("//div[contains(@class,'lead-section__form__header--text')][normalize-space()='Verfiy your number' or normalize-space()='Verify your number']");

	// ---------------------------------------------------------------------
	// Locators - Homepage: Contact Form (Our Top Interior Designers)
	// ---------------------------------------------------------------------
	private final By topInteriorDesignersSection = By.xpath("//h2[contains(@class,'intDes__heading') and normalize-space()='Our Top Interior Designers']");
	// Contact Now is a div, not a button (class='intDes__card__btn'). First card on the carousel.
	private final By contactNowCTA = By.xpath("(//div[contains(@class,'intDes__card__btn') and normalize-space()='Contact Now'])[1]");
	private final By skipBudgetTimelineCTA = By.xpath("//span[contains(@class,'lead-section--skip') and normalize-space()='Skip'] | //*[self::button or self::a or self::span or self::div][normalize-space()='Skip']");

	// Budget / Timeline radio options.
	// Two markups exist depending on entry flow:
	//  1) Contact form lead-section: //ul[lead-section__form__options]/li/label[lead-section__form__options--label]
	//  2) BHK / Kitchen estimator:   //ul[mb-form-ui__select__list]/li/label[mb-form-ui__select__label]
	private By leadFormOption(String text) {
		return By.xpath(
				"//ul[contains(@class,'lead-section__form__options')]"
				+ "//label[contains(@class,'lead-section__form__options--label') and normalize-space()='" + text + "']"
				+ " | "
				+ "//ul[contains(@class,'mb-form-ui__select__list')]"
				+ "//label[contains(@class,'mb-form-ui__select__label') and normalize-space()='" + text + "']");
	}
	// Thank You screen renders inside .lead-section__thankq with a confirmation message
	// (e.g. 'Your call is scheduled') and a slot line (e.g. 'Saturday 09 May at 9.00 AM').
	// Same container is reused for the Skip-budget Thank You and the post-schedule Thank You.
	private final By thankYouScreen = By.xpath("//div[contains(@class,'lead-section__thankq')]");
	private final By thankYouMessage = By.xpath("//div[contains(@class,'lead-section__thankq--msg')]");
	private final By thankYouDateTime = By.xpath("//div[contains(@class,'lead-section__thankq--date-time')]");
	// Get Estimate page (.pt__estimate). Three brand cards: Luxury / Premium (active=Recommended) / Classic.
	// Save Preference and Explore Brands per card are <span> elements (NOT buttons).
	private final By estimateMainHeading = By.xpath("//div[contains(@class,'pt__estimate--mainHeading')]");
	private By estimateBrandCard(String brand) {
		return By.xpath("//div[contains(@class,'pt__estimate--brandcard')]"
				+ "[.//div[contains(@class,'pt__estimate--cardType') and normalize-space()='" + brand + "']]");
	}
	private final By estimateLuxuryCardType = By.xpath("//div[contains(@class,'pt__estimate--cardType') and normalize-space()='Luxury']");
	private final By estimatePremiumCardType = By.xpath("//div[contains(@class,'pt__estimate--cardType') and normalize-space()='Premium']");
	private final By estimateClassicCardType = By.xpath("//div[contains(@class,'pt__estimate--cardType') and normalize-space()='Classic']");
	// First Save Preference span on the page (any of the three cards). For card-specific use estimateBrandCard().
	private final By savePreferenceCTA = By.xpath("(//span[contains(@class,'pt__estimate--preference-cta') and normalize-space()='Save Preference'])[1]");
	private final By exploreBrandCTA = By.xpath("(//span[contains(@class,'pt__estimate--explore-btn') and normalize-space()='Explore Brands'])[1]");
	// Bottom red Continue button — only this leads to the scheduler (Online meeting) page.
	private final By estimateContinueButton = By.xpath("//button[contains(@class,'mb-button--btn') and normalize-space()='Continue']");
	private final By scheduleExperienceCenterCTA = By.xpath("//*[self::button or self::a or self::span][contains(.,'Experience Center') or contains(.,'Online meeting')]");
	// Scheduler page (URL: interior-lead-requirements?showSchedule=true). Date list only — no
	// time picker on this view. CTA is 'Submit' (a div.lead-section__form__action--button).
	private final By schedulerHeading = By.xpath("//div[contains(@class,'lead-section__form__header--text') and normalize-space()=\"Let's schedule your call with the Design Expert\"]");
	// Date tile match: by day-name label (e.g. 'Today', 'Sat', 'Mon') OR by date-num (e.g. '11').
	private By schedulerDateTile(String dayOrNum) {
		return By.xpath("//li[contains(@class,'lead-section__form__date')]"
				+ "[.//label[contains(@class,'lead-section__form__date--name') and normalize-space()='" + dayOrNum + "']"
				+ " or .//span[contains(@class,'lead-section__form__date--num') and normalize-space()='" + dayOrNum + "']]");
	}
	private final By schedulerSubmit = By.xpath("//div[contains(@class,'lead-section__form__action--button') and normalize-space()='Submit']");
	private final By schedulerSkip = By.xpath("//span[contains(@class,'lead-section--skip') and normalize-space()='Skip']");
	// Time selection appears only after a date is picked. Period chips filter the slot list,
	// and disabled radios (past times for 'Today') must not be selected.
	private By schedulerPeriodChip(String period) {
		return By.xpath("//span[contains(@class,'lead-section__form__sift--name') and normalize-space()='" + period + "']");
	}
	private By schedulerTimeRadio(String time) {
		return By.xpath("//input[@name='ccScheduledTime' and @value='" + time + "' and not(@disabled)]");
	}
	private By schedulerTimeLabel(String time) {
		return By.xpath("//ul[contains(@class,'lead-section__form__options')]"
				+ "//li[.//input[@name='ccScheduledTime' and @value='" + time + "' and not(@disabled)]]"
				+ "//label[contains(@class,'lead-section__form__options--label')]");
	}

	// ---------------------------------------------------------------------
	// Locators - "How It Works" section + Get Free Quotation CTA (TC_75-81)
	// Structure:
	//   <div class="nav-container fixed-pos">
	//     <div class="nav-container_title">How It Works</div>
	//     <div class="nav-container_card">...</div> × 4
	//     <a class="cta-big full-width">Get Free Quotation</a>
	//   </div>
	// ---------------------------------------------------------------------
	private final By howItWorksSection = By.xpath(
			"//div[contains(@class,'nav-container_title') and normalize-space()='How It Works']");
	private final By getFreeQuotationCTA = By.xpath(
			"//div[contains(@class,'nav-container')]//a[contains(@class,'cta-big') and normalize-space()='Get Free Quotation']");

	// ---------------------------------------------------------------------
	// Locators - "Have a Question on your mind?" → Request Callback (TC_82-85)
	//   <div class="mb-interior_qna">
	//     <h2 class="mb-interior_qna_title">Have a Question on your mind?</h2>
	//     <div><div class="cta-big">Request Callback</div></div>
	//   </div>
	// ---------------------------------------------------------------------
	private final By haveAQuestionSection = By.xpath(
			"//h2[contains(@class,'mb-interior_qna_title') and normalize-space()='Have a Question on your mind?']");
	private final By requestCallbackCTA = By.xpath(
			"//div[contains(@class,'mb-interior_qna')]//div[contains(@class,'cta-big') and normalize-space()='Request Callback']");

	// ---------------------------------------------------------------------
	// Locators - Quick Estimate cards (Full House, Kitchen & Wardrobes)
	// ---------------------------------------------------------------------
	private final By quoteRow = By.xpath("//div[contains(@class,'mb-interior_quote_row')]");
	private final By fullHouseCard = By.xpath(
			"//div[contains(@class,'mb-interior_quote_row')]"
					+ "//a[contains(@class,'quote-card')][.//div[contains(@class,'quote-card_title') and normalize-space()='Full House']]");
	private final By kitchenWardrobeCard = By.xpath(
			"//div[contains(@class,'mb-interior_quote_row')]"
					+ "//a[contains(@class,'quote-card')][.//div[contains(@class,'quote-card_title') and contains(normalize-space(),'Kitchen')]]");
	private By bhkOption(String bhk) {
		// Targets the radio-card label whose .text-bold child equals "1 BHK", "2 BHK", "3 BHK", or "3+ BHK"
		return By.xpath("//label[contains(@class,'radioCard') and contains(@class,'bhktypes')]"
				+ "[.//div[contains(@class,'text-bold') and normalize-space()='" + bhk + "']]");
	}

	private By bhkSizeOption(String size) {
		// Sub-option after BHK is expanded: "Small" / "Large"
		return By.xpath("//label[contains(@class,'radioCard') and contains(@class,'bhksubop')]"
				+ "[.//div[contains(@class,'text-bold') and normalize-space()='" + size + "']]");
	}

	// ---------------------------------------------------------------------
	// Locators - Final Estimate page (post Budget/Timeline Continue)
	// ---------------------------------------------------------------------
	private final By estimateWrapper = By.cssSelector("div.int-req.estimatewrapper, div.intiPrice__container");
	private final By estimateHeading = By.xpath("//div[contains(@class,'intiPrice__priceEst--heading')]");
	private final By estimatePriceCards = By.xpath("//div[contains(@class,'intiPrice__priceCard')]");
	private final By getEstimationByEmailButton = By.xpath("//button[contains(@class,'btn-filled') and contains(normalize-space(),'Get these Estimations')]");

	// ---------------------------------------------------------------------
	// Locators - Quick Estimate: Kitchen & Wardrobes
	// ---------------------------------------------------------------------
	// Kitchen layout cards: L - shape, Parallel, Straight, U - shape, Island
	private By kitchenTypeOption(String type) {
		return By.xpath("//label[contains(@class,'radioCard') and contains(@class,'shapes') and not(contains(@class,'shapeSize'))]"
				+ "[.//div[contains(@class,'text-bold') and normalize-space()='" + type + "']]");
	}
	// Kitchen size cards: Small, Big Above
	private By kitchenSizeOption(String size) {
		return By.xpath("//label[contains(@class,'radioCard') and contains(@class,'shapeSize')]"
				+ "[.//div[contains(@class,'text-bold') and normalize-space()='" + size + "']]");
	}
	// Wardrobe size cards: Small, Medium, Large
	private By wardrobeSizeOption(String size) {
		return By.xpath("//label[contains(@class,'radioCard') and contains(@class,'wardrobeSize')]"
				+ "[.//div[contains(@class,'text-bold') and normalize-space()='" + size + "']]");
	}
	// Wardrobe count is a counter with - / value / + buttons.
	// Minus uses Unicode U+2212 ("−"), not a regular hyphen.
	private final By wardrobeCountIncreaseButton = By.xpath(
			"//div[contains(@class,'kwpe__counter--wrapper')]/button[normalize-space()='+']");
	private final By wardrobeCountValueDisplay = By.xpath(
			"//span[contains(@class,'kwpe__counter--count')]");

	// ---------------------------------------------------------------------
	// Locators - Internal Expo Banner
	// ---------------------------------------------------------------------
	private final By expoBannerSection = By.cssSelector("div.imFest, div.hiexpo-bnr");
	private final By bookYourSpotCTA = By.cssSelector("a.hiexpo-bnr__cta");

	// ---------------------------------------------------------------------
	// Locators - BHK pages (1/2/3/4 BHK on homepage)
	// ---------------------------------------------------------------------
	private final By oneStopShopSection = By.xpath("//h2[normalize-space()='One Stop Shop For Home Interiors For All Home Sizes']");
	private final By oneStopShopAllBhkCards = By.cssSelector("div.intsrp__allbhks--cards > div.intsrp__allbhks--item");
	private By bhkCard(String bhk) {
		String n = bhk.trim();
		return By.xpath("//a[contains(@class,'intsrp__allbhks--itemcount') and contains(@href,'/home-interior/" + n + "bhk-interior-design')]");
	}
	private By bhkDesignCount(String bhk) {
		String n = bhk.trim();
		return By.xpath("//div[contains(@class,'intsrp__allbhks--item')]"
				+ "[.//a[contains(@href,'/home-interior/" + n + "bhk-interior-design')]]"
				+ "//div[contains(@class,'design-count')]");
	}

	// ---------------------------------------------------------------------
	// Locators - MIQE Flow (Requirement / Customize / Get Estimate)
	// Requirement step: pricingTool form. Continue/Skip are <span> elements.
	// ---------------------------------------------------------------------
	// Project Name and Location Name are autosuggest fields: type → <select> dropdown
	// populates with matches → user must pick one (else 'Please Select The Project Name' error).
	private final By requirementProjectName = By.id("projectName");
	private final By requirementProjectNameDropdown = By.xpath("//select[@name='projectName' and contains(@class,'reqForm__text-input__dropdown')]");
	private final By requirementLocationName = By.id("locationName");
	private final By requirementLocationNameDropdown = By.xpath("//select[@name='locationName' and contains(@class,'reqForm__text-input__dropdown')]");
	private final By requirementCarpetArea = By.id("carpetArea");
	private final By requirementPropertyValue = By.id("propertyValue");
	private final By requirementFloorPlan = By.id("floorPlan");
	private final By requirementHasRoomSize = By.id("hasroomsize_0");
	// Per-room size inputs appear inside .reqForm__otherInfo.show when the checkbox is on.
	// Each input is paired with a label whose text is the room name (e.g. 'Living Room').
	private By requirementRoomSizeInput(String roomLabel) {
		return By.xpath("//div[contains(@class,'reqForm__otherInfo') and contains(@class,'show')]"
				+ "//div[contains(@class,'reqForm__text-input')][.//label[normalize-space()='" + roomLabel + "']]//input[@type='number']");
	}
	// Simple checkbox rooms (Living Room, Kitchen, Other) — click the label.
	private By requirementRoomLabel(String room) {
		return By.xpath("//div[contains(@class,'reqForm__component__item')]"
				+ "//label[contains(@class,'reqForm__component__item__label') and normalize-space()='" + room + "']");
	}
	// Bedroom / Bathroom rooms render with -/+ icons around a span like '0 Bedroom'.
	private By requirementCounterPlus(String room) {
		return By.xpath("//div[contains(@class,'reqForm__component__item')]"
				+ "[.//span[normalize-space()='0 " + room + "' or contains(normalize-space(),' " + room + "')]]"
				+ "//span[contains(@class,'reqForm__component__icon-plus')]");
	}
	private final By requirementContinue = By.xpath("//span[contains(@class,'pt__ques--cta') and normalize-space()='Continue']");
	private final By requirementSkip = By.xpath("//span[contains(@class,'pt__ques--skip') and (normalize-space()='Skip' or normalize-space()='skip')]");
	// Customize step: room tabs + per-component variant cards. Continue/Skip share the
	// pt__ques pattern with the Requirement step.
	private By customizeRoomTab(String roomName) {
		return By.xpath("//ul[contains(@class,'pt__custDNav--lists')]/li[normalize-space()='" + roomName + "']");
	}
	// A component card scoped to a title (e.g. 'TV Unit'); the variant label inside has
	// a .text-bold child whose text is the variant name (e.g. 'TV Unit With Backpanel').
	private By customizeVariantCard(String componentTitle, String variantValue) {
		return By.xpath("//div[contains(@class,'pt__custCards')]"
				+ "[.//div[contains(@class,'pt__custCard--title') and normalize-space()='" + componentTitle + "']]"
				+ "//label[contains(@class,'radioCard')]"
				+ "[.//div[contains(@class,'text-bold') and normalize-space()='" + variantValue + "']]");
	}
	private final By customizeContinue = By.xpath("//span[contains(@class,'pt__ques--cta') and normalize-space()='Continue']");
	private final By customizeSkip = By.xpath("//span[contains(@class,'pt__ques--skip') and (normalize-space()='Skip' or normalize-space()='skip')]");

	// =====================================================================
	// Page open / landing
	// =====================================================================

	public void openByDirectUrl(String url) {
		driver.get(url);
		TestUtil.waitForPageToLoad(driver);
	}

	public void openViaFooter(String homepageUrl) {
		driver.get(homepageUrl);
		TestUtil.waitForPageToLoad(driver);
		// Footer (Property Services section) renders lazily on some layouts — scroll to bottom first.
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.presenceOfElementLocated(homeInteriorFooterLink));
		} catch (Exception ignored) { /* fall through to scrollToElement */ }
		TestUtil.scrollToElement(driver, homeInteriorFooterLink);
		safeClick(homeInteriorFooterLink);
		TestUtil.waitForPageToLoad(driver);
	}

	public void openViaTopNavigation() {
		String parentHandle = driver.getWindowHandle();
		hoverThenClickDropdownLink(topNavInteriorEntry, topNavInteriorDesignServices);
		TabSwitch.switchToNewTabIfAvailable(driver, parentHandle);
		TestUtil.waitForPageToLoad(driver);
	}

	public void openSrpViaTopNavigationDropdown() {
		String parentHandle = driver.getWindowHandle();
		hoverThenClickDropdownLink(topNavInteriorEntry, topNavInteriorDesignersBangalore);
		TabSwitch.switchToNewTabIfAvailable(driver, parentHandle);
		TestUtil.waitForPageToLoad(driver);
	}

	/**
	 * Hover-then-click pattern for top-nav dropdowns. The dropdown is CSS-hover triggered
	 * and renders lazily on some builds; a single hover sometimes doesn't paint the menu
	 * before the click fires (especially on Windows). We:
	 *   1. Re-hover up to 4 times, each time waiting briefly for the target link to appear.
	 *   2. Keep mouse on the trigger element with moveByOffset(0,0) so the menu stays open.
	 *   3. JS-click the target if normal click misses.
	 */
	private void hoverThenClickDropdownLink(By hoverTrigger, By targetLink) {
		org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
		retryUntil(() -> {
			WebElement trigger = wait.until(ExpectedConditions.presenceOfElementLocated(hoverTrigger));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", trigger);
			actions.moveToElement(trigger).pause(Duration.ofMillis(400)).perform();
			// Force-show ALL top-nav dropdowns via CSS injection so the target link is reachable
			// even if the CSS-only :hover state didn't stick (common on Selenium + Windows).
			forceShowTopNavDropdowns();
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.elementToBeClickable(targetLink));
			safeClick(targetLink);
			return true;
		}, 4, 600, "Top-nav dropdown link not clickable: " + targetLink);
	}

	/**
	 * Forces the Home Interiors dropdown visible by injecting a CSS rule scoped to
	 * .homeinterior-drop only. Bypasses the :hover gate without opening every other
	 * dropdown (Buy / Rent / Sell / MB Advice) which would expose duplicate
	 * "Interior Designers" links and break the test. Safe no-op if rule already exists.
	 */
	private void forceShowTopNavDropdowns() {
		try {
			((JavascriptExecutor) driver).executeScript(
					"if (!document.getElementById('mb-force-dropdown')) {"
					+ "  var s = document.createElement('style');"
					+ "  s.id = 'mb-force-dropdown';"
					+ "  s.textContent = '.homeinterior-drop { display: block !important; visibility: visible !important; opacity: 1 !important; pointer-events: auto !important; }';"
					+ "  document.head.appendChild(s);"
					+ "}");
		} catch (Exception ignored) { /* JS failure shouldn't block the retry */ }
	}

	public void selectCityFromHomepage(String city) {
		String parentHandle = driver.getWindowHandle();
		// 8 main cities are visible chips; the rest live behind the 'Select your city' dropdown.
		if (driver.findElements(cityOption(city)).isEmpty()) {
			safeClick(citySelectorOnHomepage);
		}
		safeClick(cityOption(city));
		TabSwitch.switchToNewTabIfAvailable(driver, parentHandle);
		TestUtil.waitForPageToLoad(driver);
	}

	public boolean isOnHomeInteriorHomepage() {
		String url = driver.getCurrentUrl().toLowerCase(Locale.ENGLISH);
		boolean urlOk = url.contains("home-interior") && !url.contains("/interior-designers-in-");
		// DOM markers from the live page: hero heading + breadcrumb tail "Home Interior".
		boolean domOk = !driver.findElements(heroHeading).isEmpty()
				&& !driver.findElements(breadcrumbHomeInterior).isEmpty();
		return urlOk && domOk;
	}

	public boolean isOnHomeInteriorSrp(String citySlug) {
		String url = driver.getCurrentUrl().toLowerCase(Locale.ENGLISH);
		return url.contains("interior-designers-in-" + citySlug.toLowerCase(Locale.ENGLISH));
	}

	public boolean isHeroVisible() {
		return !driver.findElements(heroHeading).isEmpty()
				&& !driver.findElements(heroSubHeading).isEmpty();
	}

	public boolean isWhyChooseUsVisible() {
		return !driver.findElements(whyChooseUsHeading).isEmpty();
	}

	public boolean isBeginYourDreamSpaceVisible() {
		// The LP renders after a fresh tab switch — wait briefly for it to mount.
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.presenceOfElementLocated(lpBeginYourDreamSpaceHeading));
		} catch (Exception ignored) { /* will fall through and return false */ }
		return !driver.findElements(lpBeginYourDreamSpaceHeading).isEmpty();
	}

	public String getLpSelectedCity() {
		if (driver.findElements(lpCityDropdownValue).isEmpty()) {
			return "";
		}
		return driver.findElement(lpCityDropdownValue).getText().trim();
	}

	public String getBreadcrumbTail() {
		if (driver.findElements(breadcrumbHomeInterior).isEmpty()) {
			return "";
		}
		return driver.findElement(breadcrumbHomeInterior).getText().trim();
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	// =====================================================================
	// Common form helpers (basic details, OTP)
	// =====================================================================

	public void fillBasicDetails(String name, String email, String mobile) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
		driver.findElement(emailField).sendKeys(email);
		driver.findElement(mobileField).sendKeys(mobile);
		safeClick(continueButton);
	}

	public void fetchAndSubmitOtp(String mobile) throws InterruptedException {
		Thread.sleep(2000);
		String otp;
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

		wait.until(ExpectedConditions.visibilityOfElementLocated(otpField));
		java.util.List<WebElement> otpInputs = driver.findElements(otpField);
		System.out.println("OTP inputs found: " + otpInputs.size() + ", OTP value: " + otp);

		if (otpInputs.size() > 1) {
			// 6-box style — send one digit per input
			for (int i = 0; i < otp.length() && i < otpInputs.size(); i++) {
				otpInputs.get(i).sendKeys(String.valueOf(otp.charAt(i)));
			}
		} else {
			otpInputs.get(0).sendKeys(otp);
		}

		safeClick(verifyOtpButton);

		// Wait for OTP screen to dismiss before returning
		try {
			new WebDriverWait(driver, Duration.ofSeconds(15))
					.until(ExpectedConditions.invisibilityOfElementLocated(otpHeading));
		} catch (Exception e) {
			System.out.println("OTP screen did not dismiss within 15s: " + e.getMessage());
		}
	}

	// =====================================================================
	// Homepage: Contact Form (Our Top Interior Designers)
	// =====================================================================

	public void clickContactNowFromTopDesigners() {
		// "Our Top Interior Designers" is a swiper carousel — pause autoplay, verify
		// navigation actually happened (URL change OR lead form heading visible).
		String startUrl = driver.getCurrentUrl();
		retryUntil(() -> {
			pauseSwiperCarousels();
			TestUtil.scrollToElement(driver, topInteriorDesignersSection);
			// elementToBeClickable also checks visibility — won't fire on rotated-out cards
			wait.until(ExpectedConditions.elementToBeClickable(contactNowCTA));
			safeClick(contactNowCTA);
			boolean navigated = new WebDriverWait(driver, Duration.ofSeconds(8))
					.until(d -> !d.getCurrentUrl().equals(startUrl)
							|| !d.findElements(leadFormHeading).isEmpty());
			if (navigated) {
				TestUtil.waitForPageToLoad(driver);
				return true;
			}
			return false;
		}, 4, 500, "'Contact Now' click did not open lead form");
	}

	public boolean isContactLeadFormOpen() {
		String url = driver.getCurrentUrl().toLowerCase(Locale.ENGLISH);
		boolean urlOk = url.contains("interior-lead-requirements");
		boolean headingOk = !driver.findElements(leadFormHeading).isEmpty();
		return urlOk && headingOk;
	}

	public boolean areContactFormInputsDisplayed() {
		// Brief wait so the assertion doesn't race the lazy form mount in same-tab flows
		// (Get Free Quotation / Request Callback). No-op if elements already present.
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(d ->
					!d.findElements(nameField).isEmpty()
					&& !d.findElements(emailField).isEmpty()
					&& !d.findElements(mobileField).isEmpty()
					&& !d.findElements(continueButton).isEmpty());
		} catch (Exception ignored) { /* fall through to direct check */ }
		return isElementDisplayed(nameField)
				&& isElementDisplayed(emailField)
				&& isElementDisplayed(mobileField)
				&& isElementDisplayed(continueButton);
	}

	public boolean isOtpScreenVisible() {
		return isElementDisplayed(otpHeading) && isElementDisplayed(otpField);
	}

	private boolean isElementDisplayed(By locator) {
		java.util.List<WebElement> els = driver.findElements(locator);
		return !els.isEmpty() && els.get(0).isDisplayed();
	}

	public void submitBudgetAndTimeline(String budget, String timeline) {
		// Timeline is rendered first on the lead-section form, then budget — order of clicks doesn't matter.
		safeClick(leadFormOption(timeline));
		safeClick(leadFormOption(budget));
		safeClick(continueButton);
	}

	public void skipBudgetAndTimeline() {
		safeClick(skipBudgetTimelineCTA);
	}

	public boolean isOnThankYouScreen() {
		return !driver.findElements(thankYouScreen).isEmpty();
	}

	/**
	 * Final Estimate page rendered after Budget/Timeline -> Continue.
	 * Identified by the .estimatewrapper container with the 3 price cards
	 * (Economical / Premium / Luxury) and the "Get these Estimations on your Email" CTA.
	 */
	public boolean isOnEstimatePage() {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(15))
					.until(ExpectedConditions.visibilityOfElementLocated(estimateWrapper));
		} catch (Exception ignored) {
			return false;
		}
		boolean wrapperOk = !driver.findElements(estimateWrapper).isEmpty();
		boolean headingOk = !driver.findElements(estimateHeading).isEmpty();
		boolean cardsOk = !driver.findElements(estimatePriceCards).isEmpty();
		boolean ctaOk = !driver.findElements(getEstimationByEmailButton).isEmpty();
		return wrapperOk && (headingOk || cardsOk || ctaOk);
	}

	/** Reads the confirmation headline, e.g. 'Your call is scheduled'. Empty if not present. */
	public String getThankYouMessage() {
		java.util.List<WebElement> els = driver.findElements(thankYouMessage);
		return els.isEmpty() ? "" : els.get(0).getText().trim();
	}

	/** Reads the scheduled-slot line, e.g. 'Saturday 09 May at 9.00 AM'. Empty if not present. */
	public String getScheduledSlotText() {
		java.util.List<WebElement> els = driver.findElements(thankYouDateTime);
		return els.isEmpty() ? "" : els.get(0).getText().trim();
	}

	/**
	 * Fills the MIQE Requirement form (step 1 of 3) and clicks Continue.
	 * @param projectName   Typed into the projectName autosuggest; first matching option in the
	 *                      &lt;select&gt; dropdown is picked (form rejects free text).
	 * @param locationName  Typed into the locationName autosuggest; first matching option picked.
	 * @param roomsCsv      Comma-separated rooms. Use 'Bedroom:N' / 'Bathroom:N' to set count
	 *                      via the +/- counter (e.g. "Living Room,Kitchen,Bedroom:2,Bathroom:1").
	 *                      Plain names ("Living Room", "Kitchen", "Other") toggle the checkbox.
	 * @param carpetArea    Carpet area in sqft (required)
	 * @param propertyValue Property value in lakhs (required)
	 */
	public void submitMiqeRequirement(String projectName, String locationName, String roomsCsv,
			String carpetArea, String propertyValue) {
		submitMiqeRequirement(projectName, locationName, roomsCsv, carpetArea, propertyValue, null);
	}

	/**
	 * Variant that also enables 'I have room wise sq. ft. dimensions' and fills per-room sizes.
	 * @param roomSizesCsv 'Living Room=120,Kitchen=80,Master Bedroom=150' — labels must match those
	 *                     rendered inside .reqForm__otherInfo. Pass null/empty to skip the section.
	 */
	public void submitMiqeRequirement(String projectName, String locationName, String roomsCsv,
			String carpetArea, String propertyValue, String roomSizesCsv) {
		fillAutosuggest(requirementProjectName, requirementProjectNameDropdown, projectName);
		// Location Name only appears when the typed project doesn't match an existing entry.
		// If user picks an existing project from the dropdown, location is derived and the field hides.
		if (isElementDisplayed(requirementLocationName)) {
			fillAutosuggest(requirementLocationName, requirementLocationNameDropdown, locationName);
		}
		selectRequirementRooms(roomsCsv);
		WebElement carpet = driver.findElement(requirementCarpetArea);
		carpet.clear();
		carpet.sendKeys(carpetArea);
		WebElement value = driver.findElement(requirementPropertyValue);
		value.clear();
		value.sendKeys(propertyValue);
		if (roomSizesCsv != null && !roomSizesCsv.trim().isEmpty()) {
			safeClick(requirementHasRoomSize);
			fillRoomWiseSizes(roomSizesCsv);
		}
		safeClick(requirementContinue);
	}

	private void fillRoomWiseSizes(String roomSizesCsv) {
		for (String raw : roomSizesCsv.split(",")) {
			String entry = raw.trim();
			if (entry.isEmpty() || !entry.contains("=")) {
				continue;
			}
			String[] parts = entry.split("=", 2);
			String roomLabel = parts[0].trim();
			String size = parts[1].trim();
			WebElement input = wait.until(
					ExpectedConditions.visibilityOfElementLocated(requirementRoomSizeInput(roomLabel)));
			input.clear();
			input.sendKeys(size);
		}
	}

	/** Backward-compatible no-arg variant: just clicks Continue (assumes form is pre-filled). */
	public void submitMiqeRequirement() {
		safeClick(requirementContinue);
	}

	/**
	 * Types into an autosuggest input, waits for the dropdown &lt;select&gt; to populate beyond
	 * the 'Please Select' placeholder, then picks the first option whose visible text contains
	 * the typed query (case-insensitive); falls back to the first real option if no match.
	 */
	private void fillAutosuggest(By inputLocator, By dropdownLocator, String query) {
		WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(inputLocator));
		input.clear();
		input.sendKeys(query);
		wait.until(d -> {
			java.util.List<WebElement> opts = d.findElements(dropdownLocator);
			if (opts.isEmpty()) return false;
			return new Select(opts.get(0)).getOptions().size() > 1;
		});
		Select select = new Select(driver.findElement(dropdownLocator));
		String q = query == null ? "" : query.toLowerCase(Locale.ENGLISH);
		for (WebElement opt : select.getOptions()) {
			String text = opt.getText();
			if (!"Please Select".equalsIgnoreCase(text.trim())
					&& text.toLowerCase(Locale.ENGLISH).contains(q)) {
				select.selectByVisibleText(text);
				return;
			}
		}
		// No partial match — fall back to first non-placeholder option.
		if (select.getOptions().size() > 1) {
			select.selectByIndex(1);
		}
	}

	public void skipMiqeRequirement() {
		safeClick(requirementSkip);
	}

	private void selectRequirementRooms(String roomsCsv) {
		if (roomsCsv == null || roomsCsv.trim().isEmpty()) {
			return;
		}
		for (String raw : roomsCsv.split(",")) {
			String entry = raw.trim();
			if (entry.isEmpty()) {
				continue;
			}
			if (entry.contains(":")) {
				String[] parts = entry.split(":", 2);
				String room = parts[0].trim();
				int count = Integer.parseInt(parts[1].trim());
				for (int i = 0; i < count; i++) {
					safeClick(requirementCounterPlus(room));
				}
			} else {
				safeClick(requirementRoomLabel(entry));
			}
		}
	}

	public void submitMiqeCustomize() {
		safeClick(customizeContinue);
	}

	/**
	 * Customize step variant: applies per-room component selections, then clicks Continue.
	 * Format: rooms separated by ';', within a room
	 *   '<RoomName>|<ComponentTitle>=<Variant>|<ComponentTitle>=<Variant>'
	 * Example:
	 *   "Living Room|TV Unit=TV Unit With Backpanel|False Ceiling=Full Coverage;Kitchen|Kitchen Layout=L Shape"
	 * Defaults stay as-is for any component not listed.
	 */
	public void submitMiqeCustomize(String customizationsSpec) {
		applyCustomizations(customizationsSpec);
		safeClick(customizeContinue);
	}

	public void skipMiqeCustomize() {
		safeClick(customizeSkip);
	}

	public void selectCustomizeRoom(String roomName) {
		safeClick(customizeRoomTab(roomName));
	}

	public void selectCustomizeVariant(String componentTitle, String variantValue) {
		safeClick(customizeVariantCard(componentTitle, variantValue));
	}

	private void applyCustomizations(String spec) {
		if (spec == null || spec.trim().isEmpty()) {
			return;
		}
		for (String roomBlock : spec.split(";")) {
			String[] parts = roomBlock.split("\\|");
			if (parts.length < 2) {
				continue;
			}
			selectCustomizeRoom(parts[0].trim());
			for (int i = 1; i < parts.length; i++) {
				String entry = parts[i].trim();
				if (entry.isEmpty() || !entry.contains("=")) {
					continue;
				}
				String[] kv = entry.split("=", 2);
				selectCustomizeVariant(kv[0].trim(), kv[1].trim());
			}
		}
	}

	public boolean areEstimatesDisplayed() {
		return !driver.findElements(estimateLuxuryCardType).isEmpty()
				&& !driver.findElements(estimatePremiumCardType).isEmpty()
				&& !driver.findElements(estimateClassicCardType).isEmpty();
	}

	public void savePreference() {
		safeClick(savePreferenceCTA);
	}

	public void clickExploreBrand() {
		safeClick(exploreBrandCTA);
	}

	/** Saves preference on a specific brand card ('Luxury', 'Premium', or 'Classic'). */
	public void savePreferenceOnBrand(String brand) {
		WebElement card = driver.findElement(estimateBrandCard(brand));
		card.findElement(By.xpath(".//span[contains(@class,'pt__estimate--preference-cta')]")).click();
	}

	/** Clicks Explore Brands on a specific brand card. */
	public void exploreBrandOnCard(String brand) {
		WebElement card = driver.findElement(estimateBrandCard(brand));
		card.findElement(By.xpath(".//span[contains(@class,'pt__estimate--explore-btn')]")).click();
	}

	/** Clicks the bottom red Continue button on the Get Estimate page to advance to the scheduler. */
	public void clickEstimateContinue() {
		safeClick(estimateContinueButton);
	}

	public boolean isEstimateMainHeadingVisible() {
		return !driver.findElements(estimateMainHeading).isEmpty();
	}

	/**
	 * Per TC_15: clicking the bottom red 'Continue' on Get Estimate navigates to
	 * interior-lead-requirements?showSchedule=true. The 'Select Time' section reveals only
	 * after a date is picked; time slots are filtered by Morning/Afternoon/Evening chips, and
	 * past slots for 'Today' render as disabled radios (which we skip).
	 *
	 * @param date  Day label ('Today', 'Sat', 'Mon', ...) OR numeric date ('8', '11').
	 * @param time  Time slot value, e.g. '3.00 PM'. The active period chip is auto-switched
	 *              if the slot belongs to a different period. Pass null/empty to skip time selection.
	 */
	public void scheduleExperienceCenterVisit(String date, String time) {
		clickEstimateContinue();
		wait.until(ExpectedConditions.visibilityOfElementLocated(schedulerHeading));
		safeClick(schedulerDateTile(date));
		if (time != null && !time.trim().isEmpty()) {
			selectSchedulerTime(time.trim());
		}
		safeClick(schedulerSubmit);
	}

	private void selectSchedulerTime(String time) {
		// If the slot isn't visible under the currently active period chip, cycle through
		// Morning → Afternoon → Evening until the (non-disabled) radio for this value exists.
		if (driver.findElements(schedulerTimeRadio(time)).isEmpty()) {
			for (String period : new String[] { "Morning", "Afternoon", "Evening" }) {
				safeClick(schedulerPeriodChip(period));
				if (!driver.findElements(schedulerTimeRadio(time)).isEmpty()) {
					break;
				}
			}
		}
		safeClick(schedulerTimeLabel(time));
	}

	public boolean isSchedulerVisible() {
		return !driver.findElements(schedulerHeading).isEmpty();
	}

	public void skipScheduler() {
		safeClick(schedulerSkip);
	}

	// =====================================================================
	// Quick Estimate: Full House
	// =====================================================================

	public void openFullHouseEstimator() {
		TestUtil.scrollToElement(driver, quoteRow);
		safeClick(fullHouseCard);
		TestUtil.waitForPageToLoad(driver);
	}

	public void selectFullHouseBhk(String bhk) {
		selectFullHouseBhk(bhk, "Small");
	}

	public void selectFullHouseBhk(String bhk, String size) {
		safeClick(bhkOption(bhk));
		// After clicking the BHK card, a sub-options panel (Small/Large) expands
		// inside it. 3+ BHK does not have sub-options, so the wait will time out
		// quickly and we move on.
		if (size != null && !size.trim().isEmpty()) {
			try {
				new WebDriverWait(driver, Duration.ofSeconds(5))
						.until(ExpectedConditions.elementToBeClickable(bhkSizeOption(size)));
				safeClick(bhkSizeOption(size));
			} catch (Exception e) {
				System.out.println("BHK size sub-option '" + size + "' not available for "
						+ bhk + " — skipping (this is expected for 3+ BHK).");
			}
		}
		safeClick(continueButton);
	}

	// =====================================================================
	// Quick Estimate: Kitchen & Wardrobes
	// =====================================================================

	public void openKitchenWardrobeEstimator() {
		TestUtil.scrollToElement(driver, quoteRow);
		safeClick(kitchenWardrobeCard);
		TestUtil.waitForPageToLoad(driver);
	}

	public void selectKitchenType(String type) {
		selectKitchenType(type, "Small");
	}

	public void selectKitchenType(String type, String size) {
		safeClick(kitchenTypeOption(type));
		if (size != null && !size.trim().isEmpty()) {
			safeClick(kitchenSizeOption(size));
		}
		safeClick(continueButton);
	}

	/**
	 * Sets the wardrobe count by clicking the "+" button N times.
	 * Does NOT click Continue — the page also requires a size selection
	 * before Continue is accepted (see {@link #submitWardrobeRequirement}).
	 */
	public void selectWardrobeCount(String count) {
		int target = Integer.parseInt(count.trim());
		wait.until(ExpectedConditions.visibilityOfElementLocated(wardrobeCountValueDisplay));
		int current = currentWardrobeCount();
		while (current < target) {
			safeClick(wardrobeCountIncreaseButton);
			int next = currentWardrobeCount();
			if (next == current) break; // safety: counter didn't advance
			current = next;
		}
		System.out.println("Wardrobe count set to: " + current + " (target was " + target + ")");
	}

	private int currentWardrobeCount() {
		try {
			String txt = driver.findElement(wardrobeCountValueDisplay).getText().trim();
			return Integer.parseInt(txt);
		} catch (Exception e) {
			return 0;
		}
	}

	/** Selects a wardrobe size (Small / Medium / Large). Does NOT click Continue. */
	public void selectWardrobeSize(String size) {
		safeClick(wardrobeSizeOption(size));
	}

	/** Submits the wardrobe page (count + size both required) and lands on Budget/Timeline. */
	public void submitWardrobeRequirement(String count, String size) {
		selectWardrobeCount(count);
		selectWardrobeSize(size);
		safeClick(continueButton);
	}

	// =====================================================================
	// Internal Expo Banner
	// =====================================================================

	// =====================================================================
	// How it works → Get Free Quotation
	// =====================================================================

	/**
	 * Scrolls directly to the "Get Free Quotation" CTA, clicks, and waits for the lead form
	 * to appear in the same tab. Both this CTA and Request Callback open the form inline
	 * (no new tab), so we just wait for the form heading + Name input to materialise.
	 */
	public void clickGetFreeQuotation() {
		clickCtaAndWaitForLeadForm(getFreeQuotationCTA);
	}

	/** Same-tab CTA opening the inline lead form. See {@link #clickGetFreeQuotation}. */
	public void clickRequestCallback() {
		clickCtaAndWaitForLeadForm(requestCallbackCTA);
	}

	/**
	 * Shared helper for inline-form CTAs that open in the same tab. Scrolls to the CTA
	 * itself (not just the section header), clicks, then waits up to 15s for the lead form
	 * to actually render (URL change OR form heading OR Name input present).
	 */
	private void clickCtaAndWaitForLeadForm(By ctaLocator) {
		String startUrl = driver.getCurrentUrl();
		retryUntil(() -> {
			pauseSwiperCarousels();
			// Scroll to the BUTTON itself, not the section title — guarantees CTA is in viewport.
			wait.until(ExpectedConditions.presenceOfElementLocated(ctaLocator));
			WebElement cta = driver.findElement(ctaLocator);
			((JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center', behavior:'instant'});", cta);
			sleepQuiet(300);
			wait.until(ExpectedConditions.elementToBeClickable(ctaLocator));
			safeClick(ctaLocator);
			try {
				new WebDriverWait(driver, Duration.ofSeconds(20)).until(d ->
						!d.findElements(nameField).isEmpty()
						&& !d.findElements(emailField).isEmpty()
						&& !d.findElements(mobileField).isEmpty()
						&& !d.findElements(continueButton).isEmpty());
				new WebDriverWait(driver, Duration.ofSeconds(8))
						.until(ExpectedConditions.visibilityOfElementLocated(nameField));
				TestUtil.waitForPageToLoad(driver);
				return true;
			} catch (org.openqa.selenium.TimeoutException te) {
				// Click missed → URL still same → retry whole flow.
				// URL changed but form still mounting → give grace, accept.
				if (!driver.getCurrentUrl().equals(startUrl)) {
					new WebDriverWait(driver, Duration.ofSeconds(10))
							.until(ExpectedConditions.visibilityOfElementLocated(nameField));
					TestUtil.waitForPageToLoad(driver);
					return true;
				}
				return false;
			}
		}, 4, 500, "CTA click did not open full lead form: " + ctaLocator);
	}

	public void clickBookYourSpotOnExpoBanner() {
		TestUtil.scrollToElement(driver, expoBannerSection);
		wait.until(ExpectedConditions.elementToBeClickable(bookYourSpotCTA));
		safeClick(bookYourSpotCTA);
		TestUtil.waitForPageToLoad(driver);
	}

	// =====================================================================
	// BHK pages
	// =====================================================================

	public void openBhkPage(String bhk) {
		String parentHandle = driver.getWindowHandle();
		// One Stop Shop section sits below a lazy-loading swiper; the scroll+click is
		// wrapped in a stale retry because the swiper sometimes re-renders mid-scroll.
		runWithStaleRetry(() -> {
			TestUtil.scrollToElement(driver, oneStopShopSection);
			wait.until(ExpectedConditions.presenceOfElementLocated(bhkCard(bhk)));
			safeClick(bhkCard(bhk));
		}, 3);
		TabSwitch.switchToNewTabIfAvailable(driver, parentHandle);
		TestUtil.waitForPageToLoad(driver);
	}

	public boolean isOnBhkInteriorDesignPage(String bhk) {
		String n = bhk.trim().toLowerCase(Locale.ENGLISH);
		String url = driver.getCurrentUrl().toLowerCase(Locale.ENGLISH);
		return url.contains("/home-interior/" + n + "bhk-interior-design");
	}

	public int getBhkResultCardCount() {
		return driver.findElements(By.xpath("//div[contains(@class,'intsrp__cards')]/div[contains(@class,'intsrp__card')]")).size();
	}

	// ---------------------------------------------------------------------
	// BHK Interior Design SRP page (post-click landing page)
	// ---------------------------------------------------------------------

	/** Reads the H1 heading on the BHK SRP, e.g. "4 BHK Home Interior Design Services". Empty if not present. */
	public String getBhkSrpPageTitle() {
		java.util.List<WebElement> els = driver.findElements(By.cssSelector("h1.intsrp--pageTitle"));
		return els.isEmpty() ? "" : els.get(0).getText().trim();
	}

	/** Reads the active breadcrumb leaf, e.g. "4 BHK Interior Design Services". Empty if not present. */
	public String getBhkSrpBreadcrumb() {
		java.util.List<WebElement> els = driver.findElements(By.cssSelector("ul.mbdes__breadcrumbs__list li.active"));
		return els.isEmpty() ? "" : els.get(0).getText().trim();
	}

	/** Whether the pagination block is rendered at the bottom of the SRP. */
	public boolean isBhkSrpPaginationVisible() {
		java.util.List<WebElement> els = driver.findElements(By.cssSelector("div.mb-pagination ul.mb-pagination__list"));
		return !els.isEmpty() && els.get(0).isDisplayed();
	}

	/** Whether the "Instantly Estimate your Interiors Budget" right-sidebar widget is rendered. */
	public boolean isInstantlyEstimateWidgetVisible() {
		java.util.List<WebElement> els = driver.findElements(By.cssSelector("div.esmated-bnnr"));
		return !els.isEmpty() && els.get(0).isDisplayed();
	}

	// ---------------------------------------------------------------------
	// Interior Design Solutions for You — three carousels
	//   "Popular Home Interior Design Ideas"
	//   "Browse Our Trending Interior Designs"
	//   "Latest Home Interior Design trends"
	// ---------------------------------------------------------------------

	/** Whether the section's main heading "Interior Design Solutions for You" is rendered. */
	public boolean isInteriorDesignSolutionsHeadingVisible() {
		java.util.List<WebElement> els = driver.findElements(
				By.xpath("//h2[contains(@class,'intds__latstblog__title') and normalize-space()='Interior Design Solutions for You']"));
		return !els.isEmpty();
	}

	/** Whether a specific sub-heading inside the Interior Design Solutions section is rendered. */
	public boolean isInteriorDesignSubHeadingVisible(String subHeading) {
		java.util.List<WebElement> els = driver.findElements(
				By.xpath("//h2[contains(@class,'intds__cardblog__title') and normalize-space()='" + subHeading + "']"));
		return !els.isEmpty();
	}

	/**
	 * Clicks an Interior Design card by its visible title and opens its destination in a new tab.
	 * Cards in this section use target="_blank"; to make the new-tab open deterministic across
	 * browsers, we read the href and open it via window.open(_, '_blank') instead of relying on
	 * the native click bubbling through.
	 */
	public void clickInteriorDesignCard(String cardTitle) {
		String parentHandle = driver.getWindowHandle();
		By cardLink = By.xpath(
				"//a[contains(@class,'intds__latstblog__card__title') and normalize-space()='" + cardTitle + "']");

		// Stop carousel auto-rotation first so the DOM doesn't mutate under us.
		pauseSwiperCarousels();

		// Swiper carousels re-render aggressively (auto-rotate / lazy-load), so we read the href
		// inside a retry loop and re-locate the element on every attempt to avoid stale references.
		String href = readHrefWithStaleRetry(cardLink, 4);
		if (href == null || href.isEmpty()) {
			throw new RuntimeException("Could not read href for card: " + cardTitle);
		}

		// Deterministically open in a new tab via JS — works regardless of click event quirks
		// and is immune to swiper DOM mutation.
		((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", href);

		boolean switched = TabSwitch.switchToNewTabIfAvailable(driver, parentHandle);
		if (!switched) {
			// Fallback: if no new tab opened, click the link directly so the test isn't blocked.
			safeClick(cardLink);
			TabSwitch.switchToNewTabIfAvailable(driver, parentHandle);
		}
		TestUtil.waitForPageToLoad(driver);
	}

	/**
	 * Reads the href attribute of an element with retry on StaleElementReferenceException.
	 * Re-locates the element on each attempt so the caller never holds a cached WebElement.
	 */
	private String readHrefWithStaleRetry(By locator, int maxAttempts) {
		for (int i = 0; i < maxAttempts; i++) {
			try {
				pauseSwiperCarousels();
				TestUtil.scrollToElement(driver, locator);
				WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
				String href = link.getAttribute("href");
				if (href != null && !href.isEmpty()) {
					return href;
				}
			} catch (StaleElementReferenceException sere) {
				sleepQuiet(300);
			}
		}
		return null;
	}

	/**
	 * Whether the current URL contains the given slug (case-insensitive). Tolerates
	 * "design" <-> "designs" variants and accepts nested category URLs like
	 * "/home-interior/kitchen-designs-idrdip/l-shape-kitchen-design-idrdip" — we just
	 * verify the slug appears anywhere under /home-interior/.
	 */
	public boolean isOnInteriorDesignSlugPage(String slug) {
		String url = driver.getCurrentUrl().toLowerCase(Locale.ENGLISH);
		if (!url.contains("/home-interior/")) {
			return false;
		}
		String s = slug.toLowerCase(Locale.ENGLISH);
		String pluralVariant = s.replace("-design-", "-designs-");
		String singularVariant = s.replace("-designs-", "-design-");
		return url.contains(s) || url.contains(pluralVariant) || url.contains(singularVariant);
	}

	/**
	 * Count of result cards rendered on the Design Ideas SRP destination page
	 * (e.g. /home-interior/bathroom-design-idrdip). Uses {@code .disrp__cards > .disrp__card}.
	 */
	public int getDesignIdeasCardCount() {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(
					ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.disrp__cards")));
		} catch (Exception ignored) {
			return 0;
		}
		return driver.findElements(By.cssSelector("div.disrp__cards > div.disrp__card")).size();
	}

	/** Whether the "One Stop Shop For Home Interiors For All Home Sizes" section is visible on the homepage. */
	public boolean isOneStopShopSectionVisible() {
		java.util.List<WebElement> els = driver.findElements(oneStopShopSection);
		return !els.isEmpty() && els.get(0).isDisplayed();
	}

	/** Number of BHK cards rendered in the One Stop Shop section. Expected: 4 (1/2/3/4 BHK). */
	public int getOneStopShopBhkCardCount() {
		TestUtil.scrollToElement(driver, oneStopShopSection);
		return driver.findElements(oneStopShopAllBhkCards).size();
	}

	/** Whether a specific BHK card (1/2/3/4) is present in the One Stop Shop section. */
	public boolean isBhkCardPresent(String bhk) {
		return !driver.findElements(bhkCard(bhk)).isEmpty();
	}

	/**
	 * Reads the visible "N Designs" line under a BHK card.
	 * Returns the trimmed text (e.g. "15 Designs"), or empty if not present.
	 * Pauses carousels and retries on StaleElementReferenceException.
	 */
	public String getBhkDesignCountText(String bhk) {
		pauseSwiperCarousels();
		for (int attempt = 0; attempt < 3; attempt++) {
			try {
				java.util.List<WebElement> els = driver.findElements(bhkDesignCount(bhk));
				return els.isEmpty() ? "" : els.get(0).getText().trim();
			} catch (StaleElementReferenceException sere) {
				sleepQuiet(300);
			}
		}
		java.util.List<WebElement> els = driver.findElements(bhkDesignCount(bhk));
		return els.isEmpty() ? "" : els.get(0).getText().trim();
	}
}
