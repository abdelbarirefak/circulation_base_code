import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import org.apache.commons.codec.digest.DigestUtils;

public class CarAgent extends Agent {
    private Car car;
    private String carIdHash;

    protected void setup() {
        Object[] args = getArguments();
        if (args != null && args.length > 0) {
            car = (Car) args[0];
            // Use commons-codec-1.3 compatible shaHex (SHA-1)
            carIdHash = DigestUtils.shaHex(new String(car.carID));
            System.out.println("CarAgent " + getLocalName() + " (Hash: " + carIdHash + ") is ready.");
        }

        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                // Future logic: Request permission to cross intersection
                // ACLMessage msg = receive();
                block();
            }
        });
    }
}
