import java.util.Scanner;

public class Tela2 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirNumero(String mensagem) {
        System.out.print(mensagem);
        return ler.nextInt();
    }
    
    public void exibirResultado(Calculadora2 calc) {
        System.out.println("A soma de " + calc.getNum1() + " + " + calc.getNum2() + " é " + calc.getSoma());
    }
}