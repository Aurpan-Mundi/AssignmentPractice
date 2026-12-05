package movieData;

public class MovieNight {

	public static void main(String[] args) {
		
		int blockCount = 0;
		
		
		// Movie details for Liam
		Movie [] LiamMovies = { new Movie("Robo Kid", 95, 7.5, 0),
							    new Movie("Haunted Hostel", 110,8.2,16),
							    new Movie("Ocean Quest", 100,6.8,0),
						    	new Movie()
		};
		Viewer Liam = new Viewer ("Liam",12, LiamMovies);
		
		
		// Movie details for Zara
		Movie [] ZaraMovies = {  new Movie("Midnight Heist", 130,8.9,18),
				 				 new Movie("Haunted Hostel", 110,8.2,16),
				 				 new Movie("Space Pirates", 125,7.9,13),
				 				  new Movie("Jungle Cup", 85,6.5,0)		 				 
				
								};
		Viewer Zara = new Viewer ("Zara",16, ZaraMovies);
		
		
		// Movie details for Omar
		Movie [] OmarMovies = { new Movie("Midnight Heist", 130,8.9,18),
								new Movie()				                
							  };
		Viewer Omar = new Viewer ("Omar",25, OmarMovies);
		
		
		// Movie details for Mia
		Movie [] MiaMovies = { new Movie("Midnight Heist", 130,8.9,18),
				          new Movie("Space Pirates", 125,7.9,13)    
			  			};
		Viewer Mia = new Viewer ("Mia",8, MiaMovies);
		
		
		// Create an Array of 4 Viewers
		
					Viewer [] viewers = {Liam, Zara,Omar, Mia};
					
					
					
		// Printing Deatils
					
					for(int i = 0; i<viewers.length; i++) {
						System.out.println("--------" +viewers[i].name + "(age" + viewers[i].age + ")---------"  );
						viewers[i].printWatchlist();
						System.out.println(" Watch time : " + viewers[i].totalHours() + " hrs" + viewers[i].remainingMinutes() + " min | "
											+ " Blocked : " + viewers[i].getBlockedCount() + "| Top pick: " + viewers[i].getTopPick() +
											" | Plan : " + viewers[i].getPlan()
											);
						blockCount += viewers[i].getBlockedCount();
						
						
					}
					
					// Most Watch Time
					int mostWatchTime = 0;
					String mostWatchTimeViewer = null;
					for(int i =0; i< viewers.length; i++) {
						if(viewers[i].getWatchTime()> mostWatchTime) {
						 mostWatchTime = viewers[i].getWatchTime();
						 mostWatchTimeViewer = viewers[i].name;
						}
						
						
						
					}
					System.out.println("Most Watch Time : " + mostWatchTimeViewer);
					
					
					// Total Blocked movies
					System.out.println("Total Blocked Movies : " + blockCount);


	}

}
