import java.util.EventListener;

public interface CliListener extends EventListener {
    void ifInsert(InsertEvent e);
    void ifDelete(DeleteEvent e);
    void ifInspect(InspectEvent e);
    void ifList(ListEvent e);
}