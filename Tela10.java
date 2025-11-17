import java.util.Scanner;

public class Tela10 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirNumero(String mensagem) {
        System.out.print(mensagem);
        return ler.nextInt();
    }
}