package Puissance4;

import model.Joueur;

public class Cell{
    boolean pris=false;
    Joueur joueur;
    Cell(){
    }
    void setPlayer(Joueur j){
        this.joueur=j;
        pris=true;
    }
    Joueur getPlayer(){
        return joueur;
    }
    boolean getStatus(){
        return pris;
    }
}

