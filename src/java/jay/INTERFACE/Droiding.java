package jay.INTERFACE;

import jay.DBSPT.DBConnection;
import jay.DROIDS.*;
import jay.ENUMS.*;
import jay.COMPONENTS.*;
import java.util.*;
import java.sql.*;

public interface Droiding {
    static String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static String lower = "abcdefghijklmnopqrstuvwxyz";
    static String even = "2468";
    static String odd = "13579";
    static Random R = new Random();
    
    default String generateDroidID(DroidType dt) {
        StringBuilder id = new StringBuilder();
        
        switch(dt) {
            case BATTLE:
                id.append("BTL-");
                id.append(upper.charAt(R.nextInt(upper.length())));
                id.append(upper.charAt(R.nextInt(upper.length())));
                id.append("-");
                id.append(even.charAt(R.nextInt(even.length())));
                id.append(even.charAt(R.nextInt(even.length())));
                break;
            case PROTOCOL:
                id.append("PTCL-");
                id.append(lower.charAt(R.nextInt(lower.length())));
                id.append(lower.charAt(R.nextInt(lower.length())));
                id.append("-");
                id.append(odd.charAt(R.nextInt(odd.length())));
                id.append(odd.charAt(R.nextInt(odd.length())));
                break;
            case SECURITY:
                id.append("SEC-");
                id.append(upper.charAt(R.nextInt(upper.length())));
                id.append(lower.charAt(R.nextInt(lower.length())));
                id.append("-");
                id.append(even.charAt(R.nextInt(even.length())));
                id.append(odd.charAt(R.nextInt(odd.length())));
                break;
        }
        
        return id.toString();
    }
    
    default void storeDroid(ImperialDroid d) {
        try {
            Connection conn = DBConnection.getConnection();
            
          
            String registrySQL = "INSERT INTO droidRegistry (DroidID, DroidType) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(registrySQL);
            pstmt.setString(1, d.getDroidID());
            pstmt.setString(2, d.getDroidType().toString());
            pstmt.executeUpdate();
            
          
            ArrayList<Stack<String>> allStacks = buildAllDroidStacks(d);
            

            for (Stack<String> stack : allStacks) {
                if (!stack.isEmpty()) {
                    String tableName = determineTableName(stack);
                    insertPartStack(conn, tableName, stack);
                }
            }
            
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    default String determineTableName(Stack<String> stack) {
        String partType = stack.get(1); 
        if (partType.contains("HEAD")) return "partHeads";
        if (partType.contains("TORSO")) return "partTorsos";
        if (partType.contains("LEFT-ARM") || partType.contains("LEFT_ARM")) return "partLeftArms";
        if (partType.contains("RIGHT-ARM") || partType.contains("RIGHT_ARM")) return "partRightArms";
        if (partType.contains("LEFT-LEG") || partType.contains("LEFT_LEG")) return "partLeftLegs";
        if (partType.contains("RIGHT-LEG") || partType.contains("RIGHT_LEG")) return "partRightLegs";
        return "";
    }
    
    default void insertPartStack(Connection conn, String tableName, Stack<String> stack) throws SQLException {
        String sql = "";
        
        if (tableName.equals("partHeads")) {
            sql = "INSERT INTO partHeads (DroidID, HeadID, HeadLength, HeadWidth, HeadWeight, HeadCost) VALUES (?, ?, ?, ?, ?, ?)";
        } else if (tableName.equals("partTorsos")) {
            sql = "INSERT INTO partTorsos (DroidID, TorsoID, TorsoLength, TorsoWidth, TorsoWeight, TorsoCost) VALUES (?, ?, ?, ?, ?, ?)";
        } else if (tableName.equals("partLeftArms")) {
            sql = "INSERT INTO partLeftArms (DroidID, LArmID, LArmLength, LArmWidth, LArmWeight, LArmCost) VALUES (?, ?, ?, ?, ?, ?)";
        } else if (tableName.equals("partRightArms")) {
            sql = "INSERT INTO partRightArms (DroidID, RArmID, RArmLength, RArmWidth, RArmWeight, RArmCost) VALUES (?, ?, ?, ?, ?, ?)";
        } else if (tableName.equals("partLeftLegs")) {
            sql = "INSERT INTO partLeftLegs (DroidID, LLegID, LLegLength, LLegWidth, LLegWeight, LLegCost) VALUES (?, ?, ?, ?, ?, ?)";
        } else if (tableName.equals("partRightLegs")) {
            sql = "INSERT INTO partRightLegs (DroidID, RLegID, RLegLength, RLegWidth, RLegWeight, RLegCost) VALUES (?, ?, ?, ?, ?, ?)";
        }
        
        if (!sql.isEmpty()) {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, stack.get(0)); 
            pstmt.setString(2, stack.get(1)); 
            pstmt.setDouble(3, Double.parseDouble(stack.get(2))); 
            pstmt.setDouble(4, Double.parseDouble(stack.get(3))); 
            pstmt.setDouble(5, Double.parseDouble(stack.get(4))); 
            pstmt.setDouble(6, Double.parseDouble(stack.get(5)));
            pstmt.executeUpdate();
        }
    }
    
    default String showDroidIDs(String droidType) {
        StringBuilder html = new StringBuilder();
        html.append("<h2>The Database Contains These ").append(droidType).append(" Droids</h2>");
        
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT DroidID FROM droidRegistry WHERE DroidType = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, droidType.toUpperCase());
            ResultSet rs = pstmt.executeQuery();
            
            html.append("<ul>");
            while (rs.next()) {
                html.append("<li>").append(rs.getString("DroidID")).append("</li>");
            }
            html.append("</ul>");
            
            rs.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return html.toString();
    }
    
