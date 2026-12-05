import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NoteModel {
    private final String notesDirectory = "notes";

    // array for keeping notes
    private List<Note> notes = new ArrayList<>();
    private String activeNoteName;

    // active note name
    NoteModel(){
        try {
            Path directory = Path.of(notesDirectory);
            if (!Files.exists(directory)) {
                Files.createDirectories(directory);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        initializeNotes();
    }

    // setters
    public void setActiveNote(String activeNoteName){
        this.activeNoteName = activeNoteName;
    }

    public void setActiveNoteLast(){
        this.activeNoteName = this.notes.get(notes.size() - 1).getName();
    }

    // getters
    public List<Note> getNoteList(){
        return notes;
    }

    public Note getNote(int i){
        if(i > -1 && i < notes.size()){
            return notes.get(i);
        }
        else{
            return null;
        }
    }

    public void initializeNotes() {
        int id = 0;
        while (true) {
            Path file = Path.of(notesDirectory, "note" + id + ".txt");
        
            if (!Files.exists(file)) {
                break;
            }
            else {
                try{
                    String content = Files.readString(file);
                    notes.add(new Note(content));
                }
                catch(Exception e){
                    System.out.println(e.getMessage());
                }
            }

            id++;
        }

        if(notes.size() == 0)
            newNote();

        setActiveNoteLast();
    }

    public Note getLastNote() {
        return notes.get(notes.size() - 1);
    }

    public void newNote() {
        Note newNote = new Note();

        Path path = Path.of(notesDirectory, newNote.getName());
        try {
            Files.createFile(path);
        } catch (IOException e) {
            e.printStackTrace();
        }

        notes.add(newNote);
        setActiveNote(newNote.getName());
    }

    public void saveNote(String content) {
        Path path = Path.of(notesDirectory, activeNoteName);

        for(int i = 0; i < notes.size(); i++){
            if (notes.get(i).getName().equals(activeNoteName)){
                notes.get(i).setContent(content);
            }
        }

        try {
            Files.writeString(path, content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int deleteNote(){
        if(notes.size() == 0)
            return -1;

        Note.decreaseID();
        Path path = Path.of(notesDirectory, activeNoteName);
        
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            e.printStackTrace();
        }


        for (int i = 0; i < notes.size(); i++) {
            Note note = notes.get(i);

            String newName = "note" + i;

            Path oldPath = Path.of(notesDirectory, note.getName() + ".txt");
            Path newPath = Path.of(notesDirectory, newName + ".txt");

            try {
                Files.move(oldPath, newPath);
                note.setName(newName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        notes.removeIf(note -> note.getName().equals(activeNoteName));

        if(notes.size() > 0){
            setActiveNoteLast();
            return 0;
        }
        else{
            initializeNotes();
            return -1;
        }
    }
}