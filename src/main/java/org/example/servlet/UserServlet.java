package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.io.IOException;

//in servelts we have class endpoints not methods based endpoints
@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (id == null || name = null || email == null || mobile == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("Details Invalid");
        }

        User user = new User(id, name, email, mobile);
        User createdUser = userService.createUser(user);
        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\" : \"Added Success\"}");

    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    {

    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response)
    {

    }

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response)
    {

    }

}