    default String retrieveDroid(String id) {
        StringBuilder html = new StringBuilder();
        
        try {
            Connection conn = DBConnection.getConnection();
            
           
            String typeSQL = "SELECT DroidType FROM droidRegistry WHERE DroidID = ?";
            PreparedStatement pstmt = conn.prepareStatement(typeSQL);
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String droidType = rs.getString("DroidType");
                html.append("<h2>Droid: Droid ID: ").append(id).append("</h2>");
                html.append("<h3>Droid Type: ").append(droidType).append("</h3>");
                html.append("<table border='1'>");
                html.append("<tr><th>Part</th><th>Part Data</th></tr>");
                
              
                retrievePartData(conn, id, "partHeads", "Head", html);
                retrievePartData(conn, id, "partTorsos", "Torso", html);
                retrievePartData(conn, id, "partLeftArms", "Left Arm", html);
                retrievePartData(conn, id, "partRightArms", "Right Arm", html);
                retrievePartData(conn, id, "partLeftLegs", "Left Leg", html);
                retrievePartData(conn, id, "partRightLegs", "Right Leg", html);
                
                html.append("</table>");
            }
            
            rs.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return html.toString();
    }
    
    default void retrievePartData(Connection conn, String droidID, String tableName, String partName, StringBuilder html) throws SQLException {
        String sql = "SELECT * FROM " + tableName + " WHERE DroidID = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, droidID);
        ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            
            StringBuilder partData = new StringBuilder();
            for (int i = 2; i <= columnCount; i++) {
                partData.append(rsmd.getColumnName(i)).append(": ");
                partData.append(rs.getString(i)).append("<br/>");
            }
            
            html.append("<tr><td>").append(partName).append("</td>");
            html.append("<td>").append(partData.toString()).append("</td></tr>");
        }
        
        rs.close();
    }
    
    default ArrayList<Stack<String>> buildAllDroidStacks(ImperialDroid dr) {
        ArrayList<Stack<String>> allStacks = new ArrayList<>();
        allStacks.add(buildDroidHeadStack(dr));
        allStacks.add(buildDroidTorsoStack(dr));
        allStacks.add(buildDroidLeftArmStack(dr));
        allStacks.add(buildDroidRightArmStack(dr));
        allStacks.add(buildDroidLeftLegStack(dr));
        allStacks.add(buildDroidRightLegStack(dr));
        return allStacks;
    }
    
    default Stack<String> buildDroidHeadStack(ImperialDroid dr) {
        Stack<String> stack = new Stack<>();
        DroidParts head = dr.getParts().get("HEAD");
        if (head != null) {
            stack.push(dr.getDroidID());
            stack.push(head.getPartID());
            Specification specs = head.getSpecs();
            stack.push(String.valueOf(specs.getLength()));
            stack.push(String.valueOf(specs.getWidth()));
            stack.push(String.valueOf(specs.getWeight()));
            stack.push(String.valueOf(specs.getCost()));
        }
        return stack;
    }
    
    default Stack<String> buildDroidTorsoStack(ImperialDroid dr) {
        Stack<String> stack = new Stack<>();
        DroidParts torso = dr.getParts().get("TORSO");
        if (torso != null) {
            stack.push(dr.getDroidID());
            stack.push(torso.getPartID());
            Specification specs = torso.getSpecs();
            stack.push(String.valueOf(specs.getLength()));
            stack.push(String.valueOf(specs.getWidth()));
            stack.push(String.valueOf(specs.getWeight()));
            stack.push(String.valueOf(specs.getCost()));
        }
        return stack;
    }
    
    default Stack<String> buildDroidLeftArmStack(ImperialDroid dr) {
        Stack<String> stack = new Stack<>();
        DroidParts leftArm = dr.getParts().get("LEFT_ARM");
        if (leftArm != null) {
            stack.push(dr.getDroidID());
            stack.push(leftArm.getPartID());
            Specification specs = leftArm.getSpecs();
            stack.push(String.valueOf(specs.getLength()));
            stack.push(String.valueOf(specs.getWidth()));
            stack.push(String.valueOf(specs.getWeight()));
            stack.push(String.valueOf(specs.getCost()));
        }
        return stack;
    }
    
    default Stack<String> buildDroidRightArmStack(ImperialDroid dr) {
        Stack<String> stack = new Stack<>();
        DroidParts rightArm = dr.getParts().get("RIGHT_ARM");
        if (rightArm != null) {
            stack.push(dr.getDroidID());
            stack.push(rightArm.getPartID());
            Specification specs = rightArm.getSpecs();
            stack.push(String.valueOf(specs.getLength()));
            stack.push(String.valueOf(specs.getWidth()));
            stack.push(String.valueOf(specs.getWeight()));
            stack.push(String.valueOf(specs.getCost()));
        }
        return stack;
    }
    
    default Stack<String> buildDroidLeftLegStack(ImperialDroid dr) {
        Stack<String> stack = new Stack<>();
        DroidParts leftLeg = dr.getParts().get("LEFT_LEG");
        if (leftLeg != null) {
            stack.push(dr.getDroidID());
            stack.push(leftLeg.getPartID());
            Specification specs = leftLeg.getSpecs();
            stack.push(String.valueOf(specs.getLength()));
            stack.push(String.valueOf(specs.getWidth()));
            stack.push(String.valueOf(specs.getWeight()));
            stack.push(String.valueOf(specs.getCost()));
        }
        return stack;
    }
    
    default Stack<String> buildDroidRightLegStack(ImperialDroid dr) {
        Stack<String> stack = new Stack<>();
        DroidParts rightLeg = dr.getParts().get("RIGHT_LEG");
        if (rightLeg != null) {
            stack.push(dr.getDroidID());
            stack.push(rightLeg.getPartID());
            Specification specs = rightLeg.getSpecs();
            stack.push(String.valueOf(specs.getLength()));
            stack.push(String.valueOf(specs.getWidth()));
            stack.push(String.valueOf(specs.getWeight()));
            stack.push(String.valueOf(specs.getCost()));
        }
        return stack;
    }
}
