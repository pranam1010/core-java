class VTUinternyet {
    public static void main(String[] internShip) {
        newStudentRegistration(
            "Pranam Gowda",
            "pranam.gowda@gmail.com",
            9876543210L,
            "Pranam@2003",
            "Pranam@2003",
            true
        );
    }

    static void newStudentRegistration(
            String fullName,
            String emailAddress,
            long mobileNumber,
            String password,
            String confirmPassword,
            boolean agreeToTermsandCondition) {

        System.out.println("User Full name is " + fullName);
        System.out.println("User Email Address is " + emailAddress);
        System.out.println("User Mobile Number is " + mobileNumber);
        System.out.println("User Password is " + password);
        System.out.println("User confirms the Password is " + confirmPassword);
        System.out.println("User Agrees to terms and conditions " + agreeToTermsandCondition);
    }
}
