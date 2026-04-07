class BlinkitService {

    BlinkitUser blinkitUser;

    public boolean validate(BlinkitUser blinkitUser){

        boolean isValid = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isAddressValid = false;
        boolean isPhoneValid = false;
        boolean isOrderValueValid = false;
        boolean isDeliveryTimeValid = false;

        if(blinkitUser.getUserId() > 0){
            isIdValid = true;
        }else{
            System.out.println("Invalid User Id");
        }

        if(blinkitUser.getName()!= null && !blinkitUser.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(blinkitUser.getEmail() != null && !blinkitUser.getEmail().isEmpty()){
            isEmailValid = true;
        }else{
            System.out.println("Invalid Email");
        }

        if(blinkitUser.getAddress() != null && !blinkitUser.getAddress().isEmpty()){
            isAddressValid = true;
        }else{
            System.out.println("Invalid Address");
        }

        if(blinkitUser.getPhone() != null && !blinkitUser.getPhone().isEmpty()){
            isPhoneValid = true;
        }else{
            System.out.println("Invalid Phone");
        }

        if(blinkitUser.getOrderValue() > 0){
            isOrderValueValid = true;
        }else{
            System.out.println("Invalid Order Value");
        }

        if(blinkitUser.getDeliveryTime() > 0){
            isDeliveryTimeValid = true;
        }else{
            System.out.println("Invalid Delivery Time");
        }

        if(isIdValid && isNameValid && isEmailValid && isAddressValid && isPhoneValid && isOrderValueValid && isDeliveryTimeValid){
            this.blinkitUser = blinkitUser;
            isValid = true;
        }else{
            System.out.println("Blinkit validation failed");
        }

        return isValid;
    }

    public void getDetails(){
       
        System.out.println(blinkitUser.getUserId());
        System.out.println(blinkitUser.getName());
        System.out.println(blinkitUser.getEmail());
        System.out.println(blinkitUser.getAddress());
        System.out.println(blinkitUser.getPhone());
        System.out.println(blinkitUser.getOrderValue());
        System.out.println(blinkitUser.getDeliveryTime());
    }
}