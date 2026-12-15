package controller;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import business.User;
import data.UserDB;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        String url = "/email.jsp";
        
        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }
       // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/email.jsp";    // the "join" page
        } 
        else if (action.equals("add")) {
            String message = "";

            String email = trim(request.getParameter("email"));
            String firstName = trim(request.getParameter("firstName"));
            String lastName = trim(request.getParameter("lastName"));

            User user = new User(email, firstName, lastName);

            if (email.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
                message = "All fields are required.";
                url = "/email.jsp";
            } else {
                try {
                    if (UserDB.emailExists(user.getEmail())) {
                        message = "This email address already exists.<br>" +
                                  "Please enter another email address.";
                        url = "/email.jsp";
                    } else {
                    UserDB.insert(user);
                    message = "";
                    url = "/thanks.jsp";
                    }
                } catch (RuntimeException e) {
                    message = "The database is unavailable. Please try again later.";
                    url = "/email.jsp";
                }
            }

            request.setAttribute("user", user);
            request.setAttribute("message", message);
        }
        
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }

    @Override 
    protected  void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
            doPost (request, response);
        }
}