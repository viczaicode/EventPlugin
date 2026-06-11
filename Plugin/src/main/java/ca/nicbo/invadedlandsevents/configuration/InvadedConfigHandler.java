package ca.nicbo.invadedlandsevents.configuration;

import ca.nicbo.invadedlandsevents.InvadedLandsEventsPlugin;
import ca.nicbo.invadedlandsevents.api.configuration.ConfigHandler;
import ca.nicbo.invadedlandsevents.api.configuration.ConfigSection;
import ca.nicbo.invadedlandsevents.api.kit.Kit;
import ca.nicbo.invadedlandsevents.api.util.Validate;
import ca.nicbo.invadedlandsevents.compatibility.CompatibleMaterial;
import ca.nicbo.invadedlandsevents.kit.InvadedKit;
import ca.nicbo.invadedlandsevents.util.ItemStackBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Implementation of {@link ConfigHandler}.
 *
 * @author Nicbo
 */
public class InvadedConfigHandler extends InvadedConfigurationHandler implements ConfigHandler {
    private static final String CONFIG_FILE_NAME = "config.yml";

    private final Map<String, Kit> defaultKitMap;

    public InvadedConfigHandler(InvadedLandsEventsPlugin plugin) {
        super(CONFIG_FILE_NAME, plugin);
        this.defaultKitMap = createDefaultKitMap();
    }

    public void loadDefaultKits() {
        for (Map.Entry<String, Kit> entry : defaultKitMap.entrySet()) {
            String[] path = entry.getKey().split("\\.");
            Kit kit = entry.getValue();
            getConfigSection(path[0]).setKit(path[1], kit);
        }

        save();
    }

    @Override
    public ConfigSection getConfigSection(String name) {
        return new InvadedConfigSection(name, this);
    }

    @Override
    public Set<String> getConfigSectionNames() {
        Set<String> keys = getInternalConfiguration().getKeys(false);
        keys.remove("version");
        return keys;
    }

    public Map<String, Kit> getDefaultKitMap() {
        return defaultKitMap;
    }

    private static Map<String, Kit> createDefaultKitMap() {
        Map<String, Kit> defaultKitMap = new HashMap<>();

        // Kard
        ItemStack sword = enchant(
                new ItemStack(Material.DIAMOND_SWORD),
                Enchantment.DAMAGE_ALL,
                1
        );

        // Ender pearl
        ItemStack pearls = new ItemStack(Material.ENDER_PEARL, 4);

        // Páncélok
        ItemStack helmet = enchant(new ItemStack(Material.DIAMOND_HELMET), Enchantment.PROTECTION_ENVIRONMENTAL, 5);
        ItemStack chestplate = enchant(new ItemStack(Material.DIAMOND_CHESTPLATE), Enchantment.PROTECTION_ENVIRONMENTAL, 5);
        ItemStack leggings = enchant(new ItemStack(Material.DIAMOND_LEGGINGS), Enchantment.PROTECTION_ENVIRONMENTAL, 5);
        ItemStack boots = enchant(new ItemStack(Material.DIAMOND_BOOTS), Enchantment.PROTECTION_ENVIRONMENTAL, 5);

        // Kit
        Kit comboKit = new InvadedKit(
                Arrays.asList(
                        sword,
                        pearls
                ),
                Arrays.asList(
                        boots,
                        leggings,
                        chestplate,
                        helmet
                )
        );

        defaultKitMap.put("combo1v1.kit", comboKit);
        defaultKitMap.put("combo2v2.kit", comboKit);
        defaultKitMap.put("combo3v3.kit", comboKit);


        Kit oitcKit = new InvadedKit(Arrays.asList(
                CompatibleMaterial.WOODEN_SWORD.createItemStack(),
                new ItemStack(Material.BOW),
                new ItemStack(Material.ARROW)
        ));

        defaultKitMap.put("oitc.kit", oitcKit);

        Kit rodKit = new InvadedKit(Collections.emptyList(), Collections.singletonList(new ItemStack(Material.LEATHER_BOOTS)));

        defaultKitMap.put("rod.kit", rodKit);

        defaultKitMap.put("sumo1v1.kit", InvadedKit.EMPTY);
        defaultKitMap.put("sumo2v2.kit", InvadedKit.EMPTY);
        defaultKitMap.put("sumo3v3.kit", InvadedKit.EMPTY);

        Kit tdmBlueKit = createTDMKit(Color.BLUE);
        Kit tdmRedKit = createTDMKit(Color.RED);

        defaultKitMap.put("tdm.blue-kit", tdmBlueKit);
        defaultKitMap.put("tdm.red-kit", tdmRedKit);


        return Collections.unmodifiableMap(defaultKitMap);
    }

    // Helper metódus (ha még nincs)
    public static ItemStack enchant(ItemStack item, Enchantment ench, int level) {
        ItemMeta meta = item.getItemMeta();
        meta.addEnchant(ench, level, true);
        item.setItemMeta(meta);
        return item;
    }

    private static Kit createTDMKit(Color color) {
        ItemStack helmet = new ItemStack(Material.LEATHER_HELMET);
        LeatherArmorMeta meta = (LeatherArmorMeta) helmet.getItemMeta();
        Validate.checkNotNull(meta);
        meta.setColor(color);
        meta.addEnchant(Enchantment.PROTECTION_ENVIRONMENTAL, 4, true);
        meta.addEnchant(Enchantment.DURABILITY, 3, true);
        helmet.setItemMeta(meta);

        return new InvadedKit(Arrays.asList(
                new ItemStack(Material.IRON_SWORD),
                new ItemStack(Material.BOW),
                new ItemStack(Material.GOLDEN_APPLE, 10),
                new ItemStack(Material.ARROW, 32)
        ), Arrays.asList(
                new ItemStack(Material.IRON_BOOTS, 1),
                new ItemStack(Material.IRON_LEGGINGS, 1),
                new ItemStack(Material.IRON_CHESTPLATE, 1),
                helmet
        ));
    }
}
