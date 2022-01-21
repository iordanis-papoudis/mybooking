import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
/**
 * This class represents the database where the information of every registered Accommodation is stored
 * ({@link Accommodation}).
 *
 *  @author G. Bohoris
 *  @author I. Papoudis
*/
public class AccomDatabase {


    ArrayList<Accommodation> accomDB;

    /**
     * Constructor
     */

    public AccomDatabase(){
        accomDB = new ArrayList<>();
    }

    /**
     * Getter for the database where registered accommodations are stored.
     * @return an ArrayList of all the registered accommodations.
     */
    public ArrayList<Accommodation> getAccomDB() {
        return accomDB;
    }

    /**
     * A method to add Accommodations in the database.
     * @param accom A single Accommodation.
     */
    public void add(Accommodation accom) {
        accomDB.add(accom);
    }

    /**
     * Method that returns a list of all Accommodations in the database that are currently reserved by Clients.
     * @return An ArrayList of all the reserved accommodations that are registered in the Accommodation Database.
     */
    public ArrayList<Accommodation> getReservedAccoms() {
        ArrayList<Accommodation> reservedAccoms=new ArrayList<>();
        for (Accommodation accom : accomDB) {
            if (!accom.isAvailable())
                reservedAccoms.add(accom);
        }
        return reservedAccoms;
    }

    /**
     * Method for searching a single object of Accommodation in the database based on its identification number and the
     * username of its Provider.
     * @param id The identification number of the Accommodation.
     * @param username The username of the Provider that created the Accommodation.
     * @return An object of Accommodation that has the specified id {@code id} and simultaneously its Provider has the
     * specified username {@code username}. If not found in the database, the return value will be null.
     */

    public Accommodation searchAccom(int id, String username) {
        for (Accommodation accom : accomDB) {
            if ((accom.getId() == id) && accom.getProvider().getUsername().equals(username)) {
                return accom;
            }
        }
        return null;
    }



    /**
     * A method that searches the database for all Accommodations whose Provider has the desired username
     * and returns an array of said Accommodations (this method is mainly used by Providers).
     * @param username The username of the Provider whose Accommodations we want to access.
     * @return An array of the Accommodations that belong to the Provider with the specified username {@code username}.
     */

    public ArrayList<Accommodation> searchAccomProvider(String username) {
        ArrayList<Accommodation> accomList = new ArrayList<>();
        for (Accommodation accom : accomDB) {
            if (accom.getProvider().getUsername().equals(username)) {
                accomList.add(accom);
            }
        }
        return accomList;
    }


    /**
     * Method that searches the database for all Accommodations that fulfill the specified conditions (photos,parking
     * space, Wi-Fi) (mainly used by Clients or Admins). The accommodations it returns are all available (have not been
     * reserved by anyone yet).
     * @param photos A boolean parameter that specifies whether the desired Accommodations must have uploaded photos or
     *              not.
     * @param parkingSpace A boolean parameter that specifies whether the desired Accommodations must have available
     *                     parking space or not.
     * @param wifi A boolean parameter that specifies whether the desired Accommodations must have available
     *             Wi-Fi or not.
     * @return An array of registered Accommodations that fulfill the parameters above.
     */

    public ArrayList<Accommodation> searchAccomClient(boolean photos, boolean parkingSpace, boolean wifi)
    {
        ArrayList<Accommodation> accomList = new ArrayList<>();
        for (Accommodation accom : accomDB)
        {
              if((accom.hasPhotos()==photos || accom.hasPhotos() ) && (accom.hasParkingSpace()==parkingSpace || accom.hasParkingSpace()) && (accom.hasWifi()==wifi || accom.hasWifi()) && accom.isAvailable())
              {
                  accomList.add(accom);
              }
        }
        return accomList;
    }

    /**
     * Method that removes Accommodations from the database.
     * @param accom The Accommodation we want removed from the database.
     */

    public void remove(Accommodation accom) {
        accomDB.remove(accom);
    }


    /**
     * Method that reads an ArrayList of Accommodations from a file and adds them to the Accommodation Database.
     */
    public void read()
    {
        try(ObjectInputStream in=new ObjectInputStream(new FileInputStream("AccomDatabase.bin")))
        {
            accomDB=(ArrayList<Accommodation>) in.readObject();
        }
        catch(IOException | ClassNotFoundException e)
        {
            System.out.println("Data could not be loaded");
        }

    }


    /**
     * Method that writes an ArrayList of Accommodations from the Accommodation Database to a file.
     */
    public void write()
    {

        try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("AccomDatabase.bin")))
        {
            out.writeObject(accomDB);
        }
        catch(IOException e)
        {
            System.out.println("Data could not be stored");
        }
    }
}
