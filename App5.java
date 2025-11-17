public class App5 {
    public static void main(String[] args) {
        Tela5 terminal = new Tela5();
        DiaSemana5 dia = new DiaSemana5();
        
        dia.setNumero(terminal.pedirDia());
        dia.converterDia();
        terminal.exibirResultado(dia);
    }
}