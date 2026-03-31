/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula2.exercicio13;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula2Exercicio13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double sb,vp,lp;
        sb=Double.parseDouble(JOptionPane.showInputDialog("Digite o Salário Bruto:"));
        vp=Double.parseDouble(JOptionPane.showInputDialog("Digite o Valor da prestação:"));
        lp=sb*0.3;

        if(vp<=lp){
            JOptionPane.showMessageDialog(null,"Empréstimo Concedido!");
        }else{
            JOptionPane.showMessageDialog(null,"Empréstimo NEGADO!");
        }
    }
}
