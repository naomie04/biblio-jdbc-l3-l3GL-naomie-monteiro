package sn.isi.biblio;

import org.junit.jupiter.api.Test;
import sn.isi.biblio.dao.BookDAO;
import sn.isi.biblio.model.Book;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookDAOTest {

    private final BookDAO bookDAO = new BookDAO();

    @Test
    void testFindAllBooks() {

        List<Book> books = bookDAO.findAll();

        assertNotNull(books);
        assertFalse(books.isEmpty(),
                "La liste des livres ne doit pas être vide.");
    }
}