import javax.swing.*;
import java.awt.event.KeyEvent;

public class MainWindowMenuBar extends JMenuBar
{
    private JMenu file;
    private JMenuItem newNote;
    private JMenuItem saveNote;
    private JMenuItem deleteNote;
    private JMenuItem exitApp;


    private JMenu remindersButton;
    private JMenuItem openReminders;

    public MainWindowMenuBar(NoteController controller) {
        ReminderController reminders = new ReminderController(new RemindersWindow());

        // new note
        newNote = new JMenuItem("New");
        newNote.setMnemonic(KeyEvent.VK_N);
        newNote.addActionListener(e -> controller.newNote());

        // exit app
        exitApp = new JMenuItem("Exit");
        exitApp.setMnemonic(KeyEvent.VK_X);
        exitApp.addActionListener(e -> System.exit(0));

        // save note
        saveNote = new JMenuItem("Save");
        saveNote.setMnemonic(KeyEvent.VK_S);
        saveNote.addActionListener(e -> controller.saveNote());

        // delete note
        deleteNote = new JMenuItem("Delete");
        deleteNote.setMnemonic(KeyEvent.VK_D);
        deleteNote.addActionListener(e -> controller.deleteNote());


        // file
        file = new JMenu("File");
        file.setMnemonic(KeyEvent.VK_F);
        file.add(newNote);
        file.add(saveNote);
        file.add(deleteNote);
        file.add(exitApp);

        this.add(file);
        
        // reminders
        remindersButton = new JMenu("Reminders");
        remindersButton.setMnemonic(KeyEvent.VK_R);
        openReminders = new JMenuItem("Open");
        openReminders.setMnemonic(KeyEvent.VK_O);
        openReminders.addActionListener(e -> reminders.open());

        remindersButton.add(openReminders);
        this.add(remindersButton);
    }
}
