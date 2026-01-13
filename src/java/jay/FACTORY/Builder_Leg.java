package jay.FACTORY;

import jay.COMPONENTS.*;
import jay.ENUMS.*;

public class Builder_Leg {
    private DroidParts leg;
    
    public Builder_Leg(String id, DroidType d, Side s) {
        String legID = id + (s == Side.LEFT ? "_LEFT-LEG" : "_RIGHT-LEG");
        this.leg = (s == Side.LEFT) ? new LeftLeg(legID) : new RightLeg(legID);
        
      
        Specification specs = getSpecsForType(d);
        this.leg.setSpecs(specs);
    }
    
    public DroidParts getLeg() {
        return leg;
    }
    
    private Specification getSpecsForType(DroidType d) {
        switch(d) {
            case BATTLE:
                return new Specification(4.0, 1.31, 180, 175);
            case PROTOCOL:
                return new Specification(3.0, 1.15, 155, 275);
            case SECURITY:
                return new Specification(3.55, 1.25, 168, 155);
            default:
                return new Specification(3.0, 1.0, 150, 150);
        }
    }
}
