public class App4 {
    public static void main(String[] args) {
        Tela4 terminal = new Tela4();
        Acai4 acai = new Acai4();
        
        acai.setPequeno(terminal.pedirQuantidade("Pequeno"));
        acai.setMedio(terminal.pedirQuantidade("Médio"));
        acai.setGrande(terminal.pedirQuantidade("Grande"));
        acai.calcularTotal();
        terminal.exibirResultado(acai);
    }
}