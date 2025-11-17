public class Acai4 {
    private int pequeno;
    private int medio;
    private int grande;
    private double total;
    
    private final double PRECO_P = 13.50;
    private final double PRECO_M = 15.00;
    private final double PRECO_G = 17.50;
    
    public void setPequeno(int pequeno) { this.pequeno = pequeno; }
    public void setMedio(int medio) { this.medio = medio; }
    public void setGrande(int grande) { this.grande = grande; }
    public double getTotal() { return total; }
    
    public void calcularTotal() {
        this.total = (this.pequeno * PRECO_P) + 
                    (this.medio * PRECO_M) + 
                    (this.grande * PRECO_G);
    }
}