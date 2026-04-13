import java.util.List;
import java.util.ArrayList;

//Dependências
LivroService service = new LivroService();



void main() {
    String menu = """
            ===== SysBiblio =====
            1- Cadastrar Livro
            2- Listar Livros
            3- Pesquisar Livro
            4- Remover Livro
            5- Editar Livro
            6- Estatísticas
            0- Sair
            """;
    int opcao;
    do {
        IO.println(menu);
        opcao = Input.scanInt("Digite uma opção: ");
        try {
        switch (opcao) {
            case 1 -> cadastrar();
            case 2 -> listar();
            case 3 -> pesquisar();
            case 4 -> remover();
            case 5 -> editar();
            case 6 -> estatisticas();
            case 0 -> IO.println("Até Breve!!!");
            default -> IO.println("Opção Inválida");
        }

    } catch (Exception e) {
       IO.println("ERRO: " + e.getMessage());
    }
    IO.readln("Pressione Enter para continuar...");

    } while (opcao != 0);
}


    

    void cadastrar() throws Exception {
        String titulo = Input.scanString("Digite o título do livro: ");
        String autor = Input.scanString("Digite o autor do livro: ");
        int anoPublicacao = Input.scanInt("Digite o ano de publicação do livro: ");
        int numeroPaginas = Input.scanInt("Digite o número de páginas do livro: ");

        Livro novoLivro = new Livro(titulo, autor, anoPublicacao, numeroPaginas);

        service.cadastrar(novoLivro);

        IO.println("Livro cadastrado com sucesso!");
    }

    void listar() {
        
        List<Livro> livros = service.listar();
        imprimirLista(livros);

    }

    void imprimirLista(List<Livro> livros){

        if (livros.isEmpty()) {
            IO.println("Nenhum livro cadastrado");
            return;
        }

        int i = 1;
        for (Livro livro : livros) {
            IO.println(i++ +" - " + livro);
            
        }

    }

    void remover() throws Exception {
        List<Livro> livros = service.listar();
        imprimirLista(livros);

        if (livros.isEmpty()) return;

        int opcao = Input.scanInt("Digite o número do livro para remover: ");

        service.remover(opcao - 1);

        IO.println("Livro removido com sucesso!");
    }

    
    void editar() throws Exception {
    List<Livro> livros = service.listar();
    imprimirLista(livros);

    if (livros.isEmpty()) return;

    int opcao = Input.scanInt("Digite o número do livro para editar: ");

    String titulo = Input.scanString("Novo título: ");
    String autor = Input.scanString("Novo autor: ");
    int ano = Input.scanInt("Novo ano: ");
    int paginas = Input.scanInt("Novas páginas: ");

    Livro livroAtualizado = new Livro(titulo, autor, ano, paginas);

    service.editar(opcao - 1, livroAtualizado);

    IO.println("Livro atualizado com sucesso!");
    }   

    void pesquisar() {

    String menu = """
        1- Pesquisar por título
        2- Pesquisar por autor
        3- Pesquisar por ano
        """;

    IO.println(menu);
    int op = Input.scanInt("Escolha: ");

    List<Livro> resultado = new ArrayList<>();

    switch (op) {
        case 1 -> {
            String titulo = Input.scanString("Digite o título: ");
            resultado = service.pesquisarPorTitulo(titulo);
        }
        case 2 -> {
            String autor = Input.scanString("Digite o autor: ");
            resultado = service.pesquisarPorAutor(autor);
        }
        case 3 -> {
            int ano = Input.scanInt("Digite o ano: ");
            resultado = service.pesquisarPorAno(ano);
        }
        default -> IO.println("Opção inválida");
    }

    imprimirLista(resultado);
}

void estatisticas() {
    IO.println("Total de livros: " + service.totalLivros());
}








