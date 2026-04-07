class AmazonService {

    AmazonUser user;

    public boolean createAccount(AmazonUser user){

        boolean isValid = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isAddressValid = false;
        boolean isPhoneValid = false;

        if(user.getName() != null && !user.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(user.getEmail() != null && !user.getEmail().isEmpty()){
            isEmailValid = true;
        }else{
            System.out.println("Invalid Email");
        }

        if(user.getPassword() != null && !user.getPassword().isEmpty()){
            isPasswordValid = true;
        }else{
            System.out.println("Invalid Password");
        }

        if(user.getAddress() != null && !user.getAddress().isEmpty()){
            isAddressValid = true;
        }else{
            System.out.println("Invalid Address");
        }

        if(user.getPhone() != null && !user.getPhone().isEmpty()){
            isPhoneValid = true;
        }else{
            System.out.println("Invalid Phone");
        }

        if(isNameValid && isEmailValid && isPasswordValid && isAddressValid && isPhoneValid){
            this.user = user;
            isValid = true;
        }else{
            System.out.println("Amazon account creation failed");
        }

        return isValid;
    }

    public void getDetails(){

        

        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Password: " + user.getPassword());
        System.out.println("Address: " + user.getAddress());
        System.out.println("Phone: " + user.getPhone());
    }
}