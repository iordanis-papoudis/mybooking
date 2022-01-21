import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    AccomDatabase accomDB;
    UserDatabase userDB;
    Accommodation accom;
    Admin admin;
    Admin admin2;
    Provider provider;
    Client client;
    Client client2;
    @BeforeEach
    void setUp() {
        accomDB=new AccomDatabase();
        userDB=new UserDatabase();
        accom=null;
        provider=new Provider("der","342","etrt");
        client=new Client("ed","453","rfeg");
        admin=new Admin("admin","34",userDB);
        userDB.login(admin.getUsername(),admin.getPassword());
        provider.register(userDB,admin);
        admin2=new Admin("admin2","5354",userDB);
        userDB.login(provider.getUsername(),provider.getPassword());
        provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        client2=new Client("ed2","5756","lht");
        client2.register(userDB,admin);
        userDB.login(client2.getUsername(),client2.getPassword());
    }

    @Test
    void register() {
        assertEquals(0,client.register(userDB,admin));
        assertEquals(-1,client.register(userDB,admin));
        assertEquals(-1,new Client("ed","345","fgs").register(userDB,admin));
        assertEquals(0,new Client("ed2","345","fgs").register(userDB,admin));
        assertEquals(-2,new Client("ed3","687","ghe").register(userDB,admin2));


    }

    @Test
    void reserve() {
        ArrayList<Accommodation> list=accomDB.getAccomDB();
        assertFalse(client.reserve(list.get(0),2));
        client.register(userDB,admin);
        userDB.login(client.getUsername(),client.getPassword());
        assertFalse(client.reserve(list.get(0),500));
        assertFalse(client.reserve(list.get(0),0));
        assertTrue(client.reserve(list.get(0),10));
        assertEquals(1,provider.getTotalReservations());

        assertFalse(client.reserve(list.get(0),10));


        assertFalse(client2.reserve(list.get(0),10));
        client.cancel(list.get(0));
        assertTrue(client2.reserve(list.get(0),1));

    }

    @Test
    void checkDeadline() {
        client.register(userDB,admin);
        userDB.login(client.getUsername(),client.getPassword());
        Accommodation accom1 =accomDB.getAccomDB().get(0);
        client.reserve(accom1,10);
        assertTrue(client.checkDeadline(accom1));
        assertFalse(client2.checkDeadline(accom1));

    }

    @Test
    void cancel() {
        client.register(userDB,admin);
        userDB.login(client.getUsername(),client.getPassword());
        Accommodation accom1 =accomDB.getAccomDB().get(0);
        assertFalse(client.cancel(accom1));
        client.reserve(accom1,10);
        assertTrue(client.cancel(accom1));
        assertEquals(1,provider.getTotalReservations());

    }

}