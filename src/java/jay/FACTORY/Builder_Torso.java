package jay.FACTORY;

import jay.COMPONENTS.*;
import jay.ENUMS.*;

public class Builder_Torso {
    private DroidParts torso;
    
    public Builder_Torso(String id, DroidType d) {
        String torsoID = id + "_TORSO";
        this.torso = new Torso(torsoID);
        
        
        Specification specs = getSpecsForType(d);
        this.torso.setSpecs(specs);
    }
    
    public DroidParts getTorso() {
        return torso;
    }
    
    private Specification getSpecsForType(DroidType d) {
        switch(d) {
            case BATTLE:
                return new Specification(3.25, 2.10, 320, 1225);
            case PROTOCOL:
                return new Specification(2.05, 2.95, 215, 1325);
            case SECURITY:
                return new Specification(3.15, 3.05, 298, 1125);
            default:
                return new Specification(2.0, 2.0, 200, 1000);
        }
    }
}
