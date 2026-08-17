public class ListasPessoas {
    No primeiro;
    public void inserir(Pessoa pessoa) {
        No novo = new No(pessoa);
        if (primeiro == null) {
            primeiro = novo;
        } else {
            No atual = primeiro;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
    }
    public void listar() {
        No atual = primeiro;
        while (atual != null) {
            atual.pessoa.mostrarDados();
            atual = atual.proximo;
        }
    }
    public Pessoa buscarPorCpf(String cpf) {
        No atual = primeiro;
        while (atual != null) {
            if (atual.pessoa.cpf.equals(cpf)) {
                return atual.pessoa;
            }
            atual = atual.proximo;
        }
        return null;
    }
}
