public class Shield {
    private final double s;
    private double level;
    public Shield(double defense,double level){
        this.s=defense;
        this.level=level;
    }
    public void levelup(){
        level++;
    }
    public double getLevel(){return level;}
    public double runSpeedDecrease(double baseRunSpeed){return baseRunSpeed*(0.1+0.08*this.level);}
    public double getDefense(){return s*(1+0.05*this.level);}

}
