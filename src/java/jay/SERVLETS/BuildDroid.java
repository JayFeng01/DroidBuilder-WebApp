package jay.SERVLETS;  // or whatever your package is

import jay.DBSPT.DBConnection;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.*;
import java.sql.Connection;        // ADD THIS
import jay.DROIDS.ImperialDroid;
import jay.FACTORY.DroidFactory;

public class BuildDroid extends HttpServlet {

    
    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
    System.out.println("=== BuildDroid servlet called! ===");
    
    try {
        Connection conn = DBConnection.getConnection();
        System.out.println("=== Database connection SUCCESS! ===");
        conn.close();
    } catch (Exception e) {
        System.out.println("=== Database connection FAILED: " + e.getMessage() + " ===");
    }
    
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String droidType = request.getParameter("droidType");
        DroidFactory factory = new DroidFactory();
        ImperialDroid droid = null;
        
      
if (droidType.equals("Battle")) {
    droid = factory.buildBattleDroid();
} else if (droidType.equals("Protocol")) {
    droid = factory.buildProtocolDroid();
} else if (droidType.equals("Security")) {
    droid = factory.buildSecurityDroid();
}
       
        if (droid != null) {
            factory.storeDroid(droid);
         
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Droid Built</title>");
            out.println("<link rel='stylesheet' type='text/css' href='buildstyle.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h1>Droid Built</h1>");
            out.println("<h2>" + droid.getDroidID() + ": " + droid.getDroidType() + " DROID</h2>");
            out.println("<p>has been Built and Stored</p>");
            
            out.println("<table border='1'>");
            out.println("<tr><th>Droid</th><th>Part ID</th></tr>");
            
          
            out.println("<tr><td>Torso</td><td>" + droid.getParts().get("TORSO").getPartID() + "</td></tr>");
            out.println("<tr><td>Left Arm</td><td>" + droid.getParts().get("LEFT_ARM").getPartID() + "</td></tr>");
            out.println("<tr><td>Right Arm</td><td>" + droid.getParts().get("RIGHT_ARM").getPartID() + "</td></tr>");
            out.println("<tr><td>Left Leg</td><td>" + droid.getParts().get("LEFT_LEG").getPartID() + "</td></tr>");
            out.println("<tr><td>Right Leg</td><td>" + droid.getParts().get("RIGHT_LEG").getPartID() + "</td></tr>");
            out.println("</table>");
            
            out.println("<br/>");
            out.println("<button onclick=\"location.href='builder.html'\">Go to Droid Builder</button>");
            out.println("<button onclick=\"location.href='database.html'\">Go to Droid Database</button>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
        
        out.close();
    }
}
