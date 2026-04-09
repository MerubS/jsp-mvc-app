package io.github.merubs.jspmvcapp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/process")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Read form parameters
        String name = request.getParameter("name");
        String food = request.getParameter("food");
        String ageParam = request.getParameter("age");

        // Step 2: Convert age and classify
        int age = Integer.parseInt(ageParam);
        String category = (age < 18) ? "minor" : "adult";

        // Step 3: Build a message
        String message = name + " likes " + food + ".";

        // Step 4: Store as request attributes
        request.setAttribute("name", name);
        request.setAttribute("food", food);
        request.setAttribute("age", age);
        request.setAttribute("category", category);
        request.setAttribute("message", message);

        // Step 5: Forward to result.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("/result.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }
}