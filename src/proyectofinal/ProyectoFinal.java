
package proyectofinal;

import java.util.Scanner;
public class ProyectoFinal {

    public static void main(String[] args) {
        //Declarar variables
        String cliente;
        double compra1,compra2,compra3,tc,pc;
        //Crear un objeto de lectura de datos
        Scanner lectura=new Scanner(System.in);
        //Entrada de datos
        System.out.print("Ingresar nombre del cliente: ");
        cliente=lectura.next();
        System.out.print("Ingresar primera compra: ");
        compra1=lectura.nextDouble();
        System.out.print("Ingresar segunda compra: ");
        compra2=lectura.nextDouble();
        System.out.print("Ingresar tercera comrpa: ");
        compra3=lectura.nextDouble();
        //Proceso de datos
        tc=compra1+compra2+compra3;
        pc=tc/3;
        //Salida de datos
        System.out.println("Total compras     :"+tc);
        System.out.println("Promedio compras  :"+pc);
    }
   
}
