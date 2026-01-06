package LibraryManagement;

public class Main {
    public static void main(String[] args) {
        Book b=new Book("Let us c","Sanchit sharma");
        EBook eb=new EBook(4000,"Archita Raj","Java Programming");
        PrintedBook pb=new PrintedBook(200,"Priyanka saxena","Dynamic programming");
        b.setAuthor("arushi rai");
        System.out.println("The Book author name is "+b.getAuthor());
        b.setTitle("The power of subconscious mind");
        System.out.println("The title of book is "+b.getTitle());
        eb.setFilesize(2000);
        System.out.println("The filesize of ebook is "+ eb.getFilesize());
        pb.setPageCount(250);
        System.out.println("The count of page is "+pb.getPageCount());
    }
}
