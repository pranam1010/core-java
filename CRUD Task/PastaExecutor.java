import java.util.Scanner;

class PastaExecutor {

    public static void main(String[] h) {

        Pasta pasta = new Pasta();
		Scanner sc = new Scanner(System.in);

        boolean isAdded = pasta.addName("Spaghetti");
        System.out.println("Name is added " + isAdded);

      
		for(int i=0; i< pasta.names.length; i++){
			
			System.out.println("Enter pasta name ");
			String pastaName=sc.nextLine();
			System.out.println("pasta Name is "+pastaName);
			pasta.addName(pastaName);
		}

        pasta.fetchNames();
		String[] names={"Macaroni","Penne","Fusilli","Orzo"};
		pasta.addNames(names);
		pasta.fetchNames();

        boolean isFound = pasta.search("Penne");
        System.out.println("is found " + isFound);

        boolean isUpdate = pasta.update("Orzo", "AngelHair");
        System.out.println("is update " + isUpdate);

        pasta.fetchNames();

        boolean isDelete = pasta.delete("Ravioli");
        System.out.println("is delete " + isDelete);

        pasta.fetchNames();
    }
}