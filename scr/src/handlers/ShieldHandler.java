package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Class Name: ShieldResponsibility
 * Description: handle the shiled responsibilites
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class ShieldHandler extends Handler {
    @Override
    protected void process(Action action) {
        action.finalDamage -= action.defender.getShield();
        action.finalDamage = Math.max(0, action.finalDamage);
    }

}
