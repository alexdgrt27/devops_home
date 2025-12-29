package com.alex.auth;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req, HttpServletResponse res)
  throws ServletException, IOException {
  String u=req.getParameter("username");
  String p=req.getParameter("password");
  if("admin@alex.com".equals(u)&&"Alex@123".equals(p)){
   req.getSession().setAttribute("user",u);
   res.sendRedirect("dashboard.jsp");
  } else {
   req.setAttribute("error","Invalid login");
   req.getRequestDispatcher("login.jsp").forward(req,res);
  }
 }
}