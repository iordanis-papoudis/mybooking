import java.util.ArrayList;

public class Provider extends User {
    private static AccomDatabase accomDB;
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

    private static void accomDBInit() {
        accomDB = new AccomDatabase();
    }

    public void addAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi)
    {
        Accommodation accom = new Accommodation(photos, price, squareMetres, parkingSpace, wifi);
        accom.setProvider(this.getUsername());
        accom.setId(++accomCounter);
        accomDB.add(accom);
        accomDB.displayAccom();
        System.out.println();

    }

    public void editAccom()
    {

    }

    public boolean deleteAccom()
    {
        return true;
    }
    public ArrayList<Accommodation> searchAccomm()
    {
        return  null;
    }
    public void displayAccom()
    {

    }

}
