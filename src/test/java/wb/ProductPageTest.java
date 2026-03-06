package wb;

import pages.CartPage;
import pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import static com.codeborne.selenide.Selenide.open;

public class ProductPageTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        open("https://www.wildberries.ru/catalog/264220770/detail.aspx");

        ProductPage productPage = new ProductPage();
        productPage.clickAddToCart();
        productPage.checkNotification();

        productPage.clickGoToCart();
        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.isProductInCart(),
                          "Товар не был добавлен в корзину или не отображается в ней");
    }
}
