package OOPS;
class Library1{
    String[] books;
    int no_of_books;
    Library1(){
        this.books=new String[100];
        this.no_of_books=0;
    }
    void addBook(String book){
        this.books[no_of_books]=book;
        no_of_books++;
        System.out.println( book+" has been added");
    }
    void showAvailableBooks(){
        System.out.println(" Available Books are:");
        for(String book:this.books){
            if(book==null){
                continue;
            }
            System.out.println("*"+ book);
        }
    }
    void issueBook(String book){
        for(int i=0;i<this.books.length;i++){
            if(this.books[i].equals(book)){
                System.out.println(" The book  has been issued");
                this.books[i]=null;
                return;
            }
        }
        System.out.println(" This book doesnot exist");
    }
    void returnBook(String book){
        this.books[no_of_books]=book;

    }

}

public class Library {
    public static void main(String[]args){
        Library1 centralLibrary=new Library1();
        centralLibrary.addBook(" Think and grow Rich");
        centralLibrary.addBook(" Algorithm");
        centralLibrary.addBook(" C++");
        centralLibrary.showAvailableBooks();

        centralLibrary.issueBook("C++");
        centralLibrary.showAvailableBooks();
        centralLibrary.returnBook("C++");


    }
}
