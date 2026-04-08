public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Amanda Souza", 8);

        Pedido p1 = new Pedido("Lasanha", 40.0, 2);
        Pedido p2 = new Pedido("Suco", 10.0, 2);
        Pedido p3 = new Pedido("Sorvete", 12.0, 1);

        ContaRestaurante conta = new ContaRestaurante(cliente, p1, p2, p3);
        conta.exibirRelatorio();
    }
}