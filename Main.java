package Att_03;

public class Main {
    
    public static void main(String[] args) {

        Termometro t = new Termometro(20);

        t.aumentarTemp(5);
        System.out.println("Celsius: " + t.temperaturaAtual);

        t.diminuirTemp(2);
        System.out.println("Celsius: " + t.temperaturaAtual);

        System.out.println("Fahrenheit: " + t.exibirFahrenheit());
    }
}