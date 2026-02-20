package view;

import controller.*;

public class Principal{
    public static void main(String[] args) {
        Controller controller = new Controller();

        int[] vetor = new int[100000];
        controller.preencherVetor(vetor);
    }
}