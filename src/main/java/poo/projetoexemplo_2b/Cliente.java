import java.util.ArrayList;

public class Cliente extends Pessoa {
    
//Atributos adicional
    private ArrayList<Venda> historicoCompras;
    
//Construtor
    public Cliente(String nome, String cpf, Endereco endereco){
        
        super(nome, cpf, endereco);
        this.historicoCompras = new
          ArrayList<Venda>();  
    }
    //Método para adicionar compra
    public void adicionarCompra(Venda venda){
    historicoCompras.add(venda);
    }
    //Método para listar compras.
    public void listarCompras(){
        System.out.println("Histórico de compras de "+getNome()+":");
    if(historicoCompras.isEmpty()){
        System.out.println("Nenhuma compra registrar.");
    }else{
        for(Venda venda : historicoCompras){
            System.out.println(venda.exibirDetalhes());
        }
    }
}
 //Método exibir detalhes
    public String exibirDetalhes(){
        return super.exibirDetalhes()+ ",Numero de compras: "+historicoCompras.size();
    }
}
