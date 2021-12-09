import java.util.ArrayList;

/**
* The User class represents all three types of people that are affiliated with the site: Clients,Accommodation Providers
 * and Site Administrators.

 */


public class User {

    private final String username;
    private final String password;
    private boolean login;
    private String authorization;
    private final ArrayList<String> messages;


    public User(String username, String password)
    {
           this.username=username;
           this.password=password;
           this.login = false;
           this.authorization=null;
           messages=new ArrayList<>();
    }

    public void setAuthorization(String authorization) {
        this.authorization=authorization;
    }
    public String getAuthorization() {
        return authorization;
    }

    public String getUsername()
    {
        return username;
    }
    public String getPassword()
    {
        return password;
    }

    public String getLocation()
    {
        return null;
    }
    public ArrayList<String> getMessages()
    {
        return messages;
    }

    public ArrayList<Accommodation> searchAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi, String area, int maxDays, Accommodation.AccomType description, AccomDatabase accomDB)
    {
        ArrayList<Accommodation> accomList= accomDB.searchAccomClient(photos,parkingSpace,wifi);
        if(description != null) {
            searchWithAccomType(description, accomList);
        }
        if(squareMetres>0)
        {
            searchWithSquareMetres(squareMetres,accomList);
        }
        if(price>0) {
            searchWithPrice(price,accomList);
        }
        if(!area.isBlank())
        {
            searchWithArea(area,accomList);
        }
        if(maxDays>0)
        {
            searchWithMaxDays(maxDays,accomList);
        }
        return accomList;
    }

    private void searchWithArea(String area, ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom -> !accom.getProvider().getLocation().equals(area));
    }

    private void searchWithSquareMetres(double squareMetres, ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom -> accom.getSquareMetres() > squareMetres + 10 || accom.getSquareMetres() < squareMetres - 10);
    }

    private void searchWithPrice(double price, ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom -> accom.getPrice() > price);
    }

    private void searchWithMaxDays(int maxDays,ArrayList<Accommodation> accomList)
    {
        accomList.removeIf(accom->accom.getMaxDays()<maxDays);
    }

    private void searchWithAccomType(Accommodation.AccomType description, ArrayList<Accommodation> accomList) {
        accomList.removeIf(accom->accom.getDescription().compareTo(description) != 0);
    }

    public boolean isLoggedIn() {
        return login;
    }

    public void userLogin(String username, String password, UserDatabase userDB) {
        login = userDB.login(username, password);
    }

    public void addMessage(String s)
    {
        messages.add(s);
    }

    public void displayMessages() {

        System.out.println("These are the incoming messages of " + this.getUsername() + ":");
        System.out.println();
        for (String s : messages) {
            System.out.println(s);
        }
        System.out.println();
    }


}
