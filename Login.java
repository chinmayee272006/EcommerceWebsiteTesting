package Service;

public class Login {
    public String login(String username, String password) {

        if (username.equals("Chinmayee") && password.equals("user@123")) {
            return "Login Successful";
        } else {
            return "Login Failed";
        }
    }
}
