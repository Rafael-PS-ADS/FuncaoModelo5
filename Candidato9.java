public class Candidato9 {
    private double nota;
    private double corte;
    private double minima;
    private String situacao;
    
    public void setNota(double nota) { this.nota = nota; }
    public void setCorte(double corte) { this.corte = corte; }
    public void setMinima(double minima) { this.minima = minima; }
    public String getSituacao() { return situacao; }
    
    public void verificarSituacao() {
        if (this.nota < this.corte) {
            this.situacao = "Candidato não passou";
        } else if (this.nota >= this.minima) {
            this.situacao = "Candidato aprovado";
        } else {
            this.situacao = "Candidato está na lista de espera";
        }
    }
}