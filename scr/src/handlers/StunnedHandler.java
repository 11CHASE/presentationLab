package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: StunHandler
 * Description: handles stunning a character, which prevents them from attacking this turn.
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/17/25
 * -----------------------------------------------------------------------------
 */
public class StunnedHandler extends Handler{
    @Override
    protected void process(Action action) {
        if (action.attacker.isStunned()) {
            action.cancelled = true;
            action.attacker.setStunned(false);
        }
    }
}
