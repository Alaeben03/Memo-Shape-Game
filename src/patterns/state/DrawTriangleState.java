package patterns.state;

import java.awt.event.MouseEvent;
import javax.swing.*;
import model.shapes.TriangleShape;
import model.game.Game;
import patterns.command.AddShapeCommand;

/**
 * État de la souris pour dessiner un triangle.
 * Utilise des boîtes de dialogue pour définir la taille et la couleur.
 */
public class DrawTriangleState implements MouseState {
    private Game game;

    /**
     * Initialise l'état avec le jeu en cours.
     * @param game instance du modèle de jeu
     */
    public DrawTriangleState(Game game) {
        this.game = game;
    }

    /**
     * Gère le clic de l'utilisateur pour créer un triangle.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        if (game.isDrawingPhase()) {
            try {
                String wStr = JOptionPane.showInputDialog("Largeur du triangle :");
                String hStr = JOptionPane.showInputDialog("Hauteur du triangle :");
                if (wStr != null && hStr != null) {
                    int w = Integer.parseInt(wStr);
                    int h = Integer.parseInt(hStr);
                    String[] colors = {"Bleu", "Rouge", "Jaune", "Vert", "Orange", "Violet", "Noir"};
                    String choice = (String) JOptionPane.showInputDialog(
                        null, "Choisissez une couleur :", "Couleur",
                        JOptionPane.QUESTION_MESSAGE, null, colors, colors[0]);

                    if (choice != null) {
                        TriangleShape shape = new TriangleShape(e.getX(), e.getY(), w, h);
                        shape.setColor(getColorFromChoice(choice));
                        game.getMouseHandler().getUndoRedoManager()
                            .executeCommand(new AddShapeCommand(game, shape));
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Entrée invalide.");
            }
        }
    }

    /**
     * Convertit une couleur textuelle en objet Color.
     */
    private java.awt.Color getColorFromChoice(String choice) {
        return switch (choice) {
            case "Rouge" -> java.awt.Color.RED;
            case "Jaune" -> java.awt.Color.YELLOW;
            case "Vert" -> java.awt.Color.GREEN;
            case "Orange" -> java.awt.Color.ORANGE;
            case "Violet" -> new java.awt.Color(128, 0, 128);
            case "Noir" -> java.awt.Color.BLACK;
            default -> java.awt.Color.BLUE;
        };
    }

    public void mouseDragged(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
}
