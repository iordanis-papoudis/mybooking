import java.util.ArrayList;

public class Client extends User{

    private String address;
    private ArrayList<Accommodation> reservations;
    private ArrayList<Accommodation> cancels;

    public Client(String username,String password, String address)
    {
        super(username, password);
        this.address = address;
        reservations =new ArrayList<>();
        cancels=new ArrayList<>();
    }

    public String getLocation()
    {
        return address;
    }

    public void register(String username,String password, UserDatabase userDB, Admin admin) {
        if (admin.addUser(username, password, userDB)) {
            System.out.println("Successful user registration");
            return;
        } else if (admin.isLoggedIn()) {
            System.out.println("This username is already taken!");
            return;
        }
        System.out.println("This action could not be performed!");
    }

    public boolean reserve(Accommodation accom)
    {
        if (this.isLoggedIn()) {
            if(accom.isAvailable())
            {
                accom.setAvailability(false);
                accom.setCurrentClient(this.getUsername());
                reservations.add(accom);
                accom.getProvider().setTotalReservations(accom.getProvider().getTotalReservations()+1);
                return true;
            }
            System.out.println("The accommodation is not currently available!");
            return false;
        }
        System.out.println("User is not logged in!");
        return false;
    }

    public boolean cancel (Accommodation accom) // client forcibly cancels reservations without taking into account time elapsed
    {
        if(accom.getCurrentClient().equals(this.getUsername()))
        {
            accom.setAvailability(true);
            accom.setCurrentClient(null);
            cancels.add(accom);
            accom.getProvider().setTotalCancels(accom.getProvider().getTotalCancels()+1);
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
}
