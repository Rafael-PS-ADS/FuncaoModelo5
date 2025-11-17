public class App3 {
    public static void main(String[] args) {
        Tela3 terminal = new Tela3();
        Boletim3 boletim = new Boletim3();
        
        boletim.setNota1(terminal.pedirNota(1));
        boletim.setNota2(terminal.pedirNota(2));
        boletim.setNota3(terminal.pedirNota(3));
        boletim.calcularMedia();
        terminal.exibirResultado(boletim);
    }
}