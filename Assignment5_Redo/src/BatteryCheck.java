
public class BatteryCheck {

	public static void main(String[] args) {

		App[] SamsungApp = { new App("WhatsApp", 10), 
				             new App("YouTube", 25), 
				             new App("Instagram", 15), 
				             new App()

		};

		Phone Samsung = new Phone("Samsung", 90, SamsungApp);

		App[] IphoneApp = { new App("TikTok", 40), 
				            new App("Camera", 20), 
				            new App("Maps", 25), 
				            new App()

		};

		Phone Iphone = new Phone("Iphone", IphoneApp);

		App[] PixelApp = { new App("Spotify", 15), 
				           new App("Chrome", 20), 
				           new App(), 
				           new App("SnapChat", 10)

		};

		Phone Pixel = new Phone("Pixel", 40, PixelApp);
		
		// Phone Array
		Phone[] phone = {Samsung, Iphone, Pixel};
		
		
		
		
		
		// Printing
		
		for(int i =0; i<phone.length; i++) {
			// Samsung | Start: 90% | Used: 55% | Left: 35% | Medium | Heaviest app: YouTube | No need to charge
			System.out.println(phone[i].brand + " | " +
							   "Start: " + phone[i].battery + " | " +
							   "Used : " + phone[i].getTotalUsage() + " | " +
							   "Left : " + phone[i].getRemainingBattery() + " | "+
							   phone[i].getStatus() + " | " +
							   "Heaviest app: " + phone[i].getHeaviestApp() + " | " +
							   phone[i].getAdvice()
							   
							   );
			
		}
		
	//  - Phone with most remaining battery
		
		
			int phoneWithMaxBatteryLeft=0;
			String bestPhone = null;
		
		for(int i =0; i<phone.length; i++) {
			
			if(phone[i].getRemainingBattery() >phoneWithMaxBatteryLeft) {
				 phoneWithMaxBatteryLeft = phone[i].getRemainingBattery();
				 bestPhone = phone[i].brand;
				
			}
		}
		System.out.println("Best Phone - "+ bestPhone);
			
		}
		

	}
	
	
	


