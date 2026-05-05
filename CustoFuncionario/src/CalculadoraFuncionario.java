import javax.swing.JOptionPane;

public class CalculadoraFuncionario {
    public static void main(String[] args) {
        // Instanciando a classe Funcionario
        Funcionario funcionario = new Funcionario();

        try {
            // 4. Solicita todos os dados via JOptionPane e usa os setters
            String inputSalario = JOptionPane.showInputDialog("Informe o valor do Salário Base:");
            funcionario.setSalarioBase(Double.parseDouble(inputSalario));

            String inputEncargos = JOptionPane.showInputDialog("Informe o valor dos Encargos (INSS, FGTS, etc.):");
            funcionario.setEncargos(Double.parseDouble(inputEncargos));

            String inputBeneficios = JOptionPane.showInputDialog("Informe o valor dos Benefícios (VR, VT, etc.):");
            funcionario.setBeneficios(Double.parseDouble(inputBeneficios));

            String inputDescontos = JOptionPane.showInputDialog("Informe o valor dos Descontos (faltas, atrasos, etc.):");
            funcionario.setDescontos(Double.parseDouble(inputDescontos));

            // 4. Chama os métodos de cálculo
            double custoBruto = funcionario.calcularCustoBruto();
            double custoFinal = funcionario.calcularCustoFinal();

            // 4. Exibe os resultados com JOptionPane
            String mensagem = String.format(
                "=== Resumo do Custo do Funcionário ===\n\n" +
                "Salário Base: R$ %.2f\n" +
                "Encargos: R$ %.2f\n" +
                "Benefícios: R$ %.2f\n" +
                "Descontos: R$ %.2f\n" +
                "--------------------------------------\n" +
                "Custo Bruto: R$ %.2f\n" +
                "Custo Final: R$ %.2f", 
                funcionario.getSalarioBase(), 
                funcionario.getEncargos(), 
                funcionario.getBeneficios(), 
                funcionario.getDescontos(), 
                custoBruto, 
                custoFinal
            );

            JOptionPane.showMessageDialog(null, mensagem, "Resultado", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            // Tratamento de erro caso o usuário digite texto em vez de números
            JOptionPane.showMessageDialog(null, "Erro: Por favor, digite apenas valores numéricos.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }
}