package jay.ENUMS;

public enum PartType {
    HEAD("Head", 1),
    ARM("Arm", 2),
    TORSO("Torso", 3),
    LEG("Leg", 4);
    
    private String component;
    private int assemblySequence;
    
    private PartType(String component, int assemblySequence) {
        this.component = component;
        this.assemblySequence = assemblySequence;
    }
    
    public String getComponent() {
        return component;
    }
    
    public int getAssemblySequence() {
        return assemblySequence;
    }
}
