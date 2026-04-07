class TwitterRunner {

    public static void main(String[] args){

        TwitterService service = new TwitterService();

        TwitterUser userOne = new TwitterUser();
        userOne.setUserId(101);
        userOne.setName("pranam");
        userOne.setUsername("pranam");
        userOne.setEmail("ankitha@twitter");
        userOne.setPassword("123456");
        userOne.setPhone("9807465578");
        userOne.setBio("Hello I am pranam");

        boolean result1 = service.validate(userOne);
        System.out.println("is twitter account 1 valid " + result1);
        service.getDetails();


        TwitterUser userTwo = new TwitterUser();
        userTwo.setUserId(102);
        userTwo.setName("sathwik");
        userTwo.setUsername("sathwik_02");
        userTwo.setEmail("sathwik@twitter");
        userTwo.setPassword("5678");
        userTwo.setPhone("9123456780");
        userTwo.setBio("Hello I am Sathwik");

        boolean result2 = service.validate(userTwo);
        System.out.println("is twitter account 2 valid " + result2);
        service.getDetails();


        TwitterUser userThree = new TwitterUser();
        userThree.setUserId(103);
        userThree.setName("rahul");
        userThree.setUsername("rahul_03");
        userThree.setEmail("rahul@twitter");
        userThree.setPassword("234757");
        userThree.setPhone("9012345678");
        userThree.setBio("Hello I am Rahul");

        boolean result3 = service.validate(userThree);
        System.out.println("is twitter account 3 valid " + result3);
        service.getDetails();


        TwitterUser userFour = new TwitterUser();
        userFour.setUserId(104);
        userFour.setName("karthik");
        userFour.setUsername("karthik");
        userFour.setEmail("ananya@twitter");
        userFour.setPassword("xyz123");
        userFour.setPhone("9988776655");
        userFour.setBio("Hello I am karthik");

        boolean result4 = service.validate(userFour);
        System.out.println("is twitter account 4 valid " + result4);
        service.getDetails();


        TwitterUser userFive = new TwitterUser();
        userFive.setUserId(105);
        userFive.setName("kiran");
        userFive.setUsername("lalu");
        userFive.setEmail("lalu@twitter");
        userFive.setPassword("pass789");
        userFive.setPhone("9871234560");
        userFive.setBio("Hello I am lalu");

        boolean result5 = service.validate(userFive);
        System.out.println("is twitter account 5 valid " + result5);
        service.getDetails();
    }
}