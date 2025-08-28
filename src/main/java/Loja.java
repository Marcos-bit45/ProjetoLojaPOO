
import java.util.ArrayList;

public class Loja implements ICadastro {
//ATRIBUTOS

    private ArrayList clientes;
    private ArrayList funcionarios;
    private ArrayList vendas;
    private Estoque estoque;

//CONSTRUTOR
    public Loja() {
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep) {
//CRIAR O OBJETO ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
//CRIAR OBJETO CLIENTE
        Cliente cliente = new Cliente(nome, cpf, endereco);
//ADICIONAR O CLIENTE NA LISTA DE CLIENTES
        clientes.add(cliente);
//MENSAGEM
        System.out.println("Cliente " + nome + "cadastro com sucesso.");

    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
//INSTACIAR O ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
//INTANCIAR FUNCIONARIO
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);
//ADICIONAR FUNCIONARIO NA LISTA FUNCIONARIOS
        funcionarios.add(funcionario);
//MENSAGEM
        System.out.println("Funcionario " + nome + "cadastrar com sucesso");

    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
//INSTANCIA A CAMISETA
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);
//CHAMAR O METODO ADICIONAR CAMISETA QUE FICA DENTRO DO ESTOQUE
        estoque.adicionarCamisetas(camiseta);

    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
//INSTANCIA A CALÇA
        Calca calca = new Calca(nome, preco, tamanho, quantidadeEstoque);
//CHAMAR O METODO ADICIONAR CALCA QUE FICA DENTRO DO ESTOQUE
        calca.adicionarCalca(calca);
    }

//METODO REALIZAR VENDA
    public void realizarVenda(Venda v) {
        v.finalizarVenda(); //primeiro finalizamos a venda
//VERIFICAR SE A VENDA É VALIDA
        if (v.getTotal() > 0) {
//Adicionar a venda ao historico do clinte
            this.vendas.add(v);
//conectamos a venda ao cliente.
            Cliente clienteDaVenda = v.getCliente();
//obter o cliente da venda/compra
            if (clienteDaVenda != null) {
                clienteDaVenda.adicionarCompra(v);
            }

            System.out.println("Venda registrado com sucesso historico de loja e do cliente.");
            System.out.println(v.exibirDetalhes());
        }

    }
//MÉTODO PARA LISTAR CLIENTES

    public void listarClientes() {
        System.out.println("---Lista de Clientes---");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c.exibirDetalhes());
            }
        }
    }
//METODO PARA LISTAR FUNCIONARIO

    public void listarFuncionarios() {
        System.out.println("---Lista de Funcionario---");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastro");
        } else {
            for (Funcionario f : funcionarios) {
                System.out.println(f.exibirDetalhes());
            }
        }
    }
//LISTAR PARA LISTA VENDAS

    public void listarVendas() {
        System.out.println("---Historico de Vendas da loja---");
        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda registrada.");
        }  {
            
        }
    
else

    void CadastrarFuncionario(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void reporEstoqueCamiseta(String nome, int qtd) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void repoEstoqueCalca(String nome, int qtd) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Cliente buscarClientePorCpf(String cpfCliente) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
