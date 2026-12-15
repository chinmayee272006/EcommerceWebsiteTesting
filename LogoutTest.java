
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Service.Logout;

public class LogoutTest {

    @BeforeMethod
    public void initialize() {
        System.out.println("\nLogout Test Started");
    }

    @Test
    public void validLogout() {
        Logout l = new Logout(true);
        String result = l.logout();
        if (result.equals("Logout Successful")) {
            System.out.println("Logout Successful");
        } else {
            System.out.println("Logout Failed");
        }
        Assert.assertEquals(result, "Logout Successful");
        Assert.assertFalse(l.getLoginStatus());
    }

    @Test
    public void invalidLogout() {
        Logout l = new Logout(false);
        String result = l.logout();
        if (result.equals("User is not logged in")) {
            System.out.println("Invalid Logout Test Passed");
        } else {
            System.out.println("Invalid Logout Test Failed");
        }
        Assert.assertEquals(result, "User is not logged in");
    }

    @AfterClass
    public void close() {
        System.out.println("Logout Testing Completed");
    }
}
