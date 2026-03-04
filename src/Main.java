import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.setTitulo("Filme");
        filme.setAvaliacao(5);
        filme.setDuracaoMinutos(5);

        filme.exibeFichaTecnica();
        filme.avalia(5);
        filme.avalia(5);
        filme.avalia(5);
        System.out.println(filme.mediaAvaliacoes());
    }

}
