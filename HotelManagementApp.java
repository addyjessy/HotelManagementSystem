public class HotelManagementApp {
    public static void main(String[] args) {
        StandardRoom room1 = new StandardRoom("101", 1, 120.0, true, "Queen", true);
        StandardRoom room2 = new StandardRoom("102", 1, 100.0, true, "Twin", false);
        Suite suite1 = new Suite("201", 2, 250.0, true, 2, true);
        Suite suite2 = new Suite("202", 2, 300.0, true, 3, false);

        room1.displayRoomDetails();
        room2.displayRoomDetails();
        suite1.displayRoomDetails();
        suite2.displayRoomDetails();
    }
}