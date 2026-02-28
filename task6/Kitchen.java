class Kitchen {
    public static void receiveOrder(String guestName, String foodItem, int tableNumber, int quantity) {
        System.out.println("Here receiveOrder method is started");
        HeadChef.cook(guestName, foodItem, tableNumber, quantity);
        System.out.println("Kitchen received order");
        System.out.println("Here receiveOrder method is ended");
    }
}