import java.util.Scanner;
public class exerc3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade de litros: ");
        double litros = sc.nextDouble();
        System.out.print("Digite o tipo de combustível (A-álcool, G-gasolina): ");
        char tipo = sc.next().toUpperCase().charAt(0);
        double valorPago = 0;
        if (tipo == 'A') {
            if (litros <= 20) {
                valorPago = litros * (4.50 * 0.97);
            } else {
                valorPago = litros * (4.50 * 0.95);
            }
        } else if (tipo == 'G') {
            if (litros <= 20) {
                valorPago = litros * (6.00 * 0.96);
            } else {
                valorPago = litros * (6.00 * 0.94);
            }
        }
        System.out.printf("Valor a ser pago: R$ %.2f\n", valorPago);
        sc.close();
    }
}
