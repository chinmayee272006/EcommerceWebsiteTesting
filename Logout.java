package Service;

public class Logout {
	 public String logout(boolean loginStatus) {

	        if (loginStatus == true) {
	            return "Logout Successful";
	        } else {
	            return "User is not logged in";
	        }
	    }
}
