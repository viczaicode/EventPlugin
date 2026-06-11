package ca.nicbo.invadedlandsevents.event.duel.sumo;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

/**
 * Kezeli a Sumo eventek egyedi knockback beállításait.
 * 
 * @author vicza
 */
public class SumoKnockbackManager {
    private static final double DEFAULT_HORIZONTAL_MULTIPLIER = 1.0;
    private static final double DEFAULT_VERTICAL_MULTIPLIER = 1.0;
    
    private double horizontalMultiplier;
    private double verticalMultiplier;
    
    /**
     * Létrehoz egy új SumoKnockbackManager példányt az alapértelmezett értékekkel.
     */
    public SumoKnockbackManager() {
        this(DEFAULT_HORIZONTAL_MULTIPLIER, DEFAULT_VERTICAL_MULTIPLIER);
    }
    
    /**
     * Létrehoz egy új SumoKnockbackManager példányt a megadott értékekkel.
     * 
     * @param horizontalMultiplier A vízszintes knockback szorzója
     * @param verticalMultiplier A függőleges knockback szorzója
     */
    public SumoKnockbackManager(double horizontalMultiplier, double verticalMultiplier) {
        this.horizontalMultiplier = horizontalMultiplier;
        this.verticalMultiplier = verticalMultiplier;
    }
    
    /**
     * Létrehoz egy új SumoKnockbackManager példányt a konfigurációból.
     * 
     * @param config A konfiguráció, amiből az értékeket olvassa
     * @param path A konfiguráció útvonala, ahol a knockback beállítások találhatók
     */
    public SumoKnockbackManager(FileConfiguration config, String path) {
        this.horizontalMultiplier = config.getDouble(path + ".horizontal-multiplier", DEFAULT_HORIZONTAL_MULTIPLIER);
        this.verticalMultiplier = config.getDouble(path + ".vertical-multiplier", DEFAULT_VERTICAL_MULTIPLIER);
    }
    
    /**
     * Alkalmazza az egyedi knockbacket a játékosra.
     * 
     * @param player A játékos, akire a knockbacket alkalmazzuk
     * @param damager A játékos, aki a sebzést okozta
     */
    public void applyKnockback(Player player, Player damager) {
        // Az ütés irányának kiszámítása csak a vízszintes síkon (X és Z)
        // Figyelmen kívül hagyjuk a függőleges komponenst a konzisztencia érdekében
        Vector playerPos = player.getLocation().toVector();
        Vector damagerPos = damager.getLocation().toVector();
        
        // Csak a vízszintes komponenseket vesszük figyelembe
        playerPos.setY(0);
        damagerPos.setY(0);
        
        // Irány kiszámítása
        Vector direction = playerPos.subtract(damagerPos);
        
        // Ha a játékosok ugyanazon a pozíción vannak (ritka eset), akkor véletlenszerű irányt választunk
        if (direction.lengthSquared() < 0.0001) {
            direction.setX(Math.random() * 2 - 1);
            direction.setZ(Math.random() * 2 - 1);
        }
        
        // Normalizáljuk az irányt
        direction.normalize();
        
        // Vízszintes komponensek módosítása a szorzóval
        direction.setX(direction.getX() * horizontalMultiplier);
        direction.setZ(direction.getZ() * horizontalMultiplier);
        
        // Függőleges komponens beállítása fix értékre a konzisztencia érdekében
        // Mindig ugyanazt a felfelé irányuló erőt alkalmazzuk
        direction.setY(verticalMultiplier * 0.2);
        
        // Knockback erősségének beállítása
        double strength = 0.4;
        
        // Végső vektor kiszámítása és alkalmazása
        Vector knockback = direction.multiply(strength);
        
        // Alkalmazzuk a knockbacket és biztosítsuk, hogy a kliens azonnal megkapja
        player.setVelocity(knockback);
    }
    
    /**
     * Beállítja a vízszintes knockback szorzóját.
     * 
     * @param horizontalMultiplier Az új vízszintes knockback szorzó
     */
    public void setHorizontalMultiplier(double horizontalMultiplier) {
        this.horizontalMultiplier = horizontalMultiplier;
    }
    
    /**
     * Beállítja a függőleges knockback szorzóját.
     * 
     * @param verticalMultiplier Az új függőleges knockback szorzó
     */
    public void setVerticalMultiplier(double verticalMultiplier) {
        this.verticalMultiplier = verticalMultiplier;
    }
    
    /**
     * Visszaadja a vízszintes knockback szorzóját.
     * 
     * @return A vízszintes knockback szorzója
     */
    public double getHorizontalMultiplier() {
        return horizontalMultiplier;
    }
    
    /**
     * Visszaadja a függőleges knockback szorzóját.
     * 
     * @return A függőleges knockback szorzója
     */
    public double getVerticalMultiplier() {
        return verticalMultiplier;
    }
}
