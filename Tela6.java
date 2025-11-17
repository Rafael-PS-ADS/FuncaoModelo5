import java.util.Scanner;

public class Tela6 {
    Scanner ler = new Scanner(System.in);
    
    public String pedirTipo() {
        System.out.print("Digite o tipo (meia/inteira): ");
        return ler.next().toLowerCase();
    }
    
    public int pedirQuantidade() {
        System.out.print("Digite a quantidade: ");
        return ler.nextInt();
    }
    
    public void exibirResultado(Cinema6 cinema) {
        System.out.printf("O total a pagar é R$ %.2f\n", cinema.getTotal());
    }
}