import java.util.Scanner;
class BedExecutor {

    public static void main(String[] h) {

        Bed bed = new Bed();
		Scanner sc= new Scanner(System.in);

        boolean isAdded = bed.addName("KingSize");
        System.out.println("Name is added " + isAdded);

    
		
		for(int index=0 ; index < bed.names.length; index++){
			System.out.println("Enter Bed name ");
			String bedName=sc.nextLine();
			System.out.println("Bed Name is "+bedName);
		}

        bed.fetchNames();
		String names[]= {"ugu","storage","sofabed","bunkbed","single bed"};
        System.out.println("Is names aded through array "+bed.addNames(names));
		
		bed.fetchNames();
        boolean isFound = bed.search("SofaBed");
        System.out.println("is found " + isFound);

        boolean isUpdate = bed.update("BunkBed", "ModernBunkBed");
        System.out.println("is update " + isUpdate);

        bed.fetchNames();

        boolean isDelete = bed.delete("FoldingBed");
        System.out.println("is delete " + isDelete);

        bed.fetchNames();
    }
}