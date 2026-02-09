class GoogleAccount {
    public static void main(String[] gmail) {
        createNewGmail(
            "Pranam Gowda",
            "15/08/2003",
            9876543210L
        );
    }

    static void createNewGmail(String name, String dateOfBirth, long mobileNumber) {
        System.out.println("Name of the user is " + name);
        System.out.println("User Mobile Number is " + mobileNumber);
        System.out.println("User date of birth is " + dateOfBirth);
    }
}
