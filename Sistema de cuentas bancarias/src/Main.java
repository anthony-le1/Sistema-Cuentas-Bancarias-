public class Main {
    public static void main(String[] args) {

        System.out.println("=== CUENTA DE AHORROS ===");
        CuentaAhorros ahorro = new CuentaAhorros("1234", "Anthony", 200);
        ahorro.depositar(300);
        ahorro.retirar(450);

        System.out.println();
        System.out.println("=== CUENTA CORRIENTE ===");
        CuentaCorriente corriente = new CuentaCorriente("5678", "Anthony", 1000);
        corriente.retirar(1200);
        corriente.transferir(300, "9876");

        System.out.println();
        System.out.println("=== SALDOS FINALES ===");
        System.out.println("Cuenta Ahorros: $" + ahorro.consultarSaldo());
        System.out.println("Cuenta Corriente: $" + corriente.consultarSaldo());
    }
}

