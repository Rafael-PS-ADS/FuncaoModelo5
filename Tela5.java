import java.util.Scanner;

public class Tela5 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirDia() {
        System.out.print("Digite o número do dia (0-6): ");
        return ler.nextInt();
    }
    
    public void exibirResultado(DiaSemana5 dia) {
        System.out.println(dia.getExtenso());
    }
}