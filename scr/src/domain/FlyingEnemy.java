package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: FlyingEnemy
 * Description: handles health and attacks of the flying enemy
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/30/25
 * -----------------------------------------------------------------------------
 */
public class FlyingEnemy extends AbstractEnemy{
    private final Image IMAGE = Image.BIRD;
    private final int attackDamage = 7;

    public int getAttackDamage() {
        return attackDamage;
    }

    public FlyingEnemy(){
        super();
    }

    @Override
    Image getImage() {
        return IMAGE;
    }
}
