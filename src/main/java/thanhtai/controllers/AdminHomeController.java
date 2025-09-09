package thanhtai.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import thanhtai.dao.*;
import thanhtai.dao.impl.*;
import thanhtai.entity.*;

/**
 * Servlet implementation class AdminHomeController
 */
@WebServlet(urlPatterns = { "/admin/home" })
public class AdminHomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CategoryDao categoryDao = new CategoryDaoImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		User user = (User) session.getAttribute("user");
		if (user == null) {
			resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
			return;
		}

		// Admin xem tất cả
		List<Category> categories = categoryDao.findAll();
		req.setAttribute("listcate", categories);

		req.getRequestDispatcher("/views/admin/home.jsp").forward(req, resp);
	}
}