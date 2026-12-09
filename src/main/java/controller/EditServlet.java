package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import reporsitory.EmployeeDAO;

/**
 * Servlet implementation class ActiveServlet
 */
@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		try {

		    int id = Integer.parseInt(request.getParameter("id"));

		    System.out.println("Employee ID: " + id);

		    EmployeeDAO repo = new EmployeeDAO();

		    Employee emp = repo.getByEmpId(id);

		    System.out.println("Employee Data: " + emp);

		    if (emp != null) {

		        request.setAttribute("emp", emp);

		        request.getRequestDispatcher("/Edit.jsp")
		               .forward(request, response);

		    } else {

		        response.sendRedirect(
		            request.getContextPath() + "/lsitEmployee");
		    }

		} catch (Exception e) {

		    e.printStackTrace();
		    throw new ServletException(e);
		}
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		int id= Integer.parseInt(request.getParameter("id"));
		
		String name= request.getParameter("name");
		String dob= request.getParameter("dob");
		String position= request.getParameter("position");
		String department= request.getParameter("department");
	
		Employee emp=new Employee();
		
		emp.setId(id);
		emp.setName(name);
		emp.setDob(dob);
		emp.setPosition(position);
		emp.setDepartment(department);
		
		EmployeeDAO repo=new EmployeeDAO();
		
		try {
			boolean result=repo.updateEmployee(emp);
			
			if(result) {
				response.sendRedirect(request.getContextPath()+"/lsitEmployee");
			}
			else {
				request.setAttribute("emp", emp);
				request.getRequestDispatcher("/Edit.jsp").forward(request, response);
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
