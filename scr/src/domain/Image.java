package domain;

/**
 * -----------------------------------------------------------------------------
 * Enum Name: Images
 * Description: store image data
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/30/25
 * -----------------------------------------------------------------------------
 */
public enum Image {
    FIREBALL("images/Fireball.png"),
    BACKGROUND("images/Background.png"),

    WARRIOR("images/Sword Hero.png"),
    MAGE("images/Magic Hero.png"),
    
    GOBLIN("images/Sword Enemy.png"),
    BIRD("images/Flying Enemy.png"),

    BACKGROUND("images/Background"),
    FIREBALL("images/Fireball.png"),
    HEAL_SPARKLE("images/Heal Sparkle.png"),
    TURN_INDICATOR("images/Turn Indicator.png");

    private final String imagePath;

    Image(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getImagePath() {
        return imagePath;
    }
}