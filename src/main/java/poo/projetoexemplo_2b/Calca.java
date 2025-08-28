public class Calca extends Produto {

//Construtor    
    public Calca(String nome, double preco, String tamanho, int quantidadeEstoque){
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    //exibir detalhes
    public String exibirDetalhes() {
        return"Calca: "+super.exibirDetalhes();
    }
}
