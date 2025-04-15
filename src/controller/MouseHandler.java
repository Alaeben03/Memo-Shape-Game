package controller;

import java.awt.event.MouseEvent;

import patterns.command.UndoRedoManager;
import patterns.state.MouseState;

/**
 * Gère les événements de la souris et délègue les actions
 * à l'état courant de la souris (MouseState).
 * Utilise également un gestionnaire Undo/Redo pour enregistrer les commandes.
 */
public class MouseHandler {
    /** L'état actuel de la souris (dessin, déplacement, suppression, etc.). */
    private MouseState currentState;

    /** Le gestionnaire des commandes permettant l'annulation et le rétablissement. */
    private UndoRedoManager undoRedoManager;

    /**
     * Définit le nouvel état courant de la souris.
     * @param state l'état de souris à activer
     */
    public void setState(MouseState state) {
        this.currentState = state;
    }

    /**
     * Gère un clic de souris en appelant la méthode correspondante de l'état actif.
     * @param e l'événement de souris
     */
    public void handleMousePress(MouseEvent e) {
        if (currentState != null) currentState.mousePressed(e);
    }

    /**
     * Gère un déplacement de la souris avec le bouton enfoncé.
     * @param e l'événement de souris
     */
    public void handleMouseDrag(MouseEvent e) {
        if (currentState != null) currentState.mouseDragged(e);
    }

    /**
     * Gère le relâchement du bouton de la souris.
     * @param e l'événement de souris
     */
    public void handleMouseRelease(MouseEvent e) {
        if (currentState != null) currentState.mouseReleased(e);
    }

    /**
     * Définit le gestionnaire Undo/Redo pour gérer l'historique des actions.
     * @param manager le gestionnaire à associer
     */
    public void setUndoRedoManager(UndoRedoManager manager) {
        this.undoRedoManager = manager;
    }

    /**
     * Récupère le gestionnaire Undo/Redo actuel.
     * @return le gestionnaire UndoRedoManager associé
     */
    public UndoRedoManager getUndoRedoManager() {
        return undoRedoManager;
    }
}
