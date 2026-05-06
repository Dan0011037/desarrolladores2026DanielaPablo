/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package program;

import java.util.Scanner;

/**
 *
 * @author shpctac10005
 */
public class Program {


    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        String x = scan.nextLine();
        
        char[] letras = new char[x.length()];
        
        for(int i=0;i<x.length();i++)
        
           letras[i] = x.charAt(i);
        
    
        //scan.nextLine();
        int num = scan.nextInt();
      

        for(int i=0;i<letras.length;i++){
      
            if(letras[i]>='A' && letras[i]<='Z' || letras[i]>='a' && letras[i]<='z')
            
                letras[i]+=(num-(((int)(((int)letras[i]+num>(letras[i]>='A' && letras[i]<='Z' ?90:122)?26:0)))));
                
            System.out.print(letras[i]);

        
        }
        
        System.out.println(" ");
        
        for(int i=0;i<letras.length;i++){

            if(letras[i]>='A' && letras[i]<='Z' || letras[i]>='a' && letras[i]<='z')
                letras[i]-=(num-(((int)(((int)letras[i]-num<(letras[i]>='A' && letras[i]<='Z' ?65:97)?26:0)))));
            
            System.out.print(letras[i]);

        
        }
        
    }
}

