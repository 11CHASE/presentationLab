package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: SwordPlayer
 * Description: handles the health and attacks of the sword player
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/30/25
 * -----------------------------------------------------------------------------
 */
public class WarriorPlayer extends AbstractPlayer {
    private final Image IMAGE = Image.WARRIOR;
    private final int slashDamage = 10;
    private final int stabDamage = 7;
    private final int block = 5;

    public WarriorPlayer(){}

    public int getBlock() {
        return block;
    }

    public int getSlashDamage(){
        return slashDamage;
    }

    public int getStabDamage(){
        return stabDamage;
    }

    @Override
    Image getImage() {
        return IMAGE;
    }
}
