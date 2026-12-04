package sn.isi.biblio.dao;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    // Ajouter une catégorie
    public int insert(Category category) throws SQLException {

        String sql = "INSERT INTO category (label) VALUES (?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, category.getLabel());
            statement.executeUpdate();

            try (ResultSet result = statement.getGeneratedKeys()) {
                if (result.next()) {
                    category.setId(result.getInt(1));
                    return category.getId();
                }
            }
        }

        return 0;
    }

    // Afficher toutes les catégories
    public List<Category> findAll() throws SQLException {

        List<Category> categories = new ArrayList<>();

        String sql = "SELECT * FROM category";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Category category = new Category(
                        result.getInt("id"),
                        result.getString("label")
                );

                categories.add(category);
            }
        }

        return categories;
    }

    // Rechercher une catégorie par son identifiant
    public Category findById(int id) throws SQLException {

        String sql = "SELECT * FROM category WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Category(
                            result.getInt("id"),
                            result.getString("label")
                    );
                }
            }
        }

        return null;
    }

    // Modifier une catégorie
    public boolean update(Category category) throws SQLException {

        String sql = "UPDATE category SET label = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, category.getLabel());
            statement.setInt(2, category.getId());

            return statement.executeUpdate() > 0;
        }
    }

    // Supprimer une catégorie
    public boolean delete(int id) throws SQLException {

        String sql = "DELETE FROM category WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;
        }
    }
}
