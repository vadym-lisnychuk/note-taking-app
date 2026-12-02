import java.util.List;

public class NoteController {
    private MainWindow view;
    private NoteModel model;

    // passing view and model to controller in order to bind logic and user visible area together
    public NoteController(MainWindow view, NoteModel model) {
        this.view = view;
        this.model = model;

        String lastNoteContent = model.getLastNote().getContent();
        view.setTextAreaContent(lastNoteContent);
    }

    public void saveNote() {
        model.saveNote(view.getTextAreaContent());
    }

    public void newNote(){ 
        model.newNote();
        
        String lastNoteContent = model.getLastNote().getContent();
        view.setTextAreaContent(lastNoteContent);
    }

    public void updateTextArea(String text){ 
        view.setTextAreaContent(text);
    }

    public void deleteNote(){
        model.deleteNote();
        view.setTextAreaContent(model.getLastNote().getContent());
    }
    public List<Note> getNoteList(){
        return model.getNoteList();
    }
}