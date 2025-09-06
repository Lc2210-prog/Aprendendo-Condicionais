// Apenas para testar o scanner //


import java.util.Scanner;

public class TesteScanner {
    public static void main(String[] args) {

        Scanner artwalk = new Scanner(System.in);

        System.out.println("Qual item você comprou?");
        String item = artwalk.nextLine();
        System.out.println("Em qual ano você comprou?");
        int anoItem = artwalk.nextInt();
        System.out.println("De 0 a 10, qual nota você daria ao seu atendimento");
        double notaAtendimento = artwalk.nextDouble();

        System.out.println(item);
        System.out.println(anoItem);
        System.out.println(notaAtendimento);
    }
}
