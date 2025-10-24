package pedidos;

public class Pago implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("-> Pedido já está Pago. Nenhuma ação necessária.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("-> Pedido despachado. Mudando estado para Enviado.");
        pedido.setEstado(new Enviado());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("-> ERRO: Pedido Pago não pode ser Entregue diretamente. Precisa ser Enviado primeiro.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> Cancelando pedido Pago. O estorno será processado. Mudando estado para Cancelado.");
        pedido.setEstado(new Cancelado());
    }
    
    @Override
    public String getNomeEstado() {
        return "Pago";
    }
}