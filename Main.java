import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 4321;
        int pintest = 0;
        boolean acess = false;
        String name = "";

        System.out.println("=== Desafio: Caixa eletrônico ===");
        System.out.print("Digite seu nome de usuário: ");
        name = sc.nextLine();

        for (int i = 1; i <= 3; i++) {
            System.out.print("DIGITE SUA SENHA: ");
            pintest = sc.nextInt();

            if (pintest == pin) {
                i = 3;
                System.out.println("ACESSO LIBERADO!");

                acess = true;
            } else {
                System.out.println("PIN incorreto. " + i + " de 3 TENTATIVAS");
                acess = false;
            }
            if (i == 3 && acess == false) {
                System.out.println("Cartão bloqueado. Procure sua agência.");
            }
        }
        System.out.println("-------------");
        if(acess == true) {

            double saldo = 1500.00;
            int menu = 0;
            boolean start = false;

            String depositar_nome_extrato = "";
            Double depositar_pix;
            Double depositar_pix_extrato = 0.00;
            Double depositar_pix_total = 0.00;
            int qtddeposito_extrato = 0;


            Double sacar_total = 0.0;
            int sacar_maior = 0;
            int qtdsaques_extrato = 0;

            int qtdnota_sacada_extrato  = 0 ;
            do {
                do {

                    System.out.println("Bem vindo, " + name + ".");
                    System.out.println("Seu Saldo  é de R$" + saldo);
                    System.out.println("OQUE DESEJA?");
                    System.out.println("1) DEPOSITAR");

                    System.out.println("2) SACAR");

                    System.out.println("3) RESUMO DA SESSÃO");

                    System.out.println("0) SAIR");

                    menu = sc.nextInt();
                    sc.nextLine();
                    if (menu < 0 || menu > 3) {
                        System.out.println("Opção inválida!");
                    } else {
                        start = true;
                    }
                } while (!(start == true));
                System.out.println("-------------");

                switch (menu) {
                    //DEPOSITAR//
                    case (1):
                        String depositar_nome;

                        int depositar_new;
                        do {
                            do {
                                System.out.print("Digite o nome do depositário: ");
                                depositar_nome = sc.nextLine();

                                System.out.println("Saldo atual - " + saldo);
                                System.out.print("Valor a depositar: ");
                                depositar_pix = sc.nextDouble();

                                if (depositar_pix <= saldo && depositar_pix > 0) {
                                    System.out.println("Deposito de R$" + depositar_pix + " realizado com êxito!");
                                    depositar_pix_extrato = depositar_pix;
                                    depositar_nome_extrato = depositar_nome;
                                    qtddeposito_extrato++;
                                    depositar_pix_total += depositar_pix;
                                }
                                if (depositar_pix > saldo) {
                                    System.out.println("Fundos Insuficientes");
                                    System.out.println("-------------");
                                }
                                if (depositar_pix <= 0) {
                                    System.out.print("Valor Inválido! Tente novamente");
                                    System.out.println("-------------");
                                }
                            } while (!(depositar_pix > 0) || depositar_pix > saldo);

                            saldo = saldo - depositar_pix;
                            depositar_nome_extrato = depositar_nome;
                            depositar_pix_extrato = depositar_pix;

                            System.out.println("-------------");

                            System.out.println("DESEJA FAZER OUTRO?");
                            System.out.println("(1)SIM / (2) NÃO");
                            depositar_new = sc.nextInt();
                            if (depositar_new == 1) {
                                System.out.println("----------------");
                            }
                            sc.nextLine();
                        } while (depositar_new == 1);
                        System.out.println("-------------");
                        break;

                    case 2:
                        //SACAR//
                        int sacar_new;
                        do {
                            int sacar_turno;
                            System.out.println("TOTAL SACADO:  " + sacar_total);
                            System.out.println("SALDO TOTAL:  " + saldo);
                            System.out.println("REGRAS DE SAQUE: ");
                            System.out.println("1. O VALOR DEVE SER MAIOR QUE 0 ");
                            System.out.println("2. O VALOR DEVE SER MÚLTIPLO DE 10 ");
                            System.out.println("3. O VALOR DEVE SER MENOR OU IGUAL AO SALDO ATUAL");
                            System.out.println("4. O SAQUE A SER REALIZADO SOMADO AO TOTAL DE SAQUES DIÁRIOS NÃO PODE EXCEDER O LIMITE DE R$1000.00");
                            System.out.print("DIGITE O VALOR A SER SACADO: ");
                            sacar_turno = sc.nextInt();

                            if ((sacar_turno > 0 && sacar_turno % 10 == 0) && (sacar_turno <= saldo) && ((sacar_total + sacar_turno) <= 1000.0)) {
                            /*Entrega do dinheiro: o caixa tem notas de R$ 100, R$ 50, R$ 20 e R$ 10. Entregue o valor com
                            a menor quantidade possível de notas, mostrando apenas as notas que forem usadas
                            (ex.: R$230 → 2 notas de 100, 1 de 20, 1 de 10).
                            */
                                int[] notas = {100, 50, 20, 10};
                                int sacar_turno_rest = sacar_turno;

                                System.out.println("Valor solicitado: R$ " + sacar_turno);

                                for (int nota : notas) {
                                    int quantidade = sacar_turno_rest / nota;
                                    if (quantidade > 0) {
                                        qtdnota_sacada_extrato+= quantidade;
                                        String textoNota = (quantidade == 1) ? "nota" : "notas";
                                        System.out.println(quantidade + " " + textoNota + " de R$ " + nota);
                                        sacar_turno_rest %= nota;
                                    }
                                }
                                System.out.println("SAQUE REALIZADO COM ÊXITO");
                                saldo -= sacar_turno;
                                sacar_total += sacar_turno;
                                qtdsaques_extrato++;
                                if (sacar_turno > sacar_maior) {
                                    sacar_maior = sacar_turno;
                                }

                            } else {
                                if (sacar_turno == 0) {
                                    System.out.println("ERRO: SAQUE " + sacar_turno + "R$ É IGUAL A ZERO");
                                }
                                if (sacar_turno < 0) {
                                    System.out.println("ERRO: SAQUE " + sacar_turno + "R$ É MENOR QUE ZERO");
                                }
                                if (!(sacar_turno % 10 == 0)) {
                                    System.out.println("ERRO: SAQUE " + sacar_turno + "R$ NÃO É MÚLTIPLO DE 10");
                                }
                                if (sacar_turno > saldo) {
                                    System.out.println("ERRO: SAQUE " + sacar_turno + "R$ É MAIOR QUE O SALDO ATUAL (" + saldo + ")");
                                }
                                if (sacar_turno + sacar_total > 1000) {
                                    System.out.println("ERRO: SAQUE " + sacar_turno + "R$ EXCEDE O TOTAL DIÁRIO A SER SACADO (R$1000.00)");
                                }
                            }
                            System.out.println("-------------");
                            System.out.println("REALIZAR OUTRO SAQUE? ");
                            System.out.println("(1)SIM / (2) NÃO");
                            sacar_new = sc.nextInt();
                            sc.nextLine();
                            if (sacar_new == 1) {
                                System.out.println("----------------");
                            }
                        } while (!(sacar_new == 2));
                        System.out.println("----------------");
                        break;

                    case 3:
                        //SACAR//
                        int resume = 2;
                        do {
                            System.out.println("EXTRATO BANCÁRIO:");
                            System.out.println("----------------");
                            System.out.println("SALDO DA CONTA: R$" + saldo);

                            System.out.println("------DEPOSITAR------");
                            System.out.println("QUANTIDADE DE DEPOSITOS: " + qtddeposito_extrato);
                            System.out.println("TOTAL DE DEPÓSITOS: R$" + depositar_pix_total);
                            System.out.println("ÚLTIMA CONTA DEPOSITADA: " + depositar_nome_extrato);
                            System.out.println("VALOR: R$" + depositar_pix_extrato);

                            System.out.println("------SACAR------");
                            String excedido = (sacar_total >= 1000) ? "SIM" : "NÃO";
                            System.out.println("EXCEDEU O LIMITE DIÁRIO: " + excedido);
                            System.out.println("QUANTIDADE DE SAQUES: " + qtdsaques_extrato);
                            System.out.println("TOTAL DE SAQUES: " + sacar_total);
                            System.out.println("MAIOR VALOR SACADO: " + sacar_maior);
                            System.out.println("TOTAL DE NOTAS SACADAS: " + qtdnota_sacada_extrato);
                            System.out.println("----------------");
                            System.out.println("RETORNAR AO MENU?");
                            System.out.println("(1) SIM / (2)NÃO");
                            resume = sc.nextInt();
                            if (resume == 1) {
                                System.out.println("----------------");
                            }
                        } while (resume == 2);

                    default:
                        System.out.println("RETORNANDO...");
                        System.out.println("----------------");
                        sc.nextLine();
                }
            }while(menu != 0);
            //Ao sair, mostre uma mensagem de agradecimento com o saldo final//
            System.out.println("OBRIGADO!");
            System.out.println("SALDO FINAL - R$" + saldo);
        }
    }
}
