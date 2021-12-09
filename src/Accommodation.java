import java.time.LocalDate;
import java.time.format.DateTimeFormatter;



public class Accommodation {
    private boolean photos;
    private double price;
    private double squareMetres;
    private boolean availability;
    private boolean parkingSpace;
    private boolean wifi;
    private int maxDays;
    private LocalDate deadline;
    private String currentClient;
    private Provider provider;
    private int id;
    AccomType description;

    public enum AccomType {
        HOTEL_ROOM, APARTMENT, MAISONETTE
    }

    public Accommodation(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi,int maxDays, AccomType description) {
        this.photos = photos;
        this.price = price;
        this.squareMetres = squareMetres;
        this.parkingSpace = parkingSpace;
        this.wifi = wifi;
        this.availability = true;
        this.currentClient = null;
        this.provider = null;
        this.id = 0;
        this.maxDays=maxDays;
        this.deadline=null;
        this.description = description;
    }

    public AccomType getDescription() {
        return description;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setMaxDays(int maxDays) {
        this.maxDays = maxDays;
    }

    public int getMaxDays() {
        return maxDays;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public boolean hasPhotos() {
        return photos;
    }

    public void setPhotos(boolean photos) {
        this.photos = photos;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getSquareMetres() {
        return squareMetres;
    }

    public void setSquareMetres(double squareMetres) {
        this.squareMetres = squareMetres;
    }

    public boolean isAvailable() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public boolean hasParkingSpace() {
        return parkingSpace;
    }

    public void setParkingSpace(boolean parkingSpace) {
        this.parkingSpace = parkingSpace;
    }

    public boolean hasWifi() {
        return wifi;
    }

    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    public String getCurrentClient() {
        return currentClient;
    }

    public void setCurrentClient(String currentClient) {
        this.currentClient = currentClient;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void displayAccom()
    {
        if (this.getProvider() == null) {
            return;
        }
        System.out.println("Accommodation " + getId() + " of type " + description.toString().replace('_', '-') + " by "+ getProvider().getUsername() + " :");
        System.out.println();

        System.out.println("Price: " + getPrice());

        System.out.println("Square Metres: " + getSquareMetres());



        if(hasPhotos())
            System.out.println("Photos: Available");
        else
            System.out.println("Photos: Unavailable");

        if(hasWifi())
            System.out.println("Wifi: Available");
        else
            System.out.println("Wifi: Unavailable");

        if(hasParkingSpace())
            System.out.println("Parking Space: Available");
        else
            System.out.println("Parking Space: Unavailable");

        if(isAvailable())
            System.out.println("Availability: Free");
        else
        {
            System.out.println("Availability: Reserved");
            System.out.println("Current Client: " + getCurrentClient());
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            System.out.println("Reservation Deadline: " + dtf.format(deadline));
        }

        System.out.println("Max Days of Reservation: " + maxDays);
        System.out.println();

    }

}
