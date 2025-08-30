import model.Funcionario;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class Principal {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        //  Inserir funcionários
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

        //  Remover João
        for (Iterator<Funcionario> it = funcionarios.iterator(); it.hasNext();) {
            Funcionario f = it.next();
            if (f.getNome().equalsIgnoreCase("João")) {
                it.remove();
            }
        }

        // Formatadores
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormat df = new DecimalFormat("#,##0.00");

        // Imprimir formatado
        for (Funcionario f : funcionarios) {
            System.out.println(f.getNome() + " | " +
                    f.getDataNascimento().format(dtf) + " | " +
                    df.format(f.getSalario()) + " | " +
                    f.getFuncao());
        }

        //  Aumento de 10%
        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal("1.10"));
            f.setSalario(novoSalario);
        }

        //  Agrupar por função
        Map<String, List<Funcionario>> porFuncao = new HashMap<>();
        for (Funcionario f : funcionarios) {
            if (!porFuncao.containsKey(f.getFuncao())) {
                porFuncao.put(f.getFuncao(), new ArrayList<>());
            }
            porFuncao.get(f.getFuncao()).add(f);
        }

        // Imprimir agrupados
        for (String funcao : porFuncao.keySet()) {
            System.out.println("Função: " + funcao);
            for (Funcionario f : porFuncao.get(funcao)) {
                System.out.println(" - " + f.getNome());
            }
        }

        //  Aniversariantes meses 10 e 12
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println("Aniversariante: " + f.getNome() + " | " + f.getDataNascimento().format(dtf));
            }
        }

        // Funcionário mais velho
        Funcionario maisVelho = funcionarios.get(0);
        for (Funcionario f : funcionarios) {
            if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = f;
            }
        }
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.println("Mais velho: " + maisVelho.getNome() + " | Idade: " + idade);

        // Ordem alfabética
        Collections.sort(funcionarios, Comparator.comparing(Funcionario::getNome));
        System.out.println("\n--- Lista em ordem alfabética ---");
        for (Funcionario f : funcionarios) {
            System.out.println(f.getNome());
        }

        // Total salários
        BigDecimal totalSalarios = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            totalSalarios = totalSalarios.add(f.getSalario());
        }
        System.out.println("Total salários: " + df.format(totalSalarios));

        //  Quantos salários mínimos
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtd + " salários mínimos");
        }
    }
}
