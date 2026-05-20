package padaria.visitor;

public class Main {

    public static void main(String[] args) {

        Padaria padaria =
                new Padaria("Padaria Central");

        Cliente cliente =
                new Cliente(1,
                        "Arthur",
                        padaria);

        Padeiro padeiro =
                new Padeiro(100,
                        "Carlos",
                        "Pães Artesanais");

        Entregador entregador =
                new Entregador(200,
                        "João",
                        2500.0f);

        PessoaVisitor visitor =
                new PessoaVisitor();

        System.out.println(
                visitor.exibir(cliente)
        );

        System.out.println(
                visitor.exibir(padeiro)
        );

        System.out.println(
                visitor.exibir(entregador)
        );
    }
}