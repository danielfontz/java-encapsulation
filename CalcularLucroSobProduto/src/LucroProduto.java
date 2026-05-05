import javax.swing.JOptionPane;

public class LucroProduto {

    public static void main(String[] args) {
        double lucroDeVenda;

        Produto produto;
        produto = new Produto();

        produto.setId(JOptionPane.showInputDialog("Id do produto:"));
        produto.setNome(JOptionPane.showInputDialog("Nome do produto:"));
        produto.setCusto(Double.parseDouble(JOptionPane.showInputDialog("Custo do produto:")));
        produto.setPreço(Double.parseDouble(JOptionPane.showInputDialog("Preço de venda do produto:")));
        produto.setUnVendidas(Integer.parseInt(JOptionPane.showInputDialog("Unidades vendidas do produto:")));

        lucroDeVenda = ((produto.getPreço() * produto.getUnVendidas()) - (produto.getCusto() * produto.getUnVendidas()));
        JOptionPane.showMessageDialog(null, produto.getNome() + " | Un. Vendidas: " + produto.getUnVendidas() + " | Lucro das Vendas: R$ " + lucroDeVenda);

    }
    
}