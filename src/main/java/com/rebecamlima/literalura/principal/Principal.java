package com.rebecamlima.literalura.principal;

import com.rebecamlima.literalura.model.Autor;
import com.rebecamlima.literalura.model.DadosRespostaAPI;
import com.rebecamlima.literalura.model.Livro;
import com.rebecamlima.literalura.repository.AutorRepository;
import com.rebecamlima.literalura.repository.LivroRepository;
import com.rebecamlima.literalura.service.ConsumoApi;
import com.rebecamlima.literalura.service.ConverteDados;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";

    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    
                    ***************************************************
                    ***             BEM-VINDO AO LITERALURA         ***
                    ***************************************************
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros em um determinado idioma
                    
                    0 - Sair
                    ***************************************************
                    Escolha uma opção: """;

            System.out.print(menu);
            if (leitura.hasNextInt()) {
                opcao = leitura.nextInt();
                leitura.nextLine(); // Limpa buffer
            } else {
                System.out.println("Por favor, digite um número válido!");
                leitura.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    buscarLivroWeb();
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosPorAno();
                    break;
                case 5:
                    listarLivrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Saindo do LiterAlura... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void buscarLivroWeb() {
        System.out.print("Digite o nome do livro que deseja buscar: ");
        var nomeLivro = leitura.nextLine();

        String enderecoBusca = ENDERECO + nomeLivro.replace(" ", "%20");
        System.out.println("Buscando na API...");

        String json = consumo.obterDados(enderecoBusca);
        DadosRespostaAPI dados = conversor.obterDados(json, DadosRespostaAPI.class);

        if (dados.resultadoLivros() != null && !dados.resultadoLivros().isEmpty()) {
            var dadosLivro = dados.resultadoLivros().get(0);

            Optional<Livro> livroExistente = livroRepository.findByTituloIgnoreCase(dadosLivro.titulo());
            if (livroExistente.isPresent()) {
                System.out.println("\nEste livro já está cadastrado no banco de dados!");
                System.out.println(livroExistente.get());
                return;
            }

            Livro livro = new Livro(dadosLivro);

            if (dadosLivro.autores() != null && !dadosLivro.autores().isEmpty()) {
                var dadosAutor = dadosLivro.autores().get(0);
                Optional<Autor> autorExistente = autorRepository.findByNomeIgnoreCase(dadosAutor.nome());

                Autor autor;
                if (autorExistente.isPresent()) {
                    autor = autorExistente.get();
                } else {
                    autor = new Autor(dadosAutor);
                    autorRepository.save(autor);
                }
                livro.setAutor(autor);
            }

            livroRepository.save(livro);
            System.out.println("\n--- LIVRO SALVO COM SUCESSO ---");
            System.out.println(livro);

        } else {
            System.out.println("Livro não encontrado na API.");
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado até o momento.");
        } else {
            livros.forEach(livro -> System.out.println(livro));
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado até o momento.");
        } else {
            autores.forEach(autor -> System.out.println(autor));
        }
    }

    private void listarAutoresVivosPorAno() {
        System.out.print("Digite o ano que deseja pesquisar: ");
        if (leitura.hasNextInt()) {
            int ano = leitura.nextInt();
            leitura.nextLine();

            List<Autor> autores = autorRepository.findAll().stream()
                    .filter(a -> a.getAnoNascimento() != null && a.getAnoNascimento() <= ano)
                    .filter(a -> a.getAnoFalecimento() == null || a.getAnoFalecimento() >= ano)
                    .toList();

            if (autores.isEmpty()) {
                System.out.println("Nenhum autor encontrado vivo no ano " + ano + ".");
            } else {
                System.out.println("\n--- AUTORES VIVOS EM " + ano + " ---");
                autores.forEach(autor -> System.out.println(autor));
            }
        } else {
            System.out.println("Ano inválido!");
            leitura.nextLine();
        }
    }

    private void listarLivrosPorIdioma() {
        System.out.println("""
                Digite a sigla do idioma para busca:
                es - Espanhol
                en - Inglês
                fr - Francês
                pt - Português
                """);
        System.out.print("Opção: ");
        String idioma = leitura.nextLine().trim().toLowerCase();

        List<Livro> livros = livroRepository.findByIdioma(idioma);
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado para o idioma '" + idioma + "'.");
        } else {
            System.out.println("\n--- LIVROS EM (" + idioma + ") ---");
            livros.forEach(livro -> System.out.println(livro));
        }
    }
}