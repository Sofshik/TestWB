package pages; // Аналогично — только 'pages'

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {
    @FindBy(xpath = "//span[contains(text(), 'Щелкунчик по балету Чайковского. Книги для детей')]")
    private WebElement specificCartItem;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart() {
        return specificCartItem.isDisplayed();
    }
}