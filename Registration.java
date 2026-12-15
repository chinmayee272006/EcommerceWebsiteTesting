package Service;

public class Registration {
	public String register(String username, String email, String password) {

        if (username.equals("") || email.equals("") || password.equals("")) {
            return "Registration Failed";
        } else {
            return "Registration Successful";
        }
    }
}
