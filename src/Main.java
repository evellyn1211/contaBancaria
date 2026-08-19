
void main() {
    var conta = new ContaBancaria("Carlos", 500.0);

    IO.println("Titular: " + conta.getTitular());
    IO.println("Saldo: R$ " + conta.getSaldo());
    IO.println("Limite: R$ " + conta.getLimite());

    conta.depositar(50);
    conta.depositar(200);
    conta.sacar(10);
    conta.sacar(40);
    conta.sacar(30);

    IO.println("\nSaldo Final: R$ " + conta.getSaldo());
}

