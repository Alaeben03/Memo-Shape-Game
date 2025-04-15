package patterns.factory;

import javax.swing.*;

/**
 * Look and Feel de style moderne.
 * Utilise le thème natif du système d'exploitation de l'utilisateur.
 */
public class ModernLookAndFeel implements LookAndFeelFactory {

    /**
     * Applique le Look and Feel du système d'exploitation courant.
     */
    public void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
