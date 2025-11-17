public class App2 {
    public static void main(String[] args) {
        Tela2 terminal = new Tela2();
        Calculadora2 calc = new Calculadora2();
        
        calc.setNum1(terminal.pedirNumero("Digite o primeiro número: "));
        calc.setNum2(terminal.pedirNumero("Digite o segundo número: "));
        calc.calcularSoma();
        terminal.exibirResultado(calc);
    }
}