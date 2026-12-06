package sn.isi.biblio.service;

import sn.isi.biblio.dao.BookDAO;
import sn.isi.biblio.dao.StudentDAO;
import sn.isi.biblio.dao.LoanDAO;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.model.Student;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.exception.BookUnavailableException;

import java.time.LocalDate;

public class LibraryService {

    private final BookDAO bookDAO;
    private final StudentDAO studentDAO;
    private final LoanDAO loanDAO;

    public LibraryService() {
        this.bookDAO = new BookDAO();
        this.studentDAO = new StudentDAO();
        this.loanDAO = new LoanDAO();
    }

    // Enregistrer un emprunt
    public void borrowBook(int studentId, int bookId,
                           LocalDate dueDate) {

        Student student = studentDAO.findById(studentId);
        Book book = bookDAO.findById(bookId);

        if (student == null) {
            throw new IllegalArgumentException(
                    "Étudiant introuvable."
            );
        }

        if (book == null) {
            throw new IllegalArgumentException(
                    "Livre introuvable."
            );
        }

        if (book.getAvailableCopies() <= 0) {
            throw new BookUnavailableException(
                    "Ce livre n'est pas disponible."
            );
        }

        if (dueDate == null || dueDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La date de retour est invalide."
            );
        }

        Loan loan = new Loan(
                studentId,
                bookId,
                LocalDate.now(),
                dueDate
        );

        loanDAO.insert(loan);

        book.setAvailableCopies(
                book.getAvailableCopies() - 1
        );

        bookDAO.update(book);
    }

    // Enregistrer le retour d'un livre
    public void returnBook(int loanId, int penalty) {

        Loan loan = loanDAO.findById(loanId);

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Emprunt introuvable."
            );
        }

        if (loan.getReturnDate() != null) {
            throw new IllegalStateException(
                    "Ce livre a déjà été retourné."
            );
        }

        Book book = bookDAO.findById(loan.getBookId());

        if (book == null) {
            throw new IllegalStateException(
                    "Livre associé à l'emprunt introuvable."
            );
        }

        LocalDate returnDate = LocalDate.now();

        loanDAO.returnBook(loanId, returnDate, penalty);

        book.setAvailableCopies(
                book.getAvailableCopies() + 1
        );

        bookDAO.update(book);
    }
}