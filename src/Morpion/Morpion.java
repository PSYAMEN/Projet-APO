package Morpion;
import model.*;

import java.util.ArrayList;

public class Morpion implements Jeu{
    ArrayList<ArrayList<Cell>> board=new ArrayList<>();
    Joueur joueurs=Joueur.JOUEUR1;

    Morpion(){
        board =  new ArrayList<ArrayList<Cell>>();
        board.add(new ArrayList<>());
        board.add(new ArrayList<>());
        board.add(new ArrayList<>());
    }

    public void prochainJoueur(){
        this.joueurs=joueurs.next();
    }
    public boolean parseAction(String action){
        return true;
    }
    public boolean verifAction(String action){
        return true;
    }//will in most cases call parseAction to make a 1st check on the action then verifies if the action is valid
    public void fairAction(String action){

    }
    public boolean fini(){
        return true;
    }
    public Victor checkVictoir(){
        return Victor.EGALITE;
    }
    public String getJoueurTurnString() {
        return "rien";
    }
    public GameError getError(){
        return
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
