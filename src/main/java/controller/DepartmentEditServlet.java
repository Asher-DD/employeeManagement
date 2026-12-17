
package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import reporsitory.DepartmentDAO;

@WebServlet("/DepartmentEditServlet")
public class DepartmentEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Open Edit Department Page
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Department dept = DepartmentDAO.getByDeptId(id);

            if (dept != null) {

                request.setAttribute("dept", dept);

                request.getRequestDispatcher(
                    "/department/editDepartment.jsp")
                    .forward(request, response);

            } else {

                response.sendRedirect(
                    request.getContextPath() + "/DepartmentListServlet");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new ServletException(e.getMessage());

        } catch (NumberFormatException e) {
            throw new ServletException("Invalid Department ID");
        }
    }

    // Update Department
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String idValue = request.getParameter("id");

            if (idValue == null || idValue.trim().isEmpty()) {
                throw new ServletException("Department ID is Empty!");
            }

            int id = Integer.parseInt(idValue);

            String name = request.getParameter("name");
            String description = request.getParameter("description");

            Department dept = new Department();

            dept.setId(id);
            dept.setName(name);
            dept.setDescription(description);

            boolean result = DepartmentDAO.updateDepartment(dept);

            if (result) {

                response.sendRedirect(
                    request.getContextPath() + "/DepartmentListServlet");

            } else {

                request.setAttribute("dept", dept);

                request.getRequestDispatcher(
                    "/department/editDepartment.jsp")
                    .forward(request, response);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new ServletException(e.getMessage());

        } catch (NumberFormatException e) {
            throw new ServletException("Invalid Department ID");
        }
    }
}
