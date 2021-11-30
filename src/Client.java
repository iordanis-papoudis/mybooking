import java.util.ArrayList;

public class Client extends User{

    private String address;
    private ArrayList<Accommodation> reservations;
    private ArrayList<Accommodation> cancels;
    private ArrayList<String> messages;



    public Client(String username,String password, String address)
    {
        super(username, password);
        this.address = address;
    }



/*    public ArrayList<Accommodation> searchAccom()
    {

    }

    public boolean reserve(Accommodation)
    {

    }

    public boolean cancel (Accommodation)
    {

    }
    public void addMessage(String s)
    {

    }*/



}
