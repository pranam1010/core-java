class PGUser {

    private int pgId;
    private String name;
    private String location;
    private int rent;
    private String foodType;
    private String contact;
    private String ownerName;

    public void setPgId(int pgId){
        this.pgId = pgId;
    }

    public int getPgId(){
        return this.pgId;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setLocation(String location){
        this.location = location;
    }

    public String getLocation(){
        return this.location;
    }

    public void setRent(int rent){
        this.rent = rent;
    }

    public int getRent(){
        return this.rent;
    }

    public void setFoodType(String foodType){
        this.foodType = foodType;
    }

    public String getFoodType(){
        return this.foodType;
    }

    public void setContact(String contact){
        this.contact = contact;
    }

    public String getContact(){
        return this.contact;
    }

    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }

    public String getOwnerName(){
        return this.ownerName;
    }
}