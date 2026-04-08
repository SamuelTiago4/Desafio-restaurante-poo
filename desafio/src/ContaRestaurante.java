public class ContaRestaurante {
    Cliente cliente;
    Pedido pedido1;
    Pedido pedido2;
    Pedido pedido3;

    public ContaRestaurante(Cliente cliente, Pedido p1, Pedido p2, Pedido p3) {
        this.cliente = cliente;
        this.pedido1 = p1;
        this.pedido2 = p2;
        this.pedido3 = p3;
    }

    public double calcularSubtotal() {
        return pedido1.calcularTotalItem() +
                pedido2.calcularTotalItem() +
                pedido3.calcularTotalItem();
    }

    public double calcularTaxaServico() {
        double subtotal = calcularSubtotal();
        if (subtotal > 100) {
            return subtotal * 0.10;
        } else {
            return subtotal * 0.05;
        }
    }

    public double calcularDesconto() {
        // Implementação usando substring e toUpperCase conforme solicitado
        String primeiroNome = cliente.getPrimeiroNome().toUpperCase();
        if (primeiroNome.substring(0, 1).equals("A")) {
            return 15.0;
        } else {
            return 0.0;
        }
    }

    public double calcularValorFinal() {
        return calcularSubtotal() + calcularTaxaServico() - calcularDesconto();
    }

    public void exibirRelatorio() {
        System.out.println("======== CONTA DO RESTAURANTE ========\n");
        System.out.println("Cliente: " + cliente.nomeMaiusculo());
        System.out.println("Primeiro nome: " + cliente.getPrimeiroNome());
        System.out.println("Mesa: " + cliente.getMesa() + "\n");
        System.out.println("Pedidos:");

        Pedido[] pedidos = {pedido1, pedido2, pedido3};

        for (int i = 0; i < pedidos.length; i++) {
            System.out.printf("%d - %s | Qtd: %d | Total: R$ %.2f\n",
                    (i + 1),
                    pedidos[i].getDescricao(),
                    pedidos[i].getQuantidade(),
                    pedidos[i].calcularTotalItem());
        }

        System.out.printf("\nSubtotal: R$ %.2f\n", calcularSubtotal());
        System.out.printf("Taxa de serviço: R$ %.2f\n", calcularTaxaServico());
        System.out.printf("Desconto: R$ %.2f\n", calcularDesconto());
        System.out.printf("Valor final: R$ %.2f\n", calcularValorFinal());
    }
}