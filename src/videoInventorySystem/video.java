package videoInventorySystem;

public class video {
	private String videoName;
	private boolean checkout;
	private int rating;
	public video(String name) {
		videoName = name;
		checkout = false;
		rating = 0;
	}
	
	public String getName() {
		return videoName;
	}
	
	public int getRating() {
		return rating;
	}
	
	public boolean getCheckout() {
		return checkout;
	}
	
	public void doCheckout() {
		checkout = true;
	}
	
	public void doReturn() {
		checkout = false;
	}
	
	public void recieveRating(int rating) {
		this.rating = rating;
	}
}
