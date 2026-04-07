class PassportRunner {

    public static void main(String[] args){

        PassportService service = new PassportService();
        PassportUser userOne = new PassportUser();
        userOne.setPassportId(101);
        userOne.setName("pranam");
        userOne.setNationality("Indian");
        userOne.setDob("01-01-2000");
        userOne.setIssueDate("01-01-2020");
        userOne.setExpiryDate("01-01-2030");
        userOne.setAddress("Mangalore");

        boolean result1 = service.validate(userOne);
        System.out.println("is passport 1 valid " + result1);
        service.getDetails();


        PassportUser userTwo = new PassportUser();
        userTwo.setPassportId(102);
        userTwo.setName("chaitanya");
        userTwo.setNationality("Indian");
        userTwo.setDob("02-02-1999");
        userTwo.setIssueDate("02-02-2019");
        userTwo.setExpiryDate("02-02-2029");
        userTwo.setAddress("Udupi");

        boolean result2 = service.validate(userTwo);
        System.out.println("is passport 2 valid " + result2);
        service.getDetails();


        PassportUser userThree = new PassportUser();
        userThree.setPassportId(103);
        userThree.setName("supraj");
        userThree.setNationality("Indian");
        userThree.setDob("03-03-1998");
        userThree.setIssueDate("03-03-2018");
        userThree.setExpiryDate("03-03-2028");
        userThree.setAddress("Bangalore");

        boolean result3 = service.validate(userThree);
        System.out.println("is passport 3 valid " + result3);
        service.getDetails();


        PassportUser userFour = new PassportUser();
        userFour.setPassportId(104);
        userFour.setName("sathwik");
        userFour.setNationality("Indian");
        userFour.setDob("04-04-2001");
        userFour.setIssueDate("04-04-2021");
        userFour.setExpiryDate("04-04-2031");
        userFour.setAddress("Mumbai");

        boolean result4 = service.validate(userFour);
        System.out.println("is passport 4 valid " + result4);
        service.getDetails();


        PassportUser userFive = new PassportUser();
        userFive.setPassportId(105);
        userFive.setName("kiran");
        userFive.setNationality("Indian");
        userFive.setDob("05-05-1997");
        userFive.setIssueDate("05-05-2017");
        userFive.setExpiryDate("05-05-2027");
        userFive.setAddress("Chennai");

        boolean result5 = service.validate(userFive);
        System.out.println("is passport 5 valid " + result5);
        service.getDetails();
    }
}