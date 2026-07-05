package videoInventorySystem;
import java.util.*;
public class videoLauncher {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		videoStore store = new videoStore();
		int choice;
	
		do {
			System.out.println("MAIN MENU");
			System.out.println("==========");
			System.out.println("1. Add videos : ");
			System.out.println("2. Check out videos : ");
			System.out.println("3. Return videos : ");
			System.out.println("4. Recieve rating : ");
			System.out.println("5. List Inventory");
			System.out.println("6. Exit");
			System.out.println("Enter your choice (1...6) : ");
		
			choice = s.nextInt();
			s.nextLine();
		
			switch(choice) {
		
			case 1:
				System.out.println("Enter video name : ");
				String name = s.nextLine();
				store.addVideo(name);
				break;
				
			case 2:
				System.out.println("Enter video name : ");
				name =s.nextLine();
				store.doCheckout(name);
				break;
				
			case 3:
				System.out.println("Enter video name : ");
				name =s.nextLine();
				store.doReturn(name);
				break;
				
			case 4:
				System.out.println("Enter video name : ");
				name = s.nextLine();
				System.out.println(" Recieve Rating ");
				int rating = s.nextInt();
				store.recieveRating(name,  rating);
				break;
				
			case 5:
				store.listInventory();
				break;
				
			case 6:
				System.out.println("X----EXIT----X");
				
				default:
					System.out.println("Invalid choice");
			}
		}while(choice != 6); {
			s.close();
		}
	}
}
