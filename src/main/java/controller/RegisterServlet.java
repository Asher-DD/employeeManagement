package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.User;
import reporsitory.UserDAO;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  request.getRequestDispatcher("/user/register.jsp")
          .forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = new User();

        user.setEmail(email);
        user.setPassword(password);
        user.setRole("USER");

        try {

            if (UserDAO.checkEmail(email)) {

                request.setAttribute("errorMessage",
                        "Email already exists!");

                request.getRequestDispatcher("/user/register.jsp")
                        .forward(request, response);

                return;
            }

            UserDAO.addUser(user);

            response.sendRedirect(
                    request.getContextPath() + "/LoginServlet");

        } catch (SQLException e) {

            e.printStackTrace();

            request.setAttribute("errorMessage",
                    "Register Failed!");

            request.getRequestDispatcher("/user/register.jsp")
                    .forward(request, response);
        } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
	}


