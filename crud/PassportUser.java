class PassportUser {

    private int passportId;
    private String name;
    private String nationality;
    private String dob;
    private String issueDate;
    private String expiryDate;
    private String address;

    public void setPassportId(int passportId){
        this.passportId = passportId;
    }

    public int getPassportId(){
        return this.passportId;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setNationality(String nationality){
        this.nationality = nationality;
    }

    public String getNationality(){
        return this.nationality;
    }

    public void setDob(String dob){
        this.dob = dob;
    }

    public String getDob(){
        return this.dob;
    }

    public void setIssueDate(String issueDate){
        this.issueDate = issueDate;
    }

    public String getIssueDate(){
        return this.issueDate;
    }

    public void setExpiryDate(String expiryDate){
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate(){
        return this.expiryDate;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public String getAddress(){
        return this.address;
    }
}