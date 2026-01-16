package com.biblioteca;

import com.biblioteca.enums.StatusExemplar;
import com.biblioteca.enums.TipoUsuario;
import com.biblioteca.model.*;

/**
 * Classe de exemplo demonstrando o uso do sistema de biblioteca
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Sistema de Gerenciamento de Biblioteca ===\n");

        // Criando uma biblioteca
        Biblioteca biblioteca = new Biblioteca(1, "Biblioteca Central",
                "Rua das Flores, 123", "(11) 1234-5678");
        System.out.println("Biblioteca criada: " + biblioteca.getNome());

        // Criando autores
        Autor autor1 = new Autor(1, "Machado de Assis", "Brasileiro",
                "Escritor brasileiro, considerado o maior nome da literatura nacional");
        Autor autor2 = new Autor(2, "Clarice Lispector", "Brasileira",
                "Uma das mais importantes escritoras brasileiras do século XX");
        System.out.println("\nAutores cadastrados:");
        System.out.println("- " + autor1.getNome());
        System.out.println("- " + autor2.getNome());

        // Criando editora
        Editora editora = new Editora(1, "Companhia das Letras",
                "12.345.678/0001-90", "São Paulo - SP", "(11) 9876-5432");
        System.out.println("\nEditora cadastrada: " + editora.getNome());

        // Criando livros
        Livro livro1 = new Livro("978-85-359-0277-1", "Dom Casmurro",
                1899, 5, 256);
        livro1.adicionarAutor(autor1);
        livro1.setEditora(editora);

        Livro livro2 = new Livro("978-85-359-0319-8", "A Hora da Estrela",
                1977, 3, 88);
        livro2.adicionarAutor(autor2);
        livro2.setEditora(editora);

        System.out.println("\nLivros cadastrados:");
        System.out.println("- " + livro1.getTitulo() + " (" + livro1.getAnoPublicacao() + ")");
        System.out.println("- " + livro2.getTitulo() + " (" + livro2.getAnoPublicacao() + ")");

        // Criando exemplares
        Exemplar exemplar1 = new Exemplar(1, "EX-001-2024", "Estante A, Prateleira 1");
        exemplar1.setLivro(livro1);
        biblioteca.cadastrarExemplar(exemplar1);

        Exemplar exemplar2 = new Exemplar(2, "EX-002-2024", "Estante A, Prateleira 1");
        exemplar2.setLivro(livro1);
        biblioteca.cadastrarExemplar(exemplar2);

        Exemplar exemplar3 = new Exemplar(3, "EX-003-2024", "Estante B, Prateleira 2");
        exemplar3.setLivro(livro2);
        biblioteca.cadastrarExemplar(exemplar3);

        System.out.println("\nExemplares cadastrados no acervo:");
        for (Exemplar ex : biblioteca.consultarAcervo()) {
            System.out.println("- " + ex.getCodigoExemplar() + " - " +
                    ex.getLivro().getTitulo() + " [" + ex.getStatus().getDescricao() + "]");
        }

        // Criando usuários
        Usuario aluno = new Usuario(1, "João Silva", "2024001",
                "joao.silva@email.com", "(11) 98765-4321", TipoUsuario.ALUNO);
        Usuario professor = new Usuario(2, "Maria Santos", "PROF001",
                "maria.santos@email.com", "(11) 91234-5678", TipoUsuario.PROFESSOR);

        System.out.println("\nUsuários cadastrados:");
        System.out.println("- " + aluno.getNome() + " (" + aluno.getTipo().getDescricao() + ")");
        System.out.println("- " + professor.getNome() + " (" + professor.getTipo().getDescricao() + ")");

        // Realizando um empréstimo
        System.out.println("\n=== Realizando Empréstimo ===");
        Emprestimo emprestimo1 = new Emprestimo(1, aluno, exemplar1);
        aluno.adicionarEmprestimo(emprestimo1);
        exemplar1.emprestar();

        System.out.println("Empréstimo realizado:");
        System.out.println("- Usuário: " + emprestimo1.getUsuario().getNome());
        System.out.println("- Livro: " + emprestimo1.getExemplar().getLivro().getTitulo());
        System.out.println("- Data de retirada: " + emprestimo1.getDataRetirada());
        System.out.println("- Data de devolução prevista: " + emprestimo1.getDataDevolucaoPrevista());
        System.out.println("- Prazo: " + aluno.getTipo().getDiasEmprestimo() + " dias");

        // Realizando uma reserva
        System.out.println("\n=== Realizando Reserva ===");
        Reserva reserva1 = new Reserva(1, professor, livro2);
        professor.realizarReserva(reserva1);

        System.out.println("Reserva realizada:");
        System.out.println("- Usuário: " + reserva1.getUsuario().getNome());
        System.out.println("- Livro: " + reserva1.getLivro().getTitulo());
        System.out.println("- Data de solicitação: " + reserva1.getDataSolicitacao());
        System.out.println("- Data de expiração: " + reserva1.getDataExpiracao());
        System.out.println("- Status: " + reserva1.getStatus().getDescricao());

        // Consultando disponibilidade
        System.out.println("\n=== Consultando Disponibilidade ===");
        System.out.println("Livro: " + livro1.getTitulo());
        System.out.println("Disponível: " + (livro1.consultarDisponibilidade() ? "Sim" : "Não"));
        System.out.println("Exemplares disponíveis: " + livro1.getQuantidadeDisponivel() +
                "/" + livro1.getQuantidadeTotal());

        // Renovando empréstimo
        System.out.println("\n=== Renovando Empréstimo ===");
        boolean renovado = emprestimo1.renovar();
        if (renovado) {
            System.out.println("Empréstimo renovado com sucesso!");
            System.out.println("Nova data de devolução: " + emprestimo1.getDataDevolucaoPrevista());
            System.out.println("Número de renovações: " + emprestimo1.getNumeroRenovacoes());
        }

        // Estatísticas da biblioteca
        System.out.println("\n=== Estatísticas da Biblioteca ===");
        System.out.println(biblioteca.obterEstatisticas());

        // Devolvendo um livro
        System.out.println("\n=== Devolvendo Livro ===");
        emprestimo1.devolver();
        System.out.println("Livro devolvido!");
        System.out.println("Data de devolução efetiva: " + emprestimo1.getDataDevolucaoEfetiva());
        System.out.println("Status do empréstimo: " + emprestimo1.getStatus().getDescricao());
        System.out.println("Multa: R$ " + String.format("%.2f", emprestimo1.calcularMulta()));
        System.out.println("Status do exemplar: " + exemplar1.getStatus().getDescricao());

        System.out.println("\n=== Fim da Demonstração ===");
    }
}
