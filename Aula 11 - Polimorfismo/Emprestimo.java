public class Emprestimo {
    private Pessoa cliente;
    private Veiculo veiculo;
    private String dataEmprestimo;
    private String dataDevolucao;
    private int qtdRenovacoes;
    private boolean status;

    public Emprestimo(Pessoa cliente, String dataDevolucao, String dataEmprestimo, boolean status, Veiculo veiculo) {
        this.cliente = cliente;
        this.dataDevolucao = dataDevolucao;
        this.dataEmprestimo = dataEmprestimo;
        this.qtdRenovacoes = 0;
        this.status = status;
        this.veiculo = veiculo;
    }

    public Pessoa getCliente() {
        return cliente;
    }

    public void setCliente(Pessoa cliente) {
        this.cliente = cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public String getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(String dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public String getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(String dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public int getQtdRenovacoes() {
        return qtdRenovacoes;
    }

    public void setQtdRenovacoes(int qtdRenovacoes) {
        this.qtdRenovacoes = qtdRenovacoes;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void renovarEmprestimo(){
        qtdRenovacoes ++;
    }

}
