
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Service.Products;
import Service.productDetails;

public class ProductsTest {

    @BeforeMethod
    public void initialize() {
        System.out.println("\nProduct Test Started");
    }

    @Test
    public void verifyProducts() {
        Products p = new Products();
        String result = p.displayProducts();
        if (result.equals("Available Products")) {
            System.out.println("Products Displayed Successfully");
        } else {
            System.out.println("Products Not Displayed");
        }
        Assert.assertEquals(result, "Available Products");
    }

    @Test
    public void verifyProductSelection() {
        productDetails product = new productDetails(101, "Laptop", 45000);
        Products p = new Products();
        String result = p.selectProduct(product);
        if (result.equals("Product selected successfully")) {
            System.out.println("Product Selected Successfully");
        } else {
            System.out.println("Product Selection Failed");
        }
        Assert.assertEquals(result, "Product selected successfully");
    }

    @AfterClass
    public void close() {
        System.out.println("Product Testing Completed");
    }
}
