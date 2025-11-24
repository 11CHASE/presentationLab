package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: ApplyBuffHandler
 * Description: handles applying buffs
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/20/25
 * -----------------------------------------------------------------------------
 */
public class ApplyBuffHandler extends Handler {
    @Override
    protected void process(Action action) {
        action.attacker.setAttackMultiplier(2);
    }
}
