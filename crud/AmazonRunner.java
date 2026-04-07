class AmazonRunner {

    public static void main(String[] args){

        AmazonService service = new AmazonService();

        AmazonUser user1 = new AmazonUser();
        user1.setName("pranam");
        user1.setEmail("pranam@amazon");
        user1.setPassword("1234");
        user1.setAddress("Mangalore");
        user1.setPhone("9876543210");

        boolean result1 = service.createAccount(user1);
        System.out.println("is amazon account 1 valid - " + result1);
        service.getDetails();


        AmazonUser user2 = new AmazonUser();
        user2.setName("sathwik");
        user2.setEmail("sathwik@amazon");
        user2.setPassword("5678");
        user2.setAddress("Udupi");
        user2.setPhone("9123456780");

        boolean result2 = service.createAccount(user2);
        System.out.println("is amazon account 2 valid - " + result2);
        service.getDetails();
    }
}