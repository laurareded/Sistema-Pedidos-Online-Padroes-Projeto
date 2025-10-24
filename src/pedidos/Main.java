package pedidos;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("P-2025-001");


        pedido.enviar(); 

        pedido.pagar(); 

        pedido.pagar(); 

        pedido.enviar(); 

        pedido.cancelar();

        pedido.entregar(); 
 
        pedido.pagar(); 
        pedido.enviar();
        pedido.cancelar();
        
        System.out.println("\n--- Fim do Ciclo de Vida do Pedido P-2025-001 ---");
        
        Pedido pedido2 = new Pedido("P-2025-002");
        
        pedido2.cancelar();
        
        pedido2.pagar();
    }
}