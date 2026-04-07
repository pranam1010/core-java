class YouTubeService {

    YouTubeUser youTubeUser;

    public boolean validate(YouTubeUser youTubeUser){

        boolean isValid =false;
        boolean isIdValid =false;
        boolean isNameValid =false;
        boolean isChannelNameValid =false;
        boolean isEmailValid =false;
        boolean isSubscribersValid =false;
        boolean isVideosValid =false;
        boolean isCategoryValid =false;

        if(youTubeUser.getChannelId()>0){
            isIdValid = true;
        }else{
            System.out.println("Invalid Channel Id");
        }

        if(youTubeUser.getName()!= null && !youTubeUser.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(youTubeUser.getChannelName()!= null && !youTubeUser.getChannelName().isEmpty()){
            isChannelNameValid = true;
        }else{
            System.out.println("Invalid Channel Name");
        }

        if(youTubeUser.getEmail()!= null && !youTubeUser.getEmail().isEmpty()){
            isEmailValid = true;
        }else{
            System.out.println("Invalid Email");
        }

        if(youTubeUser.getSubscribers()>= 0){
            isSubscribersValid = true;
        }else{
            System.out.println("Invalid Subscribers Count");
        }

        if(youTubeUser.getTotalVideos() >= 0){
            isVideosValid = true;
        }else{
            System.out.println("Invalid Total Videos");
        }

        if(youTubeUser.getCategory()!= null && !youTubeUser.getCategory().isEmpty()){
            isCategoryValid = true;
        }else{
            System.out.println("Invalid Category");
        }

        if(isIdValid && isNameValid && isChannelNameValid && isEmailValid && isSubscribersValid && isVideosValid && isCategoryValid){
            this.youTubeUser = youTubeUser;
            isValid = true;
        }else{
            System.out.println("YouTube validation failed");
        }

        return isValid;
    }

    public void getDetails(){
       
        System.out.println(youTubeUser.getChannelId());
        System.out.println(youTubeUser.getName());
        System.out.println(youTubeUser.getChannelName());
        System.out.println(youTubeUser.getEmail());
        System.out.println(youTubeUser.getSubscribers());
        System.out.println(youTubeUser.getTotalVideos());
        System.out.println(youTubeUser.getCategory());
    }
}