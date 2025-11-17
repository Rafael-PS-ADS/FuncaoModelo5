public class Contador10 {
    private int inicio;
    private int fim;
    
    public void setInicio(int inicio) { this.inicio = inicio; }
    public void setFim(int fim) { this.fim = fim; }
    
    public void executarContagem() {
        System.out.println("Contagem regressiva:");
        for (int i = this.inicio; i >= this.fim; i--) {
            System.out.println(i);
        }
    }
}