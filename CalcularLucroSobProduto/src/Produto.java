public class Produto {
    private String id;
    private String nome;
    private double custo;
    private double preço;
    private int unVendidas;

    // Construtor
    public Produto() {
    }

    // Getter e Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }

    public double getPreço() {
        return preço;
    }

    public void setPreço(double preço) {
        this.preço = preço;
    }

    public int getUnVendidas() {
        return unVendidas;
    }

    public void setUnVendidas(int unVendidas) {
        this.unVendidas = unVendidas;
    }
    
}
