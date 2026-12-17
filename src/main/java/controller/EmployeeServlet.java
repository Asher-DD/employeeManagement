package controller;
import java.util.ArrayList;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import model.Employee;
import reporsitory.DepartmentDAO;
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

			List<Department>departments;
			try {
				departments =DepartmentDAO.getDepartment();
				System.out.println("Department count: "+departments.size());
				
				for(Department dept:departments) {
					System.out.println(dept.getId()+" - "+dept.getName());
				}
				request.setAttribute("departments", departments);
				
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
				request.setAttribute("departments", new ArrayList<Department>());
				// TODO: handle exception
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				request.setAttribute("departments", new ArrayList<Department>());
			}
			
			request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String dob=request.getParameter("dob");
		String position=request.getParameter("position");
		String department=request.getParameter("department");
		String department_idValue = request.getParameter("department_id");
		
		try {
			
			int department_id=Integer.parseInt(department_idValue);
			
			List<Department> departments= DepartmentDAO.getDepartment();
			
			String departmentName= null;
			
			for(Department dept : departments) {
				
				if(dept.getId()== department_id) {
					departmentName=dept.getName();
					break;
				}
			}
			
			if(departmentName == null) {
				request.setAttribute("error", "plz select a valid department");
				request.setAttribute("departments", departments);
				request.getRequestDispatcher("/addEmployee.jsp").forward(request, response);
				return;
				
			}
			
			
			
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
            emp.setDepartment_id(department_id);
            emp.setDepartment(departmentName);
            

            // Insert Employee
            EmployeeDAO.addEmployee(emp);

            // Redirect to Employee List
            response.sendRedirect(
                    request.getContextPath() + "/lsitEmployee");
           
            
            request.setAttribute("departments", DepartmentDAO.getDepartment());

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
