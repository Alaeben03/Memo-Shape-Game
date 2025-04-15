package patterns.factory;

import javax.swing.*;

/**
 * Look and Feel de style classique (multi-plateforme Java).
 * Utilise le thème Swing par défaut.
 */
public class ClassicLookAndFeel implements LookAndFeelFactory {

    /**
     * Applique le Look and Feel multi-plateforme par défaut.
     */
    public void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
