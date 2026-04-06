
package Atividade_telefone_melhorada;

import java.util.Scanner;

public class AtividadesTelefone {

    public static void main(String[] args) {
        _funcoes_telefone();
    }
    
    public static void _funcoes_telefone(){
        Scanner scan = new Scanner(System.in);
        BateriaCelular bateria = new BateriaCelular(100);
        
        int escolhaUsuario = 0;
        
        do{
        
            System.out.print("Oque voce deseja fazer?"
                    + "\n1 - Definir nivel bateria."
                    + "\n2 - Carregar dispositivo."
                    + "\n3 - Usar dispositivo."
                    + "\n4 - Mostrar Status."
                    + "\n5 - Sair."
                    + "\n--> ");
            escolhaUsuario = scan.nextInt();

            switch (escolhaUsuario) {
                case 1:
                    bateria.definir();
                    break;
                case 2: 
                    bateria.carregar();
                    break;
                case 3: 
                    bateria.usar();
                    break;
                case 4: 
                    bateria.status();
                    break;
                default:
                    return;
            }
        }while(escolhaUsuario != 5);
        
        System.out.println("Porgrama Finalizado!!");
        scan.close();
    }

}
