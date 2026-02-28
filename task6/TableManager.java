class TableManager {
    public static void seatGuest(String guestName, String foodItem, int tableNumber, int quantity) {
        System.out.println("Here seatGuest method is started");
        Waiter.takeOrder(guestName, foodItem, tableNumber, quantity);
        System.out.println("Guest: " + guestName);
        System.out.println("Table Number: " + tableNumber);
        System.out.println("Here seatGuest method is ended");
    }
}