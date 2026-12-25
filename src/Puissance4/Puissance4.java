package Puissance4;

import model.*;

import java.util.ArrayList;
import java.util.List;

public class Puissance4 implements Jeu {
    ArrayList<Row> game;
    Joueur joueurs=Joueur.JOUEUR2;
    GameError baseError;
    int lastPlayX;
    Victor v=Victor.EGALITE;
    int hauteurMax;

    public Puissance4(List<Integer> format){
        game=new ArrayList<>();
        for (Integer i:format){
            game.add(new Row(i));
            hauteurMax = Math.max(hauteurMax, i);
        }
    }
    @Override
    public void prochainJoueur() {
        joueurs=joueurs.next();
    }

    @Override
    public boolean parseAction(String action) {
        if (action.matches("^[1-9]\\d*$")){
            return true;
        }
        baseError=new ParseError("invalid input format",Language.ENGLISH);
        return false;
    }

    @Override
    public boolean verifAction(String action) {
        if (!parseAction(action)) {
            return false;
        }
        lastPlayX=Integer.parseInt(action)-1;
        if (lastPlayX<game.size()) {
            if (game.get(lastPlayX).canPlay()) {
                return true;
            }
        }
        baseError=new ActionError("Invalid token placment",Language.ENGLISH);
        return false;
    }

    @Override
    public void fairAction(String action) {
        game.get(lastPlayX).play(joueurs);
    }

    @Override
    public boolean fini() {
        // horizontal, vertical, the two diagonals
        int[][] directions = {{1, 0}, {0, 1}, {1, 1}, {1, -1}};

        for (int x = 0; x < game.size(); x++) {
            for (int y = 0; y < hauteurMax; y++) {
                Joueur j = joueurEn(x, y);
                if (j != Joueur.JOUEUR1 && j != Joueur.JOUEUR2) continue;

                for (int[] d : directions) {
                    int n = 1;
                    while (n < 4 && joueurEn(x + n * d[0], y + n * d[1]) == j) {
                        n++;
                    }
                    if (n == 4) {
                        v = j == Joueur.JOUEUR1 ? Victor.JOUEUR1 : Victor.JOUEUR2;
                        return true;
                    }
                }
            }
        }
        // draw: every column is full
        return game.stream().noneMatch(c -> c.canPlay());
    }

    private Joueur joueurEn(int x, int y) {
        if (x < 0 || x >= game.size() || y < 0) return null;
        try {
            return game.get(x).getPlayer(y);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }
    @Override
    public Victor checkVictoir() {
        return v;
    }

    @Override
    public String getJoueurTurnString() {
        return joueurs.toString();
    }

    @Override
    public GameError getError() {
        return baseError;
    }
    @Override
    public String toString() {
        String[][] lignes = new String[game.size()][];
        int hauteur = 0;

        for (int i = 0; i < game.size(); i++) {
            lignes[i] = game.get(i).toString().lines().toArray(String[]::new);
            hauteur = Math.max(hauteur, lignes[i].length);
        }

        StringBuilder s = new StringBuilder();
        for (int row = 0; row < hauteur; row++) {
            for (int i = 0; i <= lignes.length; i++) {
                // wall if the column on the left or right has a cell on this row
                boolean mur = (i > 0 && row > hauteur - lignes[i - 1].length)
                        || (i < lignes.length && row > hauteur - lignes[i].length);
                s.append(mur ? '|' : ' ');

                if (i < lignes.length) {
                    int decalage = hauteur - lignes[i].length;
                    s.append(row < decalage ? " " : lignes[i][row - decalage]);
                }
            }
            s.append('\n');
        }
        return s.toString();
    }
}
