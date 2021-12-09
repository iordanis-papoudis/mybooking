import java.time.LocalDate;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * In this class the users and the accommodations are initialised and some functions are called to test if the project works as expected.
 * @author: G. Bohoris
 * @author: I. Papoudis
 */
public class BookingApp {



    public static void main(String[] args) {
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate now = LocalDate.now();

        Admin admin = new Admin("admin", "1234", userDB);
        admin.userLogin(admin.getUsername(), admin.getPassword(), userDB);

        Provider provider1 = new Provider("BOOKER", "123", "Thessaloniki");
        provider1.register(provider1.getUsername(), provider1.getPassword(), userDB, admin);
        provider1.userLogin(provider1.getUsername(), provider1.getPassword(), userDB);
        provider1.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        provider1.addAccom(true, 1000.0, 100.0, true, true,30, Accommodation.AccomType.MAISONETTE, accomDB);
        provider1.displayAccom(accomDB);
        provider1.editAccom(1, false, 100.0, 11.0, false, false,23, accomDB);
        provider1.deleteAccom(2, accomDB);
        provider1.displayAccom(accomDB);

        Client client = new Client("mak", "gh67", "Tsimiski");
        client.register(client.getUsername(), client.getPassword(), userDB, admin);
        client.userLogin(client.getUsername(), client.getPassword(), userDB);

        admin.sendMessage(provider1.getUsername(), "Hello",userDB);
        provider1.displayMessages();
        admin.sendMessage(client.getUsername(), "Hi",userDB);


        admin.sendMessage(client.getUsername(),"Welcome",userDB);
        client.displayMessages();

        Provider provider2 = new Provider("BookMe", "bdhbdnh", "Athens");
        provider2.register(provider2.getUsername(), provider2.getPassword(), userDB, admin);
        provider2.userLogin(provider2.getUsername(), provider2.getPassword(), userDB);
        provider2.addAccom(false, 100.0, 10.0, false, true,45, Accommodation.AccomType.HOTEL_ROOM, accomDB);
        provider2.addAccom(false, 780.0, 89.0, true, false,7, Accommodation.AccomType.MAISONETTE, accomDB);
        provider2.addAccom(false, 100.0, 11.0, false, false, 30, Accommodation.AccomType.APARTMENT, accomDB);

        ArrayList<Accommodation> list = client.searchAccom(false, 1000.0, 14.0, false, false, "",23, null, accomDB);
        for (Accommodation accom : list) {
           accom.displayAccom();
        }

        if(client.reserve(list.get(0), 20, now)) {
            client.checkDeadline(list.get(0), now);
            client.displayReservations();
            client.cancel(client.getReservations().get(0));
            client.displayReservations();
        }
        client.reserve(client.getCancels().get(0), 30, now);
        client.reserve(list.get(1), 5, now);

       if(client.containsAccom(provider2.getUsername(),3, client.getReservations()))
       {
           client.cancel(client.getReservation(provider2.getUsername(), 3));
       }

       if(client.containsAccom(provider2.getUsername(),3, client.getCancels())) {
           client.getCancel(provider2.getUsername(), 3).displayAccom();
       }
       client.displayCancels();

       Accommodation accom= list.get(0);
       admin.displayAccom(accom);

       admin.displayUsers(userDB);
    }
}