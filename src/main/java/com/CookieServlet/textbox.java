package com.CookieServlet;

import java.io.IOException;
import java.io.PrintWriter;   // added
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/**
 * Servlet implementation class textbox
 */
@WebServlet("/textbox")
public class textbox extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public textbox() {
        super();
    }

	/**
	 * doGet (MAIN LOGIC HERE)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String userName = request.getParameter("userName");

		Cookie[] cookies = request.getCookies();
		String existingUser = null;
		int count = 0;

		// Read cookies
		if (cookies != null) {
			for (Cookie c : cookies) {
				if (c.getName().equals("user")) {
					existingUser = c.getValue();
				}
				if (c.getName().equals("count")) {
					count = Integer.parseInt(c.getValue());
				}
			}
		}

		// Create/update cookies
		if (userName != null && !userName.isEmpty()) {

			Cookie userCookie = new Cookie("user", userName);
			userCookie.setMaxAge(60); // expiry

			count = count + 1;
			Cookie countCookie = new Cookie("count", String.valueOf(count));
			countCookie.setMaxAge(60);

			response.addCookie(userCookie);
			response.addCookie(countCookie);

			existingUser = userName;
		}

		// Output
		out.println("<html><body>");

		if (existingUser != null) {
			out.println("<h2 style='color:blue;'>Welcome back, " + existingUser + "!</h2>");
			out.println("<h2 style='color:magenta;'>You have visited this page " + count + " times!</h2>");
		} else {
			out.println("<h2 style='color:red;'>Enter your name</h2>");
			out.println("<form action='textbox' method='get'>");
			out.println("Name: <input type='text' name='userName'>");
			out.println("<input type='submit' value='Submit'>");
			out.println("</form>");
		}

		// 🔥 Show all cookies (important for 8b)
		out.println("<h3>Cookies List:</h3>");
		if (cookies != null) {
			for (Cookie c : cookies) {
				out.println("<p>" + c.getName() + " = " + c.getValue() + "</p>");
			}
		} else {
			out.println("<p>No cookies found</p>");
		}

		// Logout button
		out.println("<br><form method='post' action='textbox'>");
		out.println("<input type='submit' value='Logout'>");
		out.println("</form>");

		out.println("</body></html>");
	}

	/**
	 * doPost (delete cookies → expiry demo)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		Cookie user = new Cookie("user", "");
		user.setMaxAge(0);

		Cookie count = new Cookie("count", "");
		count.setMaxAge(0);

		response.addCookie(user);
		response.addCookie(count);

		response.sendRedirect("textbox");
	}
}