package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: DeathHandler
 * Description: handles the death of a character
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/17/25
 * -----------------------------------------------------------------------------
 */
public class DeathHandler extends Handler {
    @Override
    protected void process(Action action) {
        if (action.defender.getHealth() <= 0) {
            action.defender.setDead();
        }
    }
}
