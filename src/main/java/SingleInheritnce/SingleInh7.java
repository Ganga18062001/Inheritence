package SingleInheritnce;
class Book {
    void read() {
        System.out.println("Reading book");
    }
}

class EBook extends Book {
    void download() {
        System.out.println("Downloading ebook");
    }
}

public class SingleInh7 {
    public static void main(String[] args) {
        EBook e = new EBook();
        e.read();
        e.download();
    }
}
