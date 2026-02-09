class FaceBook {
    public static void main(String[] newAccount) {
        createNewAccount(
            "Pranam",
            "Gowda",
            "15/08/2003",
            "Male",
            9876543210L,
            "pranam.gowda@gmail.com",
            "Pranam@2003"
        );
    }

    static void createNewAccount(
            String firstName,
            String surName,
            String dateOfBirth,
            String gender,
            long mobileNumber,
            String emailAddress,
            String password) {

        System.out.println("User Frist name is " + firstName);
        System.out.println("User surname is " + surName);
        System.out.println("User date of birth is " + dateOfBirth);
        System.out.println("User gender is " + gender);
        System.out.println("User Mobile Number is " + mobileNumber);
        System.out.println("User Email Address is " + emailAddress);
        System.out.println("User Password is " + password);
    }
}
