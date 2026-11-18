package oo.composicao;

import java.util.ArrayList;
import java.util.List;

class Aluno {
    String nome;
    List<Curso> cursos = new ArrayList<>();

    Aluno (String nome) {
        this.nome = nome;
    }

    void adicionarCurso (Curso curso) {
        this.cursos.add(curso);
        curso.alunos.add(this);
    }

    public String toString() {
        return "O meu nome é " + this.nome;
    }
}