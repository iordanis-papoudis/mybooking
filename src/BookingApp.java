import java.time.LocalDate;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BookingApp {



    public static void main(String[] args) {
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate now = LocalDate.now();
        //System.out.println(dtf.format(now));


        Admin admin = new Admin("admin", "1234", userDB);
        //System.out.println(userDB.searchUser(admin.getUsername()).getUsername());
        admin.userLogin(admin.getUsername(), admin.getPassword(), userDB);
        //System.out.println(admin.isLoggedIn());
        Provider provider = new Provider("tsoumakas", "123", "Thessaloniki");
        provider.register(provider.getUsername(), provider.getPassword(), userDB, admin);
        provider.userLogin(provider.getUsername(), provider.getPassword(), userDB);
        provider.addAccom(true, 250.0, 10.0, true, true,200, accomDB);
       // provider.displayAccom(accomDB);
       /* if (provider.containsAccom(5, accomDB)) {
            provider.searchAccom(5, accomDB).displayAccom();
        }
        */
        //Provider user=(Provider) admin.searchUser("tsoumakas",userDB);


        //System.out.println(provider.getMessages());
        provider.displayMessages();    //does not work properly
        provider.editAccom(1, false, 100, 11, false, false,23, accomDB);
        //provider.deleteAccom(1, accomDB);
        //provider.displayAccom(accomDB);
        Client client = new Client("mak", "gh67", "Tsimiski");
        client.register(client.getUsername(), client.getPassword(), userDB, admin);
        client.userLogin(client.getUsername(), client.getPassword(), userDB);

        //admin.sendMessage(provider.getUsername(), "asd",userDB);
        //provider.displayMessages();
        //admin.sendMessage(client.getUsername(), "asf",userDB);


      //  admin.sendMessage(admin.searchUser(client.getUsername(), userDB).getUsername(),"asd",userDB);
        //client.displayMessages();

        //admin.sendMessage(admin.getUsername(), "ghf",userDB);
       // admin.sendMessageClient(client,"asd");
        //client.displayMessages();
        ArrayList<Accommodation> list = client.searchAccom(false, 100.0, 13.0, false, false, "Thessaloniki",23, accomDB);
        for (Accommodation accom : list) {
           client.reserve(accom,10,now);
        }
       //client.displayReservations();
        System.out.println(client.checkDeadline(list.get(0), now));
        System.out.println(client.checkDeadline(list.get(0),now.plusDays(10)));

      if(client.containsAccom(provider.getUsername(),1, client.getReservations()))
       {
           client.cancel(client.getReservation(provider.getUsername(), 1));
       }
       if(client.containsAccom(provider.getUsername(),2, client.getCancels()))
       client.getCancel(provider.getUsername(),2).displayAccom();

       client.displayCancels();
/*
        Provider provider2 = new Provider("anonymous", "12454u", "Thessaloniki");
        provider2.register(provider2.getUsername(), provider2.getPassword(), userDB, admin);
        provider2.userLogin(provider2.getUsername(), provider2.getPassword(), userDB);
        provider2.addAccom(true, 250.0, 10.0, true, true, 5,accomDB);
       /* Accommodation accom= admin.searchAccom(true, 250.0, 10.0, true, true,"Thessaloniki", accomDB).get(0);
        admin.displayAccom(accom);*/

       // admin.displayUsers(userDB);






    /*Provider provider1 = new Provider("tsoumagas", "123", "Thessaloniki");
    provider1.addAccom(true, 260.0, 10.0, true, true, accomDB);*//*
    provider.editAccom(1,true,340.0,10.0,true, true,accomDB);*/
    }
}