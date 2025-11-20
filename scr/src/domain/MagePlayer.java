package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: Player
 * Description: handle player actions
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class MagePlayer extends AbstractPlayer{
    private final Image IMAGE = Image.MAGE;
    private final int fireballDamage = 10;
    private final int healAmount = 10;
    private final int boltDamage = 7;

    public MagePlayer(){
        super();
    }

    @Override
    Image getImage() {
        return IMAGE;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public int getFireballDamage() {
        return fireballDamage;
    }

    public int getBoltDamage(){
        return boltDamage;
    }
}
