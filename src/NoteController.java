import java.util.List;

public class NoteController {
    private MainWindow view;
    private NoteModel model;

    // passing view and model to controller in order to bind logic and user visible area together
    public NoteController(MainWindow view, NoteModel model) {
        this.view = view;
        this.model = model;

        setActiveNoteLast();
    }

    public void saveNote() {
        model.saveNote(view.getTextAreaContent());
    }

    public void newNote(){ 
        model.newNote();
        setActiveNoteLast();
        view.updateSidebar(getNoteList());
    }

    public void deleteNote(){
        model.deleteNote();
        setActiveNoteLast();

        view.updateSidebar(getNoteList());
    }
    public List<Note> getNoteList(){
        return model.getNoteList();
    }

    public void setActiveNote(String noteName){
        model.setActiveNote(noteName);

        String content = "";
        for (int i = 0; i < model.getNoteList().size(); i++) {
            Note currentNote = model.getNote(i);

            if(currentNote.getName().equals(noteName))
                content = currentNote.getContent();
        }
        view.setTextAreaContent(content);
    }

    public void setActiveNoteLast(){
        model.setActiveNoteLast();
        view.setTextAreaContent(model.getLastNote().getContent());
    }
}