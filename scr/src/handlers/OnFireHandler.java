package handlers;

import domain.Action;
import domain.GameManager;

/**
 * -----------------------------------------------------------------------------
 * Class Name: OnFireHandler
 * Description: handles dealing damage to the character if theyre on fire
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/20/25
 * -----------------------------------------------------------------------------
 */
public class OnFireHandler extends Handler{
    @Override
    protected void process(Action action) {
        action.setBaseDamage(action.getFinalDamage()+action.fireDamage);
        action.defender.setOnFire(false);
    }
}
