class PGRunner {

    public static void main(String[] args){

        PGService service = new PGService();

        PGUser userOne = new PGUser();
        userOne.setPgId(1);
        userOne.setName("pranam");
        userOne.setLocation("Mangalore");
        userOne.setRent(8000);
        userOne.setFoodType("Veg");
        userOne.setContact("9807465578");
        userOne.setOwnerName("Ramesh");

        boolean result1 = service.validate(userOne);
        System.out.println("is pg 1 valid " + result1);
        service.getDetails();


        PGUser userTwo = new PGUser();
        userTwo.setPgId(2);
        userTwo.setName("lalu");
        userTwo.setLocation("Udupi");
        userTwo.setRent(7500);
        userTwo.setFoodType("Veg & Non-Veg");
        userTwo.setContact("9123456780");
        userTwo.setOwnerName("Suresh");

        boolean result2 = service.validate(userTwo);
        System.out.println("is pg 2 valid " + result2);
        service.getDetails();


        PGUser userThree = new PGUser();
        userThree.setPgId(3);
        userThree.setName("rithish");
        userThree.setLocation("Bangalore");
        userThree.setRent(10000);
        userThree.setFoodType("Non-Veg");
        userThree.setContact("9012345678");
        userThree.setOwnerName("Mahesh");

        boolean result3 = service.validate(userThree);
        System.out.println("is pg 3 valid " + result3);
        service.getDetails();


        PGUser userFour = new PGUser();
        userFour.setPgId(4);
        userFour.setName("yashu");
        userFour.setLocation("Mumbai");
        userFour.setRent(12000);
        userFour.setFoodType("Veg");
        userFour.setContact("9988776655");
        userFour.setOwnerName("Kiran");

        boolean result4 = service.validate(userFour);
        System.out.println("is pg 4 valid " + result4);
        service.getDetails();


        PGUser userFive = new PGUser();
        userFive.setPgId(5);
        userFive.setName("kalmesh");
        userFive.setLocation("Chennai");
        userFive.setRent(9000);
        userFive.setFoodType("Veg & Non-Veg");
        userFive.setContact("9871234560");
        userFive.setOwnerName("Arun");

        boolean result5 = service.validate(userFive);
        System.out.println("is pg 5 valid " + result5);
        service.getDetails();
    }
}