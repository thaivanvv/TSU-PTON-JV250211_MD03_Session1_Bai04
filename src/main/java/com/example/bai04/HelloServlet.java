package com.example.bai04;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/changeToUSD")
public class HelloServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Float rate = Float.valueOf(request.getParameter("rate"));
        Float usd = Float.valueOf(request.getParameter("usd"));
        Float vnd = usd * rate;

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<h1> RATE: " + rate + "<h1>");
        out.println("<h1> USD: " + usd + " USD<h1>");
        out.println("<h1> VND: " + vnd + " VND<h1>");
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }

    public void destroy() {
    }
}