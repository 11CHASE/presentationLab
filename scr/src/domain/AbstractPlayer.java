package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: AbstractPlayer
 * Description: abstract class for players
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public abstract class AbstractPlayer {
    protected int maxHealth = 100;
    protected int health;

    public AbstractPlayer(){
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
}
