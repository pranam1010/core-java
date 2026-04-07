import java.util.Scanner;

class SteelExecutor {

    public static void main(String[] h) {

        Steel steel = new Steel();
		Scanner sc = new Scanner(System.in);

        boolean isAdded = steel.addName("AlloySteel");
        System.out.println("Name is added " + isAdded);

       
		
		for(int i=0; i< steel.names.length; i++){
			
			System.out.println("Enter steel name ");
			String steelName=sc.nextLine();
			System.out.println("steel Name is "+steelName);
			steel.addName(steelName);
		}

        steel.fetchNames();
		
		String steelNames[] ={"CarbonSteel","StainlessSteel","ToolSteel","MildSteel","SpringSteel","HighSpeedSteel","DuplexSteel","ForgedSteel"};
		steel.addSteelNames(steelNames);
		steel.fetchNames();
		

        boolean isFound = steel.search("MildSteel");
        System.out.println("is found " + isFound);

        boolean isUpdate = steel.update("CastSteel", "UltraCastSteel");
        System.out.println("is update " + isUpdate);

        steel.fetchNames();

        boolean isDelete = steel.delete("SpringSteel");
        System.out.println("is delete " + isDelete);

        steel.fetchNames();
    }
}