
package reporsitory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Department;

public class DepartmentDAO {

    // Add Department
    public static boolean addDepartment(Department dept)
            throws ClassNotFoundException, SQLException {

        String sql = "insert into department(name, description) values(?, ?)";

        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dept.getName());
        ps.setString(2, dept.getDescription());

        int row = ps.executeUpdate();

        ps.close();
        con.close();

        if (row > 0) {
            System.out.println("Insert Department Successful");
            return true;
        } else {
            return false;
        }
    }

    // Show All Departments
    public static List<Department> getDepartment()
            throws ClassNotFoundException, SQLException {

        List<Department> list = new ArrayList<Department>();

        String sql = "select * from department";

        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Department dept = new Department();

            dept.setId(rs.getInt("id"));
            dept.setName(rs.getString("name"));
            dept.setDescription(rs.getString("description"));

            list.add(dept);
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }

    // Get Department By ID
    public static Department getByDeptId(int id)
            throws ClassNotFoundException, SQLException {

        Department dept = null;

        String sql = "select * from department where id=?";

        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            dept = new Department();

            dept.setId(rs.getInt("id"));
            dept.setName(rs.getString("name"));
            dept.setDescription(rs.getString("description"));
        }

        rs.close();
        ps.close();
        con.close();

        return dept;
    }

    // Update Department
    public static boolean updateDepartment(Department dept)
            throws ClassNotFoundException, SQLException {

        String sql = "update department set name=?, description=? where id=?";

        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dept.getName());
        ps.setString(2, dept.getDescription());
        ps.setInt(3, dept.getId());

        int row = ps.executeUpdate();

        ps.close();
        con.close();

        if (row > 0) {
            System.out.println("Update Department Successful");
            return true;
        } else {
            return false;
        }
    }

    // Delete Department
    public static boolean deleteDepartment(int id)
            throws ClassNotFoundException, SQLException {

        String sql = "delete from department where id=?";

        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int row = ps.executeUpdate();

        ps.close();
        con.close();

        if (row > 0) {
            System.out.println("Delete Department Successful");
            return true;
        } else {
            System.out.println("Department ID Not Found!");
            return false;
        }
    }
}
