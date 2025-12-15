package com.utez.Integradora.service;

import com.utez.Integradora.model.*;
import com.utez.Integradora.service.List.SingleLinkedList;
import com.utez.Integradora.service.Queue.ArrayQueue;
import org.springframework.stereotype.Service;

@Service
public class LibraryService {

    private SingleLinkedList<Book> books = new SingleLinkedList<>();
    private SingleLinkedList<User> users = new SingleLinkedList<>();
    private SingleLinkedList<Loan> loans = new SingleLinkedList<>();
    private HistoryService historyService = new HistoryService();

    private long bookId = 1;
    private long userId = 1;
    private long loanId = 1;

    public Book createBook(String title, String author, String category, int totalCopies) {
        Book book = new Book(bookId++, title, author, category, totalCopies);
        books.add(book);
        return book;
    }

    public Book[] getAllBooks() {
        return books.toArray(Book.class);
    }

    public Book getBookById(Long id) {
        return books.getById(id);
    }

    public User createUser(String name, String email) {
        User user = new User(userId++, name, email);
        users.add(user);
        return user;
    }

    public User[] getAllUsers() {
        return users.toArray(User.class);
    }

    public User getUserById(Long id) {
        return users.getById(id);
    }

    public Object createLoan(Long userId, Long bookId) {
        User user = users.getById(userId);
        Book book = books.getById(bookId);

        if (user == null || book == null) return null;
        if (!book.isActive()) return null;

        if (book.getAvailableCopies() > 0) {
            int prev = book.getAvailableCopies();
            book.setAvailableCopies(prev - 1);

            Loan loan = new Loan(loanId++, userId, bookId);
            loans.add(loan);

            historyService.push(new HistoryAction(
                    "CREATE_LOAN",
                    userId,
                    bookId,
                    loan.getId(),
                    prev
            ));
            return loan;
        }

        book.getWaitlist().enqueue(userId);

        historyService.push(new HistoryAction(
                "ADD_TO_WAITLIST",
                userId,
                bookId,
                null,
                null
        ));

        return "No hay copias disponibles. Has sido agregado a la lista de espera";
    }

    public String returnLoan(Long loanId) {
        Loan loan = loans.getById(loanId);
        if (loan == null || loan.getStatus().equals("RETURNED")) return null;

        loan.setStatus("RETURNED");
        Book book = books.getById(loan.getBookId());

        if (!book.getWaitlist().isEmpty()) {
            Long nextUserId = book.getWaitlist().dequeue();
            loans.add(new Loan(this.loanId++, nextUserId, book.getId()));
            return "Devuelto y reasignado al usuario en la lista de espera";
        }

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        return "Devuelto";
    }

    public Loan[] getActiveLoans() {
        SingleLinkedList<Loan> result = new SingleLinkedList<>();
        Loan[] array = loans.toArray(Loan.class);

        for (Loan loan : array) {
            if (loan.getStatus().equals("ACTIVE")) {
                result.add(loan);
            }
        }
        return result.toArray(Loan.class);
    }

    public Loan[] getLoansByUser(Long userId) {
        SingleLinkedList<Loan> result = new SingleLinkedList<>();
        Loan[] array = loans.toArray(Loan.class);

        for (Loan loan : array) {
            if (loan.getUserId().equals(userId)) {
                result.add(loan);
            }
        }
        return result.toArray(Loan.class);
    }

    public Long[] getWaitlistByBook(Long bookId) {
        Book book = books.getById(bookId);
        if (book == null) return null;

        ArrayQueue<Long> q = book.getWaitlist();
        ArrayQueue<Long> temp = new ArrayQueue<>(50);

        Long[] result = new Long[q.size()];
        int i = 0;

        while (!q.isEmpty()) {
            Long current = q.dequeue();
            result[i++] = current;
            temp.enqueue(current);
        }

        while (!temp.isEmpty()) {
            q.enqueue(temp.dequeue());
        }

        return result;
    }

    private void removeLoanById(Long loanId) {
        SingleLinkedList<Loan> nuevaLista = new SingleLinkedList<>();
        Loan[] array = loans.toArray(Loan.class);

        for (Loan loan : array) {
            if (!loan.getId().equals(loanId)) {
                nuevaLista.add(loan);
            }
        }

        this.loans = nuevaLista;
    }

    public String cancelReservation(Long userId, Long bookId) {
        Book book = books.getById(bookId);
        if (book == null) return null;

        ArrayQueue<Long> original = book.getWaitlist();
        ArrayQueue<Long> temp = new ArrayQueue<>(50);

        while (!original.isEmpty()) {
            Long current = original.dequeue();
            if (!current.equals(userId)) {
                temp.enqueue(current);
            }
        }

        while (!temp.isEmpty()) {
            original.enqueue(temp.dequeue());
        }

        return "Reserva cancelada";
    }

    public String undo() {
        if (historyService.isEmpty()) return null;

        HistoryAction h = historyService.pop();

        if (h.getActionType().equals("CREATE_LOAN")) {

            removeLoanById(h.getLoanId());
            Book book = books.getById(h.getBookId());
            if (book != null) {
                book.setAvailableCopies(h.getPreviousAvailableCopies());
            }
            return "Se deshizo la creación del prestamo. El prestamo fue eliminado y la copia volvió a estar disponible";
        }


        if (h.getActionType().equals("ADD_TO_WAITLIST")) {
            Book book = books.getById(h.getBookId());
            if (book == null) return null;

            ArrayQueue<Long> temp = new ArrayQueue<>(50);

            while (!book.getWaitlist().isEmpty()) {
                Long current = book.getWaitlist().dequeue();
                if (!current.equals(h.getUserId())) {
                    temp.enqueue(current);
                }
            }

            while (!temp.isEmpty()) {
                book.getWaitlist().enqueue(temp.dequeue());
            }

            return "Se deshizo la reserva del usuario en la lista de espera";
        }

        return null;
    }
}
