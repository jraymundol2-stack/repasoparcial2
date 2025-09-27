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
public class Repasoparcial2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector=new Scanner(System.in);
        int opc;
        do{
        System.out.println("$$$$$$Calculadora Principal$$$$$$$$");
        System.out.println("1. 2a + 3b ");
        System.out.println("2.  a+b+c");
        System.out.println("3. a-b");
        System.out.println("4.  3c-5a");
        System.out.println("5.  (a-c)+(3b-4a)");
        System.out.println("6.   SALIR");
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
            opcion5 ();
            System.out.println("opc 5");
            break;
        }
        case 6: {
            
            break;
        }default :{
            System.out.println("Revice la operacion");
            break;
        }
}     
}while (opc!=6);{
    
}
}
    public static void opcion1(){
        int a[]=new int[3];
        int b[]=new int[3];
        
        int r[]=new int[3];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese los valores de a");
        for (i=0; i<3; i++){
            a[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de b");
        for (i=0; i<3; i++){
            b[i]=lector.nextInt();
        }
        
        for (i=0; i<3; i++){
            r[i]=2*a[i]+ 3*b[i];
            System.out.print("|"+r[i]+"|");
        }
            System.out.println("");
}
    public static void opcion2(){
        int a[]=new int[3];
        int b[]=new int[3];
        int c[]=new int[3];
        int r[]=new int[3];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese los valores de a");
        for (i=0; i<3; i++){
            a[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de b");
        for (i=0; i<3; i++){
            b[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de c");
        for (i=0; i<3; i++){
            c[i]=lector.nextInt();
        }
        for (i=0; i<3; i++){
            r[i]=a[i]+b[i]+c[i];
            System.out.print("|"+r[i]+"|");
        }
            System.out.println("");
}
    public static void opcion3(){
        int a[]=new int[3];
        int b[]=new int[3];
        
        int r[]=new int[3];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese los valores de a");
        for (i=0; i<3; i++){
            a[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de b");
        for (i=0; i<3; i++){
            b[i]=lector.nextInt();
        }
        
        for (i=0; i<3; i++){
            r[i]=a[i]-b[i];
            System.out.print("|"+r[i]+"|");
        }
        System.out.println("");
    }
    public static void opcion4(){
        int a[]=new int[3];
        int c[]=new int[3];
        
        int r[]=new int[3];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese los valores de a");
        for (i=0; i<3; i++){
            a[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de b");
        for (i=0; i<3; i++){
            c[i]=lector.nextInt();
        }
        
        for (i=0; i<3; i++){
            r[i]=3*c[i]- 5*a[i];
            System.out.print("|"+r[i]+"|");
        }
        System.out.println("");
 }           
public static void opcion5(){
        int a[]=new int[3];
        int b[]=new int[3];
        int c[]=new int[3];
        int r[]=new int[3];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese los valores de a");
        for (i=0; i<3; i++){
            a[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de b");
        for (i=0; i<3; i++){
            b[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de c");
        for (i=0; i<3; i++){
            c[i]=lector.nextInt();
        }
        for (i=0; i<3; i++){
            r[i]=(a[i]-c[i])+(3*b[i]-4*a[i]);
            System.out.print("|"+r[i]+"|");
        }
        System.out.println("");
}
}

