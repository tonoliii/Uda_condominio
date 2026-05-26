public class Inquilino {
    int id;
    String nome;
    String cognome;
    String appartamento;
    double contatoreAcqua;
    double contatoreLuce;
    double contatoreGas;

    public Inquilino(int id, String nome, String cognome, String appartamento,
                     double contatoreAcqua, double contatoreLuce, double contatoreGas) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.appartamento = appartamento;
        this.contatoreAcqua = contatoreAcqua;
        this.contatoreLuce = contatoreLuce;
        this.contatoreGas = contatoreGas;
    }

    @Override
    public String toString() {
        return id + ", " + nome + ", " + cognome + ", " + appartamento + ", " +
                contatoreAcqua + ", " + contatoreLuce + ", " + contatoreGas;
    }
}