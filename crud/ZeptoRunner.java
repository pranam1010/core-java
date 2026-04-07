class ZeptoRunner {

    public static void main(String[] args){

        ZeptoService service = new ZeptoService();

        ZeptoUser userOne = new ZeptoUser();
        userOne.setUserId(101);
        userOne.setName("pranam");
        userOne.setEmail("pranam@zepto");
        userOne.setAddress("Mangalore");
        userOne.setPhone("9807465578");
        userOne.setOrderValue(500);
        userOne.setDeliveryTime(10);

        boolean result1 = service.validate(userOne);
        System.out.println("is zepto user 1 valid " + result1);
        service.getDetails();


        ZeptoUser userTwo = new ZeptoUser();
        userTwo.setUserId(102);
        userTwo.setName("sathwik");
        userTwo.setEmail("sathwik@zepto");
        userTwo.setAddress("Udupi");
        userTwo.setPhone("9123456780");
        userTwo.setOrderValue(800);
        userTwo.setDeliveryTime(15);

        boolean result2 = service.validate(userTwo);
        System.out.println("is zepto user 2 valid " + result2);
        service.getDetails();


        ZeptoUser userThree = new ZeptoUser();
        userThree.setUserId(103);
        userThree.setName("lalu");
        userThree.setEmail("lalu@zepto");
        userThree.setAddress("Bangalore");
        userThree.setPhone("9012345678");
        userThree.setOrderValue(1200);
        userThree.setDeliveryTime(12);

        boolean result3 = service.validate(userThree);
        System.out.println("is zepto user 3 valid " + result3);
        service.getDetails();


        ZeptoUser userFour = new ZeptoUser();
        userFour.setUserId(104);
        userFour.setName("mahesh");
        userFour.setEmail("mahesh@zepto");
        userFour.setAddress("Mumbai");
        userFour.setPhone("9988776655");
        userFour.setOrderValue(1500);
        userFour.setDeliveryTime(20);

        boolean result4 = service.validate(userFour);
        System.out.println("is zepto user 4 valid " + result4);
        service.getDetails();


        ZeptoUser userFive = new ZeptoUser();
        userFive.setUserId(105);
        userFive.setName("kiran");
        userFive.setEmail("kiran@zepto");
        userFive.setAddress("Chennai");
        userFive.setPhone("9871234560");
        userFive.setOrderValue(700);
        userFive.setDeliveryTime(18);

        boolean result5 = service.validate(userFive);
        System.out.println("is zepto user 5 valid " + result5);
        service.getDetails();
    }
}