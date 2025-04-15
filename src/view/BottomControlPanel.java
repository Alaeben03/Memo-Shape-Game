package view;

import javax.swing.*;
import java.awt.*;
import model.game.Game;
import model.strategy.ShapeGenerator;
import model.strategy.ApproximateMatchStrategy;
import model.strategy.ScoreStrategy;

/**
 * Panneau de contrôle situé en bas de l'interface.
 * Contient les boutons de contrôle de la partie : Commencer, Terminer, Reset.
 */
public class BottomControlPanel extends JPanel {
    private JButton startButton, finishButton, resetButton;

    /**
     * Initialise le panneau de contrôle avec les boutons et leurs actions.
     * @param game le modèle de jeu
     * @param drawingPanel le panneau principal de dessin
     */
    public BottomControlPanel(Game game, DrawingPanel drawingPanel) {
        setLayout(new FlowLayout());

        startButton = new JButton("Commencer (10s)");
        finishButton = new JButton("Terminer");
        resetButton = new JButton("Reset");

        // Bouton "Commencer"
        startButton.addActionListener(e -> {
            startButton.setEnabled(false);
            startCountdown(game, drawingPanel);
        });

        // Bouton "Terminer"
        finishButton.addActionListener(e -> {
            game.finishGame();
            drawingPanel.repaint();

            StringBuilder message = new StringBuilder("Votre score : " + game.getScore() + " %");

            ScoreStrategy strat = game.getScoreStrategy();
            if (strat instanceof ApproximateMatchStrategy approx) {
                message.append("\n\nDétail par critère :")
                        .append("\nPosition : ").append(approx.getGlobalPositionScore()).append(" %")
                        .append("\nCouleur  : ").append(approx.getGlobalColorScore()).append(" %")
                        .append("\nTaille   : ").append(approx.getGlobalSizeScore()).append(" %");
            }

            JOptionPane.showMessageDialog(this,
                    message.toString(),
                    "Partie terminée",
                    JOptionPane.INFORMATION_MESSAGE);

            resetButton.doClick();
        });

        // Bouton "Reset"
        resetButton.addActionListener(e -> {
            game.clearAll();
            ShapeGenerator generator = game.getShapeGenerator();
            if (generator != null) {
                game.setTargetShapes(generator.generateShapes());
            }
            startButton.setEnabled(true);
            startButton.setText("Commencer (10s)");
            drawingPanel.repaint();
        });

        add(startButton);
        add(finishButton);
        add(resetButton);
    }

    /**
     * Lance un compte à rebours de 10 secondes avant la phase de dessin.
     */
    private void startCountdown(Game game, DrawingPanel drawingPanel) {
        final int[] secondsLeft = {10};
        Timer timer = new Timer(1000, null);

        timer.addActionListener(e -> {
            if (secondsLeft[0] > 0) {
                startButton.setText("Début dans " + secondsLeft[0] + "...");
                secondsLeft[0]--;
            } else {
                timer.stop();
                game.startDrawingPhase();
                drawingPanel.repaint();
                startButton.setText("Phase de dessin");
            }
        });

        timer.start();
    }
}
