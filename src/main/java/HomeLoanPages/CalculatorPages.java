package HomeLoanPages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;
import utils.TestUtil;

public class CalculatorPages {
	private WebDriver driver;
	private WebDriverWait wait;
	private ScrollUtils scrollUtils;
	
public CalculatorPages(WebDriver driver) {
	this.driver = driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	PageFactory.initElements(driver, this);
	}	
	
//Emi calculator
private By selectEMIHeaderLink =By.xpath("(//a[@class=\"mb-header__sub__tabs__link js-menu-link\"])[3]");
private By selectEmiCalculator =By.xpath("(//*[@id=\"homeloanDrop\"]/div/div[3]/ul/li)[1]");
private By afterLoginPopup=By.xpath("//div[@class=\"onmodal__cross\"]");
private By tenureClick=By.xpath("//div[@class='hl__calc__form__input-row select']");
private By tenure=By.xpath("//ul[@class='select__list active']");
private By propertyFinTitle=By.xpath("(/html/body/div/div[4]/div[1]/div/div[2]/div[1]/form/div[3]/div[1]");
private By propertyFinalizedYes=By.xpath("(//label[@class='has-radio__flx__cel--lbl'])[1]");
private By selectEmiCityDropdown=By.xpath("//div[@class='hl__dropdown__selected']");
private By cityDropdownList=By.xpath("//ul[@class='hl__dropdown__lst scrollbar']");
private By emiCalculate=By.xpath("//a[@id='submitbuttonEmiCalid']");
// Select EMI Calculator from header
private By HomeLoanHeader=By.xpath("(//a[@class=\"mb-header__sub__tabs__link js-menu-link\"])[3]");
private By selectCalculatorLink=By.xpath("//*[@id=\"homeloanDrop\"]/div/div[3]/ul/li");
// Select Eligibility Calculator Tenure
private By eligibilityTenureClick=By.xpath("(//div[@class='hl__calc__form__input-row select'])[2]");
private By eligibleCalculatorBox=By.xpath("//div[@class='hl__calc__rt']");
// Check Balance Transfer Link from header
private By balanceTransferHeaderLink=By.xpath("");


public void popupclose() {
	driver.findElement(afterLoginPopup).click();
}
public void selectEmiCalculatorFromHeader(int i) {
	TestUtil.mouseHover(driver, selectEMIHeaderLink);
	driver.findElement(selectEMIHeaderLink).click();
	List<WebElement> list=driver.findElements(selectEmiCalculator);
	System.out.println("Bank list" + selectEmiCalculator);
	if (i>=0 && i<list.size()) {
		list.get(i).click();
	}
		else {
			throw new IndexOutOfBoundsException("Bank not clickable from header"+i);
		}
	}

public boolean propertyFinText() {
	try {
		List <WebElement>propFinText=driver.findElements(propertyFinTitle);
		if(!propFinText.isEmpty() && propFinText.get(0).isDisplayed()) {
			wait=new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(propertyFinalizedYes));
			driver.findElement(propertyFinalizedYes).click();
			System.out.println("Property finalized Y is selected");
			return true;
		}
	}
			catch (Exception e) {
				System.out.println("Have you Finalized Property Text is Not displaying");
			}
			return false;
		}
public void tenure(int i){
	driver.findElement(tenureClick).click();
	List<WebElement> list=driver.findElements(tenure);
	if(i>=0 && i<list.size()) {
		list.get(i).click();
	}
}
public boolean selectCity() {
	try {
	List<WebElement> selectCity=driver.findElements(cityDropdownList);
	if(!selectCity.isEmpty() && selectCity.get(0).isDisplayed()) {
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(selectEmiCityDropdown));
		driver.findElement(selectEmiCityDropdown).click();
		System.out.println("Property finalized Y is selected");
		return true;
	}
	}
	catch (Exception e) {
		System.out.println("City dropdown is not open");
	}
	return false;
}
public void calculateEmi() {
	driver.findElement(emiCalculate).click();
}
public void selectCalculatorLinkFromHeader(int i) {
	TestUtil.mouseHover(driver, HomeLoanHeader);
	driver.findElement(HomeLoanHeader).click();
	List<WebElement> calculatorlist=driver.findElements(selectCalculatorLink);
	System.out.println("Header Calculator List " + selectCalculatorLink );
	if(i>=0 && i<calculatorlist.size())
		calculatorlist.get(i).click();
}
public void clickTenure() {
	driver.findElement(eligibilityTenureClick).click();
}
public String[] eligibleCalBox() {
	String eligibileCalText =driver.findElement(eligibleCalculatorBox).getText();
	return new String[] {eligibileCalText};
}

}


