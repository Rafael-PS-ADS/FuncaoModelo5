import java.util.Scanner;

public class Tela1 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirNumero() {
        System.out.print("Digite um número: ");
        return ler.nextInt();
    }
    
    public void exibirResultado(Calculadora1 calc) {
        System.out.println("O dobro de " + calc.getNumero() + " é " + calc.getDobro());
    }
}