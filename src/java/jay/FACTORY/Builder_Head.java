package jay.FACTORY;

import jay.COMPONENTS.*;
import jay.ENUMS.*;

public class Builder_Head {
    private DroidParts head;
    
    public Builder_Head(String id, DroidType d) {
        String headID = id + "_HEAD";
        this.head = new Head(headID);
        
       
        Specification specs = getSpecsForType(d);
        this.head.setSpecs(specs);
    }
    
    public DroidParts getHead() {
        return head;
    }
    
    private Specification getSpecsForType(DroidType d) {
        switch(d) {
            case BATTLE:
                return new Specification(1.25, 1.10, 20, 225);
            case PROTOCOL:
                return new Specification(1.05, 0.95, 15, 325);
            case SECURITY:
                return new Specification(1.15, 1.05, 18, 125);
            default:
                return new Specification(1.0, 1.0, 10, 100);
        }
    }
}
