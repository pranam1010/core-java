class YouTubeRunner {

    public static void main(String[] args){

        YouTubeService service = new YouTubeService();

        YouTubeUser userOne = new YouTubeUser();
        userOne.setChannelId(101);
        userOne.setName("ankitha");
        userOne.setChannelName("pranam ");
        userOne.setEmail("pranam@youtube");
        userOne.setSubscribers(5000);
        userOne.setTotalVideos(120);
        userOne.setCategory("Vlogs");

        boolean result1 = service.validate(userOne);
        System.out.println("is youtube channel 1 valid " + result1);
        service.getDetails();


        YouTubeUser userTwo = new YouTubeUser();
        userTwo.setChannelId(102);
        userTwo.setName("sathwik");
        userTwo.setChannelName("Sathwik ");
        userTwo.setEmail("sathwik@youtube");
        userTwo.setSubscribers(8000);
        userTwo.setTotalVideos(200);
        userTwo.setCategory("Technology");

        boolean result2 = service.validate(userTwo);
        System.out.println("is youtube channel 2 valid " + result2);
        service.getDetails();


        YouTubeUser userThree = new YouTubeUser();
        userThree.setChannelId(103);
        userThree.setName("rahul");
        userThree.setChannelName("Rahul ");
        userThree.setEmail("rahul@youtube");
        userThree.setSubscribers(15000);
        userThree.setTotalVideos(350);
        userThree.setCategory("Gaming");

        boolean result3 = service.validate(userThree);
        System.out.println("is youtube channel 3 valid " + result3);
        service.getDetails();


        YouTubeUser userFour = new YouTubeUser();
        userFour.setChannelId(104);
        userFour.setName("lalu");
        userFour.setChannelName("laliu ");
        userFour.setEmail("lalu@youtube");
        userFour.setSubscribers(10000);
        userFour.setTotalVideos(180);
        userFour.setCategory("Lifestyle");

        boolean result4 = service.validate(userFour);
        System.out.println("is youtube channel 4 valid " + result4);
        service.getDetails();


        YouTubeUser userFive = new YouTubeUser();
        userFive.setChannelId(105);
        userFive.setName("kiran");
        userFive.setChannelName("Kiran ");
        userFive.setEmail("kiran@youtube");
        userFive.setSubscribers(7000);
        userFive.setTotalVideos(140);
        userFive.setCategory("Cooking");

        boolean result5 = service.validate(userFive);
        System.out.println("is youtube channel 5 valid " + result5);
        service.getDetails();
    }
}