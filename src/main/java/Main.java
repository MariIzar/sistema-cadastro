import java.sql.Connection;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Connection conexao = ConexaoBanco.conectar();
        if (conexao != null) {
            System.out.println("Conexão com o banco realizada com sucesso!");
        }
        Scanner sc= new Scanner(System.in);
        ListasPessoas lista= new ListasPessoas();
        PessoaDAO dao = new PessoaDAO();
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE CADASTRO =====");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Listar pessoas");
            System.out.println("3 - Buscar pessoa por CPF");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção:");
            opcao = sc.nextInt();
            sc.nextLine();
            if(opcao== 1){
                System.out.println("Sistema de Cadastro de Pessoas");
                System.out.println("Digite seu nome:");        
                String nome= sc.nextLine();
                System.out.println("Digite seu cpf:"); 
                String cpf= sc.nextLine();
                System.out.println("Digite sua idade:"); 
                int idade= sc.nextInt();
                sc.nextLine();
                System.out.println("Digite seu e-mail:");
                String email= sc.nextLine();
                System.out.println("Digite seu telefone:");
                String telefone= sc.nextLine();
                Pessoa pessoaEncontrada = lista.buscarPorCpf(cpf);
                if (pessoaEncontrada != null) {
                    System.out.println("Erro: já existe uma pessoa cadastrada com esse CPF.");
                } else {
                    Pessoa pessoa = new Pessoa(nome, cpf, idade, email, telefone);
                    lista.inserir(pessoa);
                    dao.inserir(pessoa);
                    System.out.println("Pessoa cadastrada com sucesso!");
                }
            }
            else if(opcao==2){
                lista.listar();
            }
            else if (opcao == 3) {
                System.out.println("Digite o CPF que deseja buscar:");
                String cpf = sc.nextLine();
                Pessoa pessoaEncontrada = lista.buscarPorCpf(cpf);
                if (pessoaEncontrada != null) {
                    pessoaEncontrada.mostrarDados();
                } else {
                    System.out.println("Pessoa não encontrada.");
                }
            }
        }
    }
}
