import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String savedPassword =
                "$2a$10$6JTkpAu11N10h5mstGob0uqgTIiF0hpbRCn6iHUEs8.gbIidOZQYW";

        boolean result = encoder.matches(
                "Test@123",
                savedPassword
        );

        System.out.println("Password Match: " + result);
    }
}