class Spotify {
    public static void main(String[] songs) {
        saveUserAccount(
            "pranam.gowda@gmail.com",
            9876543210L
        );
    }

    static void saveUserAccount(String email, long phoneNumber) {
        System.out.println("Emial of the User is " + email);
        System.out.println("Phone Number of the user is " + phoneNumber);
    }
}
