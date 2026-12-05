
public class BatteryCheck {

	public static void main(String[] args) {
	
		
		// Samsung
		App[] samsungApps = {

			    new App("WhatsApp", 10),
			    new App("YouTube", 25),
			    new App("Instagram", 15),
			    new App()

			};
	
		
			Phone Samsung = new Phone("Samsung", 90, samsungApps );
		
		
			// iphone
			App [] iphoneApps = {
			new App("TikTok", 40),
		    new App("Camera", 20),
		    new App("Maps", 25),
		    new App()

		};
			
			Phone iPhone = new Phone("iPhone",iphoneApps);
			
			// Pixel
			App[] pixelApps = {

				    new App("Spotify", 15),
				    new App("Chorome", 20),
				    new App(),
				    new App("SnapChat", 10),

				};
		
			
				Phone Pixel = new Phone("Pixel", 40, pixelApps );
				
				// printing values
				
				// Creating Phone array
				Phone[] phones = {Samsung, iPhone, Pixel};
				for(int i = 0; i < phones.length; i++) {
					System.out.println(
						    phones[i].brand +
						    " | Start: " + phones[i].battery + "%" +
						    " | Used: " + phones[i].getTotalUsage() + "%" +
						    " | Left: " + phones[i].getRemainingBattery() + "%" +
						    " | " + phones[i].getStatus() +
						    " | " + phones[i].getAdvice()
						);
					
					
				}
			
	
	
}
}
			
