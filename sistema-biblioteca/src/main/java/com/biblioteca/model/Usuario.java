package com.biblioteca.model;

import com.biblioteca.enums.TipoUsuario;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe que representa um usuário da biblioteca
 */
public class Usuario {
    private int id;
    private String nome;
    private String matricula;
    private String email;
    private String telefone;
    private TipoUsuario tipo;
    private List<Reserva> reservas;
    private List<Emprestimo> emprestimos;

    public Usuario() {
        this.reservas = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public Usuario(int id, String nome, String matricula, String email, String telefone, TipoUsuario tipo) {
        this.id = id;
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
        this.telefone = telefone;
        this.tipo = tipo;
        this.reservas = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    /**
     * Realiza uma reserva de livro para o usuário
     * 
     * @param reserva Reserva a ser adicionada
     * @return true se a reserva foi realizada com sucesso
     */
    public boolean realizarReserva(Reserva reserva) {
        if (reserva != null && !this.reservas.contains(reserva)) {
            this.reservas.add(reserva);
            return true;
        }
        return false;
    }

    /**
     * Consulta os empréstimos do usuário
     * 
     * @return Lista de empréstimos
     */
    public List<Emprestimo> consultarEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    /**
     * Consulta os empréstimos ativos do usuário
     * 
     * @return Lista de empréstimos ativos
     */
    public List<Emprestimo> consultarEmprestimosAtivos() {
        return emprestimos.stream()
                .filter(e -> e.getDataDevolucaoEfetiva() == null)
                .collect(Collectors.toList());
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public void setTipo(TipoUsuario tipo) {
        this.tipo = tipo;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(List<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        if (!this.emprestimos.contains(emprestimo)) {
            this.emprestimos.add(emprestimo);
        }
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", tipo=" + tipo +
                '}';
    }
}
