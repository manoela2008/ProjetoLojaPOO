
public abstract class Produto {
    //Atributos- Nome, preco, tamanho e quantidadeEstoque

    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantidadeEstoque;

    //Contrutor
    public Produto(String nome, double preco, String tamanho, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.tamanho = tamanho;
        this.quantidadeEstoque = quantidadeEstoque;

    }

    //Getters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    //Método para diminuir estoque
    public boolean diminuirEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidadeEstoque) {
            int novoEstoque = this.quantidadeEstoque - quantidade;
            this.setQuantidadeEstoque(novoEstoque);
            return true;
        } else {
            System.out.println(" Erro: quantidade deve ser menor que zero.");
            return false;
        }
    }

    //Método para repor estoque
    public void reporEstoque(int quantidade) {
        if (quantidade > 0) {
            int novoEstoque = this.quantidadeEstoque + quantidade;
            this.setQuantidadeEstoque(novoEstoque);
        } else {
            System.out.println("Erro: a quantidade deve ser maior do que zero.");
        }
    }

    //Método para exibir Detalhes
    public String exibirDetalhes() {
        return "Poduto:" + nome + ", Preco R$:" + String.format("%.2f", preco) + ", Tamanho: " + tamanho + ",Estoque:" + quantidadeEstoque;
    }
}
