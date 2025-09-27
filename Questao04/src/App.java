import java.util.Scanner;

import entities.Cicurferencia;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor do raio: ");
        double raio = sc.nextDouble();
        System.out.println(Cicurferencia.calculaAreaCircuferencia(raio));
        sc.close();
    }
}
