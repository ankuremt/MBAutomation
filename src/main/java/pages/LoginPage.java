package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By mobileField   = By.id("emailOrMobile");
    private By nextBtn       = By.id("btnStep1");
    private By captchaField  = By.id("captchaCodeSignIn");
    private By passwordField = By.id("password");
    private By agentTab      = By.xpath("//label[normalize-space()='Agent/Builder']");
    private By emailID       = By.xpath("//input[@id='emailOrMobile']");
    private By loginBtn      = By.id("btnLogin");
    private By loginBtnNew   = By.id("btnStep1");  // same as nextBtn
    private By CTAcontinue   = By.xpath("//button[@onclick='verifyOtp()']");
    private By signUpLink    = By.id("popupSignupLink");
    private By forgotPasswordLink = By.linkText("Forgot Password");

    // Actions
    public LoginPage enterMobile(String mobile) {
        driver.findElement(mobileField).clear();
        driver.findElement(mobileField).sendKeys(mobile);
        return this;
    }

    public LoginPage clickNext() {
        driver.findElement(nextBtn).click();
        return this;
    }

    public LoginPage enterCaptcha(String captcha) {
        driver.findElement(captchaField).clear();
        driver.findElement(captchaField).sendKeys(captcha);
        return this;
    }

    public LoginPage enterEmailID(String email) {
        driver.findElement(emailID).clear();
        driver.findElement(emailID).sendKeys(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    public LoginPage selectAgentTab() {
        driver.findElement(agentTab).click();
        return this;
    }

    public LoginPage clickLogin() {
        driver.findElement(loginBtn).click();
        return this;
    }

    public LoginPage clickLoginStep1() {
        driver.findElement(loginBtnNew).click();
        return this;
    }

    public LoginPage clickContinue() {
        driver.findElement(CTAcontinue).click();
        return this;
    }

    public LoginPage clickSignUp() {
        driver.findElement(signUpLink).click();
        return this;
    }

    public LoginPage clickForgotPassword() {
        driver.findElement(forgotPasswordLink).click();
        return this;
    }

    public boolean isPasswordFieldVisible() {
        return driver.findElement(passwordField).isDisplayed();
    }
}
