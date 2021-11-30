import java.util.ArrayList;

public class AccomDatabase {
    ArrayList<Accommodation> AccomDB;

    public AccomDatabase(){
        AccomDB = new ArrayList<>();
    }

    public void add(Accommodation accom) {
        AccomDB.add(accom);
    }
    public void displayAccom() {
        for (Accommodation accom : AccomDB) {
            System.out.println(accom.getPrice());
        }
    }
}
