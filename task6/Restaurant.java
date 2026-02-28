class Restaurant {
    public static void dine() {
        System.out.println("Here dine method is started");
        TableManager.seatGuest("pranam", "Pasta", 5, 2);
        System.out.println("Here dine method is ended");
    }
}