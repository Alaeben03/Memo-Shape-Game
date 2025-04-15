package view;

import javax.swing.*;
import java.awt.*;
import controller.MouseHandler;
import model.game.Game;
import patterns.state.*;

/**
 * Barre d'outils verticale regroupant les actions sur les formes :
 * déplacement, suppression, changement de couleur, redimensionnement.
 */
public class ActionToolbar extends JPanel {

    /**
     * Initialise les boutons d'action et leurs comportements.
     * @param game le modèle de jeu
     * @param mouseHandler le gestionnaire de souris
     */
    public ActionToolbar(Game game, MouseHandler mouseHandler) {
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        JButton moveButton = new JButton("Déplacer");
        JButton deleteButton = new JButton("Supprimer");
        JButton resizeButton = new JButton("Redimensionner");
        JButton resizeMouseButton = new JButton("Redim. souris");
        JButton colorButton = new JButton("Changer couleur");

        moveButton.addActionListener(e -> mouseHandler.setState(new MoveShapeState(game)));
        deleteButton.addActionListener(e -> mouseHandler.setState(new DeleteShapeState(game)));
        resizeButton.addActionListener(e -> mouseHandler.setState(new ResizeShapeState(game)));
        resizeMouseButton.addActionListener(e -> mouseHandler.setState(new ResizeWithMouseState(game)));
        colorButton.addActionListener(e -> mouseHandler.setState(new ChangeColorState(game)));

        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(moveButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(deleteButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(resizeButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(resizeMouseButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(colorButton);
        buttonPanel.add(Box.createVerticalGlue());

        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(buttonPanel, BorderLayout.CENTER);

        setBorder(BorderFactory.createTitledBorder("Actions"));
    }
}
