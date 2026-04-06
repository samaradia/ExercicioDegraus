import java.util.Scanner;

public class Escadaria {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite a qquantidade de Degraus: ");
        int degrus = leitura.nextInt();

        for (int i = 1; i <= degrus; i++) {
            System.out.println("Subindo degraus" + i);
        }
        System.out.println("Você chegou no topo!");
        leitura.close();

    }
}