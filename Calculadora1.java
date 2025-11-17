public class Calculadora1 {
    private int numero;
    private int dobro;
    
    public void setNumero(int numero) { this.numero = numero; }
    public int getNumero() { return numero; }
    public int getDobro() { return dobro; }
    
    public void calcularDobro() {
        this.dobro = this.numero * 2;
    }
}