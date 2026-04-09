import java.util.Scanner;

/*1 - Lógica e Estruturas de Controle
Exercício: Simulador de Caixa Eletrônico (Apenas Lógica no main).
Detalhes: Criar um menu com do-while e switch (1-Ver Saldo, 2-Depositar, 3-Sacar, 0-Sair).
Regra de Negócio:
- O caixa eletrônico tem um limite máximo de 3 saques diários. Se o usuário tentar um 4o
saque, o sistema deve bloquear a operação informando "Limite de saques diários
atingido".
- O valor máximo por saque é de R$ 1.000,00, por questões de segurança.*/
public class Main {
    public static void main(String[] args) {

        //declaração de variaveis gerais
        double vlrsaldo = 2500;
        int limiteSaque = 3;
        int quantidadeSaques = 0;
        int numeroOpcao;

        //Criação do menu com o do while.
        //Apresentação do menu e recebimento da opção
        do {
            System.out.println("*************Caixa eletrônico*************");
            System.out.println("Digite 1 - Para ver seu saldo.");
            System.out.println("Digite 2 - Para depositar.");
            System.out.println("Digite 3 - Para sacar.");
            System.out.println("Digite 0 - Para sair.");
            Scanner scanner = new Scanner(System.in);
            numeroOpcao = scanner.nextInt();

            //Criação do switch para navegar entre as opções do menu
            switch(numeroOpcao) {
                //Opção 1 ver saldo, apenas vai aparecer o saldo determinado na conta
                case 1:
                System.out.println("O seu saldo é: " + vlrsaldo +"\n");
                break;

                //Opção 2 realiza um depósito. Mostra a opção, lê o valor a ser depositado
                case 2:
                System.out.println("Digite o valor a ser depositado:");
                Scanner scanner1 = new Scanner(System.in);
                double vlrDepositado = scanner1.nextDouble();

                //atualização do valor de saldo com o valor depositado
                vlrsaldo = vlrsaldo + vlrDepositado;

                //Apresenta que a operação foi realizada e mostra o saldo atualizado
                System.out.println("Deposito realizado com sucesso!");
                System.out.println("Seu saldo atual é: " + vlrsaldo+"\n");
                break;

                //Opção 3 realiza um saque. Apresentação da opção e recebimento do valor de saque
                case 3:
                System.out.println("Digite um valor para sacar: ");
                Scanner scanner2 = new Scanner(System.in);
                double valorSaque = scanner2.nextDouble();

                    //Criação da condicional de limite de saques
                    if (quantidadeSaques >=limiteSaque){
                        System.out.println("Limite de saques diários atingido.\n");

                    }
                    //Criação da condicional de limite valor do saque
                    else if (valorSaque > 1000.00) {
                        System.out.println("ERRO. Valor limite atingido por questões de segurnaça\n");
                    }
                    //Condicional para não realizar saques sem saldo
                    else if(valorSaque > vlrsaldo){
                        System.out.println("ERRO. Saldo insuficiente.\n");
                    }
                    //Execução do saque
                    else {
                        vlrsaldo = vlrsaldo - valorSaque;
                        quantidadeSaques++;

                        System.out.println("Saque realizado com sucesso!");
                        System.out.println("Seu saldo atual é: " + vlrsaldo + "\n");

                    }
                break;


            }


        }

        while (numeroOpcao != 0);
            System.out.println("Programa encerrado! obrigado por usar o caixa eletrônico.");

    }
}
