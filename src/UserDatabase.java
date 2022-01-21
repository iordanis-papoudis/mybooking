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

    /**
     * Getter for the database where registered users are stored.
     * @return an ArrayList of all the registered users.
     */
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

    /**
     * This method removes a User from the Database.
     * @param user the user that is about to be removed.
     */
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
     * This method implements the log-in function by checking if the given username and password belong to a registered user.
     * @param username a String that contains a username.
     * @param password a String that contains a password.
     * @return the User that has just logged in.
     */
    public User login(String username, String password) {
        User user = searchUser(username);
        if (user != null) {
            if (user.getPassword().equals(password)) {
                user.setLoggedIn(true);
                return user;
            }
        }
        System.out.println("Incorrect Username and/or Password!");
        System.out.println();
        return null;
    }

    /**
     * Method that reads an ArrayList of Users from a file and adds them to the User Database.
     */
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


    /**
     * Method that writes an ArrayList of Users from the User Database to a file.
     */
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

