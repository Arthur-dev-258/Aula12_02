
package aula12_02;

public class Aula12_02 {

    public static void main(String[] args) {
   
      try {
         
            contaCorrente conta1 = new contaCorrente(1000, 500);
            contaCorrente conta2 = new contaCorrente(200, 300);

            
            System.out.println("Saldo conta 1: " + conta1.mostrarSaldo());
            System.out.println("Saldo conta 2: " + conta2.mostrarSaldo());

            conta1.depositar(200);
            System.out.println("Conta 1 apos deposito: " + conta1.mostrarSaldo());

            
            conta2.sacar(100);
            System.out.println("Conta 2 apos saque: " + conta2.mostrarSaldo());

            conta1.transferir(300, conta2);
            System.out.println("Conta 1 apos transferencia: " + conta1.mostrarSaldo());
            System.out.println("Conta 2 apos receber transferencia: " + conta2.mostrarSaldo());

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

    } // fecha o main
} // fecha a classe
   

        
    

    


