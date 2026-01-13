package jay.FACTORY;

import jay.COMPONENTS.*;
import jay.ENUMS.*;

public class Builder_Arm {
    private DroidParts arm;
    
    public Builder_Arm(String id, DroidType d, Side s) {
        String armID = id + (s == Side.LEFT ? "_LEFT-ARM" : "_RIGHT-ARM");
        this.arm = (s == Side.LEFT) ? new LeftArm(armID) : new RightArm(armID);
        
       
        Specification specs = getSpecsForType(d);
        this.arm.setSpecs(specs);
    }
    
    public DroidParts getArm() {
        return arm;
    }
    
    private Specification getSpecsForType(DroidType d) {
        switch(d) {
            case BATTLE:
                return new Specification(3.75, 0.310, 80, 75);
            case PROTOCOL:
                return new Specification(1.05, 0.15, 55, 175);
            case SECURITY:
                return new Specification(3.15, 0.25, 68, 55);
            default:
                return new Specification(2.0, 0.2, 50, 50);
        }
    }
}
