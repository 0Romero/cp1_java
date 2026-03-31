public class Colaborador {

    int id;
    String nome;
    String cargo;
    double salario;
    boolean ativo;
    String dataDeAdmissao;

    public Colaborador(int id, String nome, String cargo, double salario, String dataDeAdmissao) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.dataDeAdmissao = dataDeAdmissao;
        this.ativo = true;
    }

    public void promover(String novoCargo, double novoSalario) {
        this.cargo = novoCargo;
        this.salario = novoSalario;
        System.out.println("[PROMOCAO] " + nome + " promovido para " + novoCargo + " com salario R$ " + novoSalario);
    }

    public void desligar() {
        this.ativo = false;
        System.out.println("[DESLIGAMENTO] " + nome + " foi desativado.");
    }

    public void exibir() {
        System.out.println("--- Colaborador ---");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario: R$ " + salario);
        System.out.println("Ativo: " + ativo);
        System.out.println("Admissao: " + dataDeAdmissao);
        System.out.println("-------------------");
    }
}
