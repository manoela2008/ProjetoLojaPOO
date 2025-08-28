import java.util.ArrayList;

public class Loja implements ICadastro {

    //Atributos
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;

    //construtor
    public Loja() {
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {

        //Criar o objeto endereco
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);

        //Criar o objeto cliente
        Cliente cliente = new Cliente(nome, cpf, endereco);

        //Adicionar o cliente na lista de clientes
        clientes.add(cliente);

        //mensagem
        System.out.println("Cliente " + nome + "Cadastrado com sucesso.");
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        //Instanciar o endereco
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);

        //Instanciar o Funcionario
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);

        //Adicionar funcionario na lista funcionario
        funcionarios.add(funcionario);

        //Mensagens
        System.out.println("Funcionario " + nome + "cadastrado com sucesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {

        //Instanciar camiseta
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);

        //Chamar o metodo adicionar camiseta que fica dentro do estoque
        estoque.adicionarCamiseta(camiseta);

    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {

        //Instanciar camiseta
        Calca calca = new Calca(nome, preco, tamanho, quantidadeEstoque);

        //Chamar o metodo adicionar calca que fica dentro do estoque
        estoque.adicionarCalca(calca);
    }

    //Metodo realizar venda
    public void realizarVenda(Venda v) {
        v.finalizarVenda(); //Primeiro fanalizamos a venda.

        //Verificar se venda é valida
        if (v.getTotal() > 0) {

            //Adicionar a venda ao hisorico geral da loja
            this.vendas.add(v);

            //Conectamos a venda ao cliente.
            Cliente clienteDaVenda = v.getCliente(); // Obtem o cliente venda/compra

            if (clienteDaVenda != null) {
                clienteDaVenda.adicionarCompra(v); //Adicinar o item venda ao historico do cliente
            }
            System.out.println("Venda registrar com sucesso no historico da loja e do cliente.");
            System.out.println(v.exibirDetalhes());
        }
    }

    //Método para listar funconarios
    public void listarFuncionarios() {
        System.out.println("-----Lista de Funcionarios-----");

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhuma funcionario cadastrado");
        } else {
            for (Funcionario f : funcionarios) {
                System.out.println(f.exibirDetalhes());
            }
        }
    }

    public void listarVendas() {
        System.out.println("-----Lista de Vendas-----");

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhuma Venda cadastrado");
        } else {
            for (Venda v : vendas) {
                System.out.println(v.exibirDetalhes());
            }
        }
    }

    //Medoto para buscar cliente por cpf
    public Cliente buscarClientePorCpf(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }

    public Funcionario buscarFuncionarioPorCpf(String cpf) {
        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(cpf)) {
                return f;
            }
        }
        return null;
    }

    //Método para buscar camiseta e calca por nome e consultar no estoque 
    public Camiseta buscarCamisetaPorNome(String nome) {
        return estoque.buscarCamisetaPorNome(nome);
    }

    public Calca buscarCalcaPorNome(String nome) {
        return estoque.buscarCalcaPorNome(nome);
    }

    public void consultarEstoqueCamisetas() {
        estoque.consultarEstoqueCamisetas();
    }

    public void consultarEstoqueCalcas() {
        estoque.consultarEstoqueCalcas();
    }

    public void reporEstoqueCamiseta(String nome, int quantidade) {
        estoque.reporEstoqueCamiseta(nome, quantidade);
    }

    public void reporEstoqueCalca(String nome, int quantidade) {
        estoque.reporEstoqueCalcas(nome, quantidade);
    }

    void listarClientes() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void listarFuncionario() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
