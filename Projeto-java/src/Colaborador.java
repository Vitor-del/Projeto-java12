import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;
import java.util.ArrayList;


public class Colaborador extends Pessoa{
    private ArrayList<ZonedDateTime> _checkins = new ArrayList<>();

    public Colaborador(){
    }

    public Colaborador(String nome, String cpf, String email, Cargo cargo, String login, String senha){
        super(nome, cpf, email, cargo, login, senha);
    }

    public ArrayList<ZonedDateTime> getCheckins(){
        return this._checkins;
    }

    public void setCheckins(){
        this._checkins.add(ZonedDateTime.now());
    }

    public void teste(String teste){
        System.out.println(teste);
    }

    public void ViewCheckins(){
        // Cria um objeto de formatação da DateTime;
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        // Itera pelo array aplicando a formatação a cada checkin registrado.
        for(ZonedDateTime checkin : this.getCheckins()){
            System.out.println("Checkins realizados em: " + checkin.format(customFormatter));
        }
    }


    static void main(String[] args) {
        Colaborador colaborador = new Colaborador();
        colaborador.setCheckins();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        colaborador.setCheckins();
        System.out.println();
        colaborador.ViewCheckins();

        System.out.println(colaborador.toString());
    }
}
