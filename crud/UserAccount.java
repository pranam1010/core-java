class UserAccount{
private String firstName;
	private String lastName;
	private String dateOfBirth;
	private String email;
	private String gender;
	private String password;
	
	public void setFirstName(String firstName){
		this.firstName=firstName;
	}
	public String getFirstName(){
		return this.firstName;
	}
	public void setLastName(String lastName){
		this.lastName=lastName;
	}
	public String getLastName(){
		return this.lastName;
	}
	public void setDOB(String dateOfBirth){
		this.dateOfBirth=dateOfBirth;
	}
	public String getDOB(){
		return this.dateOfBirth;
	}
	public void setEmail(String email){
		this.email=email;
	}
	public String getEmail(){
		return this.email;
	}
	public void setGender(String gender){
		this.gender=gender;
	}
	public String getGender(){
		return this.gender;
	}
	public void setPassword(String password){
		this.password=password;
	}
	public String getPassword(){
		return this.password;
	}
}