package thanhtai.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import thanhtai.dao.*;
import thanhtai.dao.impl.UserDaoImpl;
import thanhtai.entity.User;
import thanhtai.services.*;
/**
 * Servlet implementation class LoginController
 */
@WebServlet(urlPatterns = {"/login"})
public class LoginController extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDao userDao = new UserDaoImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {
	    req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
	}


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User u = userDao.login(username, password);
        if (u != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", u);

            switch (u.getRoleid()) {
                case 1:
                    resp.sendRedirect(req.getContextPath() + "/user/home");
                    break;
                case 2:
                    resp.sendRedirect(req.getContextPath() + "/manager/home");
                    break;
                case 3:
                    resp.sendRedirect(req.getContextPath() + "/admin/home");
                    break;
            }
        } else {
            req.setAttribute("error", "Sai username hoặc password");
            req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
        }
    }
}

