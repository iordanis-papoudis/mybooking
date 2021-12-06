import java.util.ArrayList;

public class BookingApp {
    public static void main(String[] args) {
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        Admin admin = new Admin("admin", "1234", userDB);
        //System.out.println(userDB.searchUser(admin.getUsername()).getUsername());
        admin.userLogin(admin.getUsername(), admin.getPassword(), userDB);
        //System.out.println(admin.isLoggedIn());
        Provider provider = new Provider("tsoumakas", "123", "Thessaloniki");
        provider.register(provider.getUsername(), provider.getPassword(), userDB, admin);
        provider.userLogin(provider.getUsername(), provider.getPassword(), userDB);
        provider.addAccom(true, 250.0, 10.0, true, true, accomDB, userDB);
       // provider.displayAccom(accomDB);
        if (provider.containsAccom(5, accomDB)) {
            provider.searchAccom(5, accomDB).displayAccom();
        }
        String str = "asd";
        admin.sendMessage(provider.getUsername(), str, userDB);
       // provider.displayMessages();    //does not work properly
        provider.editAccom(1, false, 100, 11, false, false, accomDB);
        //provider.deleteAccom(1, accomDB);
       // provider.displayAccom(accomDB);
        Client client = new Client("mak", "gh67", "Tsimiski");
        client.register(client.getUsername(), client.getPassword(), userDB, admin);
        client.userLogin(client.getUsername(), client.getPassword(), userDB);
        ArrayList<Accommodation> list = new ArrayList<>();
        list = client.searchAccom(false, 200.0, 15.0, false, false, "Thessaloniki", accomDB);
        for (Accommodation acc : list) {
            client.reserve(acc);
        }
        client.displayReservations();

    /*Provider provider1 = new Provider("tsoumagas", "123", "Thessaloniki");
    provider1.addAccom(true, 260.0, 10.0, true, true, accomDB);*//*
    provider.editAccom(1,true,340.0,10.0,true, true,accomDB);*/
    }
}