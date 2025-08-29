import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); //Aqui a informação de data no formato dd/mm/aaaa.
        NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        return "Funcionario{" +
                "nome = " + getNome() + //inclui manualmente nome e dataNascimento da classe Pessoa
                " dataNascimento = " + getDataNascimento() +
                " salario = " + formatadorMoeda.format(salario)  +
                ", funcao ='" + funcao + '\'' +
                '}';
    }

    public void aumentarSalario(BigDecimal percentual) { //3.4
        this.salario = this.salario.add(this.salario.multiply(percentual));
    }
}
