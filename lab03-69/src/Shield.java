public class Shield {
    private final double def;
    private double level;
    public Shield(double defense,double level){
        this.def=(defense<0)?0:defense;
        this.level=(level<0)?0:level;
    }
    public Shield(Shield shield){
        this.def=shield.def;
        this.level=shield.level;
    }
    public void levelup(){
        level++;
    }
    public double getLevel(){return level;}
    public double runSpeedDecrease(double baseRunSpeed){return baseRunSpeed*(0.1+0.08*this.level);}
    public double getDefense(){return this.def*(1+0.05*this.level);}

}
