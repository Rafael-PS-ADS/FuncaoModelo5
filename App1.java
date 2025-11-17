public class App1 {
    public static void main(String[] args) {
        Tela1 terminal = new Tela1();
        Calculadora1 calc = new Calculadora1();
        
        calc.setNumero(terminal.pedirNumero());
        calc.calcularDobro();
        terminal.exibirResultado(calc);
    }
}