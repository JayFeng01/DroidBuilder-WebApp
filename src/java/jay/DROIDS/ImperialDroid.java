package jay.DROIDS;

import jay.ENUMS.*;
import jay.COMPONENTS.*;
import java.util.TreeMap;

public abstract class ImperialDroid {
    private String droidID;
    private DroidType droidType;
    private TreeMap<String, DroidParts> parts;
    
    public ImperialDroid(String droidID, DroidType droidType) {
        this.droidID = droidID;
        this.droidType = droidType;
        this.parts = new TreeMap<>();
    }
    
    public String getDroidID() {
        return droidID;
    }
    
    public DroidType getDroidType() {
        return droidType;
    }
    
    public TreeMap<String, DroidParts> getParts() {
        return parts;
    }
    
    public void addPart(String key, DroidParts part) {
        parts.put(key, part);
    }
    
    public String showDroid() {
        StringBuilder html = new StringBuilder();
        html.append("<h2>Droid ID: ").append(droidID).append("</h2>");
        html.append("<h3>Droid Type: ").append(droidType).append("</h3>");
        return html.toString();
    }
    
    public String showPart(String p) {
        StringBuilder html = new StringBuilder();
        if (parts.containsKey(p)) {
            DroidParts part = parts.get(p);
            html.append("<h3>Part: ").append(p).append("</h3>");
            html.append("<p>Part ID: ").append(part.getPartID()).append("</p>");
            html.append("<p>Part Type: ").append(part.getPartType().getComponent()).append("</p>");
            html.append("<p>Assembly Sequence: ").append(part.getPartType().getAssemblySequence()).append("</p>");
            html.append("<p>Part: ").append(part.getPart()).append("</p>");
        }
        return html.toString();
    }
}
