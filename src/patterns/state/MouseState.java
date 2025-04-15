package patterns.state;

import java.awt.event.MouseEvent;

/**
 * Interface représentant un état de la souris.
 * Définit les comportements à adopter lors des événements souris.
 */
public interface MouseState {

    /**
     * Appelé lorsqu'un bouton de la souris est pressé.
     * @param e l'événement souris
     */
    void mousePressed(MouseEvent e);

    /**
     * Appelé lors du déplacement de la souris avec un bouton enfoncé.
     * @param e l'événement souris
     */
    void mouseDragged(MouseEvent e);

    /**
     * Appelé lorsqu'un bouton de la souris est relâché.
     * @param e l'événement souris
     */
    void mouseReleased(MouseEvent e);
}
