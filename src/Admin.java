import java.util.ArrayList;

/**
 * This class represents an administrator user of the Booking App.
 * @author G. Bohoris
 * @author I. Papoudis
 */
public class Admin extends User{

    /**
     * This is the constructor of the class Admin.
     * @param username the administrator's username.
     * @param password the administrator's password.
     * @param userDB the database where the information of every registered user is stored.
     */
    public Admin(String username,String password, UserDatabase userDB)
    {
        super(username, password);
        setAuthorization("Admin");
        userDB.add(this);
    }

    /**
     * A method that displays every accommodation that is registered in the accommodation database.
     * @param accomDB the database where the information of every registered Accommodation is stored.
     */
    public void displayAccom(AccomDatabase accomDB)
    {
        accomDB.displayAccoms();
    }

    /**
     * A method that displays an accommodation and its characteristics.
     * @param accom an accommodation that is to be displayed.
     */
    public void displayAccom(Accommodation accom) {
        accom.displayAccom();
    }

    /**
     * A method that searches for a user in the user database based on their username.
     * @param username the username of a user.
     * @param userDB the database where the information of every registered user is stored.
     * @return the user whose username matches the given username.
     */
    public User searchUser(String username, UserDatabase userDB) {
        return userDB.searchUser(username);
    }

    /**
     * A method that displays every user that is registered in the user database.
     * @param userDB the database where the information of every registered user is stored.
     */
    public void displayUsers(UserDatabase userDB)
    {
        if (this.isLoggedIn()) {
            userDB.displayUsers();
        }
    }

    /**
     * A method that checks if a username given at registration already exists, and, if not, gives the administrator's
     * permission to proceed with the new accommodation provider's registration.
     * @param provider an accommodation provider that is in the process of registration as a new user in the Booking App.
     * @param userDB the database where the information of every registered user is stored.
     * @return permission to register as a new user (for accommodation providers).
     */
    public boolean addProvider(Provider provider, UserDatabase userDB)
    {
        if (isLoggedIn()) {
            if (searchUser(provider.getUsername(), userDB) == null) {
                userDB.add(provider);
                return true;
            }
        }
        return false;
    }

    /**
     * A method that checks if a username given at registration already exists, and, if not, gives the administrator's
     * permission to proceed with the new client's registration.
     * @param client a client that is in the process of registration as a new user in the Booking App.
     * @param userDB the database where the information of every registered user is stored.
     * @return permission to register as a new user (for clients).
     */
    public boolean addClient(Client client, UserDatabase userDB)
    {
        if (isLoggedIn()) {
            if (searchUser(client.getUsername(), userDB) == null) {
                userDB.add(client);
                return true;
            }
        }
        return false;
    }

    /**
     * This method allows the administrator to send a message to a registered accommodation provider / client.
     * @param username the username of the provider / client that the admin wants to message.
     * @param message the text that the admin wants to send to a provider / client.
     * @param userDB the database where the information of every registered user is stored.
     */
    public void sendMessage(String username, String message, UserDatabase userDB)
    {
        if (isLoggedIn()) {
            User user = userDB.searchUser(username);
            if (user != null) {
                if(user instanceof Admin)
                {
                    System.out.println("Cannot send message to this user");
                    System.out.println();
                    return;
                }
                user.addMessage(message);
                System.out.println("Message sent successfully!");
                System.out.println();
                return;
            }
            System.out.println("There is no such user!");
            System.out.println();
            return;
        }
        System.out.println("This action is restricted only for admins!");
        System.out.println();
    }


    //javadoc revision
    /**
     * This method displays every accommodation that is currently reserved.
     * @param accomDB the database where the information of every registered accommodation is stored.
     */
    public ArrayList<Accommodation> getReservedAccommodations(AccomDatabase accomDB) {
        return accomDB.getReservedAccoms();
    }

}

