public class PessoaJuridica extends Pessoa{
    private String cnpj;
    private String nomeRepresentante;

    public PessoaJuridica(String cnpj, String nomeRepresentante, String endereco, String nome, String telefone) {
        super(endereco, nome, telefone);
        this.cnpj = cnpj;
        this.nomeRepresentante = nomeRepresentante;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeRepresentante() {
        return nomeRepresentante;
    }

    public void setNomeRepresentante(String nomeRepresentante) {
        this.nomeRepresentante = nomeRepresentante;
    }


}
