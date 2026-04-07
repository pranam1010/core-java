class GrowwUser {

    private String name;
    private String email;
    private String pan;
    private double balance;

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

    public void setPan(String pan){
        this.pan = pan;
    }

    public String getPan(){
        return this.pan;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public double getBalance(){
        return this.balance;
    }
}