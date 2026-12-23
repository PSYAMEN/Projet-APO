package model;

public interface Jeu {
    Joueur joueurs=Joueur.JOUEUR1;
    GameError error=new DefaultError("Default Error",Language.ENGLISH);

    void prochainJoueur();
    boolean parseAction(String action);
    boolean verifAction(String action);//will in most cases call parseAction to make a 1st check on the action then verifies if the action is valid
    void fairAction(String action);
    boolean fini();
    Victor checkVictoir();
    String getJoueurTurnString();
    GameError getError();
}
