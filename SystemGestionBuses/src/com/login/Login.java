/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.login;

import com.dashboard.Usuario;
import java.awt.Color;

/**
 *
 * @author samue
 */
public class Login extends javax.swing.JFrame {

    public Login() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JPanelLogin = new javax.swing.JPanel();
        lblLogoMunicipio = new javax.swing.JLabel();
        lblSistema = new javax.swing.JLabel();
        lblCiudad = new javax.swing.JLabel();
        lblSitu = new javax.swing.JLabel();
        lblUusario = new javax.swing.JLabel();
        lblContraseña = new javax.swing.JLabel();
        lblIniciarSesion = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        txtPassword = new javax.swing.JPasswordField();
        LoginBtn = new javax.swing.JPanel();
        lblEntrar = new javax.swing.JLabel();
        RegistrarBtn = new javax.swing.JPanel();
        lblRegistrar = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setResizable(false);

        JPanelLogin.setBackground(new java.awt.Color(255, 255, 255));
        JPanelLogin.setMinimumSize(new java.awt.Dimension(800, 500));
        JPanelLogin.setName(""); // NOI18N
        JPanelLogin.setPreferredSize(new java.awt.Dimension(800, 500));
        JPanelLogin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLogoMunicipio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/Logo.jpeg"))); // NOI18N
        JPanelLogin.add(lblLogoMunicipio, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 40, 200, 90));

        lblSistema.setFont(new java.awt.Font("Book Antiqua", 1, 20)); // NOI18N
        lblSistema.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSistema.setText("SISTEMA DE TRANSPORTE URBANO");
        JPanelLogin.add(lblSistema, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 380, -1));

        lblCiudad.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/FondoCiudad.jpg"))); // NOI18N
        JPanelLogin.add(lblCiudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, 330, 500));

        lblSitu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSitu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/SITU.png"))); // NOI18N
        JPanelLogin.add(lblSitu, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 40, 90, 90));

        lblUusario.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblUusario.setText("Usuario:");
        JPanelLogin.add(lblUusario, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 340, -1));

        lblContraseña.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblContraseña.setText("Contraseña:");
        JPanelLogin.add(lblContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, 340, -1));

        lblIniciarSesion.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblIniciarSesion.setText("INICIAR SESION");
        JPanelLogin.add(lblIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 160, -1, -1));

        txtUsuario.setForeground(new java.awt.Color(204, 204, 204));
        txtUsuario.setText("Ingrese su Usuario");
        txtUsuario.setBorder(null);
        txtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtUsuarioMousePressed(evt);
            }
        });
        JPanelLogin.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, 370, 20));
        JPanelLogin.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 340, 340, 10));
        JPanelLogin.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, 340, 10));

        txtPassword.setForeground(new java.awt.Color(204, 204, 204));
        txtPassword.setText("******************");
        txtPassword.setBorder(null);
        txtPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtPasswordMousePressed(evt);
            }
        });
        JPanelLogin.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 320, 340, -1));

        LoginBtn.setBackground(new java.awt.Color(0, 134, 190));

        lblEntrar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblEntrar.setForeground(new java.awt.Color(255, 255, 255));
        lblEntrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEntrar.setText("ENTRAR");
        lblEntrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEntrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEntrarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblEntrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblEntrarMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                lblEntrarMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout LoginBtnLayout = new javax.swing.GroupLayout(LoginBtn);
        LoginBtn.setLayout(LoginBtnLayout);
        LoginBtnLayout.setHorizontalGroup(
            LoginBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LoginBtnLayout.createSequentialGroup()
                .addComponent(lblEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        LoginBtnLayout.setVerticalGroup(
            LoginBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LoginBtnLayout.createSequentialGroup()
                .addComponent(lblEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        JPanelLogin.add(LoginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, 100, 30));

        RegistrarBtn.setBackground(new java.awt.Color(255, 255, 255));

        lblRegistrar.setBackground(new java.awt.Color(0, 0, 0));
        lblRegistrar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblRegistrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRegistrar.setText("Registrese Aqui");
        lblRegistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblRegistrar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblRegistrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblRegistrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblRegistrarMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                lblRegistrarMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout RegistrarBtnLayout = new javax.swing.GroupLayout(RegistrarBtn);
        RegistrarBtn.setLayout(RegistrarBtnLayout);
        RegistrarBtnLayout.setHorizontalGroup(
            RegistrarBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistrarBtnLayout.createSequentialGroup()
                .addComponent(lblRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        RegistrarBtnLayout.setVerticalGroup(
            RegistrarBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistrarBtnLayout.createSequentialGroup()
                .addComponent(lblRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        JPanelLogin.add(RegistrarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 440, 110, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JPanelLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JPanelLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lblEntrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEntrarMouseEntered
        LoginBtn.setBackground(new Color(0, 156, 223));
    }//GEN-LAST:event_lblEntrarMouseEntered

    private void lblEntrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEntrarMouseExited
        LoginBtn.setBackground(new Color(0, 134, 190));
    }//GEN-LAST:event_lblEntrarMouseExited

    private void txtUsuarioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuarioMousePressed
        if (txtUsuario.getText().equals("Ingrese su Usuario")) {
            txtUsuario.setText("");
            txtUsuario.setForeground(Color.black);
        }
        if (String.valueOf(txtPassword.getPassword()).isEmpty()) {
            txtPassword.setText("********");
            txtPassword.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txtUsuarioMousePressed

    private void txtPasswordMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtPasswordMousePressed
        if (String.valueOf(txtPassword.getPassword()).equals("********")) {
            txtPassword.setText("");
            txtPassword.setForeground(Color.black);
        }
        if (txtUsuario.getText().isEmpty()) {
            txtUsuario.setText("Ingrese su Usuario");
            txtUsuario.setForeground(Color.gray);
        }
    }//GEN-LAST:event_txtPasswordMousePressed

    private void lblEntrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEntrarMouseClicked
        javax.swing.JOptionPane.showMessageDialog(this, "Intento de login con los datos:\nUsuario: " + txtUsuario.getText() + "\nContraseña: " + String.copyValueOf(txtPassword.getPassword()), "LOGIN", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_lblEntrarMouseClicked

    private void lblRegistrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegistrarMouseEntered
        RegistrarBtn.setBackground(new Color(0, 156, 223));
    }//GEN-LAST:event_lblRegistrarMouseEntered

    private void lblRegistrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegistrarMouseExited
        RegistrarBtn.setBackground(new Color(0, 134, 190));
    }//GEN-LAST:event_lblRegistrarMouseExited

    private void lblRegistrarMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegistrarMouseReleased
        Registrar RegistraFrame = new Registrar();
        RegistraFrame.setVisible(true);
        RegistraFrame.pack();
        RegistraFrame.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_lblRegistrarMouseReleased

    private void lblEntrarMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEntrarMouseReleased
        String usuarioPrueba = "usuario1";
        String passwordPrueba = "usuario1";

        String usuarioIngresado = txtUsuario.getText().trim();
        String passwordIngresado = String.copyValueOf(txtPassword.getPassword());

        if (usuarioIngresado.equals(usuarioPrueba) && passwordIngresado.equals(passwordPrueba)) {

            Usuario DashboardFrame = new Usuario();
            DashboardFrame.setVisible(true);
            DashboardFrame.pack();
            DashboardFrame.setLocationRelativeTo(null);
            this.dispose();

        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Usuario o Contraseña incorrectos. Intente de nuevo.", "Error de Inicio de Sesión", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_lblEntrarMouseReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel JPanelLogin;
    private javax.swing.JPanel LoginBtn;
    private javax.swing.JPanel RegistrarBtn;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JLabel lblContraseña;
    private javax.swing.JLabel lblEntrar;
    private javax.swing.JLabel lblIniciarSesion;
    private javax.swing.JLabel lblLogoMunicipio;
    private javax.swing.JLabel lblRegistrar;
    private javax.swing.JLabel lblSistema;
    private javax.swing.JLabel lblSitu;
    private javax.swing.JLabel lblUusario;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
