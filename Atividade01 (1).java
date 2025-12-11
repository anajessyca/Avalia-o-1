import java.util.Scanner;

public class Atividade01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        System.out.println("Digite as 8 notas anuais:");

        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }

        double primeiroBimestre = (notas[0] + notas[1]) / 2;
        double segundoBimestre  = (notas[2] + notas[3]) / 2;
        double terceiroBimestre = (notas[4] + notas[5]) / 2;
        double quartoBimestre   = (notas[6] + notas[7]) / 2;

        double primeiroSemestre = (primeiroBimestre + segundoBimestre) / 2;
        double segundoSemestre  = (terceiroBimestre + quartoBimestre) / 2;

        double mediaFinal = (primeiroSemestre + segundoSemestre) / 2;

        System.out.println("\nRESULTADOS:");
        System.out.println("1º Bimestre: " + primeiroBimestre);
        System.out.println("2º Bimestre: " + segundoBimestre);
        System.out.println("1º Semestre: " + primeiroSemestre);
        System.out.println("---------------------");
        System.out.println("3º Bimestre: " + terceiroBimestre);
        System.out.println("4º Bimestre: " + quartoBimestre);
        System.out.println("2º Semestre: " + segundoSemestre);
        System.out.println("---------------------");
        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}