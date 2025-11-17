public class DiaSemana5 {
    private int numero;
    private String extenso;
    
    public void setNumero(int numero) { this.numero = numero; }
    public String getExtenso() { return extenso; }
    
    public void converterDia() {
        switch(this.numero) {
            case 0: this.extenso = "Domingo"; break;
            case 1: this.extenso = "Segunda-feira"; break;
            case 2: this.extenso = "Terça-feira"; break;
            case 3: this.extenso = "Quarta-feira"; break;
            case 4: this.extenso = "Quinta-feira"; break;
            case 5: this.extenso = "Sexta-feira"; break;
            case 6: this.extenso = "Sábado"; break;
            default: this.extenso = "Dia da semana inválido";
        }
    }
}