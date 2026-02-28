class OrderSystem {
    public static void sendToKitchen(String guestName, String foodItem, int tableNumber, int quantity) {
        System.out.println("Here sendToKitchen method is started");
        Kitchen.receiveOrder(guestName, foodItem, tableNumber, quantity);
        System.out.println("Order sent to kitchen");
        System.out.println("Here sendToKitchen method is ended");
    }
}