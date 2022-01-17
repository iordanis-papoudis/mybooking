import java.util.ArrayList;
import java.time.LocalDate;

/**
 * This class represents a client who is trying to reserve various kinds of Accommodations through the platform.
 * A client must have entered a username (which must be unique),a password and an address of residence as information
 * so that they can be later registered in the database. They also have the ability to view their own (current) reservations and
 * cancellations.
 *
 * @author G. Bohoris
 * @author I. Papoudis
 */

public class Client extends User{

    private String address;
    private final ArrayList<Accommodation> reservations;
    private final ArrayList<Accommodation> cancellations;

    /**
     * Constructor
     * @param username The client's username.
     * @param password The client's password.
     * @param address The client's address of residence.
     */

    public Client(String username,String password, String address)
    {
        super(username, password);
        setAuthorization("Client");
        this.address = address;
        reservations =new ArrayList<>();
        cancellations =new ArrayList<>();

    }

    /**
     * Getter for the array that contains the client's current reservations.
     * @return An array with the client's current reservations.
     */

    public ArrayList<Accommodation> getReservations() {
        return reservations;
    }


    /**
     * Getter for the array that contains the client's cancellations.
     * @return An array with the client's cancels.
     */

    public ArrayList<Accommodation> getCancellations() {
        return cancellations;
    }


    /**
     * Getter for the client's location.
     * @return The client's address of residence.
     */

    public String getLocation()
    {
        return address;
    }


    /**
     * This method implements the register function for a Client. Their information is checked by an admin (who must be
     * logged in the system) who will determine whether to register them to the database or not. Each user must have a
     * unique username to be registered.
     * @param userDB The database where all valid Users are registered.
     * @param admin An admin to check the user's registration form and register them to the database.
     */

    public int register(UserDatabase userDB, Admin admin) {
        if (admin.addClient(this, userDB)) {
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
     * This method reserves the specified accommodation for the Client (if the client is logged in the system) for a
     * desired amount of days (must always be less than or equal to the maximum days the accommodation can be reserved).
     * The accommodation also needs to be available (not reserved by any other Clients).
     * @param accom The accommodation the client wants to reserve.
     * @param days The desired amount of days for which it will be reserved.
     * @return Whether the accommodation has been successfully reserved by the Client or not.
     */

    public boolean reserve(Accommodation accom, int days)
    {
        if (this.isLoggedIn()) {
            if(accom.isAvailable())
            {
                if(days>0 && days<=accom.getMaxDays()) {
                    accom.setAvailability(false);
                    accom.setCurrentClient(this.getUsername());
                    LocalDate now=LocalDate.now();
                    LocalDate date2 = now.plusDays(days);
                    accom.setDeadline(date2);
                    reservations.add(accom);
                    accom.getProvider().setTotalReservations(accom.getProvider().getTotalReservations() + 1);
                    System.out.println("You have reserved this accommodation successfully!");
                    System.out.println();
                    return true;
                }
                System.out.println("Cannot reserve this accommodation for so long!");
                System.out.println();
                return false;
            }
            System.out.println("The accommodation is not currently available!");
            System.out.println();
            return false;
        }
        System.out.println("User is not logged in!");
        System.out.println();
        return false;
    }



    /**
     * This method checks whether the reservation deadline has been reached for the specified reserved accommodation and
     * if it has indeed been reached it deletes the reservation from the system.
     * @param accom The reserved accommodation whose deadline needs to be checked.
     * @return Whether the reservation deadline has been reached or not.
     */

    public boolean checkDeadline(Accommodation accom)
    {
        LocalDate now=LocalDate.now();
        if(!accom.getDeadline().isBefore(now)) {
            System.out.println("This accommodation is still in your reservation list!");
            System.out.println();
            return true;
        }
        accom.setAvailability(true);
        accom.setCurrentClient(null);
        accom.setDeadline(null);
        reservations.remove(accom);
        System.out.println("The deadline for this reservation has been reached!");
        System.out.println();
        return false;
    }


    /**
     * A method that cancels the desired reserved accommodation without taking into account its reservation deadline.
     * @param accom The accommodation that the user wants to cancel.
     * @return Whether the accommodation has been cancelled successfully or not.
     */

    public boolean cancel (Accommodation accom)
    {
        if(accom.getCurrentClient().equals(this.getUsername()))
        {
            accom.setAvailability(true);
            accom.setCurrentClient(null);
            accom.setDeadline(null);
            cancellations.add(accom);
            accom.getProvider().setTotalCancellations(accom.getProvider().getTotalCancellations()+1);
            reservations.remove(accom);
            System.out.println("This reservation has been canceled successfully!");
            System.out.println();
            return true;
        }
        System.out.println("You have not reserved this accommodation!");
        System.out.println();
        return false;

    }


    /**
     * Method that displays all of this client's current reservations.
     */

    public void displayReservations() {
        for (Accommodation accom : reservations) {
            accom.displayAccom();
        }
    }


    /**
     * Method that displays all of this client's cancellations.
     */

    public void displayCancels() {
        for (Accommodation accom : cancellations) {
            accom.displayAccom();
        }
    }


    /**
     * Method that searches for a specific object of Accommodation that the client is currently reserving.
     * @param provider A string that contains the username of the accommodation's provider.
     * @param id The identification number of the desired accommodation.
     * @return The desired accommodation that is currently being reserved by the client.
     */

   public Accommodation getReservation(String provider,int id)
    {
        for (Accommodation accom: reservations) {
            if(accom.getProvider().getUsername().equals(provider) && accom.getId()==id)
            {
                return accom;
            }
        }
        System.out.println("This accommodation has not been reserved");
        System.out.println();
        return null;
    }


    /**
     * Method that searches for a specific object of Accommodation that the client has cancelled in the past.
     * @param provider A String that contains the username of the accommodation's provider
     * @param id The identification number of the desired accommodation.
     * @return The desired accommodation that has been reserved and cancelled by the client in the past.
     */

    public Accommodation getCancellation(String provider, int id)
    {
        for (Accommodation accom: cancellations) {
            if(accom.getProvider().getUsername().equals(provider) && accom.getId()==id)
            {
                return accom;
            }
        }
        System.out.println("This accommodation has not been reserved");
        System.out.println();
        return null;
    }

    /**
     * Method that checks whether the given array contains a certain object of Accommodation.
     * @param provider A string that contains the username of the accommodation's provider.
     * @param id The identification number of the desired accommodation.
     * @param accomList An array of accommodations.
     * @return Whether the given array of accommodations contains the desired accommodation or not.
     */

    public boolean containsAccom(String provider,int id, ArrayList<Accommodation> accomList) {
        for (Accommodation accom: accomList) {
            if(accom.getProvider().getUsername().equals(provider) && accom.getId()==id)
            {
                return true;
            }
        }
        return false;
    }

}
