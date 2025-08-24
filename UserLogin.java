abstract class User {
    private String username;
    private String password;
    public User(String username, String password) throws Exception {
        if (username == null || password == null) {
            throw new Exception("Credentials can't be empty");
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
class Admin extends User {
    public Admin(String username, String password) throws Exception {
        super(username, password);
    }
    @Override
    public void login() throws Exception {
        if (!getUsername().equals("admin") || !getPassword().equals("1234")) {
            throw new Exception("Incorrect admin credentials");
        }
        System.out.println("Admin logged in");
    }
}
class Editor extends User {
    public Editor(String username, String password) throws Exception {
        super(username, password);
    }
    @Override
    public void login() throws Exception {
        if (!getUsername().equals("Editor") || !getPassword().equals("edit")) {
            throw new Exception("Incorrect editor credentials");
        }
        System.out.println("Editor logged in");
    }
}
class Viewer extends User {
    public Viewer(String username, String password) throws Exception {
        super(username, password);
    }

    @Override
    public void login() throws Exception {
        if (!getUsername().equals("Viewer") || !getPassword().equals("view")) {
            throw new Exception("Incorrect viewer credentials");
        }
        System.out.println("Viewer logged in");
    }
}
public class UserLogin {
    public static void main(String[] args) {
        try {
            User admin = new Admin("admin", "1234");
            admin.login();
            User editor = new Editor("Editor", "edit");
            editor.login();
            User viewer = new Viewer("Viewer", "view");
            viewer.login();
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }
}