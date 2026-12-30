package orientacaoaobjeto.teste;

import orientacaoaobjeto.dominio.ContaBancaria;

public class ContaBancariaTeste {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Ariel",1000.0);
        conta.depositar(500.0);
        conta.sacar(200.0);
        conta.sacar(5000);
        conta.mostrarSaldo();
    }

}
