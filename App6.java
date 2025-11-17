public class App6 {
    public static void main(String[] args) {
        Tela6 terminal = new Tela6();
        Cinema6 cinema = new Cinema6();
        
        cinema.setTipo(terminal.pedirTipo());
        cinema.setQuantidade(terminal.pedirQuantidade());
        cinema.calcularTotal();
        terminal.exibirResultado(cinema);
    }
}