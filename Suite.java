    public class Suite extends HotelRoom {
    private int numberOfBedrooms;
    private boolean hasKitchen;

    public Suite(String roomNumber, int floorNumber, double nightlyRate, boolean available,
                 int numberOfBedrooms, boolean hasKitchen) {
        super(roomNumber, floorNumber, nightlyRate, available);
        this.numberOfBedrooms = numberOfBedrooms;
        this.hasKitchen = hasKitchen;
    }

    public int getNumberOfBedrooms() {
        return numberOfBedrooms;
    }

    public boolean hasKitchen() {
        return hasKitchen;
    }

    public double calculateServiceCharge() {
        return getNightlyRate() * 0.10;
    }

    @Override
    public void displayRoomDetails() {
        System.out.println("--- Suite ---");
        super.displayRoomDetails();
        System.out.println("Bedrooms    : " + numberOfBedrooms);
        System.out.println("Kitchen     : " + (hasKitchen ? "Yes" : "No"));
        System.out.printf("Service Chg : $%.2f per night%n", calculateServiceCharge());
    }
} 
    
