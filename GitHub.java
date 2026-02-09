class GitHub {
    public static void main(String[] git) {
        createNewAccount(
            "pranam-gowda",
            "pranam.gowda@gmail.com",
            "Pranam@2003"
        )
    }

    static void createNewAccount(String userName, String emailAddress, String password) {
        System.out.println("the username is " + userName);
        System.out.println("User Email Address is " + emailAddress);
        System.out.println("User Password is " + password);
    }
}
