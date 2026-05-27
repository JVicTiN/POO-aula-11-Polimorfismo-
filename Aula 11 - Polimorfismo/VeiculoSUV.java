public class VeiculoSUV extends Veiculo{
    private int tamanhoPortaMalas;
    private String tpTracao;
    private String tpCombustivel;

    public VeiculoSUV(int tamanhoPortaMalas, String tpCombustivel, String tpTracao, String ano, String marca, String modelo, String placa, double valorLocacao, double valorMulta) {
        super(ano, marca, modelo, placa, valorLocacao, valorMulta);
        this.tamanhoPortaMalas = tamanhoPortaMalas;
        this.tpCombustivel = tpCombustivel;
        this.tpTracao = tpTracao;
    }

    public int getTamanhoPortaMalas() {
        return tamanhoPortaMalas;
    }

    public void setTamanhoPortaMalas(int tamanhoPortaMalas) {
        this.tamanhoPortaMalas = tamanhoPortaMalas;
    }

    public String getTpTracao() {
        return tpTracao;
    }

    public void setTpTracao(String tpTracao) {
        this.tpTracao = tpTracao;
    }

    public String getTpCombustivel() {
        return tpCombustivel;
    }

    public void setTpCombustivel(String tpCombustivel) {
        this.tpCombustivel = tpCombustivel;
    }

    @Override
    public double calcularValorTotal(int renovacoes){
        if(renovacoes > 3){
            return getValorLocacao() + getValorMulta() * (renovacoes - 3);
        }
        else{
            return getValorLocacao();
        }
    }

}
