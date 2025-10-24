package pedidos;

public class Entregue implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("-> Pedido Entregue e finalizado. Nenhuma ação é permitida.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("-> Pedido Entregue e finalizado. Nenhuma ação é permitida.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("-> Pedido Entregue e finalizado. Nenhuma ação é permitida.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> Pedido Entregue e finalizado. Não pode ser cancelado.");
    }
    
    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}