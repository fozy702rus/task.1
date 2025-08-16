package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {

    private final Connection connection = Util.getConnection();

    public UserDaoJDBCImpl() {

    }

    public void createUsersTable() {

        String createQuery = ("CREATE TABLE IF NOT EXISTS Users (" +
                "id BIGINT NOT NULL AUTO_INCREMENT," +
                "name VARCHAR(25)," +
                "surname VARCHAR(25)," +
                "age TINYINT," +
                "PRIMARY KEY (id))");

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(createQuery);
            connection.commit();
            System.out.println("Table 'Users' created successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Table 'Users' could not be created");
        }
    }

    public void dropUsersTable() {

        String deleteQuery = ("DROP TABLE IF EXISTS Users");

        try (Statement statement = connection.createStatement()) {

            statement.executeUpdate(deleteQuery);
            connection.commit();
            System.out.println("Table 'Users' deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Table 'Users' could not be deleted");
        }
    }

    public void saveUser(String name, String lastName, byte age) {

        String insertQuery = ("INSERT INTO Users (name, surname, age) VALUES (?, ?, ?);");

        try (PreparedStatement statement = connection.prepareStatement(insertQuery)) {

            statement.setString(1, name);
            statement.setString(2, lastName);
            statement.setByte(3, age);

            statement.executeUpdate();
            connection.commit();
            System.out.println("User with " + name + " inserted successfully to DB");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Users could not be inserted to DB");
        }
    }

    public void removeUserById(long id) {

        String deleteQuery = ("DELETE FROM Users WHERE id = ?");

        try (PreparedStatement statement = connection.prepareStatement(deleteQuery)) {

            statement.setLong(1, id);
            statement.executeUpdate(deleteQuery);
            connection.commit();
            System.out.println("User with ID" + id + " deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("User with ID" + id + " could not be deleted");
        }
    }

    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String getUsersQuery = "SELECT * FROM Users";

        try (Statement statement = connection.createStatement()) {

            ResultSet resultSet = statement.executeQuery(getUsersQuery);
            while (resultSet.next()) {

                User user = new User();
                user.setId(resultSet.getLong("id"));
                user.setName(resultSet.getString("name"));
                user.setLastName(resultSet.getString("surname"));
                user.setAge(resultSet.getByte("age"));
                users.add(user);
            }
            System.out.println("Users shows successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Users could not be shows");
        }
        System.out.println(users);
        return users;
    }

    public void cleanUsersTable() {

        String cleanQuery = ("TRUNCATE TABLE Users");

        try (Statement statement = connection.createStatement()) {

            statement.executeUpdate(cleanQuery);
            connection.commit();
            System.out.println("Table 'Users' cleaned successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Table 'Users' could not be cleaned");
        }
    }
}
