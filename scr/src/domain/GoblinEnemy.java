package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: enemy
 * Description: handle enemy actions
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class GoblinEnemy extends AbstractEnemy{
    private final Image IMAGE = Image.GOBLIN;
    private final int attackDamage = 10;

    public GoblinEnemy(){
        super();
    }

    @Override
    Image getImage() {
        return IMAGE;
    }

    public int getAttackDamage() {
        return attackDamage;
    }
}
