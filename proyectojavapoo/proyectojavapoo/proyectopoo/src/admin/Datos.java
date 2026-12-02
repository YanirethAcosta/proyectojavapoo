
//crear programa para pedir datos String imprimirlo
package admin;

import javax.swing.JOptionPane;


public class Datos {

   
    public static void main(String[] args) {
       String d;
       Agenda info = new Agenda("");
       d = JOptionPane.showInputDialog("digite un dato");
       info.pedir(d);
       info.imprimir();
       d = JOptionPane.showInputDialog("digite un dato");
       info.pedir(d);
       info.imprimir();
    }
    
}
