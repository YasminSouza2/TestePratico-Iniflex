import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //ArrayList mantém por padrão a ordem da inserção
        //3.1
        List<Funcionario> funcionarios = new ArrayList<>(); //optei por ArrayList por ser mais eficiente em memória do que LinkedList.
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        //3.2 Remover o funcionário “João” da lista.
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        //3.4 Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
        for (Funcionario f : funcionarios) {
            f.aumentarSalario(BigDecimal.valueOf(0.10)); //3.4
        }

        //3.5 Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        Map<String, List<Funcionario>> porFuncao = new LinkedHashMap<>(); //3.5
        for (Funcionario f : funcionarios) {
            String funcao = f.getFuncao();
            porFuncao.putIfAbsent(funcao, new ArrayList<>());
            porFuncao.get(funcao).add(f);
        }

        //3.6 Imprimir os funcionários, agrupados por função.
        for (String funcao : porFuncao.keySet()) {
            System.out.println("Função: " + funcao);
            porFuncao.get(funcao).forEach(f -> System.out.println(f));
            System.out.println();
        }

        //3.8 Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println("Aniversariantes do mês 10 e 12: " + f);
            }
        }

        // 3.9 Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
        Collections.sort(funcionarios, new Comparator<Funcionario>() {
            public int compare(Funcionario f1, Funcionario f2) {
                Integer idadeF1 = Period.between(f1.getDataNascimento(), LocalDate.now()).getYears();
                Integer idadeF2 = Period.between(f2.getDataNascimento(), LocalDate.now()).getYears();
                return idadeF2.compareTo(idadeF1);
            }
        });

        System.out.println();
        System.out.println("Maior idade: " +Period.between(funcionarios.getFirst().getDataNascimento(),LocalDate.now()).getYears());
        System.out.println("Funcionário mais jovem: " + funcionarios.getFirst().getNome());
        System.out.println();

        // 3.10 Imprimir a lista de funcionários por ordem alfabética.
        Collections.sort(funcionarios, new Comparator<Funcionario>() {
            public int compare(Funcionario f1, Funcionario f2) {
                return f1.getNome().compareToIgnoreCase(f2.getNome());
            }
        });

        // 3.11 Imprimir o total dos salários dos funcionários.
        BigDecimal totalSalarios = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            totalSalarios = totalSalarios.add(f.getSalario());
        }

        System.out.println("Lista de funcionários em ordem alfabética:");
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }

        System.out.println("\nTotal de salários: R$ " + totalSalarios);

        // 3.12 Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\nSalários em relação ao salário mínimo (R$ 1.212,00):");
        for (Funcionario f : funcionarios) {
            BigDecimal qtdeSalariosMin = f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_DOWN);
            System.out.println(f.getNome() + " ganha " + qtdeSalariosMin + " salários mínimos");
        }
    }
}