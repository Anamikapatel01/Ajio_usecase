package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    @FindBy(xpath = "//span[normalize-space()='Sign In / Join AJIO']")
    private WebElement signInHeaderLink;

    @FindBy(name = "username")
    private WebElement emailOrPhoneInput;

    @FindBy(xpath = "//input[@type='submit' or @value='Continue' or text()='Continue']")
    private WebElement continueBtn;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@type='submit' or @value='START SHOPPING' or text()='START SHOPPING']")
    private WebElement startShoppingBtn;

    @FindBy(className = "ic-close-quickview")
    private WebElement closeAuthModalBtn;

    // Action Methods
    public void clickSignInHeaderLink() {
        signInHeaderLink.click();
    }

    public void enterEmailOrPhone(String username) {
        emailOrPhoneInput.clear();
        emailOrPhoneInput.sendKeys(username);
    }

    public void clickContinue() {
        continueBtn.click();
    }

    public void enterPassword(String pwd) {
        passwordInput.clear();
        passwordInput.sendKeys(pwd);
    }

    public void clickStartShopping() {
        startShoppingBtn.click();
    }

    public void closeAuthModal() {
        if (closeAuthModalBtn.isDisplayed()) {
            closeAuthModalBtn.click();
        }
    }

    // Compound Method
    public void performLogin(String username, String password) {
        clickSignInHeaderLink();
        enterEmailOrPhone(username);
        clickContinue();

        enterPassword(password);
        clickStartShopping();
    }
}
