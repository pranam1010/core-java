class Instagram {
    public static void main(String[] newUser) {
        getStartedOnInstagram(
            9876543210L,
            "pranam.gowda@gmail.com",
            "Pranam@2003",
            "15/08/2003",
            "Pranam Gowda",
            "pranam_gowda"
        );
    }

    static void getStartedOnInstagram(
            long mobileNumber,
            String emailAddress,
            String password,
            String dateOfBirth,
            String name,
            String userName) {

        System.out.println("Name of the user is " + name);
        System.out.println("User Mobile Number is " + mobileNumber);
        System.out.println("User Email Address is " + emailAddress);
        System.out.println("User Password is " + password);
        System.out.println("User date of birth is " + dateOfBirth);
        System.out.println("User name is " + userName);
    }
}
