
package admin;

import javax.swing.JOptionPane;


public class Agenda {
    private String dato;//atributo
  
    public Agenda(String dato) {
        this.dato = dato;
    }
    
    public void pedir(String d){
       this.dato = d; 
    }
    
    public void imprimir(){
       JOptionPane.showMessageDialog(null, "el dato es: " + this.dato);
    }
}


//atributos: 4 regla
// public -- private -- protected
// 5 regla crear metodos --> contructor
//metodo: accion funcion que va hacer el objeto