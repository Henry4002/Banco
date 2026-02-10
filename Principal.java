import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int opcaoMenu;

        // Instanciando a conta
        Banco1 cont1 = new Banco1();
        cont1.nConta = 1;
        cont1.tipoConta = "Corrente";

        String menu = """
                1 - Consultar saldo
                2 - Realizar Saque
                3 - Realizar Depósito
                4 - Realizar Transferência
                0 - Sair
                """;

        do {
            System.out.println(menu);
            System.out.print("Escolha uma opção: ");
            opcaoMenu = entrada.nextInt();

            if (opcaoMenu == 1) {

                System.out.println(cont1.consultaSaldo());

                System.out.println("\nPressione ENTER para continuar...");
                entrada.nextLine(); // limpa buffer
                entrada.nextLine(); // espera ENTER

                cont1.limpaTela(); // ← método da classe
            }

            else if (opcaoMenu == 2) {

                System.out.print("Informe o valor do saque: ");
                double saque = entrada.nextDouble();

                System.out.println(cont1.realizaSaque(saque));

                System.out.println("\nPressione ENTER para continuar...");
                entrada.nextLine();
                entrada.nextLine();

                cont1.limpaTela();
            }

            else if (opcaoMenu == 3) {

                System.out.print("Informe o valor do depósito: ");
                double deposito = entrada.nextDouble();

                System.out.println(cont1.realizaDeposito(deposito));

                System.out.println("\nPressione ENTER para continuar...");
                entrada.nextLine();
                entrada.nextLine();

                cont1.limpaTela();
            }

            else if (opcaoMenu == 4) {

                System.out.print("Informe o valor da transferência: ");
                double transferencia = entrada.nextDouble();

                System.out.println(cont1.realizaTransferencia(transferencia));

                System.out.println("\nPressione ENTER para continuar...");
                entrada.nextLine();
                entrada.nextLine();

                cont1.limpaTela();
            }

            else if (opcaoMenu == 0) {
                System.out.println("Obrigado por utilizar nossos serviços.");
            }

            else {
                System.out.println("Opção inválida.");

                System.out.println("\nPressione ENTER para continuar...");
                entrada.nextLine();
                entrada.nextLine();

                cont1.limpaTela();
            }

        } while (opcaoMenu != 0);

        entrada.close();
    }
}
