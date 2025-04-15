package view;

import javax.swing.*;
import java.awt.*;
import patterns.command.UndoRedoManager;

/**
 * Panneau supérieur contenant les boutons "Annuler" et "Rétablir".
 * Ces boutons permettent d'annuler ou de refaire les actions utilisateur.
 */
public class TopUndoRedoPanel extends JPanel {

    /**
     * Initialise les boutons Undo/Redo et leur comportement.
     * @param undoRedoManager le gestionnaire des commandes
     * @param repaintCallback la méthode à appeler pour redessiner l'interface
     */
    public TopUndoRedoPanel(UndoRedoManager undoRedoManager, Runnable repaintCallback) {
        setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton undoButton = new JButton("Annuler");
        JButton redoButton = new JButton("Rétablir");

        undoButton.addActionListener(e -> {
            undoRedoManager.undo();
            repaintCallback.run();
        });

        redoButton.addActionListener(e -> {
            undoRedoManager.redo();
            repaintCallback.run();
        });

        add(undoButton);
        add(redoButton);
    }
}
