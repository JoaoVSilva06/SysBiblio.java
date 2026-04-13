import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LivroService {


    private List<Livro> acervo = new ArrayList<>();

    public void cadastrar(Livro novoLivro) throws Exception{
        if(novoLivro == null)
            throw new Exception("Objeto Nulo");
        if (novoLivro.getTitulo() == null || novoLivro.getTitulo().isEmpty())
            throw new Exception("Título inválido!!!");
        //Estou formatando o titulo
        novoLivro.setTitulo(novoLivro.getTitulo().trim().toUpperCase());

        //TODO fazer mesma validacao e formatacao para Autor, aonde for Titulo coloca autor.

        if (novoLivro.getAnoPublicacao() < 1900 || novoLivro.getAnoPublicacao() > LocalDate.now().getYear())
            throw new Exception("Ano de publicação inválido!");
        for (Livro livro : acervo)
            if (livro.getTitulo().equalsIgnoreCase(novoLivro.getTitulo())
                && livro.getAutor().equalsIgnoreCase(novoLivro.getAutor())
                && livro.getAnoPublicacao() == novoLivro.getAnoPublicacao())
                throw new Exception("Já existe livro cadastrado com este Título, Autor e Ano de publicação");
        
                
                
                
        //Nesta parte estaria chamando a camada Repository
        //Neste exemplo nao usaremos repositorios
        acervo.add(novoLivro);
    }




    
    public List<Livro> listar() {
        return acervo;
    }

    public List<Livro> pesquisar(String titulo) {
        List<Livro> livrosEncontrados = new ArrayList<>();
            titulo = titulo.toUpperCase();
    
        for (Livro livro : acervo) {
            if(livro.getTitulo().contains(titulo))
                livrosEncontrados.add(livro);
        }
        return livrosEncontrados;
    }

    public void remover(int index) throws Exception {
        if (index < 0 || index >= acervo.size())
            throw new Exception("Índice inválido");

        acervo.remove(index);
    }

        public void editar(int index, Livro novo) throws Exception {
        if (index < 0 || index >= acervo.size())
            throw new Exception("Índice inválido");

        if (novo == null)
            throw new Exception("Livro inválido");

        acervo.set(index, novo);
    }

    public List<Livro> pesquisarPorTitulo(String titulo) {
        List<Livro> resultado = new ArrayList<>();

        for (Livro l : acervo) {
            if (l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.add(l);
            }
        }

        return resultado;
    }

    public List<Livro> pesquisarPorAutor(String autor) {
        List<Livro> resultado = new ArrayList<>();

        for (Livro l : acervo) {
            if (l.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultado.add(l);
            }
        }

        return resultado;
    }

    public List<Livro> pesquisarPorAno(int ano) {
        List<Livro> resultado = new ArrayList<>();

        for (Livro l : acervo) {
            if (l.getAnoPublicacao() == ano) {
                resultado.add(l);
            }
        }

        return resultado;
    }

    public int totalLivros() {
        return acervo.size();
    }

}




    



