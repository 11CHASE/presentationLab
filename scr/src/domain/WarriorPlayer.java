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

    public WarriorPlayer(){}

    public void slash(){}

    public void stab(){}

    public void shield(){}


    @Override
    Image getImage() {
        return IMAGE;
    }
}
