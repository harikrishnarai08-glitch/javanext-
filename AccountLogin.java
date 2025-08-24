abstract class Account {
    private final String username;
    private final String password;
    public Account(String username, String password) throws Exception {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            throw new Exception("Invalid credentials");
        }
        this.username = username;
        this.password = password;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public abstract void login() throws Exception;
}
class GoogleAccount extends Account {
    public GoogleAccount(String username, String password) throws Exception {
        super(username, password);
    }
    @Override
    public void login() throws Exception {
        if (!getUsername().contains("@gmail.com")) {
            throw new Exception("Google login failed: must use Gmail address");
        }
        System.out.println("Google login successful for " + getUsername());
    }
}
class FacebookAccount extends Account {
    public FacebookAccount(String username, String password) throws Exception {
        super(username, password);
    }
    @Override
    public void login() throws Exception {
        if (getUsername().length() < 6 ) {
            throw new Exception("Facebook login failed: username too short");
        }
        System.out.println("Facebook login successful for " + getUsername());
    }
}
class TwitterAccount extends Account {
    public TwitterAccount(String username, String password) throws Exception {
        super(username, password);
    }
    @Override
    public void login() throws Exception {
        if (!getUsername().startsWith("@")) {
            throw new Exception("Twitter login failed: username must start with '@'");
        }
        System.out.println("Twitter login successful for " + getUsername());
    }
}
public class AccountLogin{
    public static void main(String[] args) {
        Account[] accounts;
        try {
            accounts = new Account[] {
                new GoogleAccount("manav@gmail.com", "manav69"),
                new FacebookAccount("manavuser", "facebookmanav"),
                new TwitterAccount("@manavuser", "twittermanav")
            };
            for (Account a : accounts) {
                a.login();
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
    }
}