package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: BuffHandler
 * Description: handles adding buffs to the player which increases damage from attacks
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/17/25
 * -----------------------------------------------------------------------------
 */
public class BuffHandler extends Handler{
    @Override
    protected void process(Action action) {
        action.finalDamage = (action.baseDamage * action.attacker.getAttackMultiplier());
        action.attacker.setAttackMultiplier(1);
    }
}
