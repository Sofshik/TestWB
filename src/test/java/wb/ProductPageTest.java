package wb;

import pages.CartPage;
import pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        driver.get("https://www.wildberries.ru/catalog/264220770/detail.aspx");
        ProductPage productPage = new ProductPage(driver);
        productPage.clickAddToCart();
        Assert.assertTrue(productPage.isAddedToCart(), "Не отобразилось сообщение о добавлении товара в корзину");
        productPage.clickGoToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isProductInCart(), "Товар не был добавлен в корзину или не отображается в ней");
    }
}

