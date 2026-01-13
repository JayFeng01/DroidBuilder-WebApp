package jay.COMPONENTS;

import jay.ENUMS.*;
import java.util.TreeMap;

public abstract class DroidParts {
    private String partID;
    private PartType partType;
    private Part part;
    private Specification specs;
    private TreeMap<String, String> partData;
    
    public DroidParts(String partID, PartType partType, Part part) {
        this.partID = partID;
        this.partType = partType;
        this.part = part;
        this.partData = new TreeMap<>();
    }
    
    public String getPartID() {
        return partID;
    }
    
    public PartType getPartType() {
        return partType;
    }
    
    public Part getPart() {
        return part;
    }
    
    public Specification getSpecs() {
        return specs;
    }
    
    public void setSpecs(Specification specs) {
        this.specs = specs;
    }
    
    public TreeMap<String, String> getPartData() {
        return partData;
    }
}
