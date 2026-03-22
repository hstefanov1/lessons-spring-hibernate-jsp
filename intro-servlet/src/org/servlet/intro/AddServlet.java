package org.servlet.intro;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Integer k = 0;
		try {
			final Integer i = Integer.parseInt(req.getParameter("num1"));
			final Integer j = Integer.parseInt(req.getParameter("num2"));
			k = i + j;
		} catch (Exception e) {
		}

		req.setAttribute("result", k);

		// Redirect to new page
		RequestDispatcher ds = req.getRequestDispatcher("add.jsp");
		ds.include(req, res);
	}
}
