public interface ICadastro {
    //Quatro quartos
    
    //Cadastrar cliente
    void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep);
   
    //Cadastrar funcionario
    void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario);
    
    //Cadastrar calca
    void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
    
    //Cadastrar camiseta
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);

}
