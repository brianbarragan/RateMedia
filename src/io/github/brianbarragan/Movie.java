package io.github.brianbarragan;
public class Movie extends Media implements Duration{
	
	int duration;
	
	public Movie(String name, int rating, String review, int duration){
		super(name, rating, review);
		setDuration(duration);
	}
	
	public void setDuration(int duration) {
		// Duration is set in minutes.
		this.duration = duration;
	}
	
	public int getDuration() {
		return duration;
	}
}