import java.util.ArrayList;

public class UserDatabase {
    ArrayList<User> userDB;

    public UserDatabase()
    {
        userDB = new ArrayList<>();
    }

    public void add(User user)
    {
        userDB.add(user);
    }

    public User searchUser(String aUsername) {
        for (User user : userDB) {
            if (user.getUsername().equals(aUsername)) {
                return user;
            }
        }
        return null;
    }

    public void displayUsers () {
        for (User user : userDB) {
            System.out.println(user.getUsername());
        }
    }

    public boolean login(String username, String password) {
        User user = searchUser(username);
        if (user != null) {
            if (user.getPassword().equals(password)) {
                return true;
            }
            System.out.println("Incorrect Password!");
            return false;
        }
        System.out.println("Incorrect Username!");
        return false;
    }
}
