class PGService {

    PGUser pgUser;

    public boolean validate(PGUser pgUser){

        boolean isValid = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isLocationValid = false;
        boolean isRentValid = false;
        boolean isFoodTypeValid = false;
        boolean isContactValid = false;
        boolean isOwnerNameValid = false;

        if(pgUser.getPgId() > 0){
            isIdValid = true;
        }else{
            System.out.println("Invalid PG Id");
        }

        if(pgUser.getName()!= null && !pgUser.getName().isEmpty()){
            isNameValid = true;
        }else{
            System.out.println("Invalid Name");
        }

        if(pgUser.getLocation()!= null && !pgUser.getLocation().isEmpty()){
            isLocationValid = true;
        }else{
            System.out.println("Invalid Location");
        }

        if(pgUser.getRent() > 0){
            isRentValid = true;
        }else{
            System.out.println("Invalid Rent");
        }

        if(pgUser.getFoodType()!= null && !pgUser.getFoodType().isEmpty()){
            isFoodTypeValid = true;
        }else{
            System.out.println("Invalid Food Type");
        }

        if(pgUser.getContact()!= null && !pgUser.getContact().isEmpty()){
            isContactValid = true;
        }else{
            System.out.println("Invalid Contact");
        }

        if(pgUser.getOwnerName()!= null && !pgUser.getOwnerName().isEmpty()){
            isOwnerNameValid = true;
        }else{
            System.out.println("Invalid Owner Name");
        }

        if(isIdValid && isNameValid && isLocationValid && isRentValid && isFoodTypeValid && isContactValid && isOwnerNameValid){
            this.pgUser = pgUser;
            isValid = true;
        }else{
            System.out.println("PG validation failed");
        }

        return isValid;
    }

    public void getDetails(){
       
        System.out.println(pgUser.getPgId());
        System.out.println(pgUser.getName());
        System.out.println(pgUser.getLocation());
        System.out.println(pgUser.getRent());
        System.out.println(pgUser.getFoodType());
        System.out.println(pgUser.getContact());
        System.out.println(pgUser.getOwnerName());
    }
}