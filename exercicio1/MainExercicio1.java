package exercicio1;

public class MainExercicio1 {
    public static void main(String[] args) {
        Bicicleta bicicleta = new Bicicleta();

        bicicleta.imprimirEstados();
        bicicleta.acelerar();
        bicicleta.imprimirEstados();
        bicicleta.acelerar();
        bicicleta.imprimirEstados();
        bicicleta.frear();
        bicicleta.imprimirEstados();
    }
}

