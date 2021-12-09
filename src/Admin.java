public class Admin extends User{



    public Admin(String username,String password, UserDatabase userDB)
    {
        super(username, password);
        setAuthorization("Admin");
        userDB.add(this);
    }


    public void displayAccom(AccomDatabase accomDB)
    {
        accomDB.displayAccoms();
    }

    public void displayAccom(Accommodation accom) {
        accom.displayAccom();
    }

    public User searchUser(String username, UserDatabase userDB) {
        return userDB.searchUser(username);
    }

    public void displayUsers(UserDatabase userDB)
    {
        if (this.isLoggedIn()) {
            userDB.displayUsers();
        }
    }

    public boolean addProvider(Provider provider, UserDatabase userDB)
    {
        if (isLoggedIn()) {
            if (searchUser(provider.getUsername(), userDB) == null) {
                userDB.add(provider);
                return true;
            }
        }
        return false;
    }

    public boolean addClient(Client client, UserDatabase userDB)
    {
        if (isLoggedIn()) {
            if (searchUser(client.getUsername(), userDB) == null) {
                userDB.add(client);
                return true;
            }
        }
        return false;
    }

    public void sendMessage(String username, String message, UserDatabase userDB)
    {
        if (isLoggedIn()) {
            User user = userDB.searchUser(username);
            if (user != null) {
                if(user instanceof Admin)
                {
                    System.out.println("Cannot send message to this user");
                    System.out.println();
                    return;
                }
                user.addMessage(message);
                System.out.println("Message sent successfully!");
                System.out.println();
                return;
            }
            System.out.println("There is no such user!");
            System.out.println();
            return;
        }
        System.out.println("This action is restricted only for admins!");
        System.out.println();
    }

    public void displayReservedAccommodations(AccomDatabase accomDB) {         //test it!!!
        accomDB.displayReservedAccoms();
    }

}

