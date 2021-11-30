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

    public Accommodation searchAccom(int id, String username) {
        for (Accommodation accom : AccomDB) {
            if ((accom.getId() == id) && accom.getProvider().equals(username)) {
                return accom;
            }
        }
        return null;
    }
    public ArrayList<Accommodation> searchAccom(String username) {
        ArrayList<Accommodation> accomList = new ArrayList<>();
        for (Accommodation accom : AccomDB) {
            if (accom.getProvider().equals(username)) {
                accomList.add(accom);
            }
        }
        return accomList;
    }

    public void remove(Accommodation accom) {
        AccomDB.remove(accom);
    }
}
