package controller;

import data.SQLGatewayDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

public class SQLGatewayServlet extends HttpServlet {

    private final SQLGatewayDAO SQLGatewayDAO = new SQLGatewayDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        String url = null;

        if (action == null) {
            action = "check";
            url = "/sql.jsp";
        }

        if (action.equals("execute")) {
            String sqlStatement = request.getParameter("sqlStatement");
            String sqlResult = "";

            try {
                sqlResult = SQLGatewayDAO.executeSql(sqlStatement);
            } catch (SQLException e) {
                sqlResult = "<p>Error executing the SQL statement: <br>"
                        + e.getMessage() + "</p>";
            }

            HttpSession session = request.getSession();
            session.setAttribute("sqlResult", sqlResult);
            session.setAttribute("sqlStatement", sqlStatement);

            url = "/sql.jsp";
            getServletContext().getRequestDispatcher(url).forward(request, response);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }
}