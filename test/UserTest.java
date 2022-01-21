import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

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
    void addMessage() {
        provider.addMessage(null);
        assertEquals(0,provider.getMessages().size());
        provider.addMessage("");
        assertEquals(1,provider.getMessages().size());
    }
}