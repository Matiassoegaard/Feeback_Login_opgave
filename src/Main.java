import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String username;
        String password;
        int attemptsRemaining = 3;

        String[] usernameArray = {"Alice" ,"Bob" ,"Charlie"};

        String[] passwordArray = {"pass1", "pass2", "pass3"};



       while (attemptsRemaining > 0) {
           System.out.println("Username: ");
           username = input.next();

           System.out.println("Password: ");
           password = input.next();
           if (validatingUser(username, password,  usernameArray, passwordArray)) {
            attemptsRemaining = 0;
           } else {
               attemptsRemaining--;
               if  (attemptsRemaining > 0) {
                   System.out.println("Forkert brugernavn eller adgangskode. Du har " + attemptsRemaining + " forsøg tilbage.");
               } else {
                   System.out.println("Du har ikke flere forsøg. Kontoen er låst");
               }
           }
       }
        input.close();

    }


    public static boolean validatingUser (String username, String password , String[] usernameArray, String[] passwordArray) {

        for (int i = 0; i < usernameArray.length; i++) {
            if (username.equals(usernameArray[i]) && password.equals(passwordArray[i])) {
                System.out.println("Velkommen " + username + "Login" + LocalDateTime.now());
                return true;
            }
        }
        return false;
    }

    
}






