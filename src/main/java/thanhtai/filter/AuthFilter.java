package thanhtai.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import thanhtai.entity.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;

		String uri = req.getRequestURI();
		HttpSession session = req.getSession(false);

		// Cho phép login, css, js
		if (uri.endsWith("login") || uri.endsWith("login.jsp") || uri.contains("/css/") || uri.contains("/js/")) {
			chain.doFilter(request, response);
			return;
		}

		User user = (session != null) ? (User) session.getAttribute("user") : null;
		if (user == null) {
			resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
			return;
		}

		// Kiểm tra role
		if (uri.startsWith(req.getContextPath() + "/user/") && user.getRoleid() != 1) {
			resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
			return;
		}

		if (uri.startsWith(req.getContextPath() + "/manager/") && user.getRoleid() != 2) {
			resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
			return;
		}

		if (uri.startsWith(req.getContextPath() + "/admin/") && user.getRoleid() != 3) {
			resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
			return;
		}

		chain.doFilter(request, response);
	}
}
