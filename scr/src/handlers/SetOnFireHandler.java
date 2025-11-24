package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: SetOnFireHandler
 * Description: handles setting character on fire
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/20/2025
 * -----------------------------------------------------------------------------
 */
public class SetOnFireHandler extends Handler{
    @Override
    protected void process(Action action) {
        action.defender.setOnFire(true);
    }
}
