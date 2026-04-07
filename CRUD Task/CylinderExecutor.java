import java.util.Scanner;
class CylinderExecutor{
	public static void main(String[] h){
		Cylinder cyliner= new Cylinder();
		Scanner sc = new Scanner(System.in);
		boolean isAdded = cyliner.addCylinderName("LPG");
		 System.out.println("Name is added "+isAdded);
		
		 cyliner.fetchCylinderNames();
		 cyliner.updateCylinderName("Go","KD");
		
		for(int index=0 ; index < cyliner.names.length ; index++){
			
			System.out.println("Enter Cylinder name ");
			String bedName=sc.nextLine();
			System.out.println("Cylinder Name is "+bedName);
			cyliner.addCylinderName(bedName);
		
		}
		 cyliner.fetchCylinderNames();
		
		boolean isUpdate = cyliner.updateCylinderName("LPG","gobar");
		System.out.println("is update "+isUpdate);
		
		cyliner.fetchCylinderNames();
		String[] names ={"Essar","Go","suoer","Jyothi","HP"};
		cyliner.fetchCylinderNames();
		cyliner.addCylinderNames(names);
		boolean isDelete = cyliner.deleteCylinderName("Jyothi");
		System.out.println("is delete "+isDelete);
		cyliner.fetchCylinderNames();
		
	}
}