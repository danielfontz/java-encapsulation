public class Funcionario {
    // 1. Atributos privados
    private double salarioBase;
    private double encargos;
    private double beneficios;
    private double descontos;

    // 2. Métodos set() e get() para todos os atributos
    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getEncargos() {
        return encargos;
    }

    public void setEncargos(double encargos) {
        this.encargos = encargos;
    }

    public double getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(double beneficios) {
        this.beneficios = beneficios;
    }

    public double getDescontos() {
        return descontos;
    }

    public void setDescontos(double descontos) {
        this.descontos = descontos;
    }

    // 3. Dois métodos de cálculo
    public double calcularCustoBruto() {
        // Custo Bruto = Salário Base + Encargos + Benefícios
        return this.salarioBase + this.encargos + this.beneficios;
    }

    public double calcularCustoFinal() {
        // Custo Final = Custo Bruto - Descontos
        return calcularCustoBruto() - this.descontos;
    }
}