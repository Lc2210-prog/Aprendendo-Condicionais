public class Condicional {
    public static void main(String[] args) {

        int anoDelancamento = 2022;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 9.3;
        String tipoPlano = "plus";

        if (anoDelancamento >= 2022) {
            System.out.println("Lançamento que os clientes estão curtindo");
        } else {
            System.out.println("Filme Retrô que vale a pena assistir");
        }

        // Se caso as duas condições precisarem ser atendidas, usar "&&" ao invés de || //
        if (incluidoNoPlano == true || tipoPlano.equals("plus")) {

            System.out.println("Filme Liberado");

        } else {
            System.out.println("Deve pagar a locação ou upar o plano");
        }


    }
}




