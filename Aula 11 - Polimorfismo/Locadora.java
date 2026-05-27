
import java.util.ArrayList;

public class Locadora {
    private String nome;
    private String endereco;
    private String telefone;
    private ArrayList<Pessoa> clientes;
    private ArrayList<Veiculo> carros; 
    private ArrayList<Emprestimo> emprestimos;

    public Locadora(ArrayList<Veiculo> carros, ArrayList<Pessoa> clientes, ArrayList<Emprestimo> emprestimos, String endereco, String nome, String telefone) {
        this.carros = carros;
        this.clientes = clientes;
        this.emprestimos = emprestimos;
        this.endereco = endereco;
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public ArrayList<Pessoa> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Pessoa> clientes) {
        this.clientes = clientes;
    }

    public ArrayList<Veiculo> getCarros() {
        return carros;
    }

    public void setCarros(ArrayList<Veiculo> carros) {
        this.carros = carros;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(ArrayList<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public void realizarEmprestimo(Pessoa cliente, Veiculo veiculo){
        for(int i = 0; i < emprestimos.size(); i++){
            Emprestimo e = emprestimos.get(i);

            if(e.isStatus()){
                if(e.getCliente() == cliente){
                    if(cliente instanceof PessoaFisica){
                        System.out.println("Pessoa física já possui empréstimo ativo");
                        return;
                    }
                }
            }
        }

        for(int i = 0; i < emprestimos.size(); i++){
            Emprestimo e = emprestimos.get(i);

            if(e.isStatus()){
                if(e.getVeiculo() == veiculo){
                    System.out.println("Veículo indisponível");
                    return;
                }
            }
        }

        Emprestimo novo = new Emprestimo(cliente, "10/06/2026", "01/06/2026", true, veiculo);

        emprestimos.add(novo);

        System.out.println("Empréstimo realizado com sucesso");
    }

    public void finalizarEmprestimo(String placa){
    for(int i = 0; i < emprestimos.size(); i++){
        Emprestimo e = emprestimos.get(i);

        if(e.isStatus()){

            if(e.getVeiculo().getPlaca().equals(placa)){

                double total = e.getVeiculo().calcularValorTotal(e.getQtdRenovacoes());

                e.setStatus(false);

                System.out.println("Empréstimo finalizado");
                System.out.println("Valor total: " + total);

                return;
            }
        }
    }
    System.out.println("Empréstimo não encontrado");
}

}
