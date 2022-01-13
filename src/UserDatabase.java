import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * This class represents the database where the information of every registered user is stored ({@link User}).
 * @author G. Bohoris
 * @author I. Papoudis
 */
public class UserDatabase {
    ArrayList<User> userDB;

    /**
     * This is the constructor of the user database.
     */
    public UserDatabase()
    {
        userDB = new ArrayList<>();
    }

    public ArrayList<User> getUserDB() {
        return userDB;
    }

    /**
     * This method adds a new user to the database.
     * @param user an object of class User
     */
    public void add(User user)
    {
        userDB.add(user);
    }

    public void remove(User user){userDB.remove(user);}

    /**
     * This method searches the database for a user based on their username.
     * @param aUsername a String that contains a username.
     * @return the object of class User that has this username {@code aUsername}.
     */
    public User searchUser(String aUsername) {
        for (User user : userDB) {
            if (user.getUsername().equals(aUsername)) {
                return user;
            }
        }
        return null;
    }

    /**
     * This method displays all the registered users.
     */
    public void displayUsers () {
        System.out.println("These are the registered users: ");
        for (User user : userDB) {
            System.out.println(user.getUsername());
        }
        System.out.println();
    }

    /**
     * This method implements the log-in function by checking if the given username and password belong to a registered user.
     * @param username a String that contains a username.
     * @param password a String that contains a password.
     * @return whether the user has logged in successfully or not.
     */
    public int login(String username, String password) {
        User user = searchUser(username);
        if (user != null) {
            if (user.getPassword().equals(password)) {
                return 0;
            }
            System.out.println("Incorrect Password!");
            System.out.println();
            return -1;
        }
        System.out.println("Incorrect Username!");
        System.out.println();
        return -2;
    }


    public void read()
    {
        try(ObjectInputStream in=new ObjectInputStream(new FileInputStream("UserDatabase.bin")))
        {
            userDB=(ArrayList<User>) in.readObject();
        }
        catch(IOException | ClassNotFoundException e)
        {
            System.out.println("Data could not be loaded");
        }

    }


    public void write()
    {

        try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("UserDatabase.bin")))
        {
            out.writeObject(userDB);
        }
        catch(IOException e)
        {
            System.out.println("Data could not be stored");
        }
    }
}

