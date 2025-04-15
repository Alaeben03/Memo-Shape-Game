package patterns.factory;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Gestionnaire centralisé des styles Look and Feel disponibles.
 * Permet de récupérer et d'appliquer dynamiquement un thème d'interface.
 */
public class LookAndFeelManager {
    private static final Map<String, LookAndFeelFactory> lookAndFeels = new LinkedHashMap<>();

    // Initialisation des styles disponibles
    static {
        lookAndFeels.put("Classique", new ClassicLookAndFeel());
        lookAndFeels.put("Moderne", new ModernLookAndFeel());
    }

    /**
     * Retourne tous les styles Look and Feel disponibles.
     * @return une map associant un nom à chaque fabrique de style
     */
    public static Map<String, LookAndFeelFactory> getAvailableLookAndFeels() {
        return lookAndFeels;
    }

    /**
     * Applique un Look and Feel à partir de son nom.
     * @param name le nom du style à appliquer
     */
    public static void apply(String name) {
        LookAndFeelFactory factory = lookAndFeels.get(name);
        if (factory != null) {
            factory.applyLookAndFeel();
        }
    }
}
