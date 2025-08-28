public class Camiseta extends Produto{
    //Construtor
    public Camiseta(String nome, double preco, String tamanho, int quantidadeEstoque){
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    //exibir detalhes
    public String exibirDetalhes() {
        return"camiseta: "+super.exibirDetalhes();
    }
    
    //Getter
    public double getPreco(){
        return preco;
    }

    public String getNome(){
    return nome;
    }
    
    public int getQuantidadeEstoque(){
        return quantidadeEstoque;
    }

}
