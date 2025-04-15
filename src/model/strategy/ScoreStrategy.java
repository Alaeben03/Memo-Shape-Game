package model.strategy;

import model.shapes.Shape;
import java.util.List;

/**
 * Interface représentant une stratégie de calcul de score
 * en comparant les formes cibles avec celles dessinées par l'utilisateur.
 */
public interface ScoreStrategy {

    /**
     * Calcule le score en comparant les formes cibles et utilisateur.
     * @param targetShapes liste des formes cibles
     * @param userShapes liste des formes dessinées par l'utilisateur
     * @return score sous forme d'un entier entre 0 et 100
     */
    int calculateScore(List<Shape> targetShapes, List<Shape> userShapes);
}
