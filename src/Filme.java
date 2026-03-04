public class Filme {

    private String titulo;
    private double avaliacao;
    private int totalAvaliacoes;
    private int duracaoMinutos;

    public int getTotalAvaliacoes() {
        return totalAvaliacoes;
    }
    public void setTotalAvaliacoes(int totalAvaliacoes) {
        this.totalAvaliacoes = totalAvaliacoes;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    void exibeFichaTecnica(){
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Avaliacao: " + this.avaliacao);
        System.out.println("Duracao minutos: " + this.duracaoMinutos);
    }

    void avalia(double nota){
        avaliacao += nota;
        totalAvaliacoes++;
    }

    double mediaAvaliacoes(){
        return avaliacao/totalAvaliacoes;
    }






}
