package practice3;

public class LibraryTest {
    static void main(String[] args) {
        Library book1 = new Library();
        book1.author = "Толстой";
        book1.category = "Роман";
        book1.year = 1789;
       // book1.bookTitle = "Каренина";
        book1.setBookTitle("Анна Каренина");

        System.out.println(book1.getBookTitle());
        System.out.println(book1.getCategory());
        System.out.println(book1.getAuthor());
        System.out.println(book1.getYear());

    }


}
