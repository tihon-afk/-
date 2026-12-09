import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    // Параметры подключения к базе данных
    private static final String DATABASE_URL = "jdbc:postgresql://localhost:5432/pension_db";
    private static final String DATABASE_USER = "postgres";
    private static final String DATABASE_PASSWORD = "password";

    // Получение соединения с базой данных
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASSWORD);
    }

    // Регистрация нового пользователя (начальный баланс 15000)
    public static boolean registerNewUser(String userName, String userPassword) {
        try (Connection connection = getConnection()) {
            String sqlQuery = "INSERT INTO users (name, password, balance) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            statement.setString(2, userPassword);
            statement.setDouble(3, 15000.0);
            statement.executeUpdate();
            return true;
        } catch (Exception error) {
            System.out.println("Ошибка регистрации: " + error.getMessage());
            return false;
        }
    }

    // Проверка логина и пароля пользователя
    public static boolean authenticateUser(String userName, String userPassword) {
        try (Connection connection = getConnection()) {
            String sqlQuery = "SELECT * FROM users WHERE name = ? AND password = ?";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            statement.setString(2, userPassword);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();
        } catch (Exception error) {
            System.out.println("Ошибка входа: " + error.getMessage());
            return false;
        }
    }

    // Получение текущего баланса пользователя из БД
    public static double getUserBalance(String userName) {
        try (Connection connection = getConnection()) {
            String sqlQuery = "SELECT balance FROM users WHERE name = ?";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getDouble("balance");
            }
        } catch (Exception error) {
            System.out.println("Ошибка получения баланса: " + error.getMessage());
        }
        return 0.0;
    }

    // Обнуление баланса после получения пенсии
    public static boolean withdrawPension(String userName) {
        try (Connection connection = getConnection()) {
            String sqlQuery = "UPDATE users SET balance = 0 WHERE name = ?";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            int updatedRows = statement.executeUpdate();
            return updatedRows > 0;
        } catch (Exception error) {
            System.out.println("Ошибка обновления баланса: " + error.getMessage());
            return false;
        }
    }

    // Сохранение жалобы или предложения в БД
    public static void saveComplaint(String userName, String complaintText) {
        try (Connection connection = getConnection()) {
            String sqlQuery = "INSERT INTO complaints (user_name, message, status) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            statement.setString(2, complaintText);
            statement.setString(3, "Новое");
            statement.executeUpdate();
        } catch (Exception error) {
            System.out.println("Ошибка отправки жалобы: " + error.getMessage());
        }
    }

    // Получение списка жалоб пользователя из БД
    public static List<String> getUserComplaints(String userName) {
        List<String> complaintList = new ArrayList<>();
        try (Connection connection = getConnection()) {
            String sqlQuery = "SELECT message, status FROM complaints WHERE user_name = ?";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                complaintList.add("Текст: " + resultSet.getString("message")
                        + " | Статус: " + resultSet.getString("status"));
            }
        } catch (Exception error) {
            System.out.println("Ошибка получения жалоб: " + error.getMessage());
        }
        return complaintList;
    }

    // Получение даты ближайшей выплаты из БД
    public static String getUserPaymentDate(String userName) {
        try (Connection connection = getConnection()) {
            String sqlQuery = "SELECT pay_date FROM users WHERE name = ?";
            PreparedStatement statement = connection.prepareStatement(sqlQuery);
            statement.setString(1, userName);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getString("pay_date");
            }
        } catch (Exception error) {
            System.out.println("Ошибка получения даты выплаты: " + error.getMessage());
        }
        return "Нет данных";
    }



}