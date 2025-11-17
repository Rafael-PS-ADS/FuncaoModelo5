public class Aluno7 {
    private double nota1;
    private double nota2;
    private double nota3;
    private double media;
    private String situacao;
    
    public void setNota1(double nota1) { this.nota1 = nota1; }
    public void setNota2(double nota2) { this.nota2 = nota2; }
    public void setNota3(double nota3) { this.nota3 = nota3; }
    public double getMedia() { return media; }
    public String getSituacao() { return situacao; }
    
    public void calcularMedia() {
        this.media = (this.nota1 + this.nota2 + this.nota3) / 3;
        this.verificarSituacao();
    }
    
    private void verificarSituacao() {
        if (this.media >= 9.0) {
            this.situacao = "Aprovado com Sucesso";
        } else if (this.media >= 6.0) {
            this.situacao = "Aprovado";
        } else {
            this.situacao = "Reprovado";
        }
    }
}