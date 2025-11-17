public class App8 {
    public static void main(String[] args) {
        Tela8 terminal = new Tela8();
        Misturador8 misturador = new Misturador8();
        
        misturador.setCor1(terminal.pedirCor("primeira"));
        misturador.setCor2(terminal.pedirCor("segunda"));
        misturador.misturarCores();
        terminal.exibirResultado(misturador);
    }
}