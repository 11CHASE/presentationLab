package handlers;

import domain.Action;
import java.util.Random;

/**
 * -----------------------------------------------------------------------------
 * Class Name: CriticalHandler
 * Description: handles critical hits
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/18/25
 * -----------------------------------------------------------------------------
 */
public class CriticalHandler extends Handler{
    @Override
    protected void process(Action action) {
        float chance = Math.round((Math.random()) * 100);
        if (chance> 80) {
            float multiplier = Math.round((1 + Math.random()) / 100);
            action.finalDamage = (int) (action.finalDamage * multiplier);
        }
    }
}
