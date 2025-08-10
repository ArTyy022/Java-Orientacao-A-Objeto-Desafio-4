package Desafio4;

public class VerificarPrimo extends NumerosPrimos{
    public void verificarSeEPrimo(int numero) {
        if (verificarPrimalidade(numero)) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }
    }
}

