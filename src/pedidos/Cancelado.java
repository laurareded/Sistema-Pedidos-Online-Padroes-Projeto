package pedidos;

public class Cancelado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("-> Pedido Cancelado. Não é possível pagar.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("-> Pedido Cancelado. Não é possível enviar.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("-> Pedido Cancelado. Não é possível entregar.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> Pedido já está Cancelado. Nenhuma ação necessária.");
    }
    
    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
}