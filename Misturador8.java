public class Misturador8 {
    private String cor1;
    private String cor2;
    private String resultado;
    
    public void setCor1(String cor1) { this.cor1 = cor1.toLowerCase(); }
    public void setCor2(String cor2) { this.cor2 = cor2.toLowerCase(); }
    public String getResultado() { return resultado; }
    
    public void misturarCores() {
        if (!ehCorPrimaria(this.cor1) || !ehCorPrimaria(this.cor2)) {
            this.resultado = "Apenas cores primárias são aceitas";
            return;
        }
        
        if (this.cor1.equals(this.cor2)) {
            this.resultado = "A combinação das cores é: " + capitalizar(this.cor1);
            return;
        }
        
        if ((this.cor1.equals("vermelho") && this.cor2.equals("azul")) || 
            (this.cor1.equals("azul") && this.cor2.equals("vermelho"))) {
            this.resultado = "A combinação das cores é roxo";
        } else if ((this.cor1.equals("vermelho") && this.cor2.equals("amarelo")) || 
                   (this.cor1.equals("amarelo") && this.cor2.equals("vermelho"))) {
            this.resultado = "A combinação das cores é laranja";
        } else if ((this.cor1.equals("azul") && this.cor2.equals("amarelo")) || 
                   (this.cor1.equals("amarelo") && this.cor2.equals("azul"))) {
            this.resultado = "A combinação das cores é verde";
        } else {
            this.resultado = "Combinação inválida";
        }
    }
    
    private boolean ehCorPrimaria(String cor) {
        return cor.equals("vermelho") || cor.equals("azul") || cor.equals("amarelo");
    }
    
    private String capitalizar(String texto) {
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }
}