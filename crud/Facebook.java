class Facebook{
	UserAccount useraccount;
	
	
	public  boolean createAccount(UserAccount useraccount){
		
		boolean isAccountCreated=false;
		boolean isfNameValid =false;
		boolean islNameValid =false;
		boolean isDobValid =false;
		boolean isEmailValid =false;
		boolean isGenderValid =false;
		boolean isPasswordValid =false;
		String firstName = useraccount.getFirstName();
		if(firstName !=null && !firstName.isEmpty()){
			isfNameValid=true;
		}
		String lastName = useraccount.getLastName();
		if(lastName !=null && !lastName.isEmpty()){
			islNameValid=true;
		}
		String DOB = useraccount.getDOB();
		if(DOB !=null && !DOB.isEmpty()){
			isDobValid=true;
		}
		String email = useraccount.getEmail();
		if(email !=null && !email.isEmpty()){
			isEmailValid=true;
		}
		
		String gender = useraccount.getGender();
		if(gender !=null && !gender.isEmpty()){
			isGenderValid=true;
		}
		String password = useraccount.getPassword();
		if(password !=null && !password.isEmpty()){
			isPasswordValid=true;
		}
		
		
		if(isfNameValid && islNameValid && isDobValid && isEmailValid && isGenderValid && isPasswordValid){
			this.useraccount=useraccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	}
	
	
	
	
	public  void getAccontDetails(){
		System.out.println("Accont details are.....");
		System.out.println("User first name is "+useraccount.getFirstName());
		System.out.println("User Last name is "+useraccount.getLastName());
		System.out.println("User date of Birth  is "+useraccount.getDOB());
		System.out.println("User Email  is "+useraccount.getEmail());
		System.out.println("User Gender is "+useraccount.getGender());
		System.out.println("User password is "+useraccount.getPassword());
		
		
		
	}


}