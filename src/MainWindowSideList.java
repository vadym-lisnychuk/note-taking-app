import javax.swing.DefaultListModel;
import javax.swing.JList;

public class MainWindowSideList extends JList {
    private DefaultListModel<String> listModel;
    private JList<String> noteList;

    MainWindowSideList(NoteController controller){
        this.listModel = new DefaultListModel<>();
        this.noteList = new JList<>(listModel);
    }
}
