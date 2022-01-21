
/**
 * This class represents a provider who wants to lend out various kinds of accommodations they possess through the
 * platform. A provider must have entered a username (which must be unique),a password and an area of operation (the
 * area in which their accommodations are located) as information so that they can be later registered in the system.
 * In every provider's profile there is automatically a number that displays their total reservations and a number that
 * displays their total cancellations (both made by Clients) since they registered in the platform. There is also a
 * counter that shows how many accommodations the provider has registered in the platform (included the deleted ones).
 *
 * @author G. Bohoris
 * @author I. Papoudis
 */


public class Provider extends User {


    private String area;
    private int totalReservations;
    private int totalCancellations;
    private int accomCounter;

    /**
     * Constructor
     * @param username The provider's username.
     * @param password The provider's password.
     * @param area The provider's area of operation.
     */

    public Provider(String username, String password, String area)
    {
        super(username,password);
        setAuthorization("Provider");
        this.area = area;
        this.totalReservations = 0;
        this.totalCancellations = 0;
        this.accomCounter = 0;

    }



    /**
     * This method implements the register function for a Provider. Their information is checked by an admin (who must be
     * logged in the system) who will determine whether to register them to the database or not. Each user must have a
     * unique username to be registered.
     * @param userDB The database where all valid Users are registered.
     * @param admin An admin to check the user's registration form and register them to the database.
     */

    public int register(UserDatabase userDB, Admin admin) {
        if (admin.addProvider(this, userDB)) {
            System.out.println("Successful user registration");
            System.out.println();
            return 0;
        } else if (admin.isLoggedIn()) {
            System.out.println("This username is already taken!");
            System.out.println();

            return -1;
        }
        System.out.println("This action could not be performed!");
        System.out.println();
        return -2;
    }

    /**
     * Method that checks whether the provider's accommodation with the specified identification number is
     * registered in the database.
     * @param id The identification number of the desired accommodation that belongs to this provider.
     * @param accomDB The database where all the accommodations are registered.
     * @return Whether the desired accommodation is registered in the database or not.
     */

    public boolean containsAccom(int id, AccomDatabase accomDB) {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom == null) {
            System.out.println("Accommodation could not be found!");
            System.out.println();
            return false;
        }
        return true;
    }



    /**
     * Setter for the total reservations that have been made on this provider's accommodations.
     * @param totalReservations The total reservations.
     */

    public void setTotalReservations(int totalReservations) {
        this.totalReservations = totalReservations;
    }



    /**
     * Setter for the total cancellations that have been made on this provider's accommodations.
     * @param totalCancellations The total cancellations.
     */
    public void setTotalCancellations(int totalCancellations) {
        this.totalCancellations = totalCancellations;
    }



    /**
     * Getter for the total reservations that have been made on this provider's accommodations.
     * @return The total reservations.
     */
    public int getTotalReservations() {
        return totalReservations;
    }



    /**
     * Getter for the total cancellations that have been made on this provider's accommodations.
     * @return The total cancellations.
     */

    public int getTotalCancellations() {
        return totalCancellations;
    }

    /**
     * Getter for the provider's location.
     * @return The provider's area of operation.
     */

    public String getLocation()
    {
        return area;
    }


    public int getAccomCounter() {
        return accomCounter;
    }

    /**
     * Method that registers an object of Accommodation to the database. (Note: The accommodation counter is used to
     * generate every accommodation's id).
     * @param photos Whether the specific accommodation has uploaded photos.
     * @param price The price of the specific accommodation.
     * @param squareMetres The total square metres of the specific accommodation.
     * @param parkingSpace Whether the specific accommodation has available parking space.
     * @param wifi Whether the specific accommodation has available wi-fi.
     * @param maxDays The maximum amount of days this specific accommodation can be reserved for.
     * @param description The type of this specific accommodation.
     * @param accomDB The database where all accommodations are registered.
     */

    public boolean addAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi, int maxDays, Accommodation.AccomType description, AccomDatabase accomDB)
    {
        if (this.isLoggedIn()) {
            if(description == null) {
                System.out.println("You need to specify the type of this accommodation!");
                System.out.println();
                return false;
            }
            Accommodation accom = new Accommodation(photos, price, squareMetres, parkingSpace, wifi,maxDays, description);
            accom.setProvider(this);
            accom.setId(++accomCounter);
            accomDB.add(accom);
            return true;
        }
        System.out.println("User is not logged in!");
        System.out.println();
        return false;
    }



    /**
     * A method that edits an object of accommodation that belongs to this provider.
     * @param id The id of the desired accommodation.
     * @param photos Whether the specific accommodation has uploaded photos.
     * @param price The price of the specific accommodation.
     * @param squareMetres The total square metres of the specific accommodation.
     * @param parkingSpace  Whether the specific accommodation has available parking space.
     * @param wifi Whether the specific accommodation has available wi-fi.
     * @param maxDays The maximum amount of days this specific accommodation can be reserved for.
     * @param accomDB The database where all accommodations are registered.
     * @return Whether the accommodation's characteristics have been edited successfully or not.
     */

    public boolean editAccom(int id, boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi,int maxDays, AccomDatabase accomDB)
    {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom != null) {
            accom.setPhotos(photos);
            accom.setPrice(price);
            accom.setSquareMetres(squareMetres);
            accom.setParkingSpace(parkingSpace);
            accom.setWifi(wifi);
            accom.setMaxDays(maxDays);
            return true;
        }
        return false;
    }

    /**
     * Method that deletes an object of accommodation that belongs to this provider.
     * @param id The identification number of the desired accommodation.
     * @param accomDB The database where all accommodations are registered.
     * @return Whether the specified accommodation has been deleted successfully or not.
     */

    public boolean deleteAccom(int id, AccomDatabase accomDB) {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if(accom!=null && accom.isAvailable() )
        {
            accomDB.remove(accom);
            return true;
        }
        return false;
    }

    /**
     * Method that searches the database for an object of accommodation with the desired identification number (that
     * belongs to this provider).
     * @param id The identification number of the desired accommodation.
     * @param accomDB The database where all accommodations are registered.
     * @return The accommodation with the specified identification number {@code id}.
     */

    public Accommodation searchAccom(int id, AccomDatabase accomDB) {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom != null) {
            return accom;
        }
        System.out.println("Accommodation could not be found!");
        System.out.println();
        return null;
    }


    /**
     * Method that displays all accommodations that belong to this provider.
     * @param accomDB The database where all accommodations are registered.
     */

    public void displayAccom(AccomDatabase accomDB)
    {
        if (accomDB != null) {
            for (Accommodation accom : accomDB.searchAccomProvider(this.getUsername())) {
                accom.displayAccom();
            }
        }
    }


}
