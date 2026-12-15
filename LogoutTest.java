import org.testng.Assert;
import org.testng.annotations.Test;

import Service.Logout;

import org.testng.Assert;
public class LogoutTest {
	
	@Test
    public void validLogout() {
        Logout log = new Logout();
       String result= log.logout(true);
       System.out.println(result);
        Assert.assertEquals(result, "Logout Successful");
    }

    @Test
    public void invalidLogout() {
        Logout log = new Logout();
       String result= log.logout(false);
       System.out.println(result);
        Assert.assertEquals(result, "User is not logged in");
    }

}