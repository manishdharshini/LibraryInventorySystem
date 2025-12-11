package libraryapp;
public class BorrowTask extends Thread{
    private final Book book;
    private final String userName;
    public BorrowTask(Book book,String userName)
    {
        this.book=book;
        this.userName=userName;
    }
@Override
public void run(){
    try{
        System.out.println(userName+ " is trying to borrow the book...");
        book.borrow();
        System.out.println(userName+"Successfully borrowed:"+book.getTitle());
    }catch(BookNotAvailableException e){
        System.out.println(userName+":"+e.getMessage());
    }
}}