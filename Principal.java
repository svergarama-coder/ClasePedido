import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        System.out.println("========= PEDIDO DEL RESTAURANTE =========");

        System.out.print("Nombre del primer plato: ");
        String primer = leer.nextLine();

        System.out.print("Valor del primer plato: ");
        double vPrimer = leer.nextDouble();
        leer.nextLine();

        System.out.print("Nombre del segundo plato: ");
        String segundo = leer.nextLine();

        System.out.print("Valor del segundo plato: ");
        double vSegundo = leer.nextDouble();
        leer.nextLine();

        System.out.print("Nombre de la bebida: ");
        String bebida = leer.nextLine();

        System.out.print("Valor de la bebida: ");
        double vBebida = leer.nextDouble();
        leer.nextLine();

        System.out.print("Nombre del postre: ");
        String postre = leer.nextLine();

        System.out.print("Valor del postre: ");
        double vPostre = leer.nextDouble();

        Pedido pedido = new Pedido(primer, vPrimer,
                                   segundo, vSegundo,
                                   bebida, vBebida,
                                   postre, vPostre);

        System.out.println("\n========= PEDIDO 1 =========");
        System.out.println("Primer plato: " + pedido.getPrimerPlato());
        System.out.println("Bebida: " + pedido.getBebida());
        System.out.println("Total: $" + pedido.calcularPedido());

        System.out.println("\n========= PEDIDO 2 =========");
        System.out.println("Primer plato: " + pedido.getPrimerPlato());
        System.out.println("Segundo plato: " + pedido.getSegundoPlato());
        System.out.println("Bebida: " + pedido.getBebida());
        System.out.println("Total: $" + pedido.calcularPedido(true));

        System.out.println("\n========= PEDIDO 3 =========");
        System.out.println("Primer plato: " + pedido.getPrimerPlato());
        System.out.println("Segundo plato: " + pedido.getSegundoPlato());
        System.out.println("Bebida: " + pedido.getBebida());
        System.out.println("Postre: " + pedido.getPostre());
        System.out.println("Total: $" + pedido.calcularPedido(true, true));

        leer.close();
    }
}