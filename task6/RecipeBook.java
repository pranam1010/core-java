class RecipeBook {
    public static void getSteps(String guestName, String foodItem, int tableNumber, int quantity) {
        System.out.println("Here getSteps method is started");
        IngredientList.checkStock(guestName, foodItem, tableNumber, quantity);
        System.out.println("Getting recipe steps for " + foodItem);
        System.out.println("Here getSteps method is ended");
    }
}