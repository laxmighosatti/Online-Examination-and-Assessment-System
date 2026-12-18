
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.*;

public class Server {

    static final String DB_URL =
        "jdbc:mysql://localhost:3306/online_exam";

    static final String DB_USER = System.getenv("DB_USER");
    static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            DB_URL, DB_USER, DB_PASSWORD
        );
    }

    public static Map<String, String> readData(HttpExchange exchange)
            throws IOException {

        String body = new String(
            exchange.getRequestBody().readAllBytes(),
            StandardCharsets.UTF_8
        );

        Map<String, String> data = new HashMap<>();

        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);

            if (parts.length == 2) {
                data.put(
                    URLDecoder.decode(parts[0], StandardCharsets.UTF_8),
                    URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                );
            }
        }

        return data;
    }

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection con = getConnection()) {
            System.out.println("MySQL Connected Successfully!");
        }

        int port = 8080;

        HttpServer server = HttpServer.create(
            new InetSocketAddress(port), 0
        );

        server.createContext("/", exchange -> {

            exchange.getResponseHeaders().add(
                "Access-Control-Allow-Origin", "*"
            );

            exchange.getResponseHeaders().add(
                "Access-Control-Allow-Methods", "GET, POST, OPTIONS"
            );

            exchange.getResponseHeaders().add(
                "Access-Control-Allow-Headers", "Content-Type"
            );

            String path = exchange.getRequestURI().getPath();
            String method = exchange.getRequestMethod();

            String response = "";

            try {

                if (method.equals("OPTIONS")) {

                    response = "OK";

                } else if (method.equals("POST")) {

                    Map<String, String> data = readData(exchange);

                    if (path.equals("/register")) {

                        String username = data.get("username");
                        String password = data.get("password");
                        String name = data.get("name");
                        String email = data.get("email");
                        String phone = data.get("phone");

                        if (username != null) username = username.trim();
                        if (email != null) email = email.trim();

                        if (username == null || password == null ||
                            name == null || email == null || phone == null ||
                            username.isEmpty() || password.isEmpty() ||
                            name.isEmpty() || email.isEmpty() ||
                            phone.isEmpty()) {

                            response = "Please enter all details!";

                        } else {

                            String sql =
                                "INSERT INTO students " +
                                "(username, password, name, email, phone) " +
                                "VALUES (?, ?, ?, ?, ?)";

                            try (Connection con = getConnection();
                                 PreparedStatement ps =
                                     con.prepareStatement(sql)) {

                                ps.setString(1, username);
                                ps.setString(2, password);
                                ps.setString(3, name);
                                ps.setString(4, email);
                                ps.setString(5, phone);

                                ps.executeUpdate();

                                response = "Registration Successful!";
                            }
                        }

                    } else if (path.equals("/login")) {

                        String username = data.get("username");
                        String password = data.get("password");

                        if (username != null) username = username.trim();

                        String sql =
                            "SELECT * FROM students " +
                            "WHERE username = ? AND password = ?";

                        try (Connection con = getConnection();
                             PreparedStatement ps =
                                 con.prepareStatement(sql)) {

                            ps.setString(1, username);
                            ps.setString(2, password);

                            try (ResultSet rs = ps.executeQuery()) {

                                if (rs.next()) {
                                    response = "Login Successful!";
                                } else {
                                    response =
                                        "Invalid Username or Password!";
                                }
                            }
                        }

                    } else if (path.equals("/profile")) {

                        String username = data.get("username");

                        String sql =
                            "SELECT name, email, phone FROM students " +
                            "WHERE username = ?";

                        try (Connection con = getConnection();
                             PreparedStatement ps =
                                 con.prepareStatement(sql)) {

                            ps.setString(1, username);

                            try (ResultSet rs = ps.executeQuery()) {

                                if (rs.next()) {
                                    response =
                                        rs.getString("name") + "\n" +
                                        rs.getString("email") + "\n" +
                                        rs.getString("phone");
                                } else {
                                    response = "Student Not Found!";
                                }
                            }
                        }

                    } else if (path.equals("/admin")) {

                        String username = data.get("username");
                        String password = data.get("password");

                        if ("admin".equals(username) &&
                            "admin123".equals(password)) {

                            response = "Admin Login Successful!";

                        } else {
                            response =
                                "Invalid Admin Username or Password!";
                        }

                    } else if (path.equals("/api/student/exam/submit")) {

                        String username = data.get("username");

                        String[] correctAnswers = {
                            "A", "C", "B", "C", "A"
                        };

                        int obtainedMarks = 0;
                        int totalMarks = 5;

                        for (int i = 0; i < 5; i++) {
                            String answer = data.get("q" + (i + 1));

                            if (answer != null &&
                                answer.equalsIgnoreCase(correctAnswers[i])) {
                                obtainedMarks++;
                            }
                        }

                        double percentage =
                            (obtainedMarks * 100.0) / totalMarks;

                        String result =
                            percentage >= 40 ? "PASS" : "FAIL";

                        String studentName = "";

                        try (Connection con = getConnection()) {

                            String studentSql =
                                "SELECT id, name FROM students WHERE username = ?";

                            int studentId;

                            try (PreparedStatement ps =
                                     con.prepareStatement(studentSql)) {

                                ps.setString(1, username);

                                try (ResultSet rs = ps.executeQuery()) {

                                    if (!rs.next()) {
                                        response = "Student Not Found!";
                                        studentId = -1;
                                    } else {
                                        studentId = rs.getInt("id");
                                        studentName = rs.getString("name");
                                    }
                                }
                            }

                            if (studentId != -1) {

                                String insertSql =
                                    "INSERT INTO results " +
                                    "(student_id, student_name, total_marks, " +
                                    "obtained_marks, percentage, result) " +
                                    "VALUES (?, ?, ?, ?, ?, ?)";

                                try (PreparedStatement insertPS =
                                         con.prepareStatement(insertSql)) {

                                    insertPS.setInt(1, studentId);
                                    insertPS.setString(2, studentName);
                                    insertPS.setInt(3, totalMarks);
                                    insertPS.setInt(4, obtainedMarks);
                                    insertPS.setDouble(5, percentage);
                                    insertPS.setString(6, result);

                                    insertPS.executeUpdate();
                                }

                                response =
                                    "Exam Submitted Successfully!\n" +
                                    "Student Name: " + studentName + "\n" +
                                    "Total Marks: " + totalMarks + "\n" +
                                    "Obtained Marks: " + obtainedMarks + "\n" +
                                    "Percentage: " + percentage + "%\n" +
                                    "Result: " + result;
                            }
                        }

                    } else {

                        response = "Invalid Request!";
                    }

                } else {

                    response =
                        "Online Examination Backend Server is Running!";
                }

            } catch (SQLException e) {

                e.printStackTrace();

                if ("23000".equals(e.getSQLState())) {
                    response = "Username or Email already exists!";
                } else {
                    response = "Database Error!";
                }

            } catch (Exception e) {

                e.printStackTrace();
                response = "Server Error!";
            }

            byte[] output =
                response.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, output.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(output);
            }
        });

        server.start();

        System.out.println("Backend Server Started!");
        System.out.println("Server URL: http://localhost:" + port);
    }
}
