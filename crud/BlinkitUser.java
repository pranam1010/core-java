class BlinkitUser {

    private int userId;
    private String name;
    private String email;
    private String address;
    private String phone;
    private int orderValue;
    private int deliveryTime;

    public void setUserId(int userId){
        this.userId = userId;
    }

    public int getUserId(){
        return this.userId;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return this.email;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public String getAddress(){
        return this.address;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public String getPhone(){
        return this.phone;
    }

    public void setOrderValue(int orderValue){
        this.orderValue = orderValue;
    }

    public int getOrderValue(){
        return this.orderValue;
    }

    public void setDeliveryTime(int deliveryTime){
        this.deliveryTime = deliveryTime;
    }

    public int getDeliveryTime(){
        return this.deliveryTime;
    }
}