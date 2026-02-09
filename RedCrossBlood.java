class RedCrossBlood {
    public static void main(String[] bloodDonation) {

        createDonorAccount(
            "pranam.gowda@gmail.com",
            3107,
            "Pranam",
            "Gowda",
            "15/08/2003",
            "PRANAM15",
            577204,
            "Pranam@2003",
            "Pranam@2003",
            "B+ve"
        );
    }

    static void createDonorAccount(
            String emailID, int donorId,
            String firstName, String lastName,
            String dateOfBirth, String userName,
            int zipCode, String passWord,
            String repeatePassword, String bloodGroup) {

        System.out.println("The Donor email ID is : " + emailID);
        System.out.println("The Donor ID is : " + donorId);
        System.out.println("Donor First Name is : " + firstName);
        System.out.println("Donor Last Name is : " + lastName);
        System.out.println("Date of Birth of the Donor is : " + dateOfBirth);
        System.out.println("Donor User name is : " + userName);
        System.out.println("Donor zip Code is : " + zipCode);
        System.out.println("Password of the user Account is : " + passWord);
        System.out.println("Re-confirming the password : " + repeatePassword);
        System.out.println("User Blood Group is : " + bloodGroup);
    }
}
