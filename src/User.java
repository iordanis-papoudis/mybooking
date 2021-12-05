/**
* The User class represents all three types of people that are affiliated with the site: Clients,Accommodation Providers
 * and Site Administrators.

 */


public class User {

    private final String username;
    private final String password;


    public User(String username ,String password)
    {
           this.username=username;
           this.password=password;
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






}
