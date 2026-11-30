public class RPGCharacter {
    private double level;
    private final String name;
    private double hp;
    private double mana;
    private double baseRunSpeed;
    private Sword sword;
    private Shield shield;
    public RPGCharacter(double level,String name,double baseRunSpeed){
        this.level=(level<0)?0:level;
        this.name=name;
        this.hp=this.getMaxHp();
        this.mana=this.getMaxMana();
        this.baseRunSpeed=(baseRunSpeed<0)?0:baseRunSpeed;
    }
    public double getMaxHp(){return 100+10*this.level;}
    public double getMaxMana(){return 50+2*this.level;}
    public double getMaxRunSpeed(){return this.baseRunSpeed*(0.1+0.03*this.level);}
    public double getRunSpeed(){
        double speed=this.getMaxRunSpeed();
        if(sword!=null) speed-=sword.runSpeedDecrease(this.baseRunSpeed);
        if(shield!=null) speed-=shield.runSpeedDecrease(this.baseRunSpeed);
        return Math.max(speed,0);
    }
    public double receiverAttack(Sword attacker){
        if (attacker == null || !this.isAlive()) return 0;
        double damage=attacker.getDamage();
        if(this.shield!=null) damage-=this.shield.getDefense();
        damage=Math.max(0,damage);
        hp=Math.max(0,this.hp-damage);
        return damage;
    }
    public double attack(RPGCharacter target){
        if(target==null){
            IO.println("Target is null.");
            return 0;
        }
        if(target==this){
            IO.println("Cannot attack yourself");
            return 0;
        }
        if (!target.isAlive()) {
            System.out.println(target.getName() + " is already dead.");
            return 0;
        }
        if(!this.isAlive()){
            IO.println(this.name+" is already dead.");
            return 0;
        }
        if(this.sword==null){
            IO.println("No sword cannot attack.");
            return 0;
        }

        return target.receiverAttack(this.sword);
    }
    public void equipShield(Shield shield){
        if(this.isAlive()) this.shield=shield;
    }
    public void equipSword(Sword sword){
        if(this.isAlive()) this.sword=sword;
    }
    public void unequipShield(){
        if(this.isAlive()) this.shield=null;
    }
    public void unequipSword(){
        if(this.isAlive()) this.sword=null;
    }
    public String getName() {return name;}
    public double getLevel() { return level; }
    public double getHp() { return hp; }
    public double getMana() { return mana; }
    public boolean isAlive() { return hp > 0; }
    public Sword getSword() { return sword; }
    public Shield getShield() { return shield; }

}
