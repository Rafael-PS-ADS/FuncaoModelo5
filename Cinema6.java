public class Cinema6 {
    private String tipo;
    private int quantidade;
    private double total;
    
    private final double PRECO_INTEIRA = 28.50;
    private final double PRECO_MEIA = 28.50 / 2;
    
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public double getTotal() { return total; }
    
    public void calcularTotal() {
        if (this.tipo.equals("meia")) {
            this.total = this.quantidade * PRECO_MEIA;
        } else {
            this.total = this.quantidade * PRECO_INTEIRA;
        }
    }
}