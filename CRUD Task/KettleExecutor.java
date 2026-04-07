import java.util.Scanner;

class KettleExecutor {

    public static void main(String[] h) {

        Kettle kettle = new Kettle();
		Scanner sc= new Scanner(System.in);

        boolean isAdded = kettle.addName("ElectricKettle");
        System.out.println("Name is added " + isAdded);

       
		
		for(int i=0; i< kettle.names.length; i++){
			
			System.out.println("Enter kettle name ");
			String kettleName=sc.nextLine();
			System.out.println("kettle Name is "+kettleName);
			kettle.addName(kettleName);
		}

        kettle.fetchNames();
		String[] names={"SteelKettle","GlassKettle","MiniKettle","PortableKettle"};
		kettle.addNames(names);
		kettle.fetchNames();
		
		

        boolean isFound = kettle.search("GlassKettle");
        System.out.println("is found " + isFound);

        boolean isUpdate = kettle.update("MiniKettle", "UltraMiniKettle");
        System.out.println("is update " + isUpdate);

        kettle.fetchNames();

        boolean isDelete = kettle.delete("CopperKettle");
        System.out.println("is delete " + isDelete);

        kettle.fetchNames();
    }
}