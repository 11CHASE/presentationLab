package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: HealResponsibility
 * Description: handles healing the player
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class HealHandler extends Handler {
    @Override
    protected void process(Action action) {
        if (action.defender.getHealth() + action.attacker.getHealAmount()>=
                action.defender.getMaxHealth()) // if targets health will be over max health when healed
        {
            action.defender.heal(action.defender.getMaxHealth()
                    -action.defender.getHealth());// the character heals to max hp
        }
        else{
            action.defender.heal(action.attacker.getHealAmount());
        }
    }
}
