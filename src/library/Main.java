package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book firstBook = new Book();
        System.out.println("Книга до изменения:");
        printBookState(firstBook);
        firstBook.setTitle("Маленький принц");
        firstBook.setAuthor("Антуан де Сент-Экзюпери");
        firstBook.setReplacementPrice(18.50);
        firstBook.setAvailable(true);
        System.out.println("Книга после изменения:");
        printBookState(firstBook);

        Book[] books = {
                firstBook,
                new Book("1984", "Джордж Оруэлл", 22.00, true),
                new Book("Дюна", "Фрэнк Герберт", 30.00, true)
        };

        System.out.println("\nКаталог книг:");
        for (Book book : books) {
            System.out.println(book.describe());
        }

        LibraryMember member = new LibraryMember();
        System.out.println("\nЧитатель до ввода:");
        printMemberState(member);
        try (Scanner scanner = new Scanner(System.in)) {
            member.setName(readName(scanner));
            member.setId(readId(scanner));
            member.setActive(true);
        }
        System.out.println("Читатель после ввода:");
        printMemberState(member);
        System.out.println("Может брать книги: " + member.canBorrow());
        System.out.println("Деактивация читателя: " + member.deactivate());
        System.out.println("Может брать книги: " + member.canBorrow());
        System.out.println("Повторная активация: " + member.activate());

        Loan draft = new Loan();
        System.out.println("\nЧерновик выдачи до изменения:");
        printLoanState(draft);
        draft.setBook(books[1]);
        draft.setMember(new LibraryMember(102, "Алекс", true));
        draft.setDaysBorrowed(0);
        draft.setAllowedDays(14);
        draft.setDailyFine(1.0);
        draft.setActive(false);
        System.out.println("Черновик выдачи после изменения:");
        printLoanState(draft);

        Loan loan = new Loan(firstBook, member, 0, 14, 1.5, false);
        System.out.println("\nВыдача книги: " + loan.startLoan());
        printLoanState(loan);
        loan.setDaysBorrowed(19);
        System.out.println("Штраф до продления: " + loan.calculateFine());
        System.out.println("Продление на 2 дня: " + loan.extend(2));
        System.out.println("Штраф после продления: " + loan.calculateFine());
        System.out.println("Возврат книги: " + loan.closeLoan());
        printLoanState(loan);

        System.out.println("\nОтдельная проверка книги «Дюна»:");
        System.out.println("Взять книгу: " + books[2].borrow());
        System.out.println("Вернуть книгу: " + books[2].returnToShelf());
        System.out.println("Создано объектов Book: " + Book.getCreatedCount());
    }

    private static String readName(Scanner scanner) {
        while (true) {
            System.out.print("Введите имя читателя: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Имя не должно быть пустым.");
        }
    }

    private static int readId(Scanner scanner) {
        while (true) {
            System.out.print("Введите положительный ID читателя: ");
            String input = scanner.nextLine().trim();
            try {
                int id = Integer.parseInt(input);
                if (id > 0) {
                    return id;
                }
            } catch (NumberFormatException exception) {
                // Повторяем ввод, если строка не является целым числом.
            }
            System.out.println("Введите целое число больше нуля.");
        }
    }

    private static void printBookState(Book book) {
        System.out.printf("Название: %s | Автор: %s | Цена: %.2f | Доступна: %s%n",
                book.getTitle(), book.getAuthor(), book.getReplacementPrice(), book.isAvailable());
    }

    private static void printMemberState(LibraryMember member) {
        System.out.printf("ID: %d | Имя: %s | Активен: %s%n",
                member.getId(), member.getName(), member.isActive());
    }

    private static void printLoanState(Loan loan) {
        String title = loan.getBook() == null ? "нет книги" : loan.getBook().getTitle();
        String member = loan.getMember() == null ? "нет читателя" : loan.getMember().getName();
        System.out.printf("Книга: %s | Читатель: %s | Дней на руках: %d | Срок: %d | "
                        + "Штраф в день: %.2f | Активна: %s%n",
                title, member, loan.getDaysBorrowed(), loan.getAllowedDays(),
                loan.getDailyFine(), loan.isActive());
    }
}
