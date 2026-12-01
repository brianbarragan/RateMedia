package io.github.brianbarragan;
public class Media{
	
	String name;
	int rating;
	String review;
	
	public Media(String name, int rating, String review){
		this.name = name;
		this.rating = rating;
		this.review = review;
	}
	
	public String getName() {
		return name;
	}
	
	public int getRating() {
		return rating;
	}
	
	public String getReview() {
		return review;
	}
}