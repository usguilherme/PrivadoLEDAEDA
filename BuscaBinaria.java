package buscaBinaria;

public class BuscaBinaria {
    public int pesquisaBinaria(int array[], int valor, int tam) {
        int left = 0;
        int right = tam - 1;
        int medium;

        while(left <= right) {
            medium = (left + right) / 2;
            if (array[medium] == valor) {
                return medium; //Position
            }
            if (array[medium] < valor) { //Meu valor é mais pra frente
                left = medium + 1;
            } else { //Meu valor é mais pra tras
                right = medium - 1; //reduzo a direita
            }

        }
        return -1;
    }

}
