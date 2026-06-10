public class Main {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Luan", 19);
        pessoa.mostrarInformacoes();
        pessoa.falar();
        pessoa.andar();

        System.out.println();

        Livro livro = new Livro("Clean Code", "Robert C. Martin", "2008");
        livro.abrir();
        livro.ler();
        livro.registrarEmprestimo();
        livro.mostrarInformacoes();
        livro.fechar();
    }
}
