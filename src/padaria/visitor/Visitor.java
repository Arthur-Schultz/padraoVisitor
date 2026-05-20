package padaria.visitor;

public interface Visitor {

    String exibirCliente(Cliente cliente);

    String exibirPadeiro(Padeiro padeiro);

    String exibirEntregador(Entregador entregador);
}