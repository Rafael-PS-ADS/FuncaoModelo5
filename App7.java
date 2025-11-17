public class App7 {
    public static void main(String[] args) {
        Tela7 terminal = new Tela7();
        Aluno7 aluno = new Aluno7();
        
        aluno.setNota1(terminal.pedirNota(1));
        aluno.setNota2(terminal.pedirNota(2));
        aluno.setNota3(terminal.pedirNota(3));
        aluno.calcularMedia();
        terminal.exibirResultado(aluno);
    }
}