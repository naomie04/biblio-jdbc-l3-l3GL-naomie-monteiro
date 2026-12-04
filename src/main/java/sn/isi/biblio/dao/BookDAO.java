package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // Ajouter un livre
    public int insert(Book book) throws SQLException {

        String sql = "INSERT INTO book (isbn, title, publication_year, publisher, page_count, total_copies, available_copies, category_id, author_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, book.getIsbn());
            statement.setString(2, book.getTitle());
            statement.setInt(3, book.getPublicationYear());
            statement.setString(4, book.getPublisher());
            statement.setInt(5, book.getPageCount());
            statement.setInt(6, book.getTotalCopies());
            statement.setInt(7, book.getAvailableCopies());
            statement.setInt(8, book.getCategoryId());
            statement.setInt(9, book.getAuthorId());

            statement.executeUpdate();

            try (ResultSet result = statement.getGeneratedKeys()) {
                if (result.next()) {
                    book.setId(result.getInt(1));
                    return book.getId();
                }
            }
        }

        return 0;
    }

    // Afficher tous les livres
    public List<Book> findAll() throws SQLException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                books.add(mapBook(result));
            }
        }

        return books;
    }

    // Rechercher un livre par identifiant
    public Book findById(int id) throws SQLException {

        String sql = "SELECT * FROM book WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return mapBook(result);
                }
            }
        }

        return null;
    }

    // Rechercher un livre par titre
    public List<Book> searchByTitle(String title) throws SQLException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book WHERE title LIKE ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "%" + title + "%");

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    books.add(mapBook(result));
                }
            }
        }

        return books;
    }

    // Modifier un livre
    public boolean update(Book book) throws SQLException {

        String sql = "UPDATE book SET isbn = ?, title = ?, publication_year = ?, publisher = ?, page_count = ?, total_copies = ?, available_copies = ?, category_id = ?, author_id = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getIsbn());
            statement.setString(2, book.getTitle());
            statement.setInt(3, book.getPublicationYear());
            statement.setString(4, book.getPublisher());
            statement.setInt(5, book.getPageCount());
            statement.setInt(6, book.getTotalCopies());
            statement.setInt(7, book.getAvailableCopies());
            statement.setInt(8, book.getCategoryId());
            statement.setInt(9, book.getAuthorId());
            statement.setInt(10, book.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Supprimer un livre
    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM book WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }

    // Transformer une ligne SQL en objet Book
    private Book mapBook(ResultSet result) throws SQLException {

        return new Book(
                result.getInt("id"),
                result.getString("isbn"),
                result.getString("title"),
                result.getInt("publication_year"),
                result.getString("publisher"),
                result.getInt("page_count"),
                result.getInt("total_copies"),
                result.getInt("available_copies"),
                result.getInt("category_id"),
                result.getInt("author_id")
        );
    }
}