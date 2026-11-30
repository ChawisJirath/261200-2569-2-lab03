public class Sword {
    private final double d;
    private double level;
    public Sword(double damage,double level){
        this.d=(damage<0)?0:damage;
        this.level=(level<0)?0:level;
    }
    public Sword(Sword sword){
        this.d=sword.d;
        this.level=sword.level;
    }
    public void levelUp(){
        level++;
    }
    public double getLevel(){return level;}
    public double getDamage(){
        return this.d*(1+0.1*this.level);
    }
    public double runSpeedDecrease(double runBaseSpeed){
        return runBaseSpeed*(0.1+0.04*this.level);
    }
}
