class Waiter {
    public static void takeOrder(String guestName, String foodItem, int tableNumber, int quantity) {
        System.out.println("Here takeOrder method is started");
        OrderSystem.sendToKitchen(guestName, foodItem, tableNumber, quantity);
        System.out.println("Order Taken: " + foodItem);
        System.out.println("Quantity: " + quantity);
        System.out.println("Here takeOrder method is ended");
    }
}