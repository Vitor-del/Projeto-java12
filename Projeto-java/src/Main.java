import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        ArrayList<Pessoa> usuarios = new ArrayList<>();
        adicionarPessoasAutomaticamente(usuarios); // Adiciona dois registros automaticamente para teste
        carregarCheckins(usuarios); // Carrega check-ins salvos
        
        boolean continuarSistema = true;
        
        while (continuarSistema) {
            IO.println("|--------------------------------------------------SISTEMA DE GERENCIAMENTO DE ACADEMIA--------------------------------------------------|");
            int user_id = promptUserForLogin(usuarios);
            
            if (user_id == -1) { // Sinal para sair do sistema completamente
                continuarSistema = false;
                continue;
            }
            
            Pessoa usuario = usuarios.get(user_id);
            
            switch(usuario.getCargo().name()) {
                case "ADMINISTRADOR":
                    promptAdminForProgramOption(usuarios);
                    break;
                case "GERENTE":
                    promptGerenteForProgramOption(usuarios, (Gerente) usuario);
                    break;
                case "COLABORADOR":
                    promptColaboradorForProgramOption(usuarios, (Colaborador) usuario);
                    break;
            }
            
            salvarCheckins(usuarios); // Salva check-ins após cada sessão
        }
        
        scanner.close();
        IO.println("Sistema finalizado. Obrigado!");
    }


/**
 * Adiciona dois e um usuario funcionários para teste.
 *
 * @param usuarios - Lista contendo os usuarios.
 */
private static void adicionarPessoasAutomaticamente(ArrayList<Pessoa> usuarios) {
    Administrador admin = new Administrador("Sirigueijo", "123.456.789-12", "siri@cascudo.com", Cargo.ADMINISTRADOR, "admin", "admin");
    Gerente gerente = new Gerente("Bob Esponja", "123.456.789-12", "bob@esponja.com", Cargo.GERENTE, "gerente", "gerente");
    Colaborador colab1 = new Colaborador("Rocky", "444.444.444-44", "rocky@balboa.com", Cargo.COLABORADOR, "user", "user");

    usuarios.add(admin);
    usuarios.add(gerente);
    usuarios.add(colab1);

    IO.println("Funcionários de teste incluídos com sucesso! \n");
}

/**
 * Exibe prompt ao usuário para realizar login.
 *
 * @param usuarios - Lista dos usuários cadastrados.
 * @return user_id - ID do usuário logado.
 */
static Integer promptUserForLogin(ArrayList<Pessoa> usuarios){
    Integer user_id;
    // Loop continua até que um login seja realizado com sucesso
    do {
        IO.println("É necessário logar no sistema. Realizar login. ");
        IO.println("(Digite 'SAIR' no login para finalizar o sistema)");
        IO.print("Login: ");
        String login = scanner.nextLine();
        
        if ("SAIR".equalsIgnoreCase(login)) {
            return -1; // Sinal para sair do sistema
        }
        
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        user_id = SistemaLogin.fazerLogin(usuarios, login, senha);
        if (user_id != null) {
            System.out.printf("Logado com sucesso como %s - %s.%n", usuarios.get(user_id).getNome(),  usuarios.get(user_id).getCargo());
            return user_id;
        }
        else{
            IO.println("Usuário ou senha inválidos. Tente novamente.");
        }
    } while (true);
}

/**
 * Exibe prompt ao usuário com perfil Admin para exibir as opções disponíveis a ele.
 *
 * @param usuarios - Lista dos usuários cadastrados.
 */
static void promptAdminForProgramOption(ArrayList<Pessoa> usuarios){
    int opcao;
    do {
        System.out.println("Opção: 1 - Cadastrar usuário; 2 - Listar Usuários. 3 - Deletar Usuário. 4 - Ver Todos os Check-ins. 0 - Voltar ao Login");
        try {
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            desviaFluxoAdmin(usuarios, opcao);
        } catch (Exception e) {
            System.out.println("Opção Inválida. Tente novamente.");
            scanner.nextLine(); // Limpar buffer
            opcao = 9;
        }
    } while (opcao != 0);
}

