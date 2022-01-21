import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AccomDatabaseTest {

    AccomDatabase accomDB;
    UserDatabase userDB;
    Accommodation accom;
    Admin admin;
    Provider provider;
    Client client;
    @BeforeEach
    void setUp() {
        accomDB=new AccomDatabase();
        userDB=new UserDatabase();
        accom=null;
        provider=new Provider("der","342","etrt");
        client=new Client("ef","453","rfeg");
        admin=new Admin("admin","34",userDB);
        userDB.login(admin.getUsername(),admin.getPassword());
        provider.register(userDB,admin);
        userDB.login(provider.getUsername(),provider.getPassword());
        provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
    }


    @Test
    void searchAccom() {
        assertNull(accomDB.searchAccom(23, "der"));
        assertNull(accomDB.searchAccom(1,"den"));
        assertNotNull(accomDB.searchAccom(1,"der"));
        assertNull(accomDB.searchAccom(0,""));
    }

    @Test
    void searchAccomProvider() {
        ArrayList<Accommodation> list=new ArrayList<>();
        assertEquals(list,accomDB.searchAccomProvider(""));
        assertEquals(list,accomDB.searchAccomProvider(null));
        assertEquals(list,accomDB.searchAccomProvider("den"));
        list=accomDB.getAccomDB();
        assertEquals(list,accomDB.searchAccomProvider("der"));

    }


}