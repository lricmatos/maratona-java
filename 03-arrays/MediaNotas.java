package arrays;

public class MediaNotas {
    public static void main(String[] args) {
        double[] notas = {8.0, 6.5, 9.0, 7.5};
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma = soma + notas[i];
        }
        double media = soma / notas.length;
        if (media >= 7.0 ){
            System.out.println("Nota: "+ media + " Aprovado");
        }
        else {
            System.out.println("Nota: "+ media + " Reprovado");
        }
    }
}
