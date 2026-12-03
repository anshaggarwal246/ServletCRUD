package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/hello")
public class testServlet extends HttpServlet {

    public testServlet(){
        System.out.println("Constructor called");
    }

    @Override
    public void init(){
        System.out.println("init() called");
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setStatus(200);
        response.setContentType("text/plain");
        response.getWriter().write("hello");
    }

    @Override
    public void destroy(){
        System.out.println("Destroy Method Called");
    }


}
