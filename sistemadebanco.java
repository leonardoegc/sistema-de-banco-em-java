import java.util.Scanner;


public class sistemadebanco {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("digite seu nome:");
        String nome = sc.nextLine();
        System.out.println("digite sua idade");
        int idade = sc.nextInt();
        System.out.println("digite seu saldo");
        double saldo = sc.nextDouble();
        
        
        if (saldo <0){
            System.out.println("conta bloqueada, negativada");
            return;
        }
        else if (idade <18){
            System.out.println("conta bloqueada, idade insufiente");
            return;
        }
        while (true) {
            System.out.println("escolha uma opcao, 1 mostrar saldo, 2 depositar, 3 sacar, 4 sair");
            int opcao = sc.nextInt();
           
            if (opcao== 1)  {  
                System.out.println(saldo);
            }
            else if (opcao == 2){
                System.out.println("qual valor deseja depositar?");
                double valor = sc.nextDouble();
                saldo  += valor;
            }
             else if (opcao == 3){
                System.out.println("qual valor deseja sacar?");
                double valor = sc.nextDouble();
                if (saldo < valor){
                    System.out.println("impossivel sacar");
                }
                else if (valor < 0) {
                    System.out.println("impossivel sacar");
                }
                else {
                       System.out.println("saque feito com sucesso");
                       saldo -= valor; 
                        }
            

            }
            else if (opcao == 4){
                System.out.println("valeu ate a proxima");
                break;
            }
            
            }
        }

    }


