package movieData;

public class Viewer {

	// Variables
	String name;
	int age;
	Movie[] watchList;
	

	/*
	 * Constructor • Parameterized constructor Viewer(String name, int age, Movie[]
	 * watchlist): sets all three values.
	 */

	Viewer(String name, int age, Movie[] watchList) {
		this.name = name;
		this.age = age;
		this.watchList = watchList;
	}

	// Methods

	/*
	 * 1 - canWatch(Movie m) - Returns true if the viewer is old enough for movie m.
	 */

	boolean canWatch(Movie m) {

		if (age >= m.ageLimit) {

			return true;
		} else {

			return false;
		}
	}

	/*
	 * 2 - printWatchlist() Prints every movie in the watchlist, ending with "OK" or
	 * "BLOCKED" (use the conditional operator).
	 * 
	 */

	void printWatchlist() {
		String watchStatus = null;
		for (int i = 0; i < watchList.length; i++) {
			watchStatus = (canWatch(watchList[i])) ? "OK" : "BLOCKED";

			System.out.println(watchList[i].title + " | " + watchList[i].movieMinutes + " min | " + watchList[i].rating
					+ "/10  | " + watchList[i].getAgeLabel() + " | " + watchStatus);
		}

	}

	/*
	 * 3- getWatchTime() Returns the total minutes of only the movies the viewer is
	 * allowed to watch.
	 */

	int getWatchTime() {

		int watchTime = 0;

		for (int i = 0; i < watchList.length; i++) {

			if (canWatch(watchList[i])) {
				watchTime += watchList[i].movieMinutes;

			}
		}
		return watchTime;
	}

	/*
	 * 4- getBlockedCount() Returns how many movies the viewer is not allowed to
	 * watch.
	 */

	int getBlockedCount() {
		int blockedCount = 0;
		for (int i = 0; i < watchList.length; i++) {

			if (canWatch(watchList[i]) == false) {
				blockedCount++;

			}

		}
		return blockedCount;

	}

	/*
	 * 5- getTopPick() Returns the title of the highest-rated movie the viewer is
	 * allowed to watch, or "None" if there isn't one.
	 */

	String getTopPick() {
		String highestRatedMovie = "None";
		double highestRating = 0;

		for (int i = 0; i < watchList.length; i++) {

			if ((canWatch(watchList[i])) && (watchList[i].rating > highestRating)) {
				highestRating = watchList[i].rating;
				highestRatedMovie = watchList[i].title;
			}

		}
		return highestRatedMovie;
	}
	
	
	/*
	 * 6 - getPlan()
	 * Uses if-else on the watch time to return "Binge Marathon" (300 min
	   or more), "Movie Night" (200 or more), "Chill Evening" (more than 0)
	   or "Nothing to watch" (0).
	 */
	
	String getPlan() {
		
		       return (getWatchTime()>=300) ? "Binge Marathon":
					  (getWatchTime()>=200) ? "Movie Night":
					  (getWatchTime()>0) ? "Chill Evening":
							  "Nothing to watch";
						  
						  
		
	}
	
	int totalHours() {
		
		int hours = getWatchTime()/60;
		return hours;
	}
	
	int remainingMinutes() {
		
		int remainingMinutes = getWatchTime()%60;
		return remainingMinutes;
		
	}
	

}
