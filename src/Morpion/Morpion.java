package Morpion;
import model.Victor;
import model.Jeu;
import model.GameError;

public class Morpion implements Jeu{
    public void prochainJoueur(){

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

    }
}
