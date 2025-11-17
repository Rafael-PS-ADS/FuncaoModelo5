public class Calculadora2 {
    private int num1;
    private int num2;
    private int soma;
    
    public void setNum1(int num1) { this.num1 = num1; }
    public void setNum2(int num2) { this.num2 = num2; }
    public int getNum1() { return num1; }
    public int getNum2() { return num2; }
    public int getSoma() { return soma; }
    
    public void calcularSoma() {
        this.soma = this.num1 + this.num2;
    }
}