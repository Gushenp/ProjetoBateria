
package Atividade_telefone_melhorada;

import java.util.Scanner;


public class BateriaCelular {
    //Definir variáveis
    private int nivel;

    //Importar coisas importantes
    Scanner scan = new Scanner(System.in);
    //construtores

    public BateriaCelular(int nivel) {
        this.nivel = nivel;
    }

    //setters e getters

    public void setNivel(int nivel) {
        if (nivel > 100){
            System.err.print("Nivel de bateria invalida! \nTente novamente: ");
            this.nivel = nivel;
        } else if (nivel < 0){
            System.err.print("Nivel de bateria invalida! \nTente novamente: ");
            this.nivel = nivel;
        } else {        
            this.nivel = nivel;
        }
    }

    public int getNivel() {
        return nivel;
    }
    
    //funções telefone
    
    public void carregar(){
        nivel = 100;
        System.out.println("-----------------------------"
                + "\nBateria TOTALMENTE carregada!"
                + "\n-----------------------------");
    }
    
    public void usar(){
        if (nivel > 0){
        System.out.println("-----------------------------"
                + "\nBateria USADA! -10%"
                + "\n-----------------------------");
            if (nivel < 10){
                nivel = 0;
            } else{
                nivel -= 10;
            }

        } else {
        System.out.println("-----------------------------"
                + "\nDispositivo DESCARREGADO! Carregue para usar mais!"
                + "\n-----------------------------");
        }
    }

    
    public void status(){
        System.out.println("-----------------------------"
        + "\nStatus do dispositivo: " + nivel);

        if (nivel > 71){
            System.out.println("Bateria alta!");
        }else if(nivel > 21){
            System.out.println("Bateria Media!");
        } else {
            System.out.println("Bateria Fraca!");
        }

        System.out.println("-----------------------------");
    }
    
    public void definir(){
        System.out.print("Digite o valor que voce deseja colocar a bateria (0-100): ");
        do{
            nivel = scan.nextInt();
        }while(nivel > 100 || nivel < 0);
        System.out.println("-----------------------------"
            + "\nBateria definida com SUCESSO!"
            + "\n-----------------------------");
    }
}
