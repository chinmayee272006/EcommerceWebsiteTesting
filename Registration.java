package Service;


public class Registration {

    public String register(registrationDetails user) {
        if (user.getUsername() == null ||
            user.getEmail() == null ||
            user.getPassword() == null ||
            user.getUsername().isEmpty() ||
            user.getEmail().isEmpty() ||
            user.getPassword().isEmpty()) {

            return "Registration Failed";
        } else {
            return "Registration Successful";
        }
    }
}

