/**
 * Classe base pessoa.
 *
 */
public class Pessoa {
    private String _nome;
    private String _cpf;
    private String _email;
    private Cargo _cargo;
    private String _login;
    private String _senha;


    // Construtor default
    public Pessoa() {
    }

    // Overload
    // Construtor parametrizado
    public Pessoa(String nome, String cpf, String email, Cargo cargo, String login, String senha) {
        this._nome = nome;
        this._cpf = cpf;
        this._email = email;
        this._cargo = cargo;
        this._login = login;
        this._senha = Integer.toString(senha.hashCode());
    }


    public String getNome() {
        return this._nome;
    }

    public void setNome(String nome) {
        this._nome = nome;
    }


    public String getCPF() {
        return this._cpf;
    }

    public void setCPF(String CPF) {
        this._cpf = CPF;
    }


    public String getEmail() {
        return this._email;
    }

    public void setEmail(String email) {
        this._email = email;
    }


    public Cargo getCargo() {
        return this._cargo;
    }

    public void setCargo(Cargo cargo) {
        this._cargo = cargo;
    }


    public String getLogin() {
        return this._login;
    }

    public void setLogin(String login) {
        this._login = login;
    }


    public String getSenha() {
        return this._senha;
    }

    public void setSenha(String senha) {
        this._senha = senha;
    }


    @Override
    public String toString() {
        return "Nome: " + this.getNome() + ", CPF: " + this.getCPF() + ", Email: "
                + this.getEmail() + ", Cargo: " + this.getCargo() + ", Login: " + this.getLogin() + ", senha: " + this.getSenha();
    }
}
