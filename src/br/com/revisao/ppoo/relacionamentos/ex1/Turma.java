package br.com.revisao.ppoo.relacionamentos.ex1;

import java.util.ArrayList;
import java.util.List;

/**
 * Exemplo de AGREGAÇÃO: Turma possui uma lista de Alunos que também podem existir fora da Turma.
 * Exemplo de ASSOCIAÇÃO simples: Turma tem um Professor (referência), mas o Professor existe sem a Turma.
 */
public class Turma {
    private final String codigo;
    private Professor professor; // associação (1-1 opcional)
    private final List<Aluno> alunos = new ArrayList<>(); // agregação (1-N)

    public Turma(String codigo) { this.codigo = codigo; }

    public void definirProfessor(Professor p) { this.professor = p; }
    public void adicionarAluno(Aluno a) { alunos.add(a); }

    public String getCodigo() { return codigo; }
    public Professor getProfessor() { return professor; }
    public List<Aluno> getAlunos() { return alunos; }

    @Override
    public String toString() {
        return "Turma{" + codigo + ", prof=" + (professor!=null? professor.getNome():"(sem)") + ", alunos=" + alunos + "}";
    }
}
