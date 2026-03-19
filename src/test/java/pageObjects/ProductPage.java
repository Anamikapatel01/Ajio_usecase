package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {

	public ProductPage(WebDriver driver) {
		super(driver);
	}
	
	 //All size buttons
    @FindBy(xpath = "//div[contains(@class,'size-variant')]//button")
    List<WebElement> sizes;
    
    @FindBy(xpath="//span[@aria-label='ADD TO BAG']")
    WebElement btnAddCart;
    
    @FindBy(xpath="//div[@class='ic-cart ']")
    WebElement btnAddToCart;
    
    //Get all available sizes
    public void printAvailableSizes() {
        for (WebElement size : sizes) {
            if (size.isEnabled()) {
                System.out.println("Available size: " + size.getText());
            }
        }
    }
    
    //Select specific size (like "8")
    public void selectSize(String requiredSize) {

        for (WebElement size : sizes) {

            if (size.getText().equals(requiredSize) && size.isEnabled()) {
                size.click();
                System.out.println("Selected size: " + requiredSize);
                break;
            }
        }
    }
    
    //select first available size
    public void selectFirstAvailableSize() {
        for (WebElement size : sizes) {
            if (size.isEnabled()) {
                size.click();
                System.out.println("Selected size: " + size.getText());
                break;
            }
        }
    }
    
    public void addProductToCart() {
    	btnAddCart.click();
    }
    
    public void clickOnCartIcon() {
    	btnAddToCart.click();
    }
	
}
