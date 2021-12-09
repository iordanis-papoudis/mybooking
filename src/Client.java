import java.util.ArrayList;
import java.time.LocalDate;

/**
 * This class represents a client who is trying to reserve various kinds of Accommodations through the platform.
 * A client must have entered a username (which must be unique),a password and an address of residence as information
 * so that they can be later registered in the database. They also have the ability to view their own (current) reservations and
 * cancels.
 * @author G. Bohoris
 * @author I. Papoudis
 */

public class Client extends User{

    private String address;
    private final ArrayList<Accommodation> reservations;
    private final ArrayList<Accommodation> cancels;


    public Client(String username,String password, String address)
    {
        super(username, password);
        setAuthorization("Client");
        this.address = address;
        reservations =new ArrayList<>();
        cancels=new ArrayList<>();

    }

    public ArrayList<Accommodation> getReservations() {
        return reservations;
    }

    public ArrayList<Accommodation> getCancels() {
        return cancels;
    }

    public String getLocation()
    {
        return address;
    }

    public void register(UserDatabase userDB, Admin admin) {
        if (admin.addClient(this, userDB)) {
            System.out.println("Successful user registration");
            System.out.println();
            return;
        } else if (admin.isLoggedIn()) {
            System.out.println("This username is already taken!");
            System.out.println();
            return;
        }
        System.out.println("This action could not be performed!");
        System.out.println();
    }

    public boolean reserve(Accommodation accom, int days, LocalDate date1)
    {
        if (this.isLoggedIn()) {
            if(accom.isAvailable())
            {
                if(days<=accom.getMaxDays()) {
                    accom.setAvailability(false);
                    accom.setCurrentClient(this.getUsername());
                    LocalDate date2 = date1.plusDays(days);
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

    public boolean checkDeadline(Accommodation accom, LocalDate date1)
    {
        if(!accom.getDeadline().isBefore(date1)) {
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


    public boolean cancel (Accommodation accom)
    {
        if(accom.getCurrentClient().equals(this.getUsername()))
        {
            accom.setAvailability(true);
            accom.setCurrentClient(null);
            accom.setDeadline(null);
            cancels.add(accom);
            accom.getProvider().setTotalCancels(accom.getProvider().getTotalCancels()+1);
            reservations.remove(accom);
            System.out.println("This reservation has been canceled successfully!");
            System.out.println();
            return true;
        }
        System.out.println("You have not reserved this accommodation!");
        System.out.println();
        return false;

    }

    public void displayReservations() {
        for (Accommodation accom : reservations) {
            accom.displayAccom();
        }
    }

    public void displayCancels() {
        for (Accommodation accom : cancels) {
            accom.displayAccom();
        }
    }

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
    public Accommodation getCancel(String provider,int id)
    {
        for (Accommodation accom: cancels) {
            if(accom.getProvider().getUsername().equals(provider) && accom.getId()==id)
            {
                return accom;
            }
        }
        System.out.println("This accommodation has not been reserved");
        System.out.println();
        return null;
    }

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
