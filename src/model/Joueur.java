package model;

public enum Joueur {
    JOUEUR1,
    JOUEUR2;

    private static final Joueur[] JOUEUR= values();
    public Joueur next(){
        return JOUEUR[(this.ordinal()+1)%JOUEUR.length];
    }
    public String toString() {
        if (JOUEUR[this.ordinal()]==Joueur.JOUEUR1){
            return "Player 1 Action";
        }
        if (JOUEUR[this.ordinal()]==Joueur.JOUEUR2){
            return "Player 2 Action";
        }
        return "";
    }
}
