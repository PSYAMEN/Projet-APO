package Morpion;
import model.*;

import java.util.ArrayList;

public class Morpion implements Jeu{
    ArrayList<ArrayList<Cell>> board;
    Joueur joueurs=Joueur.JOUEUR2;
    Victor v=Victor.EGALITE;
    GameError baseError;
    int lastPlayX;
    int lastPlayY;
    int moves=0;
    public Morpion(){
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
        baseError=new ParseError("invalid input",Language.ENGLISH);
        return false;
    }
    public boolean verifAction(String action){
        if(parseAction(action)){
            lastPlayX=Integer.parseInt(action.substring(0,1))-1;
            lastPlayY=Integer.parseInt(action.substring(2,3))-1;
            if(board.get(lastPlayX).get(lastPlayY).pris){
                baseError=new ActionError("Out of bound play",Language.ENGLISH);
                return false;
            }
            return true;
        }
        return false;
    }
    public void fairAction(String action){
        board.get(lastPlayX).get(lastPlayY).setPlayer(joueurs);
    }
    public boolean fini(){

        moves++;
        boolean onDiagonal = (lastPlayX == lastPlayY) || (lastPlayX == 2-lastPlayY);
        boolean HorizontalWin = true, VerticalWin = true;
        boolean DiagonalWinOne = true, DiagonalWinTwo = true;
        for(int n = 0; n < board.size(); n++){
            if(board.get(lastPlayX).get(n).getPlayer()!=joueurs)
                HorizontalWin = false;
            if(board.get(n).get(lastPlayY).getPlayer()!=joueurs)
                VerticalWin = false;
        }
        if(onDiagonal){
            // Check the diagonals
            for(int n = 0; n < board.size(); n++){
                if(board.get(n).get(n).getPlayer()!=joueurs)
                    DiagonalWinOne = false;
                if(board.get(n).get(board.size()-n-1).getPlayer()!=joueurs)
                    DiagonalWinTwo = false;
            }
        }
        else{
            DiagonalWinOne = false;
            DiagonalWinTwo = false;
        }
        if(HorizontalWin || VerticalWin || DiagonalWinOne || DiagonalWinTwo){
            v=joueurs==Joueur.JOUEUR1? Victor.JOUEUR1:Victor.JOUEUR2;
        }
        return HorizontalWin || VerticalWin || DiagonalWinOne || DiagonalWinTwo || moves==10;
    }
    public Victor checkVictoir(){
        return v;
    }
    public String getJoueurTurnString() {
        return joueurs.toString();
    }
    public GameError getError(){
        return baseError;
    }

    @Override
    public String toString() {
        StringBuilder s=new StringBuilder();
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                s.append(!board.get(i).get(j).pris? ' ':(board.get(i).get(j).getPlayer()==Joueur.JOUEUR1? 'X':'O'));
                s.append('|');
            }
            s.append("\n------\n");
        }
        return s.toString();
    }
}
