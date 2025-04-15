package patterns.factory;

/**
 * Interface représentant une fabrique de Look and Feel.
 * Permet d'appliquer un style visuel à l'interface utilisateur.
 */
public interface LookAndFeelFactory {

    /**
     * Applique le Look and Feel défini par l'implémentation.
     */
    void applyLookAndFeel();
}
