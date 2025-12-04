public class CuentaCorriente implements OperacionesBancarias, Transferible {

    private String numeroCuenta;
    private String titular;
    private double saldo;
    private double sobregiro = -500;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    @Override
    public void depositar(double monto) {
        saldo += monto;
    }

    @Override
    public boolean retirar(double monto) {
        if (saldo - monto >= sobregiro) {
            saldo -= monto;
            System.out.println("Retiro: $" + monto + " - Saldo: $" + saldo + " (Sobregiro usado)");
            return true;
        }
        System.out.println("Retiro no permitido, excede el sobregiro.");
        return false;
    }

    @Override
    public boolean transferir(double monto, String cuentaDestino) {
        if (saldo - monto >= sobregiro) {
            saldo -= monto;
            System.out.println("Transferencia: $" + monto + " a cuenta " + cuentaDestino +
                    " - Saldo: $" + saldo);
            return true;
        }
        System.out.println("Transferencia no permitida, excede límite de sobregiro.");
        return false;
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }
}

