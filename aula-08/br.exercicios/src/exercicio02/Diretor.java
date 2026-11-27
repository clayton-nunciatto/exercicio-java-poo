package exercicio02;

/*
 * Erro de compilação ao NÃO implementar calcularSalario() em Diretor:
 *
 * Error: Diretor is not abstract and does not override abstract method calcularSalario() in Funcionario
 * (ou no Eclipse/VS Code: "The type Diretor must implement the inherited abstract method Funcionario.calcularSalario()")
 */
public class Diretor extends Funcionario {
    public Diretor(String nome, String matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    // Se você descomentar o método abaixo, o código volta a compilar:
    //@Override
    // public double calcularSalario() {
    //	 return salarioBase * 1.50;
     }
}