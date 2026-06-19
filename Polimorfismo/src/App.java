import javax.swing.JOptionPane;
import model.Funcionario;
import model.Gerente;
import services.ControleDeAumento;

public class App {

    public static void main(String[] args) {

        ControleDeAumento controle = new ControleDeAumento();

        // GERENTE
        Gerente gerente = new Gerente();

        gerente.setNome(
            JOptionPane.showInputDialog("Nome do gerente:")
        );

        gerente.setCpf(
            JOptionPane.showInputDialog("CPF do gerente:")
        );

        gerente.setSalario(
            Double.parseDouble(
                JOptionPane.showInputDialog("Salário do gerente:")
            )
        );

        gerente.setMatricula(
            JOptionPane.showInputDialog("Matrícula do gerente:")
        );

        // FUNCIONÁRIO
        Funcionario funcionario = new Funcionario();

        funcionario.setNome(
            JOptionPane.showInputDialog("Nome do funcionário:")
        );

        funcionario.setCpf(
            JOptionPane.showInputDialog("CPF do funcionário:")
        );

        funcionario.setSalario(
            Double.parseDouble(
                JOptionPane.showInputDialog("Salário do funcionário:")
            )
        );

        // REGISTRA AUMENTOS
        controle.registrar(gerente);
        controle.registrar(funcionario);

        // EXIBE RESULTADOS
        String mensagem =
            "Aumento do gerente: R$ " + "%.2f".formatted(gerente.aumentarSalario()) +
            "\nAumento do funcionário: R$ " + "%.2f".formatted(funcionario.aumentarSalario()) +
            "\nTotal de aumento: R$ " + "%.2f".formatted(controle.getTotalDeAumento());

        JOptionPane.showMessageDialog(null, mensagem);
    }
}