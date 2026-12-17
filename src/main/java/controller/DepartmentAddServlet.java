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

/**
 * Servlet implementation class DepartmentAddServlet
 */
@WebServlet("/DepartmentAddServlet")
public class DepartmentAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DepartmentAddServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
        String description = request.getParameter("description");

        Department dept = new Department();

        dept.setName(name);
        dept.setDescription(description);

        try {
            boolean result = DepartmentDAO.addDepartment(dept);

            if (result) {
                response.sendRedirect(
                    request.getContextPath() + "/DepartmentListServlet");
            } else {
                response.sendRedirect(
                    request.getContextPath() + "/department/addDepartment.jsp");
            }

        } catch (ClassNotFoundException | SQLException e) {
            ((Throwable) e).printStackTrace();
            throw new ServletException(((Throwable) e).getMessage());
        }
	}

}
