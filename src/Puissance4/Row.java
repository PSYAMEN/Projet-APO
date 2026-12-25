package Puissance4;

import model.Joueur;

import java.util.ArrayList;

public class Row {
    ArrayList<Cell> colone=new ArrayList<>();
    int height=0;
    boolean full=true;
    Row(int height){
        this.height=height-1;
        for(int i=0;i<height;i++){
            colone.add(new Cell());
        }
    }

    boolean canPlay(){
        return full;
    }

    void play(Joueur j){
        if(canPlay()){
            colone.get(height--).setPlayer(j);
        }
        if (height==-1){
            height=0;
            full=false;
        }
    }

    int getHeight(){
        return height;
    }

    // y = 0 is the bottom cell
    Joueur getPlayer(int y) {
        if (y < 0 || y >= colone.size()) return null;
        Cell c = colone.get(colone.size() - 1 - y);
        return c.pris ? c.getPlayer() : null;
    }

    boolean hasWin(){
        if(colone.size()<height+5){
            System.out.println("blocked");
            return false;
        }
        Joueur j=colone.get(height+1).getPlayer();
        for(int i = height+1; i<(Math.min(colone.size(), height + 5)); i++){
            if(colone.get(i).getPlayer()!=j){
                System.out.println("blocked on line:");
                System.out.println(i);
                return false;
            }
        }
        System.out.println("Returned True");
        return true;
    }

    @Override
    public String toString() {
        StringBuilder s=new StringBuilder();
        s.append("_\n");
        for (Cell c:colone){
            s.append(!c.pris? " ":c.getPlayer() == Joueur.JOUEUR1 ? "X" : "O").append("\n");
        }
        return s.toString();
    }
}
