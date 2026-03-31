public class Main {

    public static void main(String[] args) {

        SistemaERS sistema = new SistemaERS();

        sistema.cadastrarColaborador(new Colaborador(1, "Ana Lima", "Analista", 7500.00, "2024-03-01"));
        sistema.cadastrarColaborador(new Colaborador(2, "Carlos Mendes", "Engenheiro", 9800.00, "2023-06-15"));
        sistema.cadastrarColaborador(new Colaborador(3, "Julia Rocha", "Designer", 6200.00, "2024-01-10"));

        sistema.cadastrarRecurso(new Recurso(101, "Dell XPS 15", "Notebook", 4999.00));
        sistema.cadastrarRecurso(new Recurso(102, "MacBook Pro", "Notebook", 12500.00));
        sistema.cadastrarRecurso(new Recurso(103, "Monitor LG 27", "Monitor", 2800.00));
        sistema.cadastrarRecurso(new Recurso(104, "iPhone 15", "Celular", 4800.00));
        sistema.cadastrarRecurso(new Recurso(105, "Headset Sony", "Headset", 1800.00));

        System.out.println();
        sistema.exibirColaboradores();
        sistema.exibirRecursos();

        System.out.println("===== REALIZANDO ALOCACOES =====");
        sistema.alocarRecurso(1, 101);
        sistema.alocarRecurso(2, 103);
        sistema.alocarRecurso(3, 105);
        sistema.alocarRecurso(1, 102);
        sistema.alocarRecurso(2, 101);

        System.out.println();
        sistema.exibirAlocacoes();

        System.out.println("===== PROMOCAO =====");
        Colaborador carlos = sistema.buscarColaborador(2);
        carlos.promover("Tech Lead", 14000.00);

        System.out.println("===== DEVOLUCAO =====");
        sistema.devolverRecurso(3, 105);

        System.out.println();
        sistema.custoPorColaborador(1);
        sistema.custoPorColaborador(2);

        System.out.println("===== DESLIGAMENTO =====");
        Colaborador ana = sistema.buscarColaborador(1);
        ana.desligar();
        sistema.alocarRecurso(1, 104);
    }
}
