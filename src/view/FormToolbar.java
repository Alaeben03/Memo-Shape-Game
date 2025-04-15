package view;

import javax.swing.*;
import java.awt.*;
import controller.MouseHandler;
import model.game.Game;
import patterns.state.*;

/**
 * Barre d'outils verticale contenant les outils de dessin de formes.
 * Permet de choisir entre rectangle, cercle et triangle.
 */
public class FormToolbar extends JPanel {

    /**
     * Initialise la barre d'outils avec les boutons de dessin.
     * @param game le modèle de jeu
     * @param mouseHandler le gestionnaire de souris à configurer
     */
    public FormToolbar(Game game, MouseHandler mouseHandler) {
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        JButton rectButton = new JButton("Rectangle");
        JButton circleButton = new JButton("Cercle");
        JButton triangleButton = new JButton("Triangle");

        rectButton.addActionListener(e -> mouseHandler.setState(new DrawRectangleState(game)));
        circleButton.addActionListener(e -> mouseHandler.setState(new DrawCircleState(game)));
        triangleButton.addActionListener(e -> mouseHandler.setState(new DrawTriangleState(game)));

        buttonPanel.add(Box.createVerticalGlue());
        buttonPanel.add(rectButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(circleButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(triangleButton);
        buttonPanel.add(Box.createVerticalGlue());

        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(buttonPanel, BorderLayout.CENTER);

        setBorder(BorderFactory.createTitledBorder("Formes"));
    }
}
