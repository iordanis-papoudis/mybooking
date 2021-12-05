import java.util.ArrayList;

public class UserDatabase {
    ArrayList<User> userDB;

    public UserDatabase()
    {
        userDB = new ArrayList<>();
    }

    public void add(String username,String password)
    {
        userDB.add(new User(username,password));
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
