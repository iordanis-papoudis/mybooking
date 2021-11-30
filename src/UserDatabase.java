import java.util.HashMap;

public class UserDatabase {
    HashMap<String ,String> userdb;

    public UserDatabase()
    {
        userdb= new HashMap<>();
    }

    public boolean add(String username,String password)
    {
/*       if (!userdb.containsKey(username))
       {
           userdb.put(username,password);

           return true;
       }
       return false;
  */
        return true;

    }

    /*public  searchUser(String username)
    {

    }*/



}
