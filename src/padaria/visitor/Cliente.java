package padaria.visitor;

public class Cliente implements Pessoa {

    private int codigo;
    private String nome;
    private Padaria padaria;

    public Cliente(int codigo, String nome, Padaria padaria) {
        this.codigo = codigo;
        this.nome = nome;
        this.padaria = padaria;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getNomePadaria() {
        return this.padaria.getNome();
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirCliente(this);
    }
}