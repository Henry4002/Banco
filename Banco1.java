/**
 * Classe que representa uma conta bancária.
 * Contém dados da conta e operações bancárias básicas.
 */
public class Banco1 {

    // Número da conta
    int nConta;

    // Tipo da conta
    String tipoConta;

    // Saldo da conta (encapsulado)
    private double saldo;

    // ==============================
    // GETTER E SETTER
    // ==============================

    /**
     * Define o saldo da conta.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Retorna o saldo atual.
     */
    public double getSaldo() {
        return saldo;
    }

    // ==============================
    // OPERAÇÕES BANCÁRIAS
    // ==============================

    /**
     * Consulta o saldo da conta.
     */
    public String consultaSaldo() {
        return "O saldo é: R$ " + saldo;
    }

    /**
     * Realiza saque se houver saldo.
     */
    public String realizaSaque(double valor) {

        if (valor <= 0) {
            return "O valor deve ser maior que zero.";
        }

        if (valor <= saldo) {
            saldo -= valor;
            return "Saque realizado com sucesso. Novo saldo: R$ " + saldo;
        } else {
            return "Saldo insuficiente.";
        }
    }

    /**
     * Realiza depósito.
     */
    public String realizaDeposito(double valor) {

        if (valor <= 0) {
            return "O valor deve ser maior que zero.";
        }

        saldo += valor;
        return "Depósito realizado com sucesso. Novo saldo: R$ " + saldo;
    }

    /**
     * Realiza transferência simples (apenas débito).
     */
    public String realizaTransferencia(double valor) {

        if (valor <= 0) {
            return "O valor deve ser maior que zero.";
        }

        if (valor <= saldo) {
            saldo -= valor;
            return "Transferência realizada com sucesso. Novo saldo: R$ " + saldo;
        } else {
            return "Saldo insuficiente.";
        }
    }

    // ==============================
    // FUNÇÃO LIMPAR TELA
    // ==============================

    /**
     * Limpa a tela do console.
     * Funciona em Windows e Linux/Mac.
     */
    public void limpaTela() {

        try {
            String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls")
                        .inheritIO()
                        .start()
                        .waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }

        } catch (Exception e) {
            System.out.println("Erro ao limpar a tela.");
        }
    }
}
