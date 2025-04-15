package view;

import javax.swing.*;
import java.awt.*;
import model.game.Game;
import controller.MouseHandler;
import patterns.command.UndoRedoManager;

/**
 * Fenêtre principale de l'application de jeu.
 * Assemble tous les composants graphiques (dessin, barres d'outils, contrôles).
 */
public class GameUI extends JFrame {
    private DrawingPanel drawingPanel;
    private UndoRedoManager undoRedoManager = new UndoRedoManager();

    /**
     * Construit l'interface utilisateur complète pour une partie de jeu.
     * @param game le modèle de jeu utilisé
     */
    public GameUI(Game game) {
        setTitle("Memo Shapes Game");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // === Zone de dessin (scrollable)
        drawingPanel = new DrawingPanel(game);
        JScrollPane scrollPane = new JScrollPane(drawingPanel);
        add(scrollPane, BorderLayout.CENTER);

        // === Mouse handler + Undo/Redo manager
        MouseHandler mouseHandler = drawingPanel.getMouseHandler();
        mouseHandler.setUndoRedoManager(undoRedoManager);
        game.setMouseHandler(mouseHandler);

        // === Barres gauche/droite
        add(new FormToolbar(game, mouseHandler), BorderLayout.WEST);
        add(new ActionToolbar(game, mouseHandler), BorderLayout.EAST);

        // === Boutons Undo/Redo (haut)
        add(new TopUndoRedoPanel(undoRedoManager, () -> drawingPanel.repaint()), BorderLayout.NORTH);

        // === Boutons de jeu (bas)
        add(new BottomControlPanel(game, drawingPanel), BorderLayout.SOUTH);

        setVisible(true);
    }
}
