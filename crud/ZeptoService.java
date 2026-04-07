class ZeptoService {

    ZeptoUser zeptoUser;

    public boolean validate(ZeptoUser zeptoUser){

        boolean isValid = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isAddressValid = false;
        boolean isPhoneValid = false;
        boolean isOrderValueValid = false;
        boolean isDeliveryTimeValid = false;

        if(zeptoUser.getUserId() > 0){
            isIdValid = true;
        }else{
            System.out.println("Invalid User Id");
        }

        if(zeptoUser.getName()!= null && !zeptoUser.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(zeptoUser.getEmail() != null && !zeptoUser.getEmail().isEmpty()){
            isEmailValid = true;
        }else{
            System.out.println("Invalid Email");
        }

        if(zeptoUser.getAddress() != null && !zeptoUser.getAddress().isEmpty()){
            isAddressValid = true;
        }else{
            System.out.println("Invalid Address");
        }

        if(zeptoUser.getPhone() != null && !zeptoUser.getPhone().isEmpty()){
            isPhoneValid = true;
        }else{
            System.out.println("Invalid Phone");
        }

        if(zeptoUser.getOrderValue() > 0){
            isOrderValueValid = true;
        }else{
            System.out.println("Invalid Order Value");
        }

        if(zeptoUser.getDeliveryTime() > 0){
            isDeliveryTimeValid = true;
        }else{
            System.out.println("Invalid Delivery Time");
        }

        if(isIdValid && isNameValid && isEmailValid && isAddressValid && isPhoneValid && isOrderValueValid && isDeliveryTimeValid){
            this.zeptoUser = zeptoUser;
            isValid = true;
        }else{
            System.out.println("Zepto validation failed");
        }

        return isValid;
    }

    public void getDetails(){
       
        System.out.println(zeptoUser.getUserId());
        System.out.println(zeptoUser.getName());
        System.out.println(zeptoUser.getEmail());
        System.out.println(zeptoUser.getAddress());
        System.out.println(zeptoUser.getPhone());
        System.out.println(zeptoUser.getOrderValue());
        System.out.println(zeptoUser.getDeliveryTime());
    }
}