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



}
