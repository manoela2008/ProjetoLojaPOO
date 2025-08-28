
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venda {

//Atributos
    private Cliente cliente;
    private Funcionario funcionario;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    
    //adicionar produtos depois
    private LocalDateTime data;
    private double total;

//construtor
    public Venda(Cliente cliente, Funcionario funcionario) {
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.camisetas = new ArrayList<>();
        this.calcas = new ArrayList<>();

        //Adicionar depois produtos
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }

    //Método getter para total cliente e funcionario
    public double getTotal() {
        return this.total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public ArrayList getCalcas() {
        return calcas;
    }

    public ArrayList getCamisetas() {
        return camisetas;
    }

    //Criar depois metodos para adicionar camiseta 
    public void adicionarCamiseta(Camiseta c, int quant) {
        if (c.diminuirEstoque(quant)) {
            for (int i = 0; i < quant; i++) {
                this.camisetas.add(c);
            }
            this.total += c.getPreco() * quant;
            System.out.println(quant + "X" + c.getPreco() + "Adicinada a venda.");
        } else {
            System.out.println("Erro: não tem estoque para" + c.getNome()+". Disponivel"+c.getQuantidadeEstoque());
        }
    }

    //Criar depois metodos para adicionar calça 
    public void adicionarCalca(Calca c, int quant) {
        if (c.diminuirEstoque(quant)) {
            for (int i = 0; i < quant; i++) {
                this.calcas.add(c);
            }
            this.total += c.getPreco() * quant;
            System.out.println(quant + "X" + c.getPreco() + "Adicinada a venda.");
        } else {
            System.out.println("Erro: não tem estoque para" + c.getNome() + ". Disponivel"+c.getQuantidadeEstoque());
        }
    }
//Método exibir detalhes

    public String exibirDetalhes() {
        //Formatar a data para o padrao brasileiro
        String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/mm/yyyy HH:mm:ss"));

        //Cabecalho do recibo
        String recibo = "==== RECIBO D EVENDA ====\n";
        recibo += "Data: " + dataFormatada + "\n";
        recibo += "Cliente: " + cliente.getNome() + "\n";
        recibo += "Funcionario: " + funcionario.getNome() + "\n";
        recibo += "-----------------\n";
        recibo += "itens:\n";

        //Verificar se tem algum item
        if (camisetas.isEmpty() && calcas.isEmpty()) {
            recibo += "Sem itens na venda.\n";

        } else {
//Adicionar cada cmiseta no recibo
            for (Camiseta camiseta : camisetas) {
                recibo += " Camiseta: " + camiseta.getNome() + "-R$ " + String.format("%.2f", camiseta.getPreco()) + "\n";
            }

        }
        return recibo;
    }
    //Método para finalizar a venda

    public void finalizarVenda() {
        if (this.total > 0) {
            System.out.println(" Venda finalizada: Total: R$" + String.format("%.2f", total) + "\n");
        } else {
            System.out.println("Venda cancelada pois nenhumitem adicionado.");
        }
    }
}
