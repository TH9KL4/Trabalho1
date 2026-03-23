package com.mycompany.trabalho1;
//1
import java.util.Scanner;
public class Trabalho1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int cap,pes=0,max,andar=1,op,valor;
        System.out.print("Capacidade: ");
        cap=sc.nextInt();
        System.out.print("Andares do predio: ");
        max=sc.nextInt();
        do{
            System.out.println("0-Sair 1-Entrar 2-Sair pessoas 3-Subir 4-Descer 5-Relatorio");
            System.out.print("Opcao: ");
            op=sc.nextInt();
            if(op==1){
                System.out.print("Entrando: ");
                valor=sc.nextInt();
                pes=pes+valor;
                if(pes>cap) pes=cap;
            }
            else if(op==2){
                System.out.print("Saindo: ");
                valor=sc.nextInt();
                pes=pes-valor;
                if(pes<0) pes=0;
            }
            else if(op==3){
                System.out.print("Subindo: ");
                valor=sc.nextInt();
                andar=andar+valor;
                if(andar>max) andar=max;
            }
            else if(op==4){
                System.out.print("Descendo: ");
                valor=sc.nextInt();
                andar=andar-valor;
                if(andar<1) andar=1;
            }
            else if(op==5){
                System.out.println("Capacidade: "+cap);
                System.out.println("Pessoas: "+pes);
                System.out.println("Andares: "+max);
                System.out.println("Andar: "+andar);
            }
        }while(op!=0);
    }
}