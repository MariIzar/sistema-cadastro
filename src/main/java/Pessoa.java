public class Pessoa {
    String nome;
    String cpf;
    int idade;
    String email;
    String telefone;
    public Pessoa(String nome, String cpf, int idade, String email, String telefone){
        this.nome= nome;
        this.cpf= cpf;
        this.idade= idade;
        this.email= email;
        this.telefone= telefone;
    }
    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: " + telefone);
}
}
