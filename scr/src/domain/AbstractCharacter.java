package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: AbstractCharacter
 * Description: handles character actions such as taking damage and healing
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/30/25
 * -----------------------------------------------------------------------------
 */
public abstract class AbstractCharacter {
    protected int maxHealth = 100;
    protected int shield = 0;
    protected int health;
    protected int attackMultiplier = 1;
    protected int healAmount = 10;

    protected boolean Stunned = false;
    protected boolean dead = false;
    protected boolean onFire = false;

    public AbstractCharacter(){
        this.health = maxHealth;
    }

    public void heal(int amount){
        health+=amount;
    }

    public void takeDamage(int amount){
        health-=amount;
    }

    public int getHealth(){
        return health;
    }

    abstract Image getImage();

    public void setShield(int shield){
        this.shield=shield;
    }

    public int getShield() {return shield;}

    public int getAttackMultiplier() {
        return attackMultiplier;
    }

    public void setAttackMultiplier(int attackMultiplier) {
        this.attackMultiplier = attackMultiplier;
    }

    public void setStunned(boolean stunned){this.Stunned=stunned;}

    public boolean isStunned() {
        return Stunned;
    }

    public boolean isDead(){return dead;}

    public void setDead() {
        this.dead = true;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public int getMaxHealth(){
        return maxHealth;
    }

    public void setOnFire(boolean onFire){
        this.onFire = onFire;
    }

    public boolean isOnFire() {
        return onFire;
    }
}
