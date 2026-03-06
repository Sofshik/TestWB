package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {
    @FindBy(xpath = "//button[@aria-label='Добавить в корзину']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//p[contains(text(), 'Товар добавлен в корзину')]")
    private WebElement notification;

    @FindBy(xpath = "//a[@data-testid='basket-header']")
    private WebElement goToCartButton;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public boolean isAddedToCart() {
        return notification.isDisplayed();
    }

    public void clickGoToCart() {
        goToCartButton.click();
    }
}
