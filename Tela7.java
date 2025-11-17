import java.util.Scanner;

public class Tela7 {
    Scanner ler = new Scanner(System.in);
    
    public double pedirNota(int numero) {
        System.out.print("Digite a " + numero + "ª nota: ");
        return ler.nextDouble();
    }
    
    public void exibirResultado(Aluno7 aluno) {
        System.out.printf("A média do aluno é %.1f\n", aluno.getMedia());
        System.out.println("Situação: " + aluno.getSituacao());
    }
}