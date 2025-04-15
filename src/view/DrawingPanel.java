package view;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import model.shapes.Shape;
import model.game.Game;
import controller.MouseHandler;

/**
 * Panneau principal où les formes sont dessinées.
 * Gère le rendu visuel et les interactions souris via le MouseHandler.
 */
public class DrawingPanel extends JPanel {
    private Game game;
    private MouseHandler mouseHandler;

    /**
     * Initialise le panneau avec un modèle de jeu.
     * @param game l'instance du jeu à afficher
     */
    public DrawingPanel(Game game) {
        this.game = game;
        this.mouseHandler = new MouseHandler();

        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                mouseHandler.handleMousePress(e);
                repaint();
            }

            public void mouseReleased(java.awt.event.MouseEvent e) {
                mouseHandler.handleMouseRelease(e);
                repaint();
            }
        });

        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent e) {
                mouseHandler.handleMouseDrag(e);
                repaint();
            }
        });
    }

    /**
     * Retourne le gestionnaire de souris associé.
     */
    public MouseHandler getMouseHandler() {
        return mouseHandler;
    }

    /**
     * Redessine le panneau avec les formes en fonction de la phase du jeu.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawGrid(g);

        if (!game.isDrawingPhase()) {
            drawShapes(g, game.getTargetShapes());
            g.drawString("Phase de mémorisation", 10, 20);
        } else if (!game.isFinished()) {
            drawShapes(g, game.getUserShapes());
            g.drawString("Phase de dessin", 10, 20);
        } else {
            drawShapes(g, game.getUserShapes());
            g.drawString("Score : " + game.getScore() + " %", 10, 20);
        }
    }

    /**
     * Dessine une grille de fond.
     */
    private void drawGrid(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(220, 220, 220));
        int cellSize = 50;

        for (int x = 0; x < getWidth(); x += cellSize) {
            g2.drawLine(x, 0, x, getHeight());
        }

        for (int y = 0; y < getHeight(); y += cellSize) {
            g2.drawLine(0, y, getWidth(), y);
        }

        g2.dispose();
    }

    /**
     * Dessine une liste de formes.
     */
    private void drawShapes(Graphics g, List<Shape> shapes) {
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }
}
