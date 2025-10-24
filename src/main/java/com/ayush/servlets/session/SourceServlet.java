package com.ayush.servlets.session;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/sourceServlet")
public class SourceServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        Cookie[] cookies = req.getCookies();
        if(cookies != null) {
            for(int i=0; i< cookies.length; ++i) {
                System.out.println(cookies[i].getName()+" "+cookies[i].getValue());
            }
        }
        res.addCookie(new Cookie("customCookie", "12345"));
        String userName = req.getParameter("userName");
        HttpSession session = req.getSession();
        session.setAttribute("user", userName);
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<a href='targetServlet'>Click here to get the User Name</a>");
    }
}
