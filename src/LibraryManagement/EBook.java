package LibraryManagement;
public class EBook extends Book {
    public int filesize;

    public EBook(int filesize, String author, String title) {
        super(title, author);
        this.filesize = filesize;
    }

    public void setFilesize(int filesize) {
        this.filesize = filesize;
    }

    public int getFilesize() {
        return filesize;
    }
}
