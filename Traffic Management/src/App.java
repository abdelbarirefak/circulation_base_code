import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;

public class App {
	public static AgentContainer mainContainer;
	
	public static void main(String args[]) {
		// Initialize JADE Runtime
		Runtime rt = Runtime.instance();
		Profile p = new ProfileImpl();
		p.setParameter(Profile.MAIN_HOST, "localhost");
		p.setParameter(Profile.GUI, "true"); // Start JADE RAMA GUI
		mainContainer = rt.createMainContainer(p);
		
		new Frame();
	}
}
