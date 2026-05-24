package MsitePages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;

import utils.ScrollUtils;

public class MsitePlotSRPPage {

	WebDriver driver;
	WebDriverWait wait;
	private ScrollUtils scrollUtils;

	public MsitePlotSRPPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.scrollUtils = new ScrollUtils(driver, 20);
	}

	By clickOnSearch = By.xpath("(//div[@class='mb-search__title'])[2]");
	By clickOnPlot = By.xpath("//div[contains(@class,'search-filter__tab__item') and normalize-space()='Plot']");
	By clickOnCity = By.xpath("//div[@class='auto-suggest__tag-text']");
	By closeCrossCity = By.xpath("//div[@class='auto-suggest__tag-close']");
	By clickOninternalSearch = By.xpath("//input[@class='auto-suggest__input topCityLocality']");
	By giveCityName = By.xpath("//div[@class='auto-suggest__drop-down__item']");
	By giveCityText = By.xpath("//li[contains(@onclick,'pickLocation')]");
	By clickOnDoneCTA = By.xpath("//div[@class='search-filter__done']");
	By clickOnViewProerty = By.xpath("//div[@class='search-filter__btn']");
	By CheckHeader = By.xpath("//div[contains(@class,'mb-srp-m__card__topHeading1')]");

	By clickOnTopLocality = By.id("smarttopZone");
	By clickOnItCorridor = By.xpath("(//label[@class='filter__common__component__item__label'])[2]");
	By clickOnApply = By.xpath("//div[@class='mb-srp__action--btn bottom-sticky-filter__btn-apply']");

	By clickOnPurpose = By.id("smarttopPurpose");
	By clickOnYes = By.xpath("//label[@for='zone_purposeY']");
	By clickonNo = By.xpath("//label[@for='zone_purposeN']");
	By clickOnCoveredArea = By.id("smarttopAreaUnit");
	By clickOnMinArea = By.xpath("(//select[contains(@class,'filter-budget__select')])[1]");
	By clickOnMaxArea = By.xpath("(//select[contains(@class,'filter-budget__select')])[2]");
	By coveredAreaApply = By.xpath("(//div[@class='mb-srp__action--btn bottom-sticky-filter__btn-apply'])[3]");
	By min15Lac = By.xpath("//option[@value='1500000']");
	By max20Lac = By.xpath("//option[@value='2000000']");

	By clickOnBudget = By.id("smarttopBudget");
