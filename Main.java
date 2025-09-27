import Quadrado.Quadrado;
public class Main {
    public static void main(String[] args) {
        Quadrado meuQuadrado = new Quadrado(1.5);
        double areaCalculada = meuQuadrado.area();
        System.out.println("Área do quadrado: " + areaCalculada);
    }
}
