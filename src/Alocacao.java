public class Alocacao {

    int colaboradorId;
    int recursoId;
    String data;
    String observacao;

    public Alocacao(int colaboradorId, int recursoId, String data, String observacao) {
        this.colaboradorId = colaboradorId;
        this.recursoId = recursoId;
        this.data = data;
        this.observacao = observacao;
    }

    public void exibir() {
        System.out.println("--- Alocacao ---");
        System.out.println("Colaborador ID: " + colaboradorId);
        System.out.println("Recurso ID: " + recursoId);
        System.out.println("Data: " + data);
        System.out.println("Observacao: " + observacao);
        System.out.println("----------------");
    }
}
