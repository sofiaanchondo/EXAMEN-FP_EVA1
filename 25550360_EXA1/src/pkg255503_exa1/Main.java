/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg255503_exa1;
import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Main 
{
   

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        String saldo;
        
        int contraseña,CD,RD,DD, usuario;
        CD = 1;
        RD = 2;
        DD = 3;
        double dinero;
        System.out.println("Bienvenido");
        System.out.println("Ingrese su contraseña");
        contraseña = input.nextInt();
        if (contraseña == 1234){
            System.out.println("Acceso concedido");
            
            System.out.println("MENU");
            System.out.println("Consultar dinero 1, Retitar dinero 2, Depositar dinero 3");
            usuario = input.nextInt();
            if (usuario == 1){
                       System.out.println("Saldo inicial 5000");
            }else if (usuario == 2){
                 System.out.println("Cantidad de monto a retirar");
                 
                
                       
            
            
        }else{
            System.out.println("Acceso Denegado");
        
                
        
        
        
        
    }
    
    }}}
