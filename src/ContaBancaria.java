public class ContaBancaria {

    private String titular;
    private double saldo = 0.0;
    private double limite;

    public ContaBancaria(String titular, double limite) {
        this.titular = titular;
        this.limite = Math.max(0, limite);
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            IO.println("Erro: Depósito deve ser > 0.");
            return;
        }
        saldo += valor;
        IO.println("Depósito de R$ " + valor);
        return;
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            IO.println("Erro: Saque");
            return ;
        }
        if (valor > saldo + limite) {
            IO.println("Erro: Saldo e limite insuficientes.");
            return;
        }
        saldo -= valor;
        IO.println("Saque de R$ " + valor);
        return;
    }

    public String getTitular() {
        return titular; }
    public void setTitular(String titular) {
        this.titular = titular; }
    public double getSaldo() {
        return saldo; }
    public double getLimite() {
        return limite; }
    public void setLimite(double limite) {
        if (limite >= 0) this.limite = limite; }
}
