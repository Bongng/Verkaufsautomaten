import java.util.EventObject;

public class InspectEvent extends EventObject {
    private final int fachnummer;
    public InspectEvent(Object o, int fachnummer) {
        super(o);
        this.fachnummer = fachnummer;
    }

    public int getFachnummer() {
        return fachnummer;
    }

}
