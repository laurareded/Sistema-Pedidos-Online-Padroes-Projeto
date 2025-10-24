package pedidos;

public class Enviado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("-> Pedido já pago e Enviado. Nenhuma ação de pagamento necessária.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("-> Pedido já está Enviado. Nenhuma ação necessária.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("-> Pedido recebido pelo cliente. Mudando estado para Entregue.");
        pedido.setEstado(new Entregue());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> ERRO: Pedido já Enviado não pode ser cancelado via sistema (processo manual).");
    }
    
    @Override
    public String getNomeEstado() {
        return "Enviado";
    }
}