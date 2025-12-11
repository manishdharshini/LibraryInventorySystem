package libraryapp;
public interface Borrowable{
    void borrow() throws Exception;
    void returnItem();
    boolean isBorrowed();
}