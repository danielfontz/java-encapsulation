import javax.swing.JOptionPane;

public class ControleAlunos {

    public static void main(String[] args) {
        double media;
        Aluno aluno;
        aluno = new Aluno();
        aluno.setRa(JOptionPane.showInputDialog("Digite o RA:"));
        aluno.setNome(JOptionPane.showInputDialog("Digite o Nome do Aluno:"));
        aluno.setDisciplina(JOptionPane.showInputDialog("Digite a disciplina:"));
        aluno.setAv1(Double.parseDouble(JOptionPane.showInputDialog("Digite a Aval. 1:"))); // Nota 1
        aluno.setAv2(Double.parseDouble(JOptionPane.showInputDialog("Digite a Aval. 2:"))); // Nota 2
        media = (aluno.getAv1() + aluno.getAv2()) / 2; // Calc Média
        JOptionPane.showMessageDialog(null, aluno.getNome() + " | " + aluno.getDisciplina() + " = " + media);
    }
    
}
