
public class Phone {

	String brand;
	int battery;
	App[] apps;

	// First Constructor
	Phone(String brand, int battery, App[] apps) {
		this.brand = brand;
		this.battery = battery;
		this.apps = apps;

	}

	// 2nd constructor
	Phone(String brand, App[] apps) {
		this(brand, 100, apps);

	}

	// Methods -

	// 1 - get Total Usage()

	int getTotalUsage() {
		int totalUsage = 0;
		
		for (int i = 0; i < apps.length; i++) {
			totalUsage += apps[i].usage;
		}
		return totalUsage;
	}

	// 2 - getRemainingBattery()

	int getRemainingBattery() {
		int remainingBattery = battery - getTotalUsage();

		if (remainingBattery < 0) {
			remainingBattery = 0;
		}
		return remainingBattery;
	}

	// 3 - get Status()
	String getStatus() {
		String status = (getRemainingBattery() > 50) ? "Good": 
			            (getRemainingBattery() > 20) ? "Medium" : 
			            (getRemainingBattery() > 0) ? "Low" :

						"Dead! ";
		return status;
	}

	// 4 - heaviest App
	String getHeaviestApp() {
		String heaviestApp = null;
		int maxBatteryUsed = 0;
		for (int i = 0; i < apps.length; i++) {

			if (apps[i].usage > maxBatteryUsed) {
				maxBatteryUsed = apps[i].usage;
				heaviestApp = apps[i].name;
			}

		}
		return heaviestApp;
	}

	// 5 - get Advice()

	String getAdvice() {
	return  (getRemainingBattery() < 20) ? "Charge now!" : "No need to Charge";

		
	}
	
	

}
