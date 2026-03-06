package pages;

import static com.codeborne.selenide.Selenide.$x;

public class ProductPage extends BasePage {
    private final String addToCartButton = "//button[@aria-label='Добавить в корзину']";
    private final String notification = "//p[contains(text(), 'Товар добавлен в корзину')]";
    private final String goToCartButton = "//a[@data-testid='basket-header']";

    public void clickAddToCart() {
        clickElement($x(addToCartButton));
    }

    public void checkNotification() {
        waitForElementVisibility($x((notification)));
    }

    public void clickGoToCart() {
        clickElement($x(goToCartButton));
    }
}
