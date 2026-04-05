public class Library {

    public static void main(String[] args) {

        Book b1 = new Book();
        b1.setBookId(1);
        b1.setTitle("Java");
        b1.setAuthor("James Gosling");
        b1.setPrice(500);

        Book b2 = new Book();
        b2.setBookId(2);
        b2.setTitle("Python");
        b2.setAuthor("Guido");
        b2.setPrice(600);

        System.out.println(b1.getBookId()+" "+b1.getTitle()+" "+b1.getAuthor()+" "+b1.getPrice());
        System.out.println(b2.getBookId()+" "+b2.getTitle()+" "+b2.getAuthor()+" "+b2.getPrice());
    }
}