import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdminTest {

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
        UserDatabase userDB2=new UserDatabase();
        assertNull(admin.searchUser("",userDB));
        assertNull(admin.searchUser("der",userDB2));
        assertNull(admin.searchUser("",userDB2));
        assertNull(admin.searchUser("",userDB));
        assertNotNull(admin.searchUser("der",userDB));


    }

    @Test
    void addProvider() {
        assertFalse(admin.addProvider(new Provider("der","4543","ath"),userDB));
        assertTrue(admin.addProvider(new Provider("der2","35","th"),userDB));
        assertFalse(admin2.addProvider(new Provider("der3","357","ty"),userDB));
    }

    @Test
    void addClient() {
        assertFalse(admin.addClient(new Client("der","4543","ath"),userDB));
        assertTrue(admin.addClient(new Client("der2","35","th"),userDB));
        assertFalse(admin2.addClient(new Client("ed3","357","ty"),userDB));
    }

    @Test
    void sendMessage() {
        assertFalse(admin.sendMessage("admin","hi",userDB));
        assertTrue(admin.sendMessage("der","hi",userDB));
        assertTrue(admin.sendMessage("ed","hi",userDB));
        assertFalse(admin.sendMessage("random","hi",userDB));
        assertFalse(admin.sendMessage(null,"hi",userDB));
    }
}