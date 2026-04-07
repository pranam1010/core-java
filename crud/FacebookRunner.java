class FacebookRunner{
public static void main(String Aa[]){

Facebook facebook=new Facebook();

UserAccount user1=new UserAccount();
user1.setFirstName("pranam");
user1.setLastName("gowda");
user1.setEmail("pranam@123");
user1.setDOB("11-5-2003");
user1.setGender("male");
user1.setPassword("1234");
boolean resul1=facebook.createAccount(user1);
System.out.println("is the account 1 is valid - "+resul1);
facebook.getAccontDetails();

UserAccount user2=new UserAccount();
user2.setFirstName("Sathwik");
user2.setLastName("shetty");
user2.setEmail("sathwik@123");
user2.setDOB("14-5-2003");
user2.setGender("male");
user2.setPassword("1454");
boolean resul2=facebook.createAccount(user2);
System.out.println("is the account 2 is valid - "+resul2);
facebook.getAccontDetails();

UserAccount user3 = new UserAccount();
user3.setFirstName("Rahul");
user3.setLastName("Kumar");
user3.setEmail("rahul@gmail.com");
user3.setDOB("10-02-2002");
user3.setGender("male");
user3.setPassword("rahul123");

boolean result3 = facebook.createAccount(user3);
System.out.println("is the account 3 is valid - " + result3);
    facebook.getAccontDetails();
	UserAccount user4 = new UserAccount();
   user4.setFirstName("vignesh");
user4.setLastName("Sharma");
user4.setEmail("vignesh@gmail.com");
user4.setDOB("25-08-2001");
user4.setGender("male");
user4.setPassword("vignesh@123");

boolean result4 = facebook.createAccount(user4);
System.out.println("is the account 4 is valid - " + result4);
    facebook.getAccontDetails();
	UserAccount user5 = new UserAccount();
user5.setFirstName("rithish");
user5.setLastName("Reddy");
user5.setEmail("rithish@gmail.com");
user5.setDOB("05-12-2000");
user5.setGender("male");
user5.setPassword("rithish");

boolean result5 = facebook.createAccount(user5);
System.out.println("is the account 5 is valid - " + result5);
    facebook.getAccontDetails();

}
}
