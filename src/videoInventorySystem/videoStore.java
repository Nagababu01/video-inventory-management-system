package videoInventorySystem;
import java.util.*;

public class videoStore {
		private video[] store;
		private int count;
		
		public videoStore() {
			store = new video[100];
			count = 0;
		}

		public void addVideo(String name) {
			store[count++] = new video(name);
			System.out.println("Video \"" + name + "\" added successfully.");
		}
		
		public void doCheckout(String name) {
			for(int i = 0; i< count; i++) {
				if(store[i].getName().equalsIgnoreCase(name)) {
					store[i].doCheckout();
					System.out.println("Video \"" + name + "\" Checked out successfully.");
					return;
				}
			}
			System.out.println("Video not found");
		}
		
		public void doReturn(String name) {
			for(int i = 0; i< count; i++) {
				if(store[i].getName().equalsIgnoreCase(name)) {
					store[i].doReturn();
					System.out.println("Video \"" + name + "\" Returned successfully.");
					return;
				}
			}
			System.out.println("Video not found");
		}
		
		public void recieveRating(String name, int rating) {
			for(int i = 0; i< count; i++) {
				if(store[i].getName().equalsIgnoreCase(name)) {
					store[i].recieveRating(rating);
					 System.out.println("Rating \"" + rating + "\" has been mapped to the Video \"" + name + "\".");
					return;
				}
			}
			System.out.println("Video not found");
		}
		
		public void listInventory() {
			  System.out.println("-----------------------------------------------");
		      System.out.printf("%-20s %-20s %-10s\n","Video Name","Checkout Status","Rating");
		      System.out.println("-----------------------------------------------");
		      for(int i = 0; i < count; i++) {
		    	  System.out.printf("%-20s %-20s %-10s\n",
		    	  store[i].getName(),
		    	  store[i].getCheckout(),
		    	  store[i].getRating());
		      }
		      System.out.println("------------------------------------------------");
		}

}
