package thanhtai.controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import thanhtai.dao.CategoryDao;
import thanhtai.dao.impl.CategoryDaoImpl;
import thanhtai.entity.Category;
import thanhtai.entity.User;

@WebServlet(urlPatterns = { "/admin/category/add", "/admin/category/save", "/admin/category/edit",
		"/admin/category/update", "/admin/category/delete", "/manager/category/add", "/manager/category/save",
		"/manager/category/edit", "/manager/category/update", "/manager/category/delete" })
public class CategoryController extends HttpServlet {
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

		String uri = req.getRequestURI();

		// ADD
		if (uri.contains("/category/add")) {
			req.getRequestDispatcher("/views/category/add.jsp").forward(req, resp);
			return;
		}

		// EDIT
		if (uri.contains("/category/edit")) {
			int id = Integer.parseInt(req.getParameter("id"));
			Category c = categoryDao.findById(id);

			if (c == null) {
				resp.sendRedirect(req.getContextPath() + "/" + roleHome(user));
				return;
			}

			// Manager chỉ sửa category của mình
			if (user.getRoleid() == 2 && c.getUser().getId() != user.getId()) {
				resp.sendRedirect(req.getContextPath() + "/" + roleHome(user));
				return;
			}

			req.setAttribute("category", c);
			req.getRequestDispatcher("/views/category/edit.jsp").forward(req, resp);
			return;
		}

		// DELETE
		if (uri.contains("/category/delete")) {
			int id = Integer.parseInt(req.getParameter("id"));
			Category c = categoryDao.findById(id);

			if (c != null) {
				if (user.getRoleid() == 2) { // Manager chỉ xóa của mình
					if (c.getUser().getId() == user.getId()) {
						categoryDao.delete(id);
					}
				} else {
					categoryDao.delete(id); // Admin xóa tất cả
				}
			}
			resp.sendRedirect(req.getContextPath() + "/" + roleHome(user));
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		User user = (User) session.getAttribute("user");

		String uri = req.getRequestURI();

		// SAVE
		if (uri.contains("/category/save")) {
			String name = req.getParameter("name");
			String description = req.getParameter("description");
			String image = req.getParameter("image");

			Category c = new Category();
			c.setCategoryname(name);
			c.setDescription(description);
			c.setImage(image);
			c.setUser(user);

			categoryDao.insert(c);
			resp.sendRedirect(req.getContextPath() + "/" + roleHome(user));
		}

		// UPDATE
		if (uri.contains("/category/update")) {
			int id = Integer.parseInt(req.getParameter("id"));
			Category c = categoryDao.findById(id);

			if (c != null) {
				if (user.getRoleid() == 2 && c.getUser().getId() != user.getId()) {
					resp.sendRedirect(req.getContextPath() + "/" + roleHome(user));
					return;
				}

				c.setCategoryname(req.getParameter("name"));
				c.setDescription(req.getParameter("description"));
				c.setImage(req.getParameter("image"));

				categoryDao.update(c);
			}
			resp.sendRedirect(req.getContextPath() + "/" + roleHome(user));
		}
	}

	private String roleHome(User user) {
		if (user.getRoleid() == 1)
			return "user/home";
		if (user.getRoleid() == 2)
			return "manager/home";
		return "admin/home";
	}
}
