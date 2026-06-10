public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Portátil", 499.99, 10);
        produto.mostrar();

        System.out.println();

        Pessoa[] pessoas = new Pessoa[3];
        pessoas[0] = new Pessoa("João", 20);
        pessoas[1] = new Pessoa("Luan", 19);
        pessoas[2] = new Pessoa("Fábio", 84);

        for (Pessoa pessoa : pessoas) {
            System.out.println();
            pessoa.mostrar();
        }
    }
}
