package br.com.faculdade.main;
import br.com.faculdade.model.Aluno;
import br.com.faculdade.model.Professor;
import br.com.faculdade.model.Disciplina;


public class Main {

    public static void main(String[] args) {


        Professor professor = new Professor(
                "Welligton Menezes",
                "293.230.047-23",
                "Estrutura de Dados"
        );
        Disciplina disciplina = new Disciplina(
                "POO",
                60,
                professor
        );
        Aluno aluno = new Aluno(
                "João Batista",
                "823.192.192-80",
                "1831397"
        );


        System.out.println("------------------------------------------------");
        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Disciplina: " + disciplina.getNome());
        System.out.println("Professor: " + disciplina.getProfessor().getNome());
        System.out.println("------------------------------------------------");
    }
}