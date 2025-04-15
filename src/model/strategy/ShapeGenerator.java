package model.strategy;

import java.util.List;
import model.shapes.Shape;

/**
 * Interface pour la génération de formes selon différents niveaux de difficulté.
 * Permet de créer une liste de formes à mémoriser dans le jeu.
 */
public interface ShapeGenerator {

    /**
     * Génère une liste de formes pour une nouvelle partie.
     * @return une liste d'objets Shape
     */
    List<Shape> generateShapes();
}
