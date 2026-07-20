package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddProducts {

    WebDriver driver;
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartIcon = By.cssSelector(".shopping_cart_link");
    public AddProducts(WebDriver driver)
    {
        this.driver = driver;
    }
    public void clickAddToCart()
    {
        driver.findElement(addToCartButton).click();
    }
    public void openCart()
    {
        driver.findElement(cartIcon).click();
    }

}