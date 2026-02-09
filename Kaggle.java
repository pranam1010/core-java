class Kaggle {
    public static void main(String[] dataSet) {
        createNewAccount(
            "pranam_gowda",
            "Food Allergy Detection using AI",
            "pranam.gowda@gmail.com",
            "Active"
        );
    }

    static void createNewAccount(String userName, String domain, String emailAddress, String profile) {
        System.out.println("the username is " + userName);
        System.out.println("User Email Address is " + emailAddress);
        System.out.println("User domain is " + domain);
        System.out.println("Profile of the user is " + profile);
    }
}
