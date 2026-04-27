package exercicio1;

public class Bicicleta {
    private int velocidade;
    private int marcha;

    public Bicicleta() {
        this.velocidade = 0;
        this.marcha = 0;
    }

    public void acelerar() {
        velocidade++;
    }

    public void frear() {
        if (velocidade > 0) {
            velocidade--;
        }
    }

    public void imprimirEstados() {
        System.out.println("Velocidade: " + velocidade + " | Marcha: " + marcha);
    }
}

