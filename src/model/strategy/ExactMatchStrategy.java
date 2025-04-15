package model.strategy;

import model.shapes.Shape;
import java.util.List;

/**
 * Stratégie de score stricte.
 * Les formes doivent correspondre exactement en position (avec tolérance).
 */
public class ExactMatchStrategy implements ScoreStrategy {

    /**
     * Calcule un score basé sur des correspondances exactes de position.
     * @param targetShapes formes à mémoriser
     * @param userShapes formes dessinées
     * @return score en pourcentage de formes bien placées
     */
    @Override
    public int calculateScore(List<Shape> targetShapes, List<Shape> userShapes) {
        if (targetShapes.isEmpty()) return 0;

        int matched = 0;
        int size = Math.min(targetShapes.size(), userShapes.size());

        for (int i = 0; i < size; i++) {
            Shape t = targetShapes.get(i);
            Shape u = userShapes.get(i);
            if (Math.abs(t.getX() - u.getX()) <= 10 &&
                Math.abs(t.getY() - u.getY()) <= 10) {
                matched++;
            }
        }

        return (int) ((matched / (double) targetShapes.size()) * 100);
    }
}
