# Sistema de Gestão de Pedidos Online - Padrão State

Este projeto implementa o **Padrão de Projeto State (Estado)** para gerenciar o ciclo de vida de um `Pedido` em um sistema de e-commerce, garantindo que as transições entre os estados e os comportamentos associados sejam tratadas de forma limpa e organizada.

## 💡 Padrão de Projeto Utilizado

**State (Comportamental):**
O padrão State é aplicado para eliminar a necessidade de usar múltiplos blocos `if/else` ou `switch` na classe principal `Pedido`. Cada estado (`Novo`, `Pago`, `Enviado`, etc.) é uma classe separada que encapsula o comportamento (o que pode ou não ser feito) e as regras de transição.

## 📦 Estrutura do Projeto

O código está organizado em um único pacote `pedidos` dentro do diretório `src/`.

## 🎯 Ciclo de Vida do Pedido

O pedido pode transitar pelos seguintes estados, com regras de negócio claras definidas em cada classe de estado:

| Estado | Ações Permitidas | Transições Válidas |
| :---: | :---: | :---: |
| **Novo** | `pagar()`, `cancelar()` | $\rightarrow$ `Pago` ou `Cancelado` |
| **Pago** | `enviar()`, `cancelar()` | $\rightarrow$ `Enviado` ou `Cancelado` |
| **Enviado** | `entregar()` | $\rightarrow$ `Entregue` |
| **Entregue** | *Nenhuma ação de transição* | (Finalizado) |
| **Cancelado** | *Nenhuma ação de transição* | (Finalizado) |

## 🚀 Como Executar

1.  **Compilação:** Certifique-se de ter um JDK (Java Development Kit) instalado.
2.  **Execução:** Execute a classe principal (`Main.java`) a partir do diretório de compilação.

O arquivo `Main.java` contém um exemplo prático que simula o ciclo de vida de dois pedidos, demonstrando tanto o fluxo normal de sucesso quanto as tentativas de ações inválidas.