package pageObjects;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultPage extends BasePage {

	public SearchResultPage(WebDriver driver) {
		super(driver);
	}
	
	//locate all product
	@FindBy(xpath="//div[@class='nameCls']")
	List<WebElement> products;
	
	
	//click first product
	public void clickFirstProduct() {
		products.get(0).click();
	}
	
	//Click random product
    public void clickRandomProduct() {
        Random rand = new Random();
        int index = rand.nextInt(products.size());
        products.get(index).click();
    }
    
    //Get total products count
    public int getProductCount() {
        return products.size();
    }
}
