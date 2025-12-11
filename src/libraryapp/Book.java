package libraryapp;

public class Book extends LibraryItem implements Borrowable {

    private final String author;
    private boolean isBorrowed;

    public Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
        this.isBorrowed = false;
    }
    @Override
    public void borrow() throws BookNotAvailableException {
        if (isBorrowed) {
            throw new BookNotAvailableException("Book is already borrowed.");
        }
        isBorrowed = true;
    }
@Override
    public void returnItem() {
        isBorrowed = false;
    }
 @Override
    public boolean isBorrowed() {
        return isBorrowed;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());}
    @Override
                public String toString(){
        return "Book ID:" + getId()+
                ",Title:"+getTitle()+
                ",Author:"+author+
                ",Borrowed:"+isBorrowed;
                }
}
                
