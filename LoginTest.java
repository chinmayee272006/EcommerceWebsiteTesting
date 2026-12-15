import org.testng.Assert;
import org.testng.annotations.Test;

import Service.Login;
public class LoginTest {

    @Test
    public void validLogin() {
        Login ln = new Login();
        String result = ln.login("Chinmayee", "user@123");
        System.out.println(result);
        Assert.assertEquals(result, "Login Successful");
    }

    @Test
    public void invalidLogin() {
        Login l = new Login();
        String result = l.login("Chinmayee", "wrong");
        System.out.println(result);
        Assert.assertEquals(result, "Login Failed");
    }
}