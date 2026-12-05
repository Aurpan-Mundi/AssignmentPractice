package movieData;

public class Movie {
	
	/*Variables 
	 * • title (String) • minutes (int): length of the movie • rating (double): score out of 10 
	 * • ageLimit (int): minimum age to watch. 0 means all ages. 
	 */
	
	
	String title;
	int movieMinutes;
	double rating;
	int ageLimit;
	
	/*Constructors  
	 *  total 3 constructors 
	 *  
	 *  #1 Constructor - 
	 * • Parameterized constructor Movie(String title, int minutes, double rating, int ageLimit)
	 * : sets all four values. 
	 */
	
	Movie(String title, int movieMinutes, double rating, int ageLimit){
		this.title = title;
		this.movieMinutes = movieMinutes;
		this.rating = rating;
		this.ageLimit = ageLimit;
		
	}
	
	/* #2 Constructor
	 * • Overloaded constructor Movie(String title, int minutes, double rating)
	 *: for all-ages movies, so the age limit is 0. It must call the first constructor using this(...). 
	 */
	Movie(String title, int movieMinutes,double rating){
		this(title,movieMinutes,rating, 0);
		
	}
	
	/*#3 Constructor
	 * • Default constructor Movie()
	 *: creates a "Surprise Movie" that is 60 minutes long, rated 5.0, for all ages.
	 */
	
	Movie(){
		title = "Surprise Movie";
		movieMinutes = 60;
		rating = 5.0;
		ageLimit = 0;
	}
	
	
	/* Method 
	 * • getAgeLabel():
	 *  uses the conditional operator to return "All ages" if the age limit is 0,
	 *   otherwise the limit with a plus sign (for example "16+").
	 */
	
	String getAgeLabel() {
		return ( ageLimit == 0) ? "All ages" : ageLimit + "+";
		
	}

}
