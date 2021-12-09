import java.util.ArrayList;

public class AccomDatabase {
    ArrayList<Accommodation> accomDB;

    public AccomDatabase(){
        accomDB = new ArrayList<>();
    }

    public void add(Accommodation accom) {
        accomDB.add(accom);
    }

    public void displayAccoms() {
        for (Accommodation accom : accomDB) {
            accom.displayAccom();
        }
    }

    public void displayReservedAccoms() {
        for (Accommodation accom : accomDB) {
            if (!accom.isAvailable())
            accom.displayAccom();
        }
    }

    public Accommodation searchAccom(int id, String username) {
        for (Accommodation accom : accomDB) {
            if ((accom.getId() == id) && accom.getProvider().getUsername().equals(username)) {
                return accom;
            }
        }
        return null;
    }
    public ArrayList<Accommodation> searchAccomProvider(String username) {
        ArrayList<Accommodation> accomList = new ArrayList<>();
        for (Accommodation accom : accomDB) {
            if (accom.getProvider().getUsername().equals(username)) {
                accomList.add(accom);
            }
        }
        return accomList;
    }

    public ArrayList<Accommodation> searchAccomClient(boolean photos, boolean parkingSpace, boolean wifi)
    {
        ArrayList<Accommodation> accomList = new ArrayList<>();
        for (Accommodation accom : accomDB)
        {
              if(accom.hasPhotos()==photos && accom.hasParkingSpace()==parkingSpace && accom.hasWifi()==wifi && accom.isAvailable())
              {
                  accomList.add(accom);
              }
        }
        return accomList;
    }


    public void remove(Accommodation accom) {
        accomDB.remove(accom);
    }
}
