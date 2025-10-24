package pedidos;

public class Novo implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("-> Pagamento efetuado. Mudando estado para Pago.");
        pedido.setEstado(new Pago());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("-> ERRO: Pedido Novo (não pago) não pode ser enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("-> ERRO: Pedido Novo não pode ser entregue.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> Pedido cancelado. Mudando estado para Cancelado.");
        pedido.setEstado(new Cancelado());
    }
    
    @Override
    public String getNomeEstado() {
        return "Novo";
    }
}