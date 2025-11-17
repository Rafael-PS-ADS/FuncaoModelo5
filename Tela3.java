import java.util.Scanner;

public class Tela3 {
    Scanner ler = new Scanner(System.in);
    
    public double pedirNota(int numeroNota) {
        System.out.print("Digite a " + numeroNota + "ª nota: ");
        return ler.nextDouble();
    }
    
    public void exibirResultado(Boletim3 boletim) {
        System.out.printf("A média é %.1f\n", boletim.getMedia());
    }
}