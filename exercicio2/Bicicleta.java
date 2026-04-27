package exercicio2;

public class Bicicleta {
    private int velocidade;
    private int marcha;
    private int velocidadeMaxima;

    public Bicicleta(int velocidadeMaxima) {
        this.velocidade = 0;
        this.marcha = 0;
        this.velocidadeMaxima = velocidadeMaxima;
    }

    public void acelerar() {
        if (velocidade < velocidadeMaxima) {
            velocidade++;
        }
    }

    public void frear() {
        if (velocidade > 0) {
            velocidade--;
        }
    }

    public void imprimirEstados() {
        System.out.println(
            "Velocidade: " + velocidade +
            " | Marcha: " + marcha +
            " | Velocidade Máxima: " + velocidadeMaxima
        );
    }
}

