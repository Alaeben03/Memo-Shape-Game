import view.MainMenu;

/**
 * Classe principale du programme.
 * Lance l'interface graphique du menu principal.
 */
public class Main {

    /**
     * Point d'entrée de l'application.
     * Initialise l'interface graphique via le menu principal.
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(MainMenu::new);
    }
}
