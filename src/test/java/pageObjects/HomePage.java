package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	@FindBy(xpath="//img[@alt='Ajio logo']")
	WebElement logo;
	
	@FindBy(xpath="//input[@placeholder='Search AJIO']")
	WebElement boxSearch;
	
	//Action Methods
	public void logoDisplayStatus() {
		boolean status = logo.isDisplayed();
		System.out.println(status);
	}
	
	public void enterProductInSearch(String product) {
		boxSearch.sendKeys(product);
	}
	
}