/**
 * Desvia o fluxo da aplicação conforme a opção escolhida pelo usuário com perfil de Administrador.
 *
 * @param usuarios - Lista dos usuários cadastrados.
 * @param opcao - Opção escolhida pelo usuário.
 */
private static void desviaFluxoAdmin(ArrayList<Pessoa> usuarios, int opcao) {
    switch (opcao){
        case 1:
            Pessoa pessoa1 = obterDados();
            IO.println();
            usuarios.add(pessoa1);
            IO.println("|------------------------------------------------------------------------------------------|");
            IO.println("Registro incluído com sucesso: " + pessoa1);
            IO.println();
        break;
        case 2:
            ListarUsuarios(usuarios);
        break;
        case 3:
            deleteUsuario(usuarios);
        break;
        case 4:
            visualizarTodosCheckinsAdmin(usuarios);
        break;
    }
}




/**
 * Função que encapsula a lógica de obtenção e validação dos dados
 * para cadastrar um novo usuário.
 *
 */
static Pessoa obterDados() {

    // Variáveis temporárias para armazenar os dados do usuário
    String nome;
    String cpf;
    String email;
    Cargo cargo = null;
    String login;
    String senha;


    System.out.println("--- Cadastro de Novo Usuário ---");

    // Loop para o NOME: continua até que um valor não vazio seja fornecido
    do {
        System.out.print("Nome completo: ");
        nome = scanner.nextLine();
        if (nome.trim().isEmpty()) {
            System.out.println("O nome não pode ser vazio. Tente novamente.");
        }
    } while (nome.trim().isEmpty());

    // Loop para o CPF: continua até que um valor não vazio seja fornecido
    do {
        System.out.print("CPF: ");
        cpf = scanner.nextLine();
        if (cpf.trim().isEmpty()) {
            System.out.println("O CPF não pode ser vazio. Tente novamente.");
        }
    } while (cpf.trim().isEmpty());

    // Loop para o EMAIL: continua até que um valor não vazio seja fornecido
    do {
        System.out.print("E-mail: ");
        email = scanner.nextLine();
        if (email.trim().isEmpty()) {
            System.out.println("O e-mail não pode ser vazio. Tente novamente.");
        }
    } while (email.trim().isEmpty());

    // Loop para o LOGIN: continua até que um valor não vazio seja fornecido
    do {
        System.out.print("Login: ");
        login = scanner.nextLine();
        if (login.trim().isEmpty()) {
            System.out.println("O login não pode ser vazio. Tente novamente.");
        }
    } while (login.trim().isEmpty());

    // Loop para o Cargo: continua até que um valor não vazio seja fornecido
    do {
        System.out.println("Cargo: ADMINISTRADOR; GERENTE; COLABORADOR: ");
        String cargoStr = scanner.nextLine();

        try {
            cargo = Cargo.valueOf(cargoStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Cargo inválido. Por favor, escolha ADMINISTRADOR, GERENTE ou COLABORADOR.");
        }
    } while (cargo == null);
    System.out.println("Cargo selecionado com sucesso: " + cargo);


    // Loop para a senha: continua até que um valor não vazio seja fornecido
    do {
        System.out.print("Senha: ");
        senha = scanner.nextLine();
        if (senha.trim().isEmpty()) {
            System.out.println("A senha não pode ser vazia. Tente novamente.");
        }
    } while (senha.trim().isEmpty());

    // Retorna um novo objeto com todos os dados coletados
    return new Pessoa(nome, cpf, email, cargo, login, senha);
}


/**
 * Lista todos os usuarios cadastrados.
 *
 * @param usuarios - Lista contendo os usuarios.
 */
static void ListarUsuarios(ArrayList<Pessoa> usuarios){
    IO.println("|------------------------------------------------------------ Usuários Cadastrados ------------------------------------------------------------|");
    IO.println(padString("ID", 3) + "|" + padString("Nome", 30) + "|" + padString("CPF", 20) + " | " + padString("email", 20) + " | " + padString("Cargo", 15) + " | " + padString("Login", 20) + " | " + padString("Senha(Simple Hash)", 20) + " | ");
    for (int i = 0; i < usuarios.toArray().length; i++) {
        //IO.println(usuarios.get(i));
        IO.println(padString(Integer.toString(i), 3) + "|" + padString(usuarios.get(i).getNome(), 30) + "|" + padString(usuarios.get(i).getCPF(), 20) + " | " + padString(usuarios.get(i).getEmail(), 20) + " | " + padString(usuarios.get(i).getCargo().name(), 15) + " | " + padString(usuarios.get(i).getLogin(), 20) + " | " + padString(usuarios.get(i).getSenha(), 20) + " | ");
    }
    IO.println();
}

/**
 * Adiciona padding right a um string.
 *
 * @param textoOriginal - Texto a ser paddado.
 * @param desiredLength - Quantidade de caracteres desejados.
 * @return String - A string paddada.
 */
static String padString (String textoOriginal, int desiredLength){
    return String.format("%-" + desiredLength + "s", textoOriginal);
}


/**
 * Deleta um usuário.
 *
 * @param usuarios - Lista dos usuários cadastrados
 */
private static void deleteUsuario(ArrayList<Pessoa> usuarios){
    if(!usuarios.isEmpty()) {
        IO.println("Informe o ID do usuário a excluir: ");
        int user_id = Integer.parseInt(scanner.next());
        scanner.nextLine(); // Limpar buffer
        usuarios.remove(user_id);
    }
    else {
        IO.println("Não há registros para serem excluídos.");
        IO.println("|------------------------------------------------------------------------------------|");
    }
}





/**
 * Exibe prompt ao usuário com perfil Colaborador para exibir as opções disponíveis a ele.
 *
 * @param usuarios - Lista dos usuários cadastrados.
 * @param colaborador - Objeto contendo dados do Colaborador logado.
 */
static void promptColaboradorForProgramOption(ArrayList<Pessoa> usuarios, Colaborador colaborador){
    int opcao;
    do {
        System.out.println("Opção: 1 - Fazer Checkin. 2 - Ver Checkins. 0 - Voltar ao Login");
        try {
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            desviaFluxoColaborador(opcao, colaborador);
        } catch (Exception e) {
            System.out.println("Opção Inválida. Tente novamente.");
            scanner.nextLine(); // Limpar buffer
            opcao = 9;
        }
    } while (opcao != 0);
}


/**
 * Desvia o fluxo da aplicação conforme a opção escolhida pelo usuário.
 *
 * @param colaborador - Objeto Colaborador logado.
 * @param opcao - Opção escolhida pelo usuário.
 */
private static void desviaFluxoColaborador(int opcao, Colaborador colaborador) {

    switch (opcao){
        case 1:
            colaborador.setCheckins();
            IO.println(colaborador.toString());
            colaborador.teste("Chekin realizado.");
            break;
        case 2:
            colaborador.ViewCheckins();
            break;
    }
}

/**
 * Exibe prompt ao usuário com perfil Gerente para exibir as opções disponíveis a ele.
 *
 * @param usuarios - Lista dos usuários cadastrados.
 * @param gerente - Objeto contendo dados do Gerente logado.
 */
static void promptGerenteForProgramOption(ArrayList<Pessoa> usuarios, Gerente gerente){
    int opcao;
    do {
        System.out.println("Opção: 1 - Ver Lista de Usuários. 2 - Ver Todos os Check-ins. 0 - Voltar ao Login");
        try {
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            desviaFluxoGerente(usuarios, opcao, gerente);
        } catch (Exception e) {
            System.out.println("Opção Inválida. Tente novamente.");
            scanner.nextLine(); // Limpar buffer
            opcao = 9;
        }
    } while (opcao != 0);
}

/**
 * Desvia o fluxo da aplicação conforme a opção escolhida pelo usuário com perfil de Gerente.
 *
 * @param usuarios - Lista dos usuários cadastrados.
 * @param opcao - Opção escolhida pelo usuário.
 * @param gerente - Objeto Gerente logado.
 */
private static void desviaFluxoGerente(ArrayList<Pessoa> usuarios, int opcao, Gerente gerente) {
    switch (opcao){
        case 1:
            ListarUsuarios(usuarios);
            break;
        case 2:
            gerente.visualizarTodosCheckins(usuarios);
            break;
    }
}

/**
 * Visualiza todos os check-ins realizados por todos os colaboradores no sistema (função administrativa).
 * 
 * @param usuarios - Lista dos usuários cadastrados no sistema
 */
private static void visualizarTodosCheckinsAdmin(ArrayList<Pessoa> usuarios) {
    IO.println("|------------------------------------------------------------ Todos os Check-ins do Sistema ------------------------------------------------------------|");
    
    java.time.format.DateTimeFormatter customFormatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    boolean temCheckins = false;
    
    for (Pessoa pessoa : usuarios) {
        if (pessoa instanceof Colaborador) {
            Colaborador colaborador = (Colaborador) pessoa;
            
            if (!colaborador.getCheckins().isEmpty()) {
                IO.println("Check-ins de: " + pessoa.getNome() + " (" + pessoa.getCargo() + ")");
                for (java.time.ZonedDateTime checkin : colaborador.getCheckins()) {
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

/**
 * Salva os check-ins de todos os colaboradores em um arquivo.
 *
 * @param usuarios - Lista dos usuários cadastrados
 */
private static void salvarCheckins(ArrayList<Pessoa> usuarios) {
    try (PrintWriter writer = new PrintWriter(new FileWriter("checkins.txt"))) {
        for (Pessoa pessoa : usuarios) {
            if (pessoa instanceof Colaborador) {
                Colaborador colaborador = (Colaborador) pessoa;
                if (!colaborador.getCheckins().isEmpty()) {
                    writer.println("USER:" + pessoa.getLogin());
                    for (java.time.ZonedDateTime checkin : colaborador.getCheckins()) {
                        writer.println("CHECKIN:" + checkin.toString());
                    }
                }
            }
        }
    } catch (IOException e) {
        IO.println("Erro ao salvar check-ins: " + e.getMessage());
    }
}

/**
 * Carrega os check-ins salvos do arquivo.
 *
 * @param usuarios - Lista dos usuários cadastrados
 */
private static void carregarCheckins(ArrayList<Pessoa> usuarios) {
    try (BufferedReader reader = new BufferedReader(new FileReader("checkins.txt"))) {
        String linha;
        Colaborador colaboradorAtual = null;
        
        while ((linha = reader.readLine()) != null) {
            if (linha.startsWith("USER:")) {
                String login = linha.substring(5);
                colaboradorAtual = null; // Reset para evitar atribuição incorreta
                // Encontrar o colaborador pelo login
                for (Pessoa pessoa : usuarios) {
                    if (pessoa instanceof Colaborador && pessoa.getLogin().equals(login)) {
                        colaboradorAtual = (Colaborador) pessoa;
                        break;
                    }
                }
                if (colaboradorAtual == null) {
                    IO.println("Aviso: Dados de check-in encontrados para usuário inexistente: " + login);
                }
            } else if (linha.startsWith("CHECKIN:") && colaboradorAtual != null) {
                String checkinStr = linha.substring(8);
                try {
                    java.time.ZonedDateTime checkin = java.time.ZonedDateTime.parse(checkinStr);
                    colaboradorAtual.getCheckins().add(checkin);
                } catch (Exception e) {
                    IO.println("Erro ao carregar check-in: " + e.getMessage());
                }
            }
        }
    } catch (FileNotFoundException e) {
        // Arquivo não existe ainda, primeira execução
        IO.println("Nenhum arquivo de check-ins encontrado. Iniciando sistema limpo.");
    } catch (IOException e) {
        IO.println("Erro ao carregar check-ins: " + e.getMessage());
    }
}
}