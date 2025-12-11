package libraryapp;
public abstract class LibraryItem{
private final int id;
    private final String title;
    public LibraryItem(int id,String title){
        this.id=id;
        this.title=title;
    }
    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public abstract void displayInfo();
    
}