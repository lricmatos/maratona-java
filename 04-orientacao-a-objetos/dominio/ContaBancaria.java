package orientacaoaobjeto.dominio;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar (double valor) {
        if (valor>0){
            this.saldo = this.saldo + valor;
        }
    }

    public void sacar (double valor){
        if (valor >0 && valor<=this.saldo){
            this.saldo = this.saldo - valor;
        }
        else {
            System.out.println("Valor Indisponivel");
        }
    }
    public void mostrarSaldo(){
        System.out.println(this.titular);
        System.out.println(this.saldo);
    }
}
