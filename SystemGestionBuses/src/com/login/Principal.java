/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.login;

import com.dashboard.Administrador;
import com.dashboard.Operador;
import com.dashboard.Usuario;
/**
 *
 * @author samue
*/
/**
public class Principal {
    public static void main(String[] args){
        Login LoginFrame = new Login();
        LoginFrame.setVisible(true);
        LoginFrame.pack();
        LoginFrame.setLocationRelativeTo(null);
    }
}
*/

public class Principal {
    public static void main(String[] args){
        Operador OperadorFrame = new Operador();
        OperadorFrame.setVisible(true);
        OperadorFrame.pack();
        OperadorFrame.setLocationRelativeTo(null);
    }
}

/**
public class Principal {
    public static void main(String[] args){
        Administrador AdministradorFrame = new Administrador();
        AdministradorFrame.setVisible(true);
        AdministradorFrame.pack();
        AdministradorFrame.setLocationRelativeTo(null);
    }
}
*/