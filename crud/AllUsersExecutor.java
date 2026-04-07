class AllUsersExecutor {
    public static void main(String[] args) {

        PassportUser user1 = new PassportUser();
        user1.setPassportId(1);
        user1.setName("Pranam");
        user1.setNationality("Indian");
        user1.setDob("11-05-2003");
        user1.setIssueDate("01-01-2020");
        user1.setExpiryDate("01-01-2030");
        user1.setAddress("Mangalore");

       
      PassportService.getDetails();


        DrivingLicenseUser user2 = new DrivingLicenseUser();
        user2.setLicenseId(2);
        user2.setName("Sathwik");
        user2.setVehicleType("LMV");
        user2.setDob("14-05-2003");
        user2.setIssueDate("02-02-2020");
        user2.setExpiryDate("02-02-2030");
        user2.setAddress("Udupi");

      

  PassportService.getDetails();

        VoterIdUser user3 = new VoterIdUser();
        user3.setVoterId(3);
        user3.setName("Rahul");
        user3.setConstituency("Mangalore");
        user3.setDob("10-02-2002");
        user3.setGender("Male");
        user3.setAddress("Bangalore");

       
		  PassportService.getDetails();
    }
}