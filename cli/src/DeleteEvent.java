import java.util.EventObject;

public class DeleteEvent extends EventObject {
    private final int fachnummer;
    public DeleteEvent(Object o, int fachnummer) {
        super(o);
        this.fachnummer = fachnummer;
    }

    public int getFachnummer() {
        return fachnummer;
    }
}
