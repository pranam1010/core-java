import java.util.Scanner;

class SingerExecutor {

    public static void main(String[] h) {

        Singer singer = new Singer();
		Scanner sc= new Scanner(System.in);

        boolean isAdded = singer.addName("Arijit");
        System.out.println("Name is added " + isAdded);

      
		
		for(int i=0; i< singer.names.length; i++){
			
			System.out.println("Enter singer name ");
			String singerName=sc.nextLine();
			System.out.println("petroleum Name is "+singerName);
			singer.addName(singerName);
		}

        singer.fetchNames();
		String names[]={"Sonu","Shreya","Lata","Kishore","SPB","Neha"};
		singer.addNames(names);
		singer.fetchNames();

        boolean isFound = singer.search("Lata");
        System.out.println("is found " + isFound);

        boolean isUpdate = singer.update("Neha", "NehaKakkar");
        System.out.println("is update " + isUpdate);

        singer.fetchNames();

        boolean isDelete = singer.delete("SPB");
        System.out.println("is delete " + isDelete);

        singer.fetchNames();
    }
}