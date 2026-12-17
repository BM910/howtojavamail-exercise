package controller;

import java.io.*;
import jakarta.mail.MessagingException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import business.User;
import data.UserDB;
import util.*;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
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

                    // send email to user
                    String to = email;
                    String from = "email_list@example.com";
                    String subject = "Welcome to our email list";
                    String body = "Dear " + firstName + ",\n\n"
                       + "Thanks for joining our email list. "
                       + "We'll make sure to send "
                       + "you announcements about new products "
                       + "and promotions.\n"
                       + "Have a great day and thanks again!\n\n"
                       + "Kelly Slivkoff\n"
                       + "Mike Murach & Associates";
                    boolean isBodyHTML = false;
                    try {
                        MailUtilGmail.sendMail(to, from, subject, body, isBodyHTML);
                    } catch (MessagingException e) {
                        this.log("Unable to send email to " + to, e);
                        request.setAttribute("errorMessage",
                                "You have been added to the list, "
                                + "but we could not send the welcome email.");
                    }
                    }
                } catch (RuntimeException e) {
                    this.log("Database error", e);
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