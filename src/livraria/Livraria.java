package livraria;

public class Livraria {

    private String nome;
    private String email;
    private String cpf;
    private double raFaculdade;
    private double numeroTelefone;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getRaFaculdade() {
        return raFaculdade;
    }

    public void setRaFaculdade(int raFaculdade) {
        this.raFaculdade = raFaculdade;
    }

    public double getNumeroTelefone() {
        return numeroTelefone;
    }

    public void setNumeroTelefone(double numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    public Livraria(String nome, String email, String cpf, int raFaculdade, double numeroTelefone) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.raFaculdade = raFaculdade;
        this.numeroTelefone = numeroTelefone;

    }

}