//	By clickOnminBudget = By.xpath("(//*[contains(text(),'Min')])[4]");
//	By clickOnMaxBudget = By.xpath("(//*[contains(text(),'Max')])[4]");

	By clickOnminBudget = By.xpath("(//select[contains(@class,'filter-budget__select')])[1]");
	By clickOnMaxBudget = By.xpath("(//select[contains(@class,'filter-budget__select')])[2]");
	By BudgetApply = By.xpath("(//div[@class='mb-srp__action--btn bottom-sticky-filter__btn-apply'])[4]");

	By clickOnOwner = By.id("smarttopOwner");
	By clickOnGated = By.id("smarttopGateComm");
	By clickOnBuilderPlot = By.id("smarttopBuilderPlots");
	By clickOnEastFacing = By.id("smarttopFacing");
	By clickOnCornorPlot = By.xpath("(//*[contains(text(),'Corner Plot')])");
	By clickOnHideViewed = By.id("smarttopHideviewed");

	By firstCardPrice = By.xpath("(//div[contains(@class,'mb-srp-m__card')]//div[contains(@class,'price')])[1]");
	By firstCard = By.xpath("(//div[contains(@class,'mb-srp-m__card__container')])[1]");

	By srpPrice = By.xpath("(//div[contains(@class,'mb-srp-m__card__info')]//span[contains(text(),'₹')]/parent::*)[1]");
	By ldpPrice = By.xpath("//div[contains(@class,'ldp-m__dtl__price')]");

	By getPhoneNo = By.xpath("(//span[contains(text(),'Get Phone No.')])");
	By get10thPhoneNo = By.xpath("(//span[contains(text(),'Get Phone No.')])[7]");
	By register = By.xpath("(//*[contains(text(),'Register on Magicbricks')])");

	By contactOwnerCTA = By.xpath("(//span[contains(text(),'Contact Owner')])");

	By goTOFloatingBudgetFilter = By.xpath("(//*[contains(text(),'Set your budget range')])");
	By applyBudget = By.xpath("(//*[contains(text(),'Apply Budget')])");

	By goToAuthoroties = By.xpath("(//div[contains(text(),'Select Plots approved by Authorities')])");
	By clickOnBiappa = By.xpath("(//label[contains(text(),'BIAAPA')])");

	By clickOnButtomBudget = By.xpath("//div[@class='smart-filter-bottom__item bottom-budget']");
	By clickOnBottonBudgetApply = By.xpath("//div[@class='mb-srp__action--btn bottom-sticky-filter__btn-apply']");

	By clickOnBottomPlotType = By.xpath("//*[contains(text(),'Plot Type')]");
	By clickOnCommercial = By.xpath("(//label[@class='filter__common__component__item__label'])[2]");

	By clickOnBottomLocality = By.xpath("//div[@class='smart-filter-bottom__item bottom-locality']");
	By clickOnAddMore = By.xpath("//input[@placeholder='Add More']");
	By selectCity = By.xpath("//div[@class='recent-proj-loc__wrap__item']");
	By clickOnDone = By.xpath("//*[contains(text(),'Done')]");

	By clickOnBottomSort = By.xpath("//div[contains(@class, 'bottom-sort-filter')]/span[@id=\"sortFilterCountId\"]");
	By clickOnlowToHigh = By.xpath("(//label[@class='filter__common__component__item__label'])[2]");
	By clickOnAgent = By.xpath("(//label[@class='filter__common__component__item__label'])[8]");

	By postProperty = By.xpath("//a[@class='mb-header__pp-link']");
	By landingofPostProperty = By.id("submitPropertyForm");

	By shortlistIcon = By.xpath("//span[@class='mb-srp-m__card__sort--icon']");
	By verifyShortlist = By.xpath("//span[@class='mb-button primary-btn large-btn  ']");

	By topShortlist = By.xpath("//span[@class='gg-heart']");

	By verifyNext = By.id("btnStep1");

	By clickOnShareIcon = By.xpath("//span[@class='mb-srp-m__card__share']");
	By verifyShareHeader = By.xpath("//div[@class='sort-popup__header__desc']");

	By clickOnAddmore = By.xpath("//span[@class='mb-srp-m__card--desc--readmore']");
	By verifyAddMore = By.xpath("//a[@class='view-property-link']");

	By clickOnViewOnMap = By.xpath("//div[@class='mb-srp-m__card__map--link']");
	By verifyclickOnMap = By.xpath("//span[@class='mb-map-m__pCard__action__cta']");

	By scrollToCorridorSection = By
			.xpath("//*[contains(text(),'Invest in Plot Investment Corridors* with high growth potential')]");
	By clickOnSeeAllPlots = By.xpath("//div[@class='mb-srp-m__card--actionText']");

	// By exploreCorridor = By.xpath("//*[contains(text(),'Explore Investment
	// Corridors')]");

	// By exploreCorridor =
	// By.xpath("//div[contains(@class,'mb-srp-m__card')]//*[contains(text(),'Explore')]");
	By anchorElement = By.xpath("//div[contains(@class,'mb-srp-m__bhk-prop')]");

	By exploreCorridor = By.xpath("//div[contains(@class,'mb-srp-m__card--actionText')]");

	// Methods

	public void VerifyPlotTab() {
		wait.until(ExpectedConditions.elementToBeClickable(clickOnSearch)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnPlot)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnCity)).click();
		wait.until(ExpectedConditions.elementToBeClickable(closeCrossCity)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOninternalSearch)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOninternalSearch)).sendKeys("Bangalore");
		wait.until(ExpectedConditions.elementToBeClickable(giveCityName)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnDoneCTA)).click();
		scrollUtils.scrollUntilVisible(clickOnViewProerty);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(clickOnViewProerty));

	}

	public boolean isSearchResultCorrect() {
		String headerText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText()
				.toLowerCase();
		System.out.println("Header Text: " + headerText);
		return headerText.contains("plots for sale");
	}

	public int topLocality() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnTopLocality);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(clickOnTopLocality));

		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(clickOnItCorridor));

		JavascriptExecutor jd = (JavascriptExecutor) driver;
		jd.executeScript("arguments[0].click();", driver.findElement(clickOnApply));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int topPurpose() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnPurpose);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(clickOnPurpose));

		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(clickOnYes));

		JavascriptExecutor jd = (JavascriptExecutor) driver;
		jd.executeScript("arguments[0].click();", driver.findElement(clickOnApply));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int topPurposeNo() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnPurpose);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(clickOnPurpose));

		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(clickonNo));

		JavascriptExecutor jd = (JavascriptExecutor) driver;
		jd.executeScript("arguments[0].click();", driver.findElement(clickOnApply));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyCoveredAreaFilter() throws InterruptedException {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnCoveredArea);

		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(clickOnCoveredArea));

		Thread.sleep(3000);
		WebElement minElement = wait.until(ExpectedConditions.presenceOfElementLocated(clickOnMinArea));
		Select minSelect = new Select(minElement);
		minSelect.selectByValue("2000");

		WebElement maxElement = wait.until(ExpectedConditions.presenceOfElementLocated(clickOnMaxArea));
		Select maxSelect = new Select(maxElement);
		maxSelect.selectByValue("10000");

		scrollUtils.scrollUntilVisible(coveredAreaApply);

		JavascriptExecutor CA = (JavascriptExecutor) driver;
		CA.executeScript("arguments[0].click();", driver.findElement(coveredAreaApply));

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyBudget() throws InterruptedException {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnBudget);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnBudget));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);
		Thread.sleep(2000);
		WebElement min = wait.until(ExpectedConditions.visibilityOfElementLocated(min15Lac));
		min.click();
		scrollUtils.scrollUntilVisible(max20Lac);
		WebElement max = wait.until(ExpectedConditions.visibilityOfElementLocated(max20Lac));
		max.click();
		wait.until(ExpectedConditions.elementToBeClickable(BudgetApply)).click();

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyOwner() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnOwner);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyGatedCommunity() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnGated);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnGated));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyBuilderPLot() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnBuilderPlot);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnBuilderPlot));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyEastFacing() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnEastFacing);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnEastFacing));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyCornorPlot() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnCornorPlot);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnCornorPlot));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyHideViewed() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnHideViewed);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnHideViewed));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount || updatedText.length() > 0;

		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public boolean verifyPriceAfterOpeningCard() {
		scrollUtils.scrollUntilVisible(srpPrice);
		WebElement srpPriceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(srpPrice));
		String srpPrice = srpPriceElement.getAttribute("innerText").replaceAll("[^0-9.]", "");
		System.out.println("SRP Price: " + srpPrice);

		scrollUtils.scrollUntilVisible(firstCard);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(firstCard));

		WebElement ldpPriceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(ldpPrice));

		String ldpPrice = ldpPriceElement.getAttribute("innerText").replaceAll("[^0-9.]", "");

		System.out.println("LDP Price: " + ldpPrice);

		return ldpPrice.contains(srpPrice);
	}

	public boolean verifyGetPhoneNO() {
		scrollUtils.scrollUntilVisible(getPhoneNo);
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(getPhoneNo));
		wait.until(ExpectedConditions.visibilityOfElementLocated(register));
		return driver.findElement(register).isDisplayed();
	}

	public boolean verifyContactOwner() {
		scrollUtils.scrollUntilVisible(contactOwnerCTA);
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(contactOwnerCTA));
		wait.until(ExpectedConditions.visibilityOfElementLocated(register));
		return driver.findElement(register).isDisplayed();
	}

	public int verifyFloatingBUdgetFilter() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(goTOFloatingBudgetFilter);

		WebElement min = wait.until(ExpectedConditions.visibilityOfElementLocated(min15Lac));
		min.click();

		WebElement max = wait.until(ExpectedConditions.visibilityOfElementLocated(max20Lac));
		max.click();

		wait.until(ExpectedConditions.elementToBeClickable(BudgetApply)).click();

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyAuthorities() {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(goToAuthoroties);
		scrollUtils.scrollUntilVisible(clickOnBiappa);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBiappa)).click();

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public void scrollToBottomTwice() {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		long initialHeight = (long) js.executeScript("return document.body.scrollHeight");
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		wait.until(driver -> {
			long newHeight = (long) js.executeScript("return document.body.scrollHeight");
			return newHeight > initialHeight;
		});

		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		System.out.println("Scrolled to bottom twice successfully.");
	}

	/*
	 * public int verifyBottomBUdgetFilter() { String beforeText =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).
	 * getText(); String beforeNumber = beforeText.replaceAll("[^0-9]", ""); int
	 * beforeCount = Integer.parseInt(beforeNumber);
	 * System.out.println("Before Count: " + beforeCount);
	 * 
	 * scrollUtils.scrollUntilVisible(clickOnButtomBudget); JavascriptExecutor j =
	 * (JavascriptExecutor) driver; j.executeScript("arguments[0].click();",
	 * driver.findElement(clickOnButtomBudget));
	 * 
	 * scrollUtils.scrollUntilVisible(min15Lac);
	 * 
	 * WebElement min =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(min15Lac));
	 * min.click();
	 * 
	 * WebElement max =
	 * wait.until(ExpectedConditions.visibilityOfElementLocated(max20Lac));
	 * max.click();
	 * 
	 * scrollUtils.scrollUntilVisible(clickOnBottonBudgetApply);
	 * 
	 * JavascriptExecutor budget = (JavascriptExecutor) driver;
	 * budget.executeScript("arguments[0].click();",
	 * driver.findElement(clickOnBottonBudgetApply));
	 * 
	 * wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader,
	 * beforeText)));
	 * 
	 * wait.until(driver -> { String updatedText =
	 * driver.findElement(CheckHeader).getText(); String updatedNumber =
	 * updatedText.replaceAll("[^0-9]", ""); int updatedCount =
	 * Integer.parseInt(updatedNumber); return updatedCount != beforeCount; });
	 * 
	 * String afterText = driver.findElement(CheckHeader).getText(); String
	 * afterNumber = afterText.replaceAll("[^0-9]", ""); int afterCount =
	 * Integer.parseInt(afterNumber);
	 * 
	 * System.out.println("After Count: " + afterCount); return afterCount; }
	 */
	
	public int verifyBottomBUdgetFilter() {

	    String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
	    int beforeCount = Integer.parseInt(beforeText.replaceAll("[^0-9]", ""));
	    System.out.println("Before Count: " + beforeCount);

	    scrollUtils.scrollUntilVisible(clickOnButtomBudget);

	    // Budget filter click (stale safe)
	    wait.until(driver -> {
	        try {
	            WebElement el = driver.findElement(clickOnButtomBudget);
	            el.click();
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    });

	    scrollUtils.scrollUntilVisible(min15Lac);

	    // Min
	    wait.until(driver -> {
	        try {
	            driver.findElement(min15Lac).click();
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    });

	    // Max
	    wait.until(driver -> {
	        try {
	            driver.findElement(max20Lac).click();
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    });

	    // Apply
	    wait.until(driver -> {
	        try {
	            driver.findElement(clickOnBottonBudgetApply).click();
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    });

	    // Wait for UI stable
	    wait.until(driver -> {
	        String text = driver.findElement(CheckHeader).getText();
	        return text != null && !text.trim().isEmpty();
	    });

	    int afterCount = Integer.parseInt(
	        driver.findElement(CheckHeader).getText().replaceAll("[^0-9]", "")
	    );

	    System.out.println("After Count: " + afterCount);
	    return afterCount;
	}
	public int verifyBottomPlotType() throws InterruptedException {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		Thread.sleep(3000);
		scrollUtils.scrollUntilVisible(clickOnBottomPlotType);
		WebElement plotType = wait.until(ExpectedConditions.elementToBeClickable(clickOnBottomPlotType));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", plotType);

		WebElement plotTypes = wait.until(ExpectedConditions.elementToBeClickable(clickOnCommercial));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", plotTypes);

		scrollUtils.scrollUntilVisible(clickOnBottonBudgetApply);
		WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(clickOnBottonBudgetApply));
		apply.click();

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));
		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyBottomLocalityfilter() throws InterruptedException {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(clickOnBottomLocality);
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnBottomLocality)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnAddMore)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(selectCity)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnDone)).click();
		wait.until(ExpectedConditions.elementToBeClickable(clickOnBottonBudgetApply)).click();

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;
	}

	public int verifyBottomSortFilter() throws InterruptedException {
		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		Thread.sleep(2000);
		WebElement parentDiv = driver.findElement(By.className("bottom-sort-filter"));
		parentDiv.click();

		Thread.sleep(2000);
		scrollUtils.scrollUntilVisible(clickOnlowToHigh);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnlowToHigh)).click();

		WebElement minDropdown = driver
				.findElement(By.xpath("//div[contains(@class, 'min')]//select[@class='filter-budget__select']"));
		Select selectMin = new Select(minDropdown);
		selectMin.selectByVisibleText("₹ 15 Lac");

		WebElement maxDropdown = driver
				.findElement(By.xpath("//div[contains(@class, 'max')]//select[@class='filter-budget__select']"));
		Select selectMax = new Select(maxDropdown);
		selectMax.selectByVisibleText("₹ 20 Lac");

		WebElement areaMinDropdown = driver
				.findElement(By.xpath("(//div[contains(@class, 'min')]//select[@class='filter-budget__select'])[3]"));
		Select selectAreaMin = new Select(areaMinDropdown);
		selectAreaMin.selectByVisibleText("1000");

		WebElement areaMaxDropdown = driver
				.findElement(By.xpath("(//div[contains(@class, 'max')]//select[@class='filter-budget__select'])[3]"));
		Select selectAreaMax = new Select(areaMaxDropdown);
		selectAreaMax.selectByVisibleText("2000");

		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnAgent)).click();

		scrollUtils.scrollUntilVisible(clickOnViewProerty);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnViewProerty)).click();

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));

		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);

		System.out.println("After Count: " + afterCount);
		return afterCount;

	}

	public boolean postProperty() {
		scrollUtils.scrollUntilVisible(postProperty);

		WebElement post = wait.until(ExpectedConditions.visibilityOfElementLocated(postProperty));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", post);
		wait.until(ExpectedConditions.visibilityOfElementLocated(landingofPostProperty));
		return driver.findElement(landingofPostProperty).isDisplayed();
	}

	public boolean shortlist() {
		scrollUtils.scrollUntilVisible(shortlistIcon);

		WebElement post = wait.until(ExpectedConditions.visibilityOfElementLocated(shortlistIcon));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", post);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyShortlist));
		return driver.findElement(verifyShortlist).isDisplayed();
	}

	public int ResetFilter() {

		String beforeText = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckHeader)).getText();
		String beforeNumber = beforeText.replaceAll("[^0-9]", "");
		int beforeCount = Integer.parseInt(beforeNumber);
		System.out.println("Before Count: " + beforeCount);

		scrollUtils.scrollUntilVisible(clickOnTopLocality);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(clickOnTopLocality));

		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].click();", driver.findElement(clickOnItCorridor));

		JavascriptExecutor jd = (JavascriptExecutor) driver;
		jd.executeScript("arguments[0].click();", driver.findElement(clickOnApply));

		scrollUtils.scrollUntilVisible(clickOnPurpose);
		JavascriptExecutor jss = (JavascriptExecutor) driver;
		jss.executeScript("arguments[0].click();", driver.findElement(clickOnPurpose));

		JavascriptExecutor jf = (JavascriptExecutor) driver;
		jf.executeScript("arguments[0].click();", driver.findElement(clickOnYes));

		JavascriptExecutor jdd = (JavascriptExecutor) driver;
		jdd.executeScript("arguments[0].click();", driver.findElement(clickOnApply));

		scrollUtils.scrollUntilVisible(clickOnCoveredArea);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnCoveredArea)).click();

		WebElement minElement = wait.until(ExpectedConditions.presenceOfElementLocated(clickOnMinArea));
		Select minSelect = new Select(minElement);
		minSelect.selectByValue("2000");

		WebElement maxElement = wait.until(ExpectedConditions.presenceOfElementLocated(clickOnMaxArea));
		Select maxSelect = new Select(maxElement);
		maxSelect.selectByValue("10000");

		wait.until(ExpectedConditions.elementToBeClickable(coveredAreaApply)).click();

		scrollUtils.scrollUntilVisible(clickOnBudget);

		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnBudget));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);

		WebElement min = wait.until(ExpectedConditions.visibilityOfElementLocated(min15Lac));
		min.click();

		WebElement max = wait.until(ExpectedConditions.visibilityOfElementLocated(max20Lac));
		max.click();

		wait.until(ExpectedConditions.elementToBeClickable(BudgetApply)).click();

		scrollUtils.scrollUntilVisible(clickOnOwner);

		WebElement owner = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", owner);

		wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(CheckHeader, beforeText)));
		wait.until(driver -> {
			String updatedText = driver.findElement(CheckHeader).getText();
			String updatedNumber = updatedText.replaceAll("[^0-9]", "");
			int updatedCount = Integer.parseInt(updatedNumber);
			return updatedCount != beforeCount;
		});

		String afterText = driver.findElement(CheckHeader).getText();
		String afterNumber = afterText.replaceAll("[^0-9]", "");
		int afterCount = Integer.parseInt(afterNumber);
		System.out.println("After Count: " + afterCount);
		return afterCount;

	}

	public boolean topShortlist() {
		scrollUtils.scrollUntilVisible(topShortlist);

		WebElement post = wait.until(ExpectedConditions.visibilityOfElementLocated(topShortlist));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", post);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyNext));
		return driver.findElement(verifyNext).isDisplayed();
	}

	public boolean shareIcon() {
		scrollUtils.scrollUntilVisible(clickOnShareIcon);

		WebElement post = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnShareIcon));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", post);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyShareHeader));
		return driver.findElement(verifyShareHeader).isDisplayed();
	}

	public boolean propertyDetails() {
		scrollUtils.scrollUntilVisible(clickOnAddmore);

		WebElement post = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnAddmore));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", post);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyAddMore));
		return driver.findElement(verifyAddMore).isDisplayed();
	}

	public boolean viewMap() {
		scrollUtils.scrollUntilVisible(clickOnViewOnMap);

		WebElement post = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnViewOnMap));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", post);

		wait.until(ExpectedConditions.visibilityOfElementLocated(verifyclickOnMap));
		return driver.findElement(verifyclickOnMap).isDisplayed();
	}

	public boolean investmentCorridor() {
		scrollUtils.scrollUntilVisible(scrollToCorridorSection);
		wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnSeeAllPlots));
		return driver.findElement(clickOnSeeAllPlots).isDisplayed();
	}

	public boolean exploreCorridor() throws InterruptedException {
		scrollUtils.scrollUntilVisible(clickOnOwner);
		WebElement budget = wait.until(ExpectedConditions.visibilityOfElementLocated(clickOnOwner));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", budget);
		Thread.sleep(4000);
		scrollUtils.scrollUntilVisible(get10thPhoneNo);
		Thread.sleep(4000);
		scrollUtils.scrollUntilVisible(exploreCorridor);
		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOfElementLocated(exploreCorridor));
		return driver.findElement(exploreCorridor).isDisplayed();
	}

}
