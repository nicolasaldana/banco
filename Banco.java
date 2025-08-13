public class Banco{
    String titular;
    Integer numerocuenta;
    Integer saldo;

    public Banco(String titular, Integer numerocuenta, Integer saldo) {
        this.titular = titular;
        this.numerocuenta = numerocuenta;
        this.saldo = saldo;
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numerocuenta);
        System.out.println("Saldo: " + saldo);
    }

    public void ingresarDinero(Integer cantidad) {
        saldo += cantidad;
        System.out.println("Se han ingresado " + cantidad + " al saldo para un total de " + saldo + ".");
    }

    public void retirarDinero(Integer cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Se han retirado " + cantidad + " del saldo.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }

    public void transferir(Integer cantidad, Banco destinatario) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            destinatario.ingresarDinero(cantidad);
            System.out.println("Se han transferido " + cantidad + " de " + titular + " a " + destinatario.titular + ".");
        } else {
            System.out.println("Fondos insuficientes para la transferencia.");
        }
    }

     public static void main(String[] args) {
        Banco cliente1 = new Banco("pepito", 1, 1000);
        cliente1.mostrarInfo();
        System.out.println();
        Banco cliente2 = new Banco("Andrés", 2, 800);
        cliente2.mostrarInfo();
        System.out.println();
        Banco cliente3 = new Banco("Erick", 3, 80);
        cliente3.mostrarInfo();
        System.out.println();

        cliente1.ingresarDinero(200);
        cliente1.mostrarInfo();
        System.out.println();
        cliente1.retirarDinero(100);
        cliente1.mostrarInfo();
        cliente1.transferir(300, cliente2);
        System.out.println();
        cliente1.mostrarInfo();
        System.out.println();
        cliente2.mostrarInfo();
        System.out.println();
        cliente3.mostrarInfo();

    }
}