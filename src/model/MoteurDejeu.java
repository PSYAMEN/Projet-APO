package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import Morpion.*;
import Puissance4.*;


public class MoteurDejeu {
    static Jeu jeu;//pas fonctionnel pour l instant parce que faut utiliser une implementation de jeu

    static void main(String[] args) {
        jeu = new Puissance4(Arrays.asList(7, 6, 5, 4, 5, 6, 7));
        Scanner userInput = new Scanner(System.in);
        System.out.println(jeu);
        while (!jeu.fini()){
            jeu.prochainJoueur();
            System.out.println(jeu.getJoueurTurnString());
            String action=userInput.nextLine();
            while (!jeu.verifAction(action)){
                System.out.println(jeu.getError().getDescription());
                System.out.println(jeu.getJoueurTurnString());
                action=userInput.nextLine();
            }
            jeu.fairAction(action);
            System.out.println(jeu);
        }
        System.out.println(jeu.checkVictoir());
    }
}
