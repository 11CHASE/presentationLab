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
    protected int health;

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
}
