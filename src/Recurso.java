public class Recurso {

    int id;
    String nomeDoRecurso;
    String categoria;
    boolean disponivel;
    double valorEstimado;

    public Recurso(int id, String nomeDoRecurso, String categoria, double valorEstimado) {
        this.id = id;
        this.nomeDoRecurso = nomeDoRecurso;
        this.categoria = categoria;
        this.valorEstimado = valorEstimado;
        this.disponivel = true;
    }

    public boolean podeSerAlocado() {
        if (!disponivel) {
            return false;
        }
        if (valorEstimado > 5000) {
            System.out.println("[AVISO] Recurso \"" + nomeDoRecurso + "\" custa R$ " + valorEstimado
                    + " e exige autorizacao especial.");
            return false;
        }
        return true;
    }

    public void exibir() {
        System.out.println("--- Recurso ---");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nomeDoRecurso);
        System.out.println("Categoria: " + categoria);
        System.out.println("Disponivel: " + disponivel);
        System.out.println("Valor: R$ " + valorEstimado);
        System.out.println("---------------");
    }
}
