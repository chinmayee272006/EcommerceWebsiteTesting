import org.testng.annotations.Test;

import Service.Products;

public class ProductsTest {

    @Test
    public void verifyProducts() {
        Products p = new Products();
        p.displayProducts();
    }
    @Test
    public void verifyProductSelection() {
        Products p = new Products();
        p.selectProduct();
    }
}