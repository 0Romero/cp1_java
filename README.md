# ERS — Employee Resource System

Sistema de gestão de colaboradores e recursos internos corporativos, desenvolvido em Java puro (sem frameworks, sem banco de dados).

---

## Contexto Empresarial

Em empresas de tecnologia, bancos, hospitais e consultorias, o controle de ativos e pessoas é uma necessidade crítica. Departamentos como TI, RH e Facilities precisam saber em tempo real:

- Quem está com qual equipamento
- Se um recurso está disponível para alocação
- O custo total de equipamentos por colaborador
- O que acontece com os recursos quando um colaborador é desligado

Pesquisando como empresas reais lidam com isso, identificamos as seguintes práticas que inspiraram as regras do sistema:

| Prática Real | Como foi implementada no ERS |
|---|---|
| Colaborador começa ativo no onboarding | `ativo = true` no construtor de `Colaborador` |
| Equipamentos premium exigem aprovação | Bloqueio automático para recursos acima de R$ 5.000 |
| Recurso só pode ter um dono por vez | `disponivel = false` ao alocar, `true` ao devolver |
| Inativo não recebe novos ativos | Validação de `ativo` antes de qualquer alocação |
| Custo de TI por colaborador | Método `custoPorColaborador()` no `SistemaERS` |

---

## Diagrama de Classes

```
+------------------+       +------------------+       +------------------+
|   Colaborador    |       |     Alocacao     |       |     Recurso      |
+------------------+       +------------------+       +------------------+
| id: int          |       | colaboradorId    |       | id: int          |
| nome: String     |1----*| recursoId        |*----1| nomeDoRecurso    |
| cargo: String    |       | data: String     |       | categoria: String|
| salario: double  |       | observacao       |       | disponivel: bool |
| ativo: boolean   |       +------------------+       | valorEstimado    |
| dataDeAdmissao   |                                   +------------------+
+------------------+                                   | podeSerAlocado() |
| promover()       |                                   +------------------+
| desligar()       |
| exibir()         |
+------------------+
         |                        |                           |
         +------------------------+---------------------------+
                                  |
                        +---------------------+
                        |     SistemaERS      |
                        +---------------------+
                        | colaboradores[]     |
                        | recursos[]          |
                        | alocacoes[]         |
                        +---------------------+
                        | cadastrarColab()    |
                        | cadastrarRecurso()  |
                        | alocarRecurso()     |
                        | devolverRecurso()   |
                        | buscarColaborador() |
                        | buscarRecurso()     |
                        | exibir...()         |
                        | custoPorColab()     |
                        +---------------------+
```

---

## Regras de Negócio

### Colaborador
- Ao ser criado, sempre começa com `ativo = true`
- Só pode receber recursos se estiver ativo
- Pode ser promovido com novo cargo e salário

### Recurso
- `podeSerAlocado()` retorna `false` se não estiver disponível
- Recursos com valor acima de R$ 5.000 exigem autorização especial e são bloqueados
- Ao ser alocado, `disponivel` muda para `false`
- Ao ser devolvido, `disponivel` volta para `true`

### Alocação
- Só é registrada se colaborador estiver ativo e recurso disponível e dentro do limite de valor
- Armazena colaboradorId, recursoId, data e observação

---

## Inovação: Custo Total de Recursos por Colaborador

O método `custoPorColaborador(int id)` no `SistemaERS` varre todas as alocações do colaborador e soma o valor estimado de cada recurso alocado a ele, exibindo um relatório de custo.

Isso é útil para:
- Auditorias internas de TI
- Controle de custo por centro de custo
- Processos de desligamento (saber o patrimônio em posse do colaborador)

```java
sistema.custoPorColaborador(1);
// Saída:
// ===== RECURSOS DE ANA LIMA =====
//   - Dell XPS 15: R$ 4999.0
//   TOTAL: R$ 4999.0
```

---

## Estrutura do Projeto

```
cp1_java/
├── src/
│   ├── Colaborador.java
│   ├── Recurso.java
│   ├── Alocacao.java
│   ├── SistemaERS.java
│   └── Main.java
└── README.md
```


# Integrantes 

Felipe Bernardes de Almeida - rm 564360
Guilherme Romero Nogueira de Lima = rm 564431
