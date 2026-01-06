package LibraryManagement;

public class PrintedBook extends Book{
    public int pageCount;
    public PrintedBook(int pageCount,String author,String title){
        super(author,title);
        this.pageCount=pageCount;
    }
    public void setPageCount(int pageCount){
        this.pageCount=pageCount;
    }
    public int getPageCount(){
        return pageCount;
    }
}
