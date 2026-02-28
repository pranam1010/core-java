class HeadChef {
    public static void cook(String guestName, String foodItem, int tableNumber, int quantity) {
        System.out.println("Here cook method is started");
        RecipeBook.getSteps(guestName, foodItem, tableNumber, quantity);
        System.out.println("Cooking " + quantity + " " + foodItem + "(s) for " + guestName);
        System.out.println("Here cook method is ended");
    }
}