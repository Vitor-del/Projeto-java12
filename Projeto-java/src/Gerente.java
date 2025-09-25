import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;

/**
 * Classe Gerente que estende Pessoa.
 * Gerente pode visualizar usuários cadastrados e todos os check-ins do sistema.
 */
public class Gerente extends Pessoa {
    
    public Gerente() {
    }
    
    public Gerente(String nome, String cpf, String email, Cargo cargo, String login, String senha) {
        super(nome, cpf, email, cargo, login, senha);
    }
    
    /**
     * Visualiza todos os check-ins realizados por todos os colaboradores no sistema.
     * 
     * @param usuarios - Lista dos usuários cadastrados no sistema
     */
    public void visualizarTodosCheckins(ArrayList<Pessoa> usuarios) {
        IO.println("|------------------------------------------------------------ Todos os Check-ins do Sistema ------------------------------------------------------------|");
        
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        boolean temCheckins = false;
        
        for (Pessoa pessoa : usuarios) {
            if (pessoa instanceof Colaborador) {
                Colaborador colaborador = (Colaborador) pessoa;
                
                if (!colaborador.getCheckins().isEmpty()) {
                    IO.println("Check-ins de: " + pessoa.getNome() + " (" + pessoa.getCargo() + ")");
                    for (ZonedDateTime checkin : colaborador.getCheckins()) {
                        IO.println("  - " + checkin.format(customFormatter));
                    }
                    IO.println();
                    temCheckins = true;
                }
            }
        }
        
        if (!temCheckins) {
            IO.println("Nenhum check-in foi realizado ainda no sistema.");
        }
        IO.println();
    }
    
    @Override
    public String toString() {
        return super.toString();
    }
}