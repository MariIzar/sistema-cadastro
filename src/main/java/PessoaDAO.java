import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PessoaDAO {

    public void inserir(Pessoa pessoa) {

        String sql = "INSERT INTO pessoas (nome, cpf, idade, email, telefone) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, pessoa.nome);
            comando.setString(2, pessoa.cpf);
            comando.setInt(3, pessoa.idade);
            comando.setString(4, pessoa.email);
            comando.setString(5, pessoa.telefone);

            comando.executeUpdate();

            System.out.println("Pessoa salva no banco de dados!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar pessoa no banco.");
            e.printStackTrace();
        }
    }
}