public class VeiculoPopular extends Veiculo{
    private boolean arCond;

    public VeiculoPopular(boolean arCond, String ano, String marca, String modelo, String placa, double valorLocacao, double valorMulta) {
        super(ano, marca, modelo, placa, valorLocacao, valorMulta);
        this.arCond = arCond;
    }

    public boolean isArCond() {
        return arCond;
    }

    public void setArCond(boolean arCond) {
        this.arCond = arCond;
    }

    @Override
    public double calcularValorTotal(int renovacoes){
        if(renovacoes > 1){
            return getValorLocacao() + getValorMulta() * (renovacoes - 1);
        }
        else{
            return getValorLocacao();
        }
    }

}
