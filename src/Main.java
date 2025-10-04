import Students.Book;
import Students.Student;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Mark", List.of(
                        new Book("Book1", "Author1", 300, 1999),
                        new Book("Book2", "Author2", 250, 2005),
                        new Book("Book3", "Author3", 400, 2010),
                        new Book("Book4", "Author4", 150, 2020),
                        new Book("Book5", "Author5", 200, 2018)
                )),
                new Student("Bob", List.of(
                        new Book("Book6", "Author6", 120, 2001),
                        new Book("Book7", "Author7", 500, 1995),
                        new Book("Book8", "Author8", 350, 2003),
                        new Book("Book9", "Author9", 220, 2012),
                        new Book("Book10", "Author10", 180, 2008)
                )));

        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted((b1, b2) -> Integer.compare(b1.getPages(), b2.getPages()))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .findFirst()
                .ifPresentOrElse(book -> System.out.println("Год выпуска найденной книги: " + book.getYear()), () -> System.out.println("Книга не найдена")
                );


    }
}