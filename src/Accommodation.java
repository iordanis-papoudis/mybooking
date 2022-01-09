import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * This class represents an accommodation that has specific characteristics and is provided by an Accommodation Provider
 * for a Client to book.
 * @author G. Bohoris
 * @author I. Papoudis
 */
public class Accommodation implements Serializable {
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

    /**
     * The different types that an accommodation can belong to.
     */
    public enum AccomType {
        HOTEL_ROOM, APARTMENT, MAISONETTE
    }

    /**
     * This is the constructor of the class Accommodation.
     * @param photos a boolean that defines if there are uploaded photos of an accommodation in the Booking App or not.
     * @param price the price of an accommodation.
     * @param squareMetres the size of the area an accommodation is comprised of (in square metres).
     * @param parkingSpace a boolean that defines if an accommodation offers a reserved parking space or not.
     * @param wifi a boolean that defines whether an accommodation provides its client with a Wi-Fi network or not.
     * @param maxDays the maximum number of days an accommodation can be booked for.
     * @param description the type of accommodation this accommodation belongs to.
     */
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

    /**
     * A getter for the description of an accommodation.
     * @return description of the accommodation's type.
     */
    public AccomType getDescription() {
        return description;
    }

    /**
     * A setter for the deadline of an accommodation's booking.
     * @param deadline the last date that the accommodation will be booked for.
     */
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    /**
     * A setter for the maxdays (maximum number of days the accommodation can be booked for) field.
     * @param maxDays the maximum number of days the accommodation can be booked for.
     */
    public void setMaxDays(int maxDays) {
        this.maxDays = maxDays;
    }

    /**
     * A getter for the maxdays field.
     * @return the maximum number of days the accommodation can be booked for.
     */
    public int getMaxDays() {
        return maxDays;
    }

    /**
     * A getter for the accommodation's booking's deadline.
     * @return the last date that the accommodation will be booked for.
     */
    public LocalDate getDeadline() {
        return deadline;
    }

    /**
     * A getter for whether an accommodation has uploaded photos or not.
     * @return whether the accommodation has uploaded photos or not.
     */
    public boolean hasPhotos() {
        return photos;
    }

    /**
     * A setter for defining if an accommodation has uploaded photos or not.
     * @param photos whether the accommodation has uploaded photos or not.
     */
    public void setPhotos(boolean photos) {
        this.photos = photos;
    }

    /**
     * A getter for the price of an accommodation.
     * @return the accommodation's price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * A setter for the price of an accommodation.
     * @param price the accommodation's price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * A getter for the size of an accommodation's area in square metres.
     * @return the size of the accommodation's area in square metres.
     */
    public double getSquareMetres() {
        return squareMetres;
    }

    /**
     * A setter for the size of an accommodation's area in square metres.
     * @param squareMetres the size of the accommodation's area in square metres.
     */
    public void setSquareMetres(double squareMetres) {
        this.squareMetres = squareMetres;
    }

    /**
     * A getter for an accommodation's availability.
     * @return whether the accommodation is available or not.
     */
    public boolean isAvailable() {
        return availability;
    }

    /**
     * A setter for an accommodation's availability.
     * @param availability whether the accommodation is available or not.
     */
    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    /**
     * A getter for whether an accommodation has a parking space or not.
     * @return whether an accommodation has a parking space or not.
     */
    public boolean hasParkingSpace() {
        return parkingSpace;
    }

    /**
     * A setter for whether an accommodation has a parking space or not.
     * @param parkingSpace whether an accommodation has a parking space or not.
     */
    public void setParkingSpace(boolean parkingSpace) {
        this.parkingSpace = parkingSpace;
    }

    /**
     * A getter for whether an accommodation has Wi-Fi or not.
     * @return whether an accommodation has Wi-Fi or not.
     */
    public boolean hasWifi() {
        return wifi;
    }

    /**
     * A setter for whether an accommodation has Wi-Fi or not.
     * @param wifi whether an accommodation has Wi-Fi or not.
     */
    public void setWifi(boolean wifi) {
        this.wifi = wifi;
    }

    /**
     * A getter for the current client of a booked accommodation.
     * @return the username of the current client of an accommodation.
     */
    public String getCurrentClient() {
        return currentClient;
    }

    /**
     * A setter for the current client of a booked accommodation.
     * @param currentClient the username of the current client of an accommodation.
     */
    public void setCurrentClient(String currentClient) {
        this.currentClient = currentClient;
    }

    /**
     * A getter for the provider that provides an accommodation for booking.
     * @return the username of the provider of an accommodation.
     */
    public Provider getProvider() {
        return provider;
    }

    /**
     * A setter for the provider that provides an accommodation for booking.
     * @param provider the username of the provider of an accommodation.
     */
    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    /**
     * A getter for the id number of an accommodation.
     * @return the unique id number of a provider's accommodation.
     */
    public int getId() {
        return id;
    }

    /**
     * A setter for the id number of an accommodation.
     * @param id the unique id number of a provider's accommodation.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * A method that displays an accommodation and all its characteristics.
     */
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

    @Override
    public String toString() {
        return "Accommodation "+ getId();
    }
}
