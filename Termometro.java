package Att_03;

public class Termometro {
    
    double temperaturaAtual;


    public Termometro(double temperaturaAtual) {
        this.temperaturaAtual = temperaturaAtual;
    }

    public void aumentarTemp(double valor) {
        temperaturaAtual = temperaturaAtual + valor;
    }

    public void diminuirTemp(double valor) {
        temperaturaAtual = temperaturaAtual - valor;
    }

    public double exibirFahrenheit() {
        return (temperaturaAtual * 1.8) + 32;
    }
}