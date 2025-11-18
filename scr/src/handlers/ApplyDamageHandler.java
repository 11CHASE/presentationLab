package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: ApplyDamageResponsibility
 * Description: handles applying damage
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class ApplyDamageHandler extends Handler {
    @Override
    protected void process(Action action) {
        if (action.cancelled){return;}

        action.defender.takeDamage(action.finalDamage);
    }
}
