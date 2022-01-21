import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDatabaseTest {

    AccomDatabase accomDB;
    UserDatabase userDB;
    Accommodation accom;
    Admin admin;
    Admin admin2;
    Provider provider;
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
        provider.register(userDB,admin);
        client.register(userDB,admin);
        admin2=new Admin("admin2","5654",userDB);
        userDB.login(provider.getUsername(),provider.getPassword());
        provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
    }


    @Test
    void searchUser() {
        assertNull(userDB.searchUser("der6"));
        assertNull(userDB.searchUser(null));
        assertNotNull(userDB.searchUser("der"));
    }

    @Test
    void login() {
        assertNull(userDB.login("der6","89"));
        assertNull(userDB.login("der","39"));
        assertNotNull(userDB.login("der","342"));
        assertNull(userDB.login(null,null));

    }
}