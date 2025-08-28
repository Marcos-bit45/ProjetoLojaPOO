
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


public class Venda {
//ATRIBUTOS
private Cliente cliente;
private Funcionario funcionario;
private ArrayList camisetas;
private ArrayList calcas;
private LocalDateTime data;
private double total;

//CONSTRUTOR
public Venda(Cliente cliente, Funcionario funcionario){
this.cliente = cliente;
this.funcionario = funcionario;
this.camisetas = new ArrayList<>();
this.calcas = new ArrayList<>();
this.data = LocalDateTime.now();
this.total = 0.0;
}
//METODOS GETTER PARA TOTAL CLIENTE E FUCIONARIO
public double getTotal(){
return total;
}
public Cliente getCliente(){
return cliente;
}
public Funcionario getFuncionario(){
return funcionario;
}
//METODOS PARA ADICIONAR PRODUTOS
@SuppressWarnings("empty-statement")
public void adicionarCamiseta(Camiseta c, int quant){
if(c.diminiurEstoque(quant)){
for(int i=0; i this.camisetas.add(c);
}
this.total+=c.getPreco()*quant;
System.out.println(quant+"x "+c.getNome()+"adicionar a venda.");
}else{
System.out.println("Erro nao tem estoque para "+c.getNome()+". Disponivel: "+c.getQuantidadeEstoque());
}

//METODO ADICIONAR CALCAS
@SuppressWarnings("empty-statement")
public void adicionarCalca(Calca c, int quant){
if(c.diminiurEstoque(quant)){
for(int i=0; i this.calcas.add(c);
}
this.total+=c.getPreco()*quant;
System.out.println(quant+"x "+c.getNome()+"adicionar a venda.");
}else{
System.out.println("Erro nao tem estoque para "+c.getNome()+". Disponivel: "+c.getQuantidadeEstoque());
}


//METODOS PARA FINALIZAR A VENDA
public void finalizarVenda(){
if(this.total>0){
System.out.println("Venda finalizada total: R$"+String.format("%.2f", total));
}else{
System.out.println("Venda cancelada pois nenhum item foi adicinado. ");
}
}

//METODO EXIBIR DETALHES
public String exibirDetalhes(){

String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
//CABECALHO
String recibo = "===== RECIBO DA VENDA ====\n";
recibo+="Data: "+dataFormatada+"\n";
recibo+="Cliente: "+cliente.getNome()+"\n";
recibo+="Funcionario: "+funcionario.getNome()+"\n";
recibo+="Funcionario: "+funcionario.getNome()+"\n";
recibo+="-------------------------------\n";
recibo+="Itens:\n";

//VERIFICAR SE TEM ALGUM ITEM
if(camisetas.isEmpty()&&calcas.isEmpty()){
recibo+=" Sem itens na venda.\n";
}else{
//ADICIONAR CADA CAMISETA NO RECIBO
for(Object camiseta: camisetas){
recibo+=" - Camiseta: "+camiseta.getNome()+"- R$"+String.format("%.2f", camiseta.getPreco())+"\n";
}
//ADICIONAR CADA CALCA NO RECIBO
for(Object calca: calcas){
recibo+=" - Camiseta: "+calca.getNome()+"- R$"+String.format("%.2f", calca.getPreco())+"\n";
}

}
//ADICIONAR O TOTAL NO RODAPÉ
recibo+="-------------------------------\n";
recibo+="TOTAL: R$"+String.format("%.2f",total)+"\n";
recibo+="===============================\n";

return recibo;
}
}
