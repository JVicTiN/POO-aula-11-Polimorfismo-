public class VeiculoLuxo extends Veiculo{
    private int tamanhoPortaMalas;
    private int qtdAirBags;
    private boolean gps;

    public VeiculoLuxo(boolean gps, int qtdAirBags, int tamanhoPortaMalas, String ano, String marca, String modelo, String placa, double valorLocacao, double valorMulta) {
        super(ano, marca, modelo, placa, valorLocacao, valorMulta);
        this.gps = gps;
        this.qtdAirBags = qtdAirBags;
        this.tamanhoPortaMalas = tamanhoPortaMalas;
    }

    public int getTamanhoPortaMalas() {
        return tamanhoPortaMalas;
    }

    public void setTamanhoPortaMalas(int tamanhoPortaMalas) {
        this.tamanhoPortaMalas = tamanhoPortaMalas;
    }

    public int getQtdAirBags() {
        return qtdAirBags;
    }

    public void setQtdAirBags(int qtdAirBags) {
        this.qtdAirBags = qtdAirBags;
    }

    public boolean isGps() {
        return gps;
    }

    public void setGps(boolean gps) {
        this.gps = gps;
    }

    @Override
    public double calcularValorTotal(int renovacoes){
        if(renovacoes > 5){
            return getValorLocacao() + getValorMulta() * (renovacoes - 5);
        }
        else{
            return getValorLocacao();
        }
    }

}
