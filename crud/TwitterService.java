class TwitterService {

    TwitterUser twitterUser;

    public boolean validate(TwitterUser twitterUser){

        boolean isValid = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isUsernameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isPhoneValid = false;
        boolean isBioValid = false;

        if(twitterUser.getUserId() > 0){
            isIdValid = true;
        }else{
            System.out.println("Invalid User Id");
        }

        if(twitterUser.getName() != null && !twitterUser.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(twitterUser.getUsername() != null && !twitterUser.getUsername().isEmpty()){
            isUsernameValid = true;
        }else{
            System.out.println("Invalid Username");
        }

        if(twitterUser.getEmail() != null && !twitterUser.getEmail().isEmpty()){
            isEmailValid = true;
        }else{
            System.out.println("Invalid Email");
        }

        if(twitterUser.getPassword() != null && !twitterUser.getPassword().isEmpty()){
            isPasswordValid = true;
        }else{
            System.out.println("Invalid Password");
        }

        if(twitterUser.getPhone() != null && !twitterUser.getPhone().isEmpty()){
            isPhoneValid = true;
        }else{
            System.out.println("Invalid Phone");
        }

        if(twitterUser.getBio() != null && !twitterUser.getBio().isEmpty()){
            isBioValid = true;
        }else{
            System.out.println("Invalid Bio");
        }

        if(isIdValid && isNameValid && isUsernameValid && isEmailValid && isPasswordValid && isPhoneValid && isBioValid){
            this.twitterUser = twitterUser;
            isValid = true;
        }else{
            System.out.println("Twitter validation failed");
        }

        return isValid;
    }

    public void getDetails(){
       
        System.out.println(twitterUser.getUserId());
        System.out.println(twitterUser.getName());
        System.out.println(twitterUser.getUsername());
        System.out.println(twitterUser.getEmail());
        System.out.println(twitterUser.getPassword());
        System.out.println(twitterUser.getPhone());
        System.out.println(twitterUser.getBio());
    }
}