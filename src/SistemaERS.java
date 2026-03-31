import java.util.ArrayList;

public class SistemaERS {

    ArrayList<Colaborador> colaboradores = new ArrayList<>();
    ArrayList<Recurso> recursos = new ArrayList<>();
    ArrayList<Alocacao> alocacoes = new ArrayList<>();

    public void cadastrarColaborador(Colaborador c) {
        colaboradores.add(c);
        System.out.println("[OK] Colaborador cadastrado: " + c.nome);
    }

    public Colaborador buscarColaborador(int id) {
        for (Colaborador c : colaboradores) {
            if (c.id == id) return c;
        }
        return null;
    }

    public void exibirColaboradores() {
        System.out.println("===== COLABORADORES =====");
        for (Colaborador c : colaboradores) {
            c.exibir();
        }
    }

    public void cadastrarRecurso(Recurso r) {
        recursos.add(r);
        System.out.println("[OK] Recurso cadastrado: " + r.nomeDoRecurso);
    }

    public Recurso buscarRecurso(int id) {
        for (Recurso r : recursos) {
            if (r.id == id) return r;
        }
        return null;
    }

    public void exibirRecursos() {
        System.out.println("===== RECURSOS =====");
        for (Recurso r : recursos) {
            r.exibir();
        }
    }

    public void alocarRecurso(int colaboradorId, int recursoId) {
        Colaborador colaborador = buscarColaborador(colaboradorId);
        Recurso recurso = buscarRecurso(recursoId);

        if (colaborador == null) {
            System.out.println("[ERRO] Colaborador ID " + colaboradorId + " nao encontrado.");
            return;
        }

        if (!colaborador.ativo) {
            System.out.println("[ERRO] Colaborador " + colaborador.nome + " esta inativo.");
            return;
        }

        if (recurso == null) {
            System.out.println("[ERRO] Recurso ID " + recursoId + " nao encontrado.");
            return;
        }

        if (!recurso.podeSerAlocado()) {
            System.out.println("[ERRO] Recurso \"" + recurso.nomeDoRecurso + "\" nao pode ser alocado.");
            return;
        }

        recurso.disponivel = false;
        alocacoes.add(new Alocacao(colaboradorId, recursoId, "2025-01-01", "Alocacao padrao"));
        System.out.println("[OK] \"" + recurso.nomeDoRecurso + "\" alocado para " + colaborador.nome + ".");
    }

    public void devolverRecurso(int colaboradorId, int recursoId) {
        Recurso recurso = buscarRecurso(recursoId);
        Colaborador colaborador = buscarColaborador(colaboradorId);

        if (recurso == null || colaborador == null) {
            System.out.println("[ERRO] Colaborador ou recurso nao encontrado.");
            return;
        }

        recurso.disponivel = true;
        System.out.println("[OK] \"" + recurso.nomeDoRecurso + "\" devolvido por " + colaborador.nome + ".");
    }

    public void exibirAlocacoes() {
        System.out.println("===== ALOCACOES =====");
        for (Alocacao a : alocacoes) {
            a.exibir();
        }
    }

    public void custoPorColaborador(int colaboradorId) {
        Colaborador colaborador = buscarColaborador(colaboradorId);
        if (colaborador == null) {
            System.out.println("[ERRO] Colaborador nao encontrado.");
            return;
        }

        double total = 0;
        System.out.println("===== RECURSOS DE " + colaborador.nome.toUpperCase() + " =====");
        for (Alocacao a : alocacoes) {
            if (a.colaboradorId == colaboradorId) {
                Recurso r = buscarRecurso(a.recursoId);
                if (r != null) {
                    System.out.println("  - " + r.nomeDoRecurso + ": R$ " + r.valorEstimado);
                    total += r.valorEstimado;
                }
            }
        }
        System.out.println("  TOTAL: R$ " + total);
        System.out.println("==========================================");
    }
}
