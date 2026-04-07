import java.util.Scanner;

class PetroleumExecutor {

    public static void main(String[] h) {

        Petroleum petroleum = new Petroleum();
		Scanner sc=new Scanner(System.in);

        boolean isAdded = petroleum.addName("Petrol");
        System.out.println("Name is added " + isAdded);

      
		for(int i=0; i< petroleum.names.length; i++){
			
			System.out.println("Enter petroleum name ");
			String petroleumName=sc.nextLine();
			System.out.println("petroleum Name is "+petroleumName);
			petroleum.addName(petroleumName);
		}

        petroleum.fetchNames();
		String names[]={"Diesel","LPG","Kerosene","CNG","Naphtha"};
		petroleum.addNames(names);
		petroleum.fetchNames();

        boolean isFound = petroleum.search("Diesel");
        System.out.println("is found " + isFound);

        boolean isUpdate = petroleum.update("CNG", "BioGas");
        System.out.println("is update " + isUpdate);

        petroleum.fetchNames();

        boolean isDelete = petroleum.delete("Bitumen");
        System.out.println("is delete " + isDelete);

        petroleum.fetchNames();
    }
}