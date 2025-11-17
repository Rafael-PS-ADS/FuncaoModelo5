public class App9 {
    public static void main(String[] args) {
        Tela9 terminal = new Tela9();
        Candidato9 candidato = new Candidato9();
        
        candidato.setNota(terminal.pedirValor("Digite a nota do candidato: "));
        candidato.setCorte(terminal.pedirValor("Digite a nota de corte: "));
        candidato.setMinima(terminal.pedirValor("Digite a nota mínima para aprovação: "));
        candidato.verificarSituacao();
        terminal.exibirResultado(candidato);
    }
}