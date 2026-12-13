<<<<<<< HEAD
package Q11;

public class Book implements Readable, Writable {

    @Override
    public void read() {
        System.out.println("Reading a book.");
    }

    @Override
    public void write() {
        System.out.println("Writing in a book.");
    }

}
=======

package Q11;

public class Book {

    String title;
    String author;
    int year;

    @Override
    public String toString() {

        return "Book Title: " + title
                + ", Author: " + author
                + ", Year: " + year;
    }
}
>>>>>>> fd53bf4670876fce6eb63ebbf2a98641a75778ac
