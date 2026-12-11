import kuchen.Kuchen;

import java.util.EventObject;

public class InsertEvent extends EventObject {
    private final Kuchen kuchen;
    public InsertEvent(Object o, Kuchen kuchen) {
        super(o);
        this.kuchen = kuchen;
    }

    public Kuchen getKuchen() {
        return kuchen;
    }

}
