package jay.SERVLETS;

import jay.FACTORY.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;


public class DisplayDroid extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
    System.out.println("========================================");
    System.out.println("DisplayDroid servlet called!");
    System.out.println("Droid Type: " + request.getParameter("droidType"));
    System.out.println("========================================");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String droidType = request.getParameter("droidType");
        DroidFactory factory = new DroidFactory();
        
      
        String droidList = factory.showDroidIDs(droidType);
        
       
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Display Droids</title>");
        out.println("<link rel='stylesheet' type='text/css' href='buildstyle.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println(droidList);
        out.println("<br/>");
        out.println("<button onclick=\"location.href='index.html'\">Go to Home Page</button>");
        out.println("<button onclick=\"location.href='builder.html'\">Go to Droid Builder</button>");
        out.println("<button onclick=\"location.href='database.html'\">Go to Droid Database</button>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }
}
