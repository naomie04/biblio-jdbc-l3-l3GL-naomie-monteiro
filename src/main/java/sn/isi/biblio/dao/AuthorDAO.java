package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    // Ajouter un auteur
    public int insert(Author author) throws SQLException {

        String sql = "INSERT INTO author (last_name, first_name, nationality) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, author.getLastName());
            statement.setString(2, author.getFirstName());
            statement.setString(3, author.getNationality());

            statement.executeUpdate();

            try (ResultSet result = statement.getGeneratedKeys()) {
                if (result.next()) {
                    author.setId(result.getInt(1));
                    return author.getId();
                }
            }
        }

        return 0;
    }

    // Afficher tous les auteurs
    public List<Author> findAll() throws SQLException {

        List<Author> authors = new ArrayList<>();

        String sql = "SELECT * FROM author";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Author author = new Author(
                        result.getInt("id"),
                        result.getString("last_name"),
                        result.getString("first_name"),
                        result.getString("nationality")
                );

                authors.add(author);
            }
        }

        return authors;
    }

    // Rechercher un auteur par identifiant
    public Author findById(int id) throws SQLException {

        String sql = "SELECT * FROM author WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Author(
                            result.getInt("id"),
                            result.getString("last_name"),
                            result.getString("first_name"),
                            result.getString("nationality")
                    );
                }
            }
        }

        return null;
    }

    // Modifier un auteur
    public boolean update(Author author) throws SQLException {

        String sql = "UPDATE author SET last_name = ?, first_name = ?, nationality = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, author.getLastName());
            statement.setString(2, author.getFirstName());
            statement.setString(3, author.getNationality());
            statement.setInt(4, author.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Supprimer un auteur
    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM author WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }
}