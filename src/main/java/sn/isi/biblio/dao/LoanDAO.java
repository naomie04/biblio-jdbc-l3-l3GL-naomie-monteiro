package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Loan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {

    // Add a new loan
    public int insert(Loan loan) throws SQLException {
        String sql = "INSERT INTO loan (student_id, book_id, loan_date, due_date) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, loan.getStudentId());
            statement.setInt(2, loan.getBookId());
            statement.setDate(3, Date.valueOf(loan.getLoanDate()));
            statement.setDate(4, Date.valueOf(loan.getDueDate()));

            statement.executeUpdate();

            try (ResultSet result = statement.getGeneratedKeys()) {
                if (result.next()) {
                    loan.setId(result.getInt(1));
                    return loan.getId();
                }
            }
        }

        return 0;
    }

    // Retrieve all loans
    public List<Loan> findAll() throws SQLException {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loan";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Loan loan = new Loan(
                        result.getInt("id"),
                        result.getInt("student_id"),
                        result.getInt("book_id"),
                        result.getDate("loan_date").toLocalDate(),
                        result.getDate("due_date").toLocalDate(),
                        result.getDate("return_date") != null ? result.getDate("return_date").toLocalDate() : null,
                        result.getInt("penalty")
                );
                loans.add(loan);
            }
        }

        return loans;
    }

    // Find a loan by ID
    public Loan findById(int id) throws SQLException {
        String sql = "SELECT * FROM loan WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return new Loan(
                            result.getInt("id"),
                            result.getInt("student_id"),
                            result.getInt("book_id"),
                            result.getDate("loan_date").toLocalDate(),
                            result.getDate("due_date").toLocalDate(),
                            result.getDate("return_date") != null ? result.getDate("return_date").toLocalDate() : null,
                            result.getInt("penalty")
                    );
                }
            }
        }

        return null;
    }

    // Update a loan
    public boolean update(Loan loan) throws SQLException {
        String sql = "UPDATE loan SET return_date = ?, penalty = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDate(1, loan.getReturnDate() != null ? Date.valueOf(loan.getReturnDate()) : null);
            statement.setInt(2, loan.getPenalty());
            statement.setInt(3, loan.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Delete a loan
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM loan WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }
}