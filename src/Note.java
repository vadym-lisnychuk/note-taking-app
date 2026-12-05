public class Note {
    private static int ID = 0;
    private static String baseName = "note";

    private String name;
    private String content;

    Note(){
        name = baseName + ID + ".txt";
        content = "";
        ID++;
    }

    Note(String content){
        name = baseName + ID + ".txt";
        this.content = content;
        ID++;
    }

    void setContent(String text) {
        content = text;
    }

    void setName(String text){
        name = text;
    }

    String getName(){
        return name;
    }

    String getContent(){ 
        return content;
    }

    static public void decreaseID(){
        --ID;
    }

    static public void nullifyID(){
        ID = 0;
    }
}