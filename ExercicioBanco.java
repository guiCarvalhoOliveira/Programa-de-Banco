import java.util.Scanner;

public class ExercicioBanco {
    public static void main(String[] args) {
        //Programa de Banco
        //Variavel
        Scanner sc = new Scanner(System.in);
        double saldo = 0;
        int escolha;
        boolean correndo = true;
        double deposito;
        double saque;

        //Mensagem de bem vindo
        System.out.println("Bem vindo ao Banco!");
        System.out.println("--------------------------");

        //code / prompt user
        while(correndo){
            System.out.println("1) Ver saldo");
            System.out.println("2) Depositar");
            System.out.println("3) Sacar");
            System.out.println("4) Sair");
            System.out.println("--------------------------");
            System.out.print("Selecione sua opção: ");
            escolha = sc.nextInt();
            switch (escolha){
                case 1:
                    System.out.println("--------------------------");
                    System.out.printf("Saldo: R$%.2f\n" , saldo);
                    System.out.println("--------------------------");
                    break;
                case 2:
                    System.out.println("--------------------------");
                    do{
                        System.out.print("Quanto deseja depositar: ");
                        deposito = sc.nextDouble();
                        if(deposito<=0){
                            System.out.println("Valor Inválido!");
                    }
                }while(deposito<=0);

                    saldo += deposito;
                    System.out.println("--------------------------");
                    System.out.printf("R$%.2f adicionado!\n", deposito);
                    System.out.println("--------------------------");

                    break;
                case 3:
                    System.out.println("--------------------------");
                    do{
                        System.out.print("Quanto deseja sacar: ");
                        saque = sc.nextDouble();

                        if(saldo<saque){
                            System.out.println("Saldo insuficiente!");
                            System.out.println("--------------------------");
                            System.out.println("Saldo disponível: R$" + saldo);
                        }
                    }while(saldo<saque);
                    System.out.println("--------------------------");
                    System.out.printf("R$%.2f sacado com sucesso!\n", saque);
                    saldo -= saque;
                    break;

                case 4:
                    System.out.println("--------------------------");
                 System.out.println("Saindo do programa...");
                    System.out.println("--------------------------");
                    correndo = false;
                    break;
                    
                    default:System.out.print("Faça uma escolha válida!");
            }
        }
        sc.close();
    }
    }

