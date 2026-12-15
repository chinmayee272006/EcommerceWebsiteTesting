
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import Service.Registration;
import Service.registrationDetails;

public class RegistrationTest {

    @BeforeMethod
    public void initialize() {
        System.out.println("\nRegistration Test Started");
    }

    @Test
    public void validRegistration() {
        registrationDetails user =
            new registrationDetails("Shruti", "shruti@gmail.com", "12345");
        Registration r = new Registration();
        String result = r.register(user);
        if (result.equals("Registration Successful")) {
            System.out.println("Registration Successful");
        } else {
            System.out.println("Registration Failed");
        }
        Assert.assertEquals(result, "Registration Successful");
    }

    @Test
    public void invalidRegistration() {
        registrationDetails user =new registrationDetails("", "shruti@gmail.com", "12345");
        Registration r = new Registration();
        String result = r.register(user);
        if (result.equals("Registration Failed")) {
            System.out.println("Invalid Registration Test Passed");
        } else {
            System.out.println("Invalid Registration Test Failed");
        }
        Assert.assertEquals(result, "Registration Failed");
    }

    @AfterClass
    public void close() {
        System.out.println("Registration Testing Completed");
    }
}
