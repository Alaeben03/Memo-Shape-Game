package patterns.command;

/**
 * Interface représentant une commande exécutable et annulable.
 * Utilisée pour appliquer le patron de conception Command.
 */
public interface Command {

    /**
     * Exécute l'action associée à la commande.
     */
    void execute();

    /**
     * Annule l'action précédemment exécutée.
     */
    void undo();
}
