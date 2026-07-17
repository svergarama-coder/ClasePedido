public class Pedido {

    private String primerPlato;
    private double valorPrimerPlato;

    private String segundoPlato;
    private double valorSegundoPlato;

    private String bebida;
    private double valorBebida;

    private String postre;
    private double valorPostre;

    public Pedido(String primerPlato, double valorPrimerPlato,
                  String segundoPlato, double valorSegundoPlato,
                  String bebida, double valorBebida,
                  String postre, double valorPostre) {

        this.primerPlato = primerPlato;
        this.valorPrimerPlato = valorPrimerPlato;
        this.segundoPlato = segundoPlato;
        this.valorSegundoPlato = valorSegundoPlato;
        this.bebida = bebida;
        this.valorBebida = valorBebida;
        this.postre = postre;
        this.valorPostre = valorPostre;
    }

    // Métodos sobrecargados

    public double calcularPedido() {
        return valorPrimerPlato + valorBebida;
    }

    public double calcularPedido(boolean segundo) {
        return valorPrimerPlato + valorSegundoPlato + valorBebida;
    }

    public double calcularPedido(boolean segundo, boolean postre) {
        return valorPrimerPlato + valorSegundoPlato + valorBebida + valorPostre;
    }

    public String getPrimerPlato() {
        return primerPlato;
    }

    public String getSegundoPlato() {
        return segundoPlato;
    }

    public String getBebida() {
        return bebida;
    }

    public String getPostre() {
        return postre;
    }
}