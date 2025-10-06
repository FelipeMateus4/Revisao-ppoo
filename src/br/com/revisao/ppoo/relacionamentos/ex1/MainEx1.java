package br.com.revisao.ppoo.relacionamentos.ex1;

/**
 * Demonstra:
 *  - Associação: Turma -> Professor (apenas uma referência)
 *  - Agregação: Turma contém lista de Alunos mas Aluno vive sem a Turma
 */
public class MainEx1 {
    public static void main(String[] args) {
        Professor prof = new Professor("Marcos");
        Aluno a1 = new Aluno("Ana");
        Aluno a2 = new Aluno("Bruno");

        Turma t = new Turma("T1");
        t.definirProfessor(prof);
        t.adicionarAluno(a1);
        t.adicionarAluno(a2);

        System.out.println(t);

        // Mostra que aluno continua existindo fora da turma
        System.out.println("Aluno independente: " + a1.getNome());
    }
}
