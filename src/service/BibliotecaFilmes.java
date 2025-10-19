package service;
import exceptions.FilmNotFound;
import model.Filme;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaFilmes {
    private List<Filme> filmes;

    public BibliotecaFilmes() {
        this.filmes = new ArrayList<>();
    }

    public void addFilme(Filme filme) {
        this.filmes.add(filme);
    }

    public void removeFilme(Filme filme) {
        this.filmes.remove(filme);
    }

    public List<Filme> getFilmes() {
        return filmes;
    }

    public Filme searchFilme(Filme filme) {
        for (Filme f : filmes) {
            if (f.equals(filme)) {
                return f;
            }
        }
        throw new FilmNotFound("O filme não foi encontrado: " + filme.getTitulo());
    }

}
