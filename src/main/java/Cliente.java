
import java.util.ArrayList;

public class Cliente extends Pessoa {
//ATRIBUTO ADICIONAL

    private ArrayList historicoCompras;
//CONSTRUTOR

    public Cliente(String nome, String cpf, Endereco endereco) {
        super(nome, cpf, endereco);
        this.historicoCompras = new ArrayList();
    }
//MÉTODO PARA ADICIONAR COMPRA

    public void adicionarCompra(Venda venda) {
        historicoCompras.add(venda);
    }
//MÉTODO PARA LISTAR COMPRAS

    public void listarCompras() {
        System.out.println("Historico de compras de " + getNome() + ":");
        if (historicoCompras.isEmpty()) {
            System.out.println("Nenhuma compra registrada.");
        } else {
            for (Object venda : historicoCompras) {
                System.out.println(venda.exibirDetalhes());
            }
        }
    }
//METODO EXIBIR DETALHES

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + ", Numero de compras: " + historicoCompras.size();
    }

}
