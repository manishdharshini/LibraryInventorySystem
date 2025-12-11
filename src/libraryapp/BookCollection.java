package libraryapp;
import java.util.HashMap;
public class BookCollection{
    private final HashMap<Integer,Book> books;
    public BookCollection(){
        books=new HashMap<>();
    } 
    public void addBook(Book book){
        books.put(book.getId(),book);
    }
    public Book getBook(int id)throws InvalidBookIdException{
        if(!books.containsKey(id)){
            throw new InvalidBookIdException("Book ID" + id + "does not exist.");
        }
        return books.get(id);
    }
    public void displayAllBooks(){
        for(Book b : books.values()){
            b.displayInfo();
        }
    }
}