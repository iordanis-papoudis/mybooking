import java.util.ArrayList;

public class Provider extends User {


    private final String area;
    private int totalReservations;
    private int totalCancels;
    private int accomCounter;


    public Provider(String username, String password, String area)
    {
        super(username,password);
        setAuthorization("Provider");
        this.area = area;
        this.totalReservations = 0;
        this.totalCancels = 0;
        this.accomCounter = 0;

    }

    public void register(String username,String password, UserDatabase userDB, Admin admin) {
        if (admin.addProvider(this, userDB)) {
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

    public boolean containsAccom(int id, AccomDatabase accomDB) {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom == null) {
            System.out.println("Accommodation could not be found!");
            System.out.println();
            return false;
        }
        return true;
    }

    public void setTotalReservations(int totalReservations) {
        this.totalReservations = totalReservations;
    }

    public void setTotalCancels(int totalCancels) {
        this.totalCancels = totalCancels;
    }

    public int getTotalReservations() {
        return totalReservations;
    }

    public int getTotalCancels() {
        return totalCancels;
    }


    public String getLocation()
    {
        return area;
    }



    public void addAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi, int maxDays, Accommodation.AccomType description, AccomDatabase accomDB)
    {
        if (this.isLoggedIn()) {
            if(description == null) {
                System.out.println("You need to specify the type of this accommodation!");
                System.out.println();
                return;
            }
            Accommodation accom = new Accommodation(photos, price, squareMetres, parkingSpace, wifi,maxDays, description);
            accom.setProvider(this);
            accom.setId(++accomCounter);
            accomDB.add(accom);
            return;
        }
        System.out.println("User is not logged in!");
        System.out.println();
    }

    public void editAccom(int id, boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi,int maxDays, AccomDatabase accomDB)
    {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom != null) {
            accom.setPhotos(photos);
            accom.setPrice(price);
            accom.setSquareMetres(squareMetres);
            accom.setParkingSpace(parkingSpace);
            accom.setWifi(wifi);
            accom.setMaxDays(maxDays);
        }
    }

    public boolean deleteAccom(int id, AccomDatabase accomDB) {
        Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom != null) {
            accomDB.remove(accom);
            return true;
        }
        return false;
    }

    public Accommodation searchAccom(int id, AccomDatabase accomDB) {
        if (accomDB != null) {
            Accommodation accom = accomDB.searchAccom(id, this.getUsername());
            if (accom != null) {
                return accom;
            }
            System.out.println("Accommodation could not be found!");
            System.out.println();
        }
        return null;
    }


    public void displayAccom(AccomDatabase accomDB)
    {
        if (accomDB != null) {
            for (Accommodation accom : accomDB.searchAccomProvider(this.getUsername())) {
                accom.displayAccom();
            }
        }
    }


}
