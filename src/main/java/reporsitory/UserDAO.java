package reporsitory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.User;

public class UserDAO {

    // REGISTER USER
    public static void addUser(User user) throws SQLException, ClassNotFoundException {

        String sql = "insert into employee.user (email, password, role) values (?, ?, ?)";

        try (Connection con = DBConnection.myConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getEmail());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());

            ps.executeUpdate();
        }
    }

    // CHECK EMAIL
    public static boolean checkEmail(String email) throws SQLException, ClassNotFoundException {

        String sql = "select * from employee.user where email = ?";

        try (Connection con = DBConnection.myConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // LOGIN USER
    public static User loginUser(String email, String password)
            throws SQLException, ClassNotFoundException {

        String sql = "select * from employee.user where email = ? and password = ?";

        try (Connection con = DBConnection.myConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    user.setRole(rs.getString("role"));

                    return user;
                }
            }
        }

        return null;
    }
}