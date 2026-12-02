import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.swing.text.View;

public class NoteModel {
    private final String notesDirectory = "notes";

    // array for keeping notes
    private List<Note> notes = new ArrayList<>();
    private String activeNoteName;

    // active note name
    NoteModel(){
        initializeNotes();
    }

    public void initializeNotes() {
        System.out.println("Initialazing notes.....");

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

        activeNoteName = notes.getLast().getName();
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

        try {
            Files.writeString(path, content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setActiveNote(String newActiveNoteName){
        activeNoteName = newActiveNoteName;
    }
}