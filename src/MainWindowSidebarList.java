import javax.swing.JList;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import java.awt.BorderLayout;


public class MainWindowSidebarList extends JPanel {
    JList notesList;

    MainWindowSidebarList(NoteController controller){
        this.setPreferredSize(new Dimension(185, 0));
        this.setLayout(new BorderLayout());

        notesList = new JList();
        notesList.setBackground(Color.LIGHT_GRAY);
        notesList.setForeground(Color.DARK_GRAY);
        
        notesList.addListSelectionListener(e -> {
            if(notesList.getSelectedValue() == null){
                // do nothing
            }
            else{
                String name = notesList.getSelectedValue().toString();
                if (name != null) {
                    controller.setActiveNote(name);
                }
            }            
        });
        
        updateSidebar(controller.getNoteList());
        this.add(notesList, BorderLayout.CENTER);
    }

    public void updateSidebar(List<Note> l){
        int size = l.size();
        String[] noteNames = new String[size];

        int i = 0;
        for (Note note : l) {
            noteNames[size - 1 - i] = note.getName();
            i++;
        }

        this.notesList.setListData(noteNames);
        this.notesList.setSelectedValue(l.getLast().getName(), getFocusTraversalKeysEnabled());
    }
}
