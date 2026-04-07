class GrowwService {

    GrowwUser user;

    public boolean createAccount(GrowwUser user){

        boolean isValid = false;

        if(user.getName() != null && !user.getName().isEmpty()
        && user.getEmail() != null && !user.getEmail().isEmpty()
        && user.getPan() != null && !user.getPan().isEmpty()
        && user.getBalance() >= 0){

            this.user = user;
            isValid = true;
        }

        return isValid;
    }

    public void getDetails(){

        if(user == null){
            System.out.println("No data");
            return;
        }

        System.out.println(user.getName());
        System.out.println(user.getEmail());
        System.out.println(user.getPan());
        System.out.println(user.getBalance());
    }
}