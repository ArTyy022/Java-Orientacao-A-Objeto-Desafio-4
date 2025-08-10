package Desafio4;

public class NumerosPrimosPrincipal {
    public static void main(String[] args) {
        VerificarPrimo verificarPrimo = new VerificarPrimo();
        verificarPrimo.verificarSeEPrimo(11);


        GeradorPrimo geradorPrimo = new GeradorPrimo();
        int proximoPrimo = geradorPrimo.gerarProximoPrimo(11);
        System.out.println("O próximo primo após 11 é: "  + proximoPrimo);

        NumerosPrimos numerosPrimos = new NumerosPrimos();
        numerosPrimos.listarPrimos(proximoPrimo);
    }
}
