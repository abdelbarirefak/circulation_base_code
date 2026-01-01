import jade.core.Agent;
import jade.core.behaviours.TickerBehaviour;
import org.apache.commons.codec.binary.Hex;

public class TrafficLightAgent extends Agent {
    private TrafficPoint trafficPoint;
    private String hexID;

    protected void setup() {
        Object[] args = getArguments();
        if (args != null && args.length > 0) {
            trafficPoint = (TrafficPoint) args[0];
            // Use commons-codec-1.3 compatible Hex.encodeHex
            hexID = new String(Hex.encodeHex(new String(trafficPoint.pointID).getBytes()));
            System.out.println("TrafficLightAgent " + getLocalName() + " (HexID: " + hexID + ") is ready.");
        }

        // Behavior to manage traffic light cycles
        addBehaviour(new TickerBehaviour(this, 100) {
            protected void onTick() {
                // Here we could move the logic from Schedule.workTime to individual agents
                // For now, let's just log or perform minor updates
            }
        });
    }
}
