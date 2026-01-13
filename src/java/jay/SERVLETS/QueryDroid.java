package jay.SERVLETS;

import jay.FACTORY.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;


public class QueryDroid extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String droidID = request.getParameter("droidID");
        DroidFactory factory = new DroidFactory();
        
       
        String droidInfo = factory.retrieveDroid(droidID);
        
      
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Droid Details</title>");
        out.println("<link rel='stylesheet' type='text/css' href='buildstyle.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println(droidInfo);
        out.println("<br/>");
        out.println("<button onclick=\"location.href='index.html'\">Go to Home Page</button>");
        out.println("<button onclick=\"location.href='builder.html'\">Go to Droid Builder</button>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }
}
