package com.ayush.servlets.session;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/targetServlet")
public class TargetServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        Cookie[] cookies = req.getCookies();
        if(cookies != null) {
            for(int i=0; i< cookies.length; ++i) {
                System.out.println(cookies[i].getName()+" "+cookies[i].getValue());
            }
        }
        HttpSession session = req.getSession();
        String userName = (String) session.getAttribute("user");
        PrintWriter out = res.getWriter();
        res.setContentType("text/html");
        out.println("<h1>UserName is: "+userName+"</h1>");
    }
}
