/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repasoparcial2;

import java.util.Scanner;


/**
 *
 * @author Eliezer
 */
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector=new Scanner(System.in);
        int opc;
        do{
        System.out.println("$$$$$$Calculadora Principal$$$$$$$$");
        System.out.println("1. -2A+3B");
        System.out.println("2.  2B+4A");
        System.out.println("3. A-B");
        System.out.println("4.  B+3A");
        System.out.println("5.   SALIR");
        opc=lector.nextInt();
        switch (opc){
            case 1:{
                opcion1 ();
                System.out.println("opc 1:");
                break; 
        }
        case 2:{
            opcion2 ();
            System.out.println("opc 2");
            break;
    }
        case 3:{
            opcion3();
            System.out.println("Opc 3");
             break;
        }
        case 4: {
            
            opcion4 ();
            System.out.println("opc 4");
            break;
        }
        case 5: {
            
            break;
        }default :{
            System.out.println("Revice la operacion");
            break;
        }
}     
}while (opc!=5);
}
    public static  void opcion1(){
        
        int [][]A=new int [2][2];
        int [][]R=new int [2][2];
        int [][]B=new int [2][2];
        int i,j;
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                R[i][j]=-2*A[i][j]+3*B[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
}
    public static  void opcion2(){
        
        int [][]A=new int [2][2];
        int [][]R=new int [2][2];
        int [][]B=new int [2][2];
        int i,j;
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                R[i][j]=2*B[i][j]-4*A[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
}
    public static  void opcion3(){
        
        int [][]A=new int [2][2];
        int [][]R=new int [2][2];
        int [][]B=new int [2][2];
        int i,j;
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                R[i][j]=A[i][j]-B[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
}
    public static  void opcion4(){
        
        int [][]A=new int [2][2];
        int [][]R=new int [2][2];
        int [][]B=new int [2][2];
        int i,j;
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<2;j++){
                R[i][j]=B[i][j]+3*A[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
}
}