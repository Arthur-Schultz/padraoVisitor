package padaria.visitor;

public class PessoaVisitor implements Visitor {

    public String exibir(Pessoa pessoa) {
        return pessoa.aceitar(this);
    }

    @Override
    public String exibirCliente(Cliente cliente) {

        return "Cliente{" +
                "codigo=" + cliente.getCodigo() +
                ", nome='" + cliente.getNome() + '\'' +
                ", padaria=" + cliente.getNomePadaria() +
                '}';
    }

    @Override
    public String exibirPadeiro(Padeiro padeiro) {

        return "Padeiro{" +
                "matricula=" + padeiro.getMatricula() +
                ", nome='" + padeiro.getNome() + '\'' +
                ", especialidade='" +
                padeiro.getEspecialidade() + '\'' +
                '}';
    }

    @Override
    public String exibirEntregador(Entregador entregador) {

        return "Entregador{" +
                "codigo=" + entregador.getCodigo() +
                ", nome='" + entregador.getNome() + '\'' +
                ", salario=" + entregador.getSalario() +
                '}';
    }
}