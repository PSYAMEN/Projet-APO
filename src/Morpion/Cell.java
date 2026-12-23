package Morpion;

import model.Joueur;

public class Cell{
    boolean pris=false;
    Joueur joueur;
    Cell(boolean taken,Joueur player){
        this.pris=taken;
        this.joueur=player;
    }
}
