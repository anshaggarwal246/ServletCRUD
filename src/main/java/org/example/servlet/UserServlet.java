package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.io.IOException;
import java.util.List;

//run it by adding up some war file name in url ->
//cuz we can deploy multiple applications
//and all of them can have multiple endpoints

//localhost:8080/ServletCRUD-app/users?id=1&name=ansh&email=aa&mobile=2312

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

        if (id == null || name == null || email == null || mobile == null) {
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("Details Invalid");
            return;
        }

        User user = new User(id, name, email, mobile);
        User createdUser = userService.createUser(user);
        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\" : \"Added Success\"}");

    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idPara = request.getParameter("id");

        //return all users
        if (idPara == null) {
            List<User> users = userService.getAllUsers();

            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(usersToJson(users));
            return;
        }

        Integer id = Integer.parseInt(idPara);
        User user = userService.getUserById(id);

        if (user == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");

        response.getWriter().write("{" + "\"id\": " + user.getId() + "," + "\"name\": \"" + user.getName() + "\"," + "\"email\": \"" + user.getEmail() + "\"," + "\"mobile\": \"" + user.getMobile() + "\"" + "}");

    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        User updatedDetails = new User(id, name, email, mobile);
        User toUpdate = userService.updateUser(id, updatedDetails);
        if (toUpdate == null) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\"message\":\"User Not Found\"}");
            return;
        }


        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write("{" + "\"id\": " + updatedDetails.getId() + "," + "\"name\": \"" + updatedDetails.getName() + "\"," + "\"email\": \"" + updatedDetails.getEmail() + "\"," + "\"mobile\": \"" + updatedDetails.getMobile() + "\"" + "}");

    }

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));

        boolean chkDeleted = userService.deleteUser(id);

        if (!chkDeleted) {
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\"message\":\"User Not Found\"}");
            return;
        }

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\":\"User Deleted Success\"}");
    }

    private String userToJson(User user) {
        return "{" + "\"id\": " + user.getId() + "," + "\"name\": \"" + user.getName() + "\"," + "\"email\": \"" + user.getEmail() + "\"," + "\"mobile\": \"" + user.getMobile() + "\"" + "}";
    }

    private String usersToJson(List<User> users) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");

        for (int i = 0; i < users.size(); i++) {
            stringBuilder.append(userToJson(users.get(i)));

            if (i != users.size() - 1) stringBuilder.append(",");
        }

        stringBuilder.append("]");

        return stringBuilder.toString();
    }

}
