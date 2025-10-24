package pedidos;

public class Pedido {
    
    private EstadoPedido estado;
    private String numero;

    public Pedido(String numero) {
        this.numero = numero;
        this.estado = new Novo();
        System.out.println("Pedido " + numero + " criado. Estado inicial: " + estado.getNomeEstado());
    }

    public void pagar() {
        System.out.println("\n*** Tentativa de Ação: pagar() ***");
        estado.pagar(this);
        System.out.println("Estado Atual: " + estado.getNomeEstado());
    }

    public void enviar() {
        System.out.println("\n*** Tentativa de Ação: enviar() ***");
        estado.enviar(this);
        System.out.println("Estado Atual: " + estado.getNomeEstado());
    }

    public void entregar() {
        System.out.println("\n*** Tentativa de Ação: entregar() ***");
        estado.entregar(this);
        System.out.println("Estado Atual: " + estado.getNomeEstado());
    }

    public void cancelar() {
        System.out.println("\n*** Tentativa de Ação: cancelar() ***");
        estado.cancelar(this);
        System.out.println("Estado Atual: " + estado.getNomeEstado());
    }

    public void setEstado(EstadoPedido novoEstado) {
        this.estado = novoEstado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
}