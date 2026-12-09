package controller;
import javax.servlet.ServletException;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import reporsitory.EmployeeDAO;

/**
 * Servlet implementation class DeleteServlet
 */
@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteServlet() {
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

            boolean result = EmployeeDAO.deleteEmployee(id);

            if (result) {

                System.out.println("Delete Successful!");

                response.sendRedirect(
                    request.getContextPath() + "/lsitEmployee");

            } else {

                System.out.println("Employee ID Not Found!");

                response.sendRedirect(
                    request.getContextPath() + "/lsitEmployee");
            }

        } catch (ClassNotFoundException | SQLException e) {

            ((Throwable) e).printStackTrace();

            throw new ServletException(((Throwable) e).getMessage());

        } catch (NumberFormatException e) {

            e.printStackTrace();

            throw new ServletException("Invalid Employee ID");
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
