package pages;

import static com.codeborne.selenide.Selenide.$x;

public class CartPage extends BasePage {
    private final String cartItem = "//span[contains(text(), 'Щелкунчик по балету Чайковского. Книги для детей')]";

    public boolean isProductInCart() {
        return isElementVisible($x(cartItem));
    }
}
