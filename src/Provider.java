import java.util.ArrayList;

public class Provider extends User {
    private String area;
    private int totalReservations;
    private int totalCancels;
    private int accomCounter;
    private ArrayList<String> messages;

    public Provider(String username, String password, String area)
    {
        super(username,password);
        this.area = area;
        this.totalReservations = 0;
        this.totalCancels = 0;
        this.accomCounter = 0;
        messages = new ArrayList<>();
    }

    public void addAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi, AccomDatabase accomDB)
    {
        Accommodation accom = new Accommodation(photos, price, squareMetres, parkingSpace, wifi);
        accom.setProvider(this.getUsername());
        accom.setId(++accomCounter);
        accomDB.add(accom);
        /*accomDB.displayAccom();
        System.out.println();*/

    }

    public void editAccom(int id, boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi, AccomDatabase accomDB)
    {
            Accommodation accom = accomDB.searchAccom(id, this.getUsername());
        if (accom != null) {
            accom.setPhotos(photos);
            accom.setPrice(price);
            accom.setSquareMetres(squareMetres);
            accom.setParkingSpace(parkingSpace);
            accom.setWifi(wifi);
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
            return accomDB.searchAccom(id, this.getUsername());
        }
        return null;
    }

    public ArrayList<Accommodation> searchAccomm()  //with filters
    {
        return  null;
    }


    public void displayAccom(AccomDatabase accomDB)
    {
        if (accomDB != null) {
            for (Accommodation accom : accomDB.searchAccom(this.getUsername())) {
                System.out.println(accom);
            }
        }
    }

}
