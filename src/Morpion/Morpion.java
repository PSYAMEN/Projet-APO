package Morpion;
import model.*;

import java.util.ArrayList;

public class Morpion implements Jeu{
    ArrayList<ArrayList<Cell>> board;
    Joueur joueurs=Joueur.JOUEUR1;

    Morpion(){
        board =  new ArrayList<ArrayList<Cell>>();
        board.add(new ArrayList<>());
        board.add(new ArrayList<>());
        board.add(new ArrayList<>());
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                board.get(i).add(new Cell());
            }
        }
    }

    public void prochainJoueur(){
        this.joueurs=joueurs.next();
    }
    public boolean parseAction(String action){
        if (action.matches("^[123],[123]$")){
            return true;
        }
        return false;
    }
    public boolean verifAction(String action){
        if (parseAction(action)){
            int x=Integer.parseInt(action.substring(0,0));
            int y=Integer.parseInt(action.substring(2,2));
            board.get(x).get(y).setPlayer(joueurs);
        }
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
