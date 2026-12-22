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