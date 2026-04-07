class BlinkitRunner {

    public static void main(String[] args){

        BlinkitService service = new BlinkitService();

        BlinkitUser userOne = new BlinkitUser();
        userOne.setUserId(101);
        userOne.setName("pranam");
        userOne.setEmail("pranam@blinkit");
        userOne.setAddress("Mangalore");
        userOne.setPhone("9807465578");
        userOne.setOrderValue(500);
        userOne.setDeliveryTime(10);

        boolean result1 = service.validate(userOne);
        System.out.println("is blinkit user 1 valid " + result1);
        service.getDetails();


        BlinkitUser userTwo = new BlinkitUser();
        userTwo.setUserId(102);
        userTwo.setName("lalu");
        userTwo.setEmail("lalu@blinkit");
        userTwo.setAddress("Udupi");
        userTwo.setPhone("9123456780");
        userTwo.setOrderValue(800);
        userTwo.setDeliveryTime(15);

        boolean result2 = service.validate(userTwo);
        System.out.println("is blinkit user 2 valid " + result2);
        service.getDetails();


        BlinkitUser userThree = new BlinkitUser();
        userThree.setUserId(103);
        userThree.setName("vignesh");
        userThree.setEmail("vignesh@blinkit");
        userThree.setAddress("Bangalore");
        userThree.setPhone("9012345678");
        userThree.setOrderValue(1200);
        userThree.setDeliveryTime(12);

        boolean result3 = service.validate(userThree);
        System.out.println("is blinkit user 3 valid " + result3);
        service.getDetails();


        BlinkitUser userFour = new BlinkitUser();
        userFour.setUserId(104);
        userFour.setName("ankitha");
        userFour.setEmail("ankitha@blinkit");
        userFour.setAddress("Mumbai");
        userFour.setPhone("9988776655");
        userFour.setOrderValue(1500);
        userFour.setDeliveryTime(20);

        boolean result4 = service.validate(userFour);
        System.out.println("is blinkit user 4 valid " + result4);
        service.getDetails();


        BlinkitUser userFive = new BlinkitUser();
        userFive.setUserId(105);
        userFive.setName("supraj");
        userFive.setEmail("supraj@blinkit");
        userFive.setAddress("Chennai");
        userFive.setPhone("9871234560");
        userFive.setOrderValue(700);
        userFive.setDeliveryTime(18);

        boolean result5 = service.validate(userFive);
        System.out.println("is blinkit user 5 valid " + result5);
        service.getDetails();
    }
}