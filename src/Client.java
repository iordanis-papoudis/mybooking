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
        reservations =new ArrayList<>();
        cancels=new ArrayList<>();
        messages = new ArrayList<>();
    }

    public String getLocation()
    {
        return address;
    }


   public ArrayList<Accommodation> searchAccom(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi,String area,AccomDatabase accomDB)
    {
        ArrayList<Accommodation> accomList= accomDB.searchAccomClient(photos,parkingSpace,wifi);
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
        return accomList;


    }

    private void searchWithArea(String area, ArrayList<Accommodation> accomList)
    {
        for (Accommodation accom: accomList)
        {
            if(accom.getProvider().getLocation().equals(area))
            {
                accomList.remove(accom);
            }
        }
    }

    private void searchWithSquareMetres(double squareMetres, ArrayList<Accommodation> accomList)
    {
        for (Accommodation accom: accomList)
        {
            if(accom.getSquareMetres()<=squareMetres+10 && accom.getSquareMetres()>=squareMetres-10)
            {
                accomList.remove(accom);
            }
        }
    }

    private void searchWithPrice(double price, ArrayList<Accommodation> accomList)
    {
        for (Accommodation accom: accomList)
        {
            if(accom.getPrice()>price)
            {
                accomList.remove(accom);
            }
        }
    }


    public boolean reserve(Accommodation accom)
    {
        if(accom.isAvailable())
        {
            accom.setAvailability(false);
            accom.setCurrentClient(this.getUsername());
            reservations.add(accom);
            accom.getProvider().setTotalReservations(accom.getProvider().getTotalReservations()+1);
            return true;
        }
        return false;
    }

    public boolean cancel (Accommodation accom) // client forcibly cancels reservations without taking into account time elapsed
    {
        if(accom.getCurrentClient().equals(this.getUsername()))
        {
            accom.setAvailability(true);
            accom.setCurrentClient(null);
            cancels.add(accom);
            accom.getProvider().setTotalCancels(accom.getProvider().getTotalCancels()+1);
            return true;
        }
        return false;

    }
    public void addMessage(String s)
    {

    }



}
