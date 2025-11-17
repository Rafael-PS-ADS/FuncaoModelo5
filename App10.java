public class App10 {
    public static void main(String[] args) {
        Tela10 terminal = new Tela10();
        Contador10 contador = new Contador10();
        
        contador.setInicio(terminal.pedirNumero("Digite o número de início: "));
        contador.setFim(terminal.pedirNumero("Digite o número de fim: "));
        contador.executarContagem();
    }
}