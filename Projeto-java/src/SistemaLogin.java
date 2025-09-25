import java.util.ArrayList;

public class SistemaLogin {

    /**
     * Função para verificar se as credenciais de login e senha são válidas
     * em uma lista de Pessoas.
     *
     * @param usuarios A lista de objetos Pessoa.
     * @param login   O login fornecido pelo usuário.
     * @param senha   A senha fornecida pelo usuário.
     * @return true se as credenciais forem válidas, false caso contrário.
     */
    public static Integer fazerLogin(ArrayList<Pessoa> usuarios, String login, String senha) {
        // Percorre cada objeto Pessoa na lista
        for (Pessoa pessoa : usuarios) {
            // Verifica se o login E a senha correspondem aos dados da pessoa
            if (pessoa.getLogin().equals(login) && pessoa.getSenha().equals(Integer.toString(senha.hashCode())) ) {
                //return true; // Encontrou um usuário válido, retorna true imediatamente
                return usuarios.indexOf(pessoa);
            }
        }
        // Se o loop terminar e nenhum usuário for encontrado, retorna false
        return null;
    }
}