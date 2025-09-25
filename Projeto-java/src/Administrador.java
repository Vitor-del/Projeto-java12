import java.util.ArrayList;

/**
 *
 */
public class Administrador extends Pessoa{
    private ArrayList<Pessoa> colaboradores;

    public Administrador(String nome, String cpf, String email, Cargo cargo, String login, String senha) {
        super(nome, cpf, email, cargo, login, senha);
    }

    @Override
    public String toString(){
        return super.toString();
    }

    public void incluirColaborador(Colaborador colaborador){
        colaboradores.add(colaborador);
    }

    public void getColaboradores(){
        for (Pessoa colaborador : colaboradores){
            System.out.println(colaborador.getNome());
        }
    }
}

