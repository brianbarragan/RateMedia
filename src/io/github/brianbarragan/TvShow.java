package io.github.brianbarragan;
public class TvShow extends Media implements Episodes{
	
	int episodes;
	
	public TvShow(String name, int rating, String review, int episodes){
		super(name, rating, review);
		setEpisodeCount(episodes);
	}
	
	public void setEpisodeCount(int episodes) {
		this.episodes = episodes;
	}
	
	public int getEpisodeCount() {
		return episodes;
	}
}