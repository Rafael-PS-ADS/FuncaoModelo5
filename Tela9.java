import java.util.Scanner;

public class Tela9 {
    Scanner ler = new Scanner(System.in);
    
    public double pedirValor(String mensagem) {
        System.out.print(mensagem);
        return ler.nextDouble();
    }
    
    public void exibirResultado(Candidato9 candidato) {
        System.out.println(candidato.getSituacao());
    }
}