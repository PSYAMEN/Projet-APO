package model;

import java.util.Scanner;

public class MoteurDejeu {
    static Jeu jeu;//pas fonctionnel pour l instant parce que faut utiliser une implementation de jeu

    static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.println(jeu);
        while (!jeu.fini()){
            System.out.println(jeu.getJoueurTurnString());
            String action=userInput.nextLine();
            while (!jeu.verifAction(action)){
                System.out.println(jeu.getError().getDescription());
                System.out.println(jeu.getJoueurTurnString());
                action=userInput.nextLine();
            }
            jeu.fairAction(action);
            System.out.println(jeu);
            jeu.prochainJoueur();
        }
        System.out.println(jeu.checkVictoir());
    }
}
