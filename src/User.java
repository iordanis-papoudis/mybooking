import java.io.Serializable;
import java.util.ArrayList;

/**
 * This class represents all the types of people (users) that are affiliated with the site. Currently: Clients,
 * Accommodation Providers and App Administrators.
 * @author G. Bohoris
 * @author I. Papoudis
 */
public class User implements Serializable {

    private final String username;
    private final String password;
    private boolean login;
    private String authorization;
    private final ArrayList<String> messages;



    /**
     * This is the constructor of the class User.
     * @param username the user's username.
     * @param password the user's password.
     */
    public User(String username, String password)
    {
           this.username=username;
           this.password=password;
           this.login = false;
           this.authorization=null;
           messages=new ArrayList<>();
    }

    /**
     * A setter for the user's authorization.
     * @param authorization the type of the user (Admin, Provider, Client).
     */
    public void setAuthorization(String authorization) {
        this.authorization=authorization;
    }

    /**
     * A getter for the user's authorization.
     * @return the type of the user (Admin, Provider, Client).
     */
    public String getAuthorization() {
        return authorization;
    }

    /**
     * A getter for the user's username.
     * @return the user's username.
     */
    public String getUsername()
    {
        return username;
    }

    /**
     * A getter for the user's password.
     * @return the user's password.
     */
    public String getPassword()
    {
        return password;
    }

    /**
     * This method is overridden by the classes Provider and Client, which extend the class User.
     * @return this method, when not overridden, always returns null.
     */
    public String getLocation()
    {
        return null;
    }

    /**
     * This method returns a list of all of this user's incoming messages. This feature should work only for Providers
     * and Clients.
     * @return all of this user's incoming messages.
     */
    public ArrayList<String> getMessages()
    {
        return messages;
    }

    /**
     * This method searches for accommodations based on specific filters related to the accommodations characteristics.
     * @param photos filter about whether the user wants accommodations that have uploaded photos or not.
     * @param price filter that makes sure the accommodations are in a specific price range in relation to the user's budget.
     * @param squareMetres filter that makes sure the accommodations are in a specific area size range in relation to the user's needs.
     * @param parkingSpace filter about whether the user wants accommodations that have parking space or not.
     * @param wifi filter about whether the user wants accommodations that have Wi-Fi or not.
     * @param area filter about the location where the user wants to search for accommodations.
     * @param maxDays filter about the maximum number of days which the user wants to reserve the accommodation for.
     * @param description filter about the type of accommodation the user wants to reserve.
     * @param accomDB the database where the information of every registered Accommodation is stored.
     * @return a list of all the accommodations that satisfy the selected requirements.
     */
    public ArrayList<Accommodation> searchAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi, String area, int maxDays, Accommodation.AccomType description, AccomDatabase accomDB)
    {
        ArrayList<Accommodation> accomList= accomDB.searchAccomClient(photos,parkingSpace,wifi);
        if(description != null) {
            searchWithAccomType(description, accomList);
        }
        if(squareMetres>0)
        {
            searchWithSquareMetres(squareMetres,accomList);
        }
        if(price>0) {
            searchWithPrice(price,accomList);
        }
        if(area!=null && !area.isBlank())
        {
            searchWithArea(area,accomList);
        }
        if(maxDays>0)
        {
            searchWithMaxDays(maxDays,accomList);
        }
        return accomList;
    }

    /**
     * This method eliminates from the search for accommodations the ones that are not located in the desired area.
     * @param area the location where the user wants to search for accommodations.
     * @param accomList a list of accommodations that satisfy the requirements that have been examined so far.
     */
    private void searchWithArea(String area, ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom -> !accom.getProvider().getLocation().equals(area));
    }

    /**
     * This method eliminates from the search for accommodations the ones that are smaller / bigger than the desired
     * size of the accommodation's area ±10m².
     * @param squareMetres the desired size of the accommodation's area.
     * @param accomList a list of accommodations that satisfy the requirements that have been examined so far.
     */
    private void searchWithSquareMetres(double squareMetres, ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom -> accom.getSquareMetres() > squareMetres + 10 || accom.getSquareMetres() < squareMetres - 10);
    }

    /**
     *This method eliminates from the search for accommodations the ones that are more expensive than the given budget.
     * @param price the budget that the user is willing to spend on booking an accommodation.
     * @param accomList a list of accommodations that satisfy the requirements that have been examined so far.
     */
    private void searchWithPrice(double price, ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom -> accom.getPrice() > price);
    }

    /**
     * This method eliminates from the search for accommodations the ones that are not available to reserve for as long
     * a time as the user needs the accommodation for.
     * @param maxDays the maximum number of days the user will need the accommodation.
     * @param accomList a list of accommodations that satisfy the requirements that have been examined so far.
     */
    private void searchWithMaxDays(int maxDays,ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom->accom.getMaxDays()<maxDays);
    }

    /**
     * This method eliminates from the search for accommodations the ones that are of a different type than the one the
     * user gave.
     * @param description the type that the accommodations that the user is searching for belongs to.
     * @param accomList a list of accommodations that satisfy the requirements that have been examined so far.
     */
    private void searchWithAccomType(Accommodation.AccomType description, ArrayList<Accommodation> accomList) {
        accomList.removeIf(accom->accom.getDescription().compareTo(description) != 0);
    }

    /**
     * This method checks if the user is currently logged in.
     * @return if the user is currently logged in or not.
     */
    public boolean isLoggedIn() {
        return login;
    }


    public void setLoggedIn(boolean login) {
        this.login = login;
    }

/*    *//**
     * This method implements the log-in function of the Booking App.
     * @param username the username that the user enters to log in.
     * @param password the password that the user enters to log in.
     * @param userDB the database where the information of every registered user is stored.
     *//*
    public User userLogin(String username, String password, UserDatabase userDB) {
        User user=userDB.login(username, password);
        if(user != null)
            login =true;
        return user;
    }*/

    /**
     * This method implements the addition of a new message in a user's inbox.
     * @param message the text that the message to be sent contains.
     */
    public void addMessage(String message)
    {
        if(message!=null)
            messages.add(message);
    }

    /**
     * This method displays all the messages that a user has on their inbox.
     */
    public void displayMessages() {

        System.out.println("These are the incoming messages of " + this.getUsername() + ":");
        System.out.println();
        for (String s : messages) {
            System.out.println(s);
        }
        System.out.println();
    }
}
