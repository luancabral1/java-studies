public class Livro {
    private String nome;
    private String autor;
    private String dataPublicacao;
    private int emprestimos;

    public Livro(String nome, String autor, String dataPublicacao) {
        this.nome = nome;
        this.autor = autor;
        this.dataPublicacao = dataPublicacao;
        this.emprestimos = 0;
    }

    public void abrir() {
        System.out.println("O livro foi aberto.");
    }

    public void ler() {
        System.out.println("Você está lendo: " + nome);
    }

    public void registrarEmprestimo() {
        emprestimos++;
        System.out.println("Empréstimo registrado com sucesso.");
    }

    public void mostrarInformacoes() {
        System.out.println("Livro: " + nome);
        System.out.println("Autor: " + autor);
        System.out.println("Publicação: " + dataPublicacao);
        System.out.println("Empréstimos: " + emprestimos);
    }

    public void fechar() {
        System.out.println("Você fechou o livro.");
    }
}
