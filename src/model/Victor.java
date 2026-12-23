package model;

public enum Victor {
    JOUEUR1,
    JOUEUR2,
    EGALITE;


    private static final Victor[] VICTOR= values();
    @Override
    public String toString() {
        if (VICTOR[this.ordinal()]==Victor.JOUEUR1){
            return "Player 1 Wins";
        }
        if (VICTOR[this.ordinal()]==Victor.JOUEUR2){
            return "Player 2 Wins";
        }
        return "It's a tie";
    }
}