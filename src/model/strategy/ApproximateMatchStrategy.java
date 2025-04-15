package model.strategy;

import model.shapes.Shape;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Stratégie de score qui permet une correspondance approximative
 * entre les formes cibles et les formes utilisateur.
 * Le score est basé sur la position, la couleur et la taille.
 */
public class ApproximateMatchStrategy implements ScoreStrategy {
    private double globalPosition = 0;
    private double globalColor = 0;
    private double globalSize = 0;

    /**
     * Calcule un score global basé sur la proximité des formes.
     * @param targetShapes formes à mémoriser
     * @param userShapes formes dessinées
     * @return score calculé entre 0 et 100
     */
    @Override
    public int calculateScore(List<Shape> targetShapes, List<Shape> userShapes) {
        if (targetShapes.isEmpty() || userShapes.isEmpty()) return 0;

        globalPosition = 0;
        globalColor = 0;
        globalSize = 0;

        List<Shape> remainingUserShapes = new ArrayList<>(userShapes);
        double totalScore = 0;

        for (Shape target : targetShapes) {
            double bestScore = 0;
            double bestPos = 0, bestCol = 0, bestSize = 0;
            Shape bestMatch = null;

            for (Shape userShape : remainingUserShapes) {
                double positionScore = calculatePositionScore(target, userShape);
                double colorScore = calculateColorScore(target, userShape);
                double sizeScore = calculateSizeScore(target, userShape);

                double combinedScore = 0.5 * positionScore + 0.3 * colorScore + 0.2 * sizeScore;

                if (combinedScore > bestScore) {
                    bestScore = combinedScore;
                    bestMatch = userShape;
                    bestPos = positionScore;
                    bestCol = colorScore;
                    bestSize = sizeScore;
                }
            }

            if (bestMatch != null) {
                remainingUserShapes.remove(bestMatch);
                totalScore += bestScore;
                globalPosition += bestPos;
                globalColor += bestCol;
                globalSize += bestSize;
            }
        }

        int matched = targetShapes.size();
        if (matched > 0) {
            globalPosition = (globalPosition / matched) * 100;
            globalColor = (globalColor / matched) * 100;
            globalSize = (globalSize / matched) * 100;
        }

        double finalScore = (totalScore / matched) * 100.0;
        return (int) Math.round(finalScore);
    }

    /**
     * Calcule le score de position entre deux formes.
     */
    private double calculatePositionScore(Shape s1, Shape s2) {
        double dx = (s1.getX() + s1.getWidth() / 2.0) - (s2.getX() + s2.getWidth() / 2.0);
        double dy = (s1.getY() + s1.getHeight() / 2.0) - (s2.getY() + s2.getHeight() / 2.0);
        double distance = Math.sqrt(dx * dx + dy * dy);
        return Math.max(0.0, 1.0 - (distance / 100.0));
    }

    /**
     * Calcule le score de couleur entre deux formes.
     */
    private double calculateColorScore(Shape s1, Shape s2) {
        return s1.getColor().equals(s2.getColor()) ? 1.0 : 0.0;
    }

    /**
     * Calcule le score de taille entre deux formes.
     */
    private double calculateSizeScore(Shape s1, Shape s2) {
        double wr = (double) Math.min(s1.getWidth(), s2.getWidth()) / Math.max(s1.getWidth(), s2.getWidth());
        double hr = (double) Math.min(s1.getHeight(), s2.getHeight()) / Math.max(s1.getHeight(), s2.getHeight());
        return (wr + hr) / 2.0;
    }

    /**
     * Score global de position (pour affichage ou debug).
     */
    public int getGlobalPositionScore() {
        return (int) Math.round(globalPosition);
    }

    /**
     * Score global de couleur (pour affichage ou debug).
     */
    public int getGlobalColorScore() {
        return (int) Math.round(globalColor);
    }

    /**
     * Score global de taille (pour affichage ou debug).
     */
    public int getGlobalSizeScore() {
        return (int) Math.round(globalSize);
    }
}
