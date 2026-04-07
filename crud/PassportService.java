class PassportService {

    PassportUser passportUser;

    public boolean validate(PassportUser passportUser){

        boolean isValid = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isNationalityValid = false;
        boolean isDobValid = false;
        boolean isIssueValid = false;
        boolean isExpiryValid = false;
        boolean isAddressValid = false;

        if(passportUser.getPassportId() > 0){
            isIdValid = true;
        }else{
            System.out.println("Invalid Passport Id");
        }

        if(passportUser.getName() != null && !passportUser.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(passportUser.getNationality() != null && !passportUser.getNationality().isEmpty()){
            isNationalityValid = true;
        }else{
            System.out.println("Invalid Nationality");
        }

        if(passportUser.getDob() != null && !passportUser.getDob().isEmpty()){
            isDobValid = true;
        }else{
            System.out.println("Invalid DOB");
        }

        if(passportUser.getIssueDate() != null && !passportUser.getIssueDate().isEmpty()){
            isIssueValid = true;
        }else{
            System.out.println("Invalid Issue Date");
        }

        if(passportUser.getExpiryDate() != null && !passportUser.getExpiryDate().isEmpty()){
            isExpiryValid = true;
        }else{
            System.out.println("Invalid Expiry Date");
        }

        if(passportUser.getAddress() != null && !passportUser.getAddress().isEmpty()){
            isAddressValid = true;
        }else{
            System.out.println("Invalid Address");
        }

        if(isIdValid && isNameValid && isNationalityValid && isDobValid && isIssueValid && isExpiryValid && isAddressValid){
            this.passportUser = passportUser;
            isValid = true;
        }else{
            System.out.println("Passport validation failed");
        }

        return isValid;
    }

    public void getDetails(){
       
        System.out.println(passportUser.getPassportId());
        System.out.println(passportUser.getName());
        System.out.println(passportUser.getNationality());
        System.out.println(passportUser.getDob());
        System.out.println(passportUser.getIssueDate());
        System.out.println(passportUser.getExpiryDate());
        System.out.println(passportUser.getAddress());
    }
}