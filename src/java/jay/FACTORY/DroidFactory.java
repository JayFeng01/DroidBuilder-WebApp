package jay.FACTORY;

import jay.DROIDS.*;
import jay.ENUMS.*;
import jay.INTERFACE.*;

public class DroidFactory implements Droiding {
    private String factoryID;
    
    public DroidFactory() {
        this.factoryID = "FACTORY-001";
    }
    
    public Battle buildBattleDroid() {
        String droidID = generateDroidID(DroidType.BATTLE);
        Battle battle = new Battle(droidID);
        
        
        Builder_Head head = new Builder_Head(droidID, DroidType.BATTLE);
        Builder_Torso torso = new Builder_Torso(droidID, DroidType.BATTLE);
        Builder_Arm leftArm = new Builder_Arm(droidID, DroidType.BATTLE, Side.LEFT);
        Builder_Arm rightArm = new Builder_Arm(droidID, DroidType.BATTLE, Side.RIGHT);
        Builder_Leg leftLeg = new Builder_Leg(droidID, DroidType.BATTLE, Side.LEFT);
        Builder_Leg rightLeg = new Builder_Leg(droidID, DroidType.BATTLE, Side.RIGHT);
        
        
        battle.addPart("HEAD", head.getHead());
        battle.addPart("TORSO", torso.getTorso());
        battle.addPart("LEFT_ARM", leftArm.getArm());
        battle.addPart("RIGHT_ARM", rightArm.getArm());
        battle.addPart("LEFT_LEG", leftLeg.getLeg());
        battle.addPart("RIGHT_LEG", rightLeg.getLeg());
        
        return battle;
    }
    
    public Protocol buildProtocolDroid() {
        String droidID = generateDroidID(DroidType.PROTOCOL);
        Protocol protocol = new Protocol(droidID);
        
 
        Builder_Head head = new Builder_Head(droidID, DroidType.PROTOCOL);
        Builder_Torso torso = new Builder_Torso(droidID, DroidType.PROTOCOL);
        Builder_Arm leftArm = new Builder_Arm(droidID, DroidType.PROTOCOL, Side.LEFT);
        Builder_Arm rightArm = new Builder_Arm(droidID, DroidType.PROTOCOL, Side.RIGHT);
        Builder_Leg leftLeg = new Builder_Leg(droidID, DroidType.PROTOCOL, Side.LEFT);
        Builder_Leg rightLeg = new Builder_Leg(droidID, DroidType.PROTOCOL, Side.RIGHT);
        
        
        protocol.addPart("HEAD", head.getHead());
        protocol.addPart("TORSO", torso.getTorso());
        protocol.addPart("LEFT_ARM", leftArm.getArm());
        protocol.addPart("RIGHT_ARM", rightArm.getArm());
        protocol.addPart("LEFT_LEG", leftLeg.getLeg());
        protocol.addPart("RIGHT_LEG", rightLeg.getLeg());
        
        return protocol;
    }
    
    public Security buildSecurityDroid() {
        String droidID = generateDroidID(DroidType.SECURITY);
        Security security = new Security(droidID);
        
     
        Builder_Head head = new Builder_Head(droidID, DroidType.SECURITY);
        Builder_Torso torso = new Builder_Torso(droidID, DroidType.SECURITY);
        Builder_Arm leftArm = new Builder_Arm(droidID, DroidType.SECURITY, Side.LEFT);
        Builder_Arm rightArm = new Builder_Arm(droidID, DroidType.SECURITY, Side.RIGHT);
        Builder_Leg leftLeg = new Builder_Leg(droidID, DroidType.SECURITY, Side.LEFT);
        Builder_Leg rightLeg = new Builder_Leg(droidID, DroidType.SECURITY, Side.RIGHT);
        
    
        security.addPart("HEAD", head.getHead());
        security.addPart("TORSO", torso.getTorso());
        security.addPart("LEFT_ARM", leftArm.getArm());
        security.addPart("RIGHT_ARM", rightArm.getArm());
        security.addPart("LEFT_LEG", leftLeg.getLeg());
        security.addPart("RIGHT_LEG", rightLeg.getLeg());
        
        return security;
    }
}
