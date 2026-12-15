import org.testng.Assert;
import org.testng.annotations.Test;

import Service.Registration;

public class RegistrationTest {
	
	@Test
    public void validRegistration() {
        Registration r = new Registration();
      String result=  r.register("aanchal", "aanchal@gmail.com", "34567");
      System.out.println(result);
        Assert.assertEquals(result, "Registration Successful");
    }

    @Test
    public void invalidRegistration() {

        Registration r = new Registration();

       String result= r.register("", "aanchal@gmail.com", "34567");
       System.out.println(result);
        Assert.assertEquals(result, "Registration Failed");
    }
    
}