package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: StunHandler
 * Description: handles stunning characters
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/18/25
 * -----------------------------------------------------------------------------
 */
public class StunHandler extends Handler{
    @Override
    protected void process(Action action) {
        action.defender.setStunned(true);
    }
}
