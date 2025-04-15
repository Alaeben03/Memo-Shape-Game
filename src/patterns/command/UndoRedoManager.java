package patterns.command;

import java.util.Stack;

/**
 * Gestionnaire de commandes Undo/Redo.
 * Permet d'annuler et de rétablir les actions de l'utilisateur.
 */
public class UndoRedoManager {
    private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();

    /**
     * Exécute une commande et l'ajoute à la pile d'annulation.
     * @param command la commande à exécuter
     */
    public void executeCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }

    /**
     * Annule la dernière commande exécutée, si possible.
     */
    public void undo() {
        if (!undoStack.isEmpty()) {
            Command cmd = undoStack.pop();
            cmd.undo();
            redoStack.push(cmd);
        }
    }

    /**
     * Rétablit la dernière commande annulée, si possible.
     */
    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            cmd.execute();
            undoStack.push(cmd);
        }
    }

    /**
     * Vérifie s'il est possible d'annuler une commande.
     * @return true si une annulation est possible
     */
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    /**
     * Vérifie s'il est possible de rétablir une commande.
     * @return true si un rétablissement est possible
     */
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}
