package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // Add a new book
    public int insert(Book book) throws SQLException {
        String sql = "INSERT INTO book (title, author_id, category_id, available_copies) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, book.getTitle());
            statement.setInt(2, book.getAuthorId());
            statement.setInt(3, book.getCategoryId());
            statement.setInt(4, book.getAvailableCopies());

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

    // Retrieve all books
    public List<Book> findAll() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM book";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Book book = new Book(
                        result.getInt("id"),
                        result.getString("title"),
                        result.getInt("author_id"),
                        result.getInt("category_id"),
                        result.getInt("available_copies")
                );
                books.add(book);
            }
        }

        return books;
    }

    // Find a book by ID
    public Book findById(int id) throws SQLException {
        String sql = "SELECT * FROM book WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new Book(
                            result.getInt("id"),
                            result.getString("title"),
                            result.getInt("author_id"),
                            result.getInt("category_id"),
                            result.getInt("available_copies")
                    );
                }
            }
        }

        return null;
    }

    // Update a book
    public boolean update(Book book) throws SQLException {
        String sql = "UPDATE book SET title = ?, author_id = ?, category_id = ?, available_copies = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setInt(2, book.getAuthorId());
            statement.setInt(3, book.getCategoryId());
            statement.setInt(4, book.getAvailableCopies());
            statement.setInt(5, book.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Delete a book
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM book WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }
}