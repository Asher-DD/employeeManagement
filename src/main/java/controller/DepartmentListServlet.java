package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import reporsitory.DepartmentDAO;

/**
 * Servlet implementation class DepartmentListServlet
 */
@WebServlet("/DepartmentListServlet")
public class DepartmentListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DepartmentListServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 try {
	            List<Department> list = DepartmentDAO.getDepartment();

	            request.setAttribute("deptList", list);

	            request.getRequestDispatcher("/department/departmentList.jsp")
	                   .forward(request, response);

	        } catch (ClassNotFoundException | SQLException e) {
	            ((Throwable) e).printStackTrace();
	            throw new ServletException(((Throwable) e).getMessage());
	        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
