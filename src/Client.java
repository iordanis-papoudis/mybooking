import java.util.ArrayList;
import java.time.LocalDate;

public class Client extends User{

    private String address;
    private ArrayList<Accommodation> reservations;
    private ArrayList<Accommodation> cancels;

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

    public void register(String username,String password, UserDatabase userDB, Admin admin) {
        if (admin.addClient(this, userDB)) {
            System.out.println("Successful user registration");
            return;
        } else if (admin.isLoggedIn()) {
            System.out.println("This username is already taken!");
            return;
        }
        System.out.println("This action could not be performed!");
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
                    return true;
                }
                System.out.println("Cannot reserve this accommodation for so long!");
                return false;
            }
            System.out.println("The accommodation is not currently available!");
            return false;
        }
        System.out.println("User is not logged in!");
        return false;
    }

    public boolean checkDeadline(Accommodation accom, LocalDate date1)
    {
        if(!accom.getDeadline().isBefore(date1)) {   //used to be accom.getDeadline.isAfter(date1) so it wouldn't work for the same date
            return true;
        }
        accom.setAvailability(true);
        accom.setCurrentClient(null);
        accom.setDeadline(null);
        reservations.remove(accom);
        return false;
    }


    public boolean cancel (Accommodation accom) // client forcibly cancels reservations without taking into account time elapsed
    {
        if(accom.getCurrentClient().equals(this.getUsername()))
        {
            accom.setAvailability(true);
            accom.setCurrentClient(null);
            accom.setDeadline(null);
            cancels.add(accom);
            accom.getProvider().setTotalCancels(accom.getProvider().getTotalCancels()+1);
            reservations.remove(accom);
            return true;
        }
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
