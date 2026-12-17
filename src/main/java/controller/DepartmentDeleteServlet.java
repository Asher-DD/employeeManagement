
package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import reporsitory.DepartmentDAO;

@WebServlet("/DepartmentDeleteServlet")
public class DepartmentDeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            boolean result = DepartmentDAO.deleteDepartment(id);

            if (result) {
                System.out.println("Department Delete Successful");
            } else {
                System.out.println("Department ID Not Found!");
            }

            response.sendRedirect(
                request.getContextPath() + "/DepartmentListServlet");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new ServletException(e.getMessage());

        } catch (NumberFormatException e) {
            throw new ServletException("Invalid Department ID");
        }
    }
}
