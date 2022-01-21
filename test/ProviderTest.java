import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProviderTest {
    AccomDatabase accomDB;
    UserDatabase userDB;
    Accommodation accom;
    Admin admin;
    Admin admin2;
    Provider provider;
    Provider provider2;
    Client client;
    @BeforeEach
    void setUp() {
        accomDB=new AccomDatabase();
        userDB=new UserDatabase();
        accom=null;
        provider=new Provider("der","342","etrt");
        client=new Client("ed","453","rfeg");
        admin=new Admin("admin","34",userDB);
        userDB.login(admin.getUsername(),admin.getPassword());
        provider2=new Provider("der2","678","ter");
        provider2.register(userDB,admin);
        client.register(userDB,admin);
        userDB.login(client.getUsername(),client.getPassword());
        admin2=new Admin("admin2","5654",userDB);
        userDB.login(provider2.getUsername(),provider2.getPassword());
    }
    @Test
    void register() {
        assertEquals(0,provider.register(userDB,admin));
        assertEquals(-1,provider.register(userDB,admin));
        assertEquals(-1,new Provider("der","345","fgs").register(userDB,admin));
        assertEquals(0,new Provider("der3","345","fgs").register(userDB,admin));
        assertEquals(-2,new Provider("der4","687","ghe").register(userDB,admin2));
    }

    @Test
    void addAccom() {
        provider.register(userDB,admin);
        assertFalse(provider.addAccom(true, 560.0, 43.0, true, true,10, Accommodation.AccomType.APARTMENT, accomDB));
        userDB.login(provider.getUsername(),provider.getPassword());
        assertFalse(provider.addAccom(true, 560.0, 43.0, true, true,10,null, accomDB));
        assertTrue(provider.addAccom(true, 560.0, 43.0, true, true,10, Accommodation.AccomType.APARTMENT, accomDB));

    }

    @Test
    void editAccom() {
        provider.register(userDB,admin);
        userDB.login(provider.getUsername(),provider.getPassword());
        provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        assertFalse(provider.editAccom(2,true,1000,78,true,true,20,accomDB));
        assertTrue(provider.editAccom(1,true,1000,78,true,true,20,accomDB));


    }

    @Test
    void deleteAccom() {
        provider.register(userDB,admin);
        userDB.login(provider.getUsername(),provider.getPassword());
        provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        assertFalse(provider.deleteAccom(2,accomDB));
        client.reserve(accomDB.getAccomDB().get(0),10);
        assertFalse(provider.deleteAccom(1,accomDB));
        client.cancel((accomDB.getAccomDB().get(0)));
        assertTrue(provider.deleteAccom(1,accomDB));

    }

    @Test
    void searchAccom() {
        provider.register(userDB,admin);
        userDB.login(provider.getUsername(),provider.getPassword());
        provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        assertNull(provider.searchAccom(2,accomDB));
        assertNotNull(provider.searchAccom(1,accomDB));
    }
}