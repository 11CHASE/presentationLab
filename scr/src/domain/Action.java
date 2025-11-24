package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: ActionContext
 * Description: provides information to the handlers to carry out their responsibilities
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/17/25
 * -----------------------------------------------------------------------------
 */
public class Action {
    public AbstractCharacter attacker;
    public AbstractCharacter defender;
    public int baseDamage;
    public int finalDamage;
    public boolean cancelled = false;
    public final int fireDamage = 4;

    public Action(AbstractCharacter attacker,
                       AbstractCharacter defender){
        this.attacker = attacker;
        this.defender = defender;
    }

    public Action(AbstractCharacter attacker){
        this.attacker = attacker;
    }

    public void setDefender(AbstractCharacter defender){
        this.defender = defender;
    }

    public AbstractCharacter getAttacker() {
        return attacker;
    }

    public AbstractCharacter getDefender() {
        return defender;
    }

    public void setBaseDamage(int damage) {
        this.baseDamage = damage;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel(){cancelled = true;}

    public int getFinalDamage() {
        return finalDamage;
    }


}
