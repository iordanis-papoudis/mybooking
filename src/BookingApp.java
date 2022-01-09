import java.util.ArrayList;

/**
 * In this class the users and the accommodations are initialised and some functions are called to test if the project works as expected.
 * @author G. Bohoris
 * @author I. Papoudis
 */
public class BookingApp {



    public static void main(String[] args) {

        AccomDatabase accomDB = new AccomDatabase();
        accomDB.read();
        UserDatabase userDB = new UserDatabase();
        accomDB.displayAccoms();


        Admin admin = new Admin("admin", "1234", userDB);
        admin.userLogin(admin.getUsername(), admin.getPassword(), userDB);

        Provider provider1 = new Provider("BOOKER", "123", "Thessaloniki");
        provider1.register(userDB, (Admin)userDB.searchUser("admin"));
        provider1.userLogin(provider1.getUsername(), provider1.getPassword(), userDB);
        provider1.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        accomDB.write();
       // userDB.write();

       /* provider1.addAccom(true, 1000.0, 100.0, true, true,30, Accommodation.AccomType.MAISONETTE, accomDB);
        provider1.displayAccom(accomDB);
        provider1.editAccom(1, false, 100.0, 11.0, false, false,23, accomDB);
        provider1.deleteAccom(2, accomDB);
        provider1.displayAccom(accomDB);

        Client client = new Client("mak", "gh67", "Tsimiski");
        client.register(userDB, admin);
        client.userLogin(client.getUsername(), client.getPassword(), userDB);

        admin.sendMessage(provider1.getUsername(), "Hello",userDB);
        provider1.displayMessages();
        admin.sendMessage(client.getUsername(), "Hi",userDB);


        admin.sendMessage(client.getUsername(),"Welcome",userDB);
        client.displayMessages();

        Provider provider2 = new Provider("BookMe", "bdhbdnh", "Athens");
        provider2.register(userDB, admin);
        provider2.userLogin(provider2.getUsername(), provider2.getPassword(), userDB);
        provider2.addAccom(false, 100.0, 10.0, false, true,45, Accommodation.AccomType.HOTEL_ROOM, accomDB);
        provider2.addAccom(false, 780.0, 89.0, true, false,7, Accommodation.AccomType.MAISONETTE, accomDB);
        provider2.addAccom(false, 100.0, 11.0, false, false, 30, Accommodation.AccomType.APARTMENT, accomDB);

        ArrayList<Accommodation> list = client.searchAccom(false, 1000.0, 14.0, false, false, "",23, null, accomDB);
        for (Accommodation accom : list) {
           accom.displayAccom();
        }

        if(client.reserve(list.get(0), 20)) {
            client.checkDeadline(list.get(0));
            client.displayReservations();
            client.cancel(client.getReservations().get(0));
            client.displayReservations();
        }
        client.reserve(client.getCancellations().get(0), 30);
        client.reserve(list.get(1), 5);

       if(client.containsAccom(provider2.getUsername(),3, client.getReservations()))
       {
           client.cancel(client.getReservation(provider2.getUsername(), 3));
       }

       if(client.containsAccom(provider2.getUsername(),3, client.getCancellations())) {
           client.getCancellation(provider2.getUsername(), 3).displayAccom();
       }
       client.displayCancels();

       Accommodation accom= list.get(0);
       admin.displayAccom(accom);*/
        //userDB.read();
        userDB.displayUsers();
        userDB.write();


    }
}