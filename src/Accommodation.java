
public class Accommodation {
    private boolean photos;
    private double price;
    private double squareMetres;
    private boolean availability;
    private boolean parkingSpace;
    private boolean wifi;
    private String currentClient;
    private Provider provider;
    private int id;

    public Accommodation(boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi) {
        this.photos = photos;
        this.price = price;
        this.squareMetres = squareMetres;
        this.parkingSpace = parkingSpace;
        this.wifi = wifi;
        this.availability = true;
        this.currentClient = null;
        this.provider = null;
        this.id = 0;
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
}
