import java.util.Scanner;

class TreeExecutor {

    public static void main(String[] h) {

        Tree tree = new Tree();
		Scanner sc = new Scanner(System.in);

        boolean isAdded = tree.addName("Neem");
        System.out.println("Name is added " + isAdded);

      
		
		for(int i=0; i< tree.names.length; i++){
			
			System.out.println("Enter tree name ");
			String treeName=sc.nextLine();
			System.out.println("tree Name is "+treeName);
			tree.addName(treeName);
		}

        tree.fetchNames();
		String treeNames[] ={"Mango","Coconut","Banyan","Teak","Rosewood","Pine"};
		tree.addtreeNames(treeNames);
		tree.fetchNames();

        boolean isFound = tree.search("Mango");
        System.out.println("is found " + isFound);

        boolean isUpdate = tree.update("Guava", "GreenGuava");
        System.out.println("is update " + isUpdate);

        tree.fetchNames();

        boolean isDelete = tree.delete("Teak");
        System.out.println("is delete " + isDelete);

        tree.fetchNames();
    }
}