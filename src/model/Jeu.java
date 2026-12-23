package model;

public interface Jeu {
    void prochainJoueur();
    boolean parseAction(String action);
    boolean verifAction(String action);//will in most cases call parseAction to make a 1st check on the action then verifies if the action is valid
    void fairAction(String action);
    boolean fini();
    Victor checkVictoir();
    String getJoueurTurnString();
    GameError getError();
}
