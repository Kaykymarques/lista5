import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o limite: ");
        int limite = scanner.nextInt();
        scanner.close();

        int multiplo = 0;
        while (multiplo <= limite) {
            System.out.println(multiplo);
            multiplo += 5;
        }
    }
}
