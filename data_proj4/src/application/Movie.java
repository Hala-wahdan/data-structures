package application;

public class Movie {
	
	private String Title ;
	private String Description;
	private int ReleaseYear ;
	private double Rating;
	
	Movie(){
		
	}
	
	
	Movie(String title, String description, int releaseYear, double rating) {
		
		Title = title;
		Description = description;
		ReleaseYear = releaseYear;
		Rating = rating;
	}

	public String getTitle() {
		return Title;
	}

	public void setTitle(String title) {
		Title = title;
	}

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}

	public int getReleaseYear() {
		return ReleaseYear;
	}

	public void setReleaseYear(int releaseYear) {
		ReleaseYear = releaseYear;
	}

	public double getRating() {
		return Rating;
	}

	public void setRating(double rating) {
		Rating = rating;
	}
	
	
	public boolean validateRating() {
        return Rating >= 0.0 && Rating <= 10.0;
    }
	
	 public boolean validateReleaseYear() {
	        return ReleaseYear >= 1970 && ReleaseYear <= 2025;
	    }

}
