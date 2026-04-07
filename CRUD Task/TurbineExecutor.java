import java.util.Scanner;

class TurbineExecutor {

    public static void main(String[] h) {

        Turbine turbine = new Turbine();
		Scanner sc= new Scanner(System.in);

        boolean isAdded = turbine.addName("SteamTurbine");
        System.out.println("Name is added " + isAdded);


		for(int i=0; i< turbine.names.length; i++){
			
			System.out.println("Enter turbine name ");
			String turbineName=sc.nextLine();
			System.out.println("turbineName Name is "+turbineName);
			turbine.addName(turbineName);
		}

        turbine.fetchNames();
		
		String turbineNames[]={"GasTurbine","WindTurbine","HydroTurbine","AxialTurbine","MicroTurbine","JetTurbine","ReactionTurbine","GasTurbine"};
		
		turbine.addTurbineNames(turbineNames);
		turbine.fetchNames();

        boolean isFound = turbine.search("WindTurbine");
        System.out.println("is found " + isFound);

        boolean isUpdate = turbine.update("JetTurbine", "TurboJet");
        System.out.println("is update " + isUpdate);

        turbine.fetchNames();

        boolean isDelete = turbine.delete("ImpulseTurbine");
        System.out.println("is delete " + isDelete);

        turbine.fetchNames();
    }
}