
public class App {
	
	/*
	 * Variables
• name (String)
• usage (int): how much battery % the app used
	 */
	
	String name;
	int usage;
	
	
	/*
	 * Constructors
• Default constructor App(): creates a background app with name "System" and
usage 5.
• Parameterized constructor App(String name, int usage): sets both values
	 */
	
	// Parameterized Constructor
	App(String name, int usage){
		this.name = name;
		this.usage = usage;
			
	}
	
	// Default Constructor
	App(){
		name = "System";
		usage = 5;
	}

}
