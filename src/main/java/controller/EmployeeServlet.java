package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import reporsitory.EmployeeDAO;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public EmployeeServlet() {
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
		
		String name=request.getParameter("name");
		String dob=request.getParameter("dob");
		String position=request.getParameter("position");
		String department=request.getParameter("department");
		
		try {
            // Check Date of Birth
            LocalDate birthDate = LocalDate.parse(dob);

            LocalDate minimumDate =
                    LocalDate.now().minusYears(18);

            // Check Age
            if (birthDate.isAfter(minimumDate)) {

                request.setAttribute("error",
                        "Employee must be at least 18 years old!");

                request.getRequestDispatcher("addEmployee.jsp")
                       .forward(request, response);
                return;
            }

            // Create Employee Object
            Employee emp = new Employee();

            emp.setName(name);
            emp.setDob(dob);
            emp.setPosition(position);
            emp.setDepartment(department);

            // Insert Employee
            EmployeeDAO.addEmployee(emp);

            // Redirect to Employee List
            response.sendRedirect(
                    request.getContextPath() + "/lsitEmployee");

        } catch (SQLException e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Database Error! Unable to add employee.");

            request.getRequestDispatcher("addEmployee.jsp")
                   .forward(request, response);

        } catch (Exception e) {

            request.setAttribute("error",
                    "Invalid Date of Birth!");

            request.getRequestDispatcher("addEmployee.jsp")
                   .forward(request, response);
        }
    }
}
