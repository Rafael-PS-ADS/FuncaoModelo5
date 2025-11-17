import java.util.Scanner;

public class Tela4 {
    Scanner ler = new Scanner(System.in);
    
    public int pedirQuantidade(String tamanho) {
        System.out.print("Quantidade de Açaí " + tamanho + ": ");
        return ler.nextInt();
    }
    
    public void exibirResultado(Acai4 acai) {
        System.out.printf("Total a pagar é R$ %.2f\n", acai.getTotal());
    }
}