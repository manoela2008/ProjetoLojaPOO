
import java.util.ArrayList;

public class Estoque {

    private ArrayList<Camiseta> estoqueCamisetas;
    private ArrayList<Calca> estoqueCalcas;

    //Construtor
    public Estoque() {
        this.estoqueCamisetas = new ArrayList<Camiseta>();
        this.estoqueCalcas = new ArrayList<Calca>();
    }
    // Método para adicionar camiseta

    public void adicionarCamiseta(Camiseta camiseta) {
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta" + camiseta.getNome() + " adicionar ao estoque.");
    }

    //Metodo para buscar camiseta por nome
    public Camiseta buscarCamisetaPorNome(String nome) {
        for (Camiseta c : estoqueCamisetas) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }

        }
        return null;
    }
    //Método para consultar estoque camisetas

    public void consultarEstoqueCamisetas() {
        System.out.println("---- Estoque de Camisetas -----");
        if (estoqueCamisetas.isEmpty()) {
            System.out.println("Nenhuma camiseta em estoque.");
        } else {
            for (Camiseta c : estoqueCamisetas) {
                System.out.println(c.exibirDetalhes());
            }
        }
    }

    //Método para repor estoque calca
    public void reporEstoqueCamiseta(String nome, int quantidade) {
        Camiseta c = buscarCamisetaPorNome(nome);
        if (c != null) {
            c.reporEstoque(quantidade);
        } else {
            System.out.println("Camiseta não encontrada no estoque.");
        }
    }
    // Método para adicionar camiseta

    public void adicionarCalca(Calca calca) {
        estoqueCalcas.add(calca);
        System.out.println("Camiseta" + calca.getNome() + " adicionar ao estoque.");
    }

    //Metodo para buscar camiseta por nome
    public Calca buscarCalcaPorNome(String nome) {
        for (Calca c : estoqueCalcas) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    //Método para consultar estoque camisetas
    public void consultarEstoqueCalcas() {
        System.out.println("---- Estoque de Camisetas -----");
        if (estoqueCalcas.isEmpty()) {
            System.out.println("Nenhuma camiseta em estoque.");
        } else {
            for (Calca c : estoqueCalcas) {
                System.out.println(c.exibirDetalhes());
            }
        }
    }

    //Método para repor estoque camiseta
    public void reporEstoqueCalcas(String nome, int quantidade) {
        Calca c = buscarCalcaPorNome(nome);
        if (c != null) {
            c.reporEstoque(quantidade);
        } else {
            System.out.println("Calca não encontrada no estoque.");
        }
    }
}
