package exercicio2;

public class MainExercicio2 {
    public static void main(String[] args) {
        Bicicleta bicicleta = new Bicicleta(3);

        bicicleta.imprimirEstados();
        bicicleta.acelerar();
        bicicleta.imprimirEstados();
        bicicleta.acelerar();
        bicicleta.imprimirEstados();
        bicicleta.acelerar();
        bicicleta.imprimirEstados();
        bicicleta.acelerar(); // não deve passar da velocidade máxima
        bicicleta.imprimirEstados();
        bicicleta.frear();
        bicicleta.imprimirEstados();
    }
}

