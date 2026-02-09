class SnapChat {
    public static void main(String[] snap) {
        newUserDetails(
            9876543210L,
            "pranam.gowda@gmail.com",
            "Pranam@2003",
            "15/08/2003"
        );
    }

    static void newUserDetails(
            long mobileNumber,
            String emailAddress,
            String password,
            String dateOfBirth) {

        System.out.println("User Mobile Number is " + mobileNumber);
        System.out.println("User Email Address is " + emailAddress);
        System.out.println("User Password is " + password);
        System.out.println("User date of birth is " + dateOfBirth);
    }
}
