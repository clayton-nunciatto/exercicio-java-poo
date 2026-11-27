package exercicio01;

public class Escola {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Ana", "111.111.111-11", 19, "MAT-01");
        a1.setNotas(8.5, 9.0, 7.5);

        Aluno a2 = new Aluno("Bruno", "222.222.222-22", 17, "MAT-02");
        a2.setNotas(6.0, 7.0, 8.0);

        Professor prof = new Professor("Carlos", "333.333.333-33", 42, 5500.0);

        System.out.println(a1);
        System.out.println(a2);
        System.out.println(prof);
    }
}