/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.login;

import java.awt.Color;

/**
 *
 * @author samue
 */
public class Registrar extends javax.swing.JFrame {

    /**
     * Creates new form Registrar
     */
    public Registrar() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblCiudad = new javax.swing.JLabel();
        lblSitu = new javax.swing.JLabel();
        lblSistema = new javax.swing.JLabel();
        lblRegistro = new javax.swing.JLabel();
        lblCedula = new javax.swing.JLabel();
        lblApellidos = new javax.swing.JLabel();
        lblEdad = new javax.swing.JLabel();
        lblNombres = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        SpnEdad = new javax.swing.JSpinner();
        lblLogoMunicipio = new javax.swing.JLabel();
        RegresarBtn = new javax.swing.JPanel();
        lblRegresar = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        txtApellidos = new javax.swing.JTextField();
        txtUsuario = new javax.swing.JTextField();
        txtNombres = new javax.swing.JTextField();
        txtPCedula = new javax.swing.JPasswordField();
        lblCedula1 = new javax.swing.JLabel();
        txtPassword1 = new javax.swing.JPasswordField();
        jSeparator6 = new javax.swing.JSeparator();
        RegistrarBtn = new javax.swing.JPanel();
        lblRegistrar = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMinimumSize(new java.awt.Dimension(800, 500));
        jPanel1.setPreferredSize(new java.awt.Dimension(800, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblCiudad.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/FondoCiudad.jpg"))); // NOI18N
        jPanel1.add(lblCiudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, 330, 500));

        lblSitu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSitu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/SITU.png"))); // NOI18N
        jPanel1.add(lblSitu, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, 90, 90));

        lblSistema.setFont(new java.awt.Font("Book Antiqua", 1, 20)); // NOI18N
        lblSistema.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSistema.setText("SISTEMA DE TRANSPORTE URBANO");
        jPanel1.add(lblSistema, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 380, -1));

        lblRegistro.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblRegistro.setText("REGISTRO");
        jPanel1.add(lblRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, -1, -1));

        lblCedula.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblCedula.setText("Cedula:");
        jPanel1.add(lblCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 360, -1, -1));

        lblApellidos.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblApellidos.setText("Apellidos:");
        jPanel1.add(lblApellidos, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, -1, -1));

        lblEdad.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblEdad.setText("Edad:");
        jPanel1.add(lblEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 430, -1, -1));

        lblNombres.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblNombres.setText("Nombres:");
        jPanel1.add(lblNombres, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, -1, -1));

        lblUsuario.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblUsuario.setText("Usuario:");
        jPanel1.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, -1, -1));

        SpnEdad.setModel(new javax.swing.SpinnerNumberModel(12, 12, null, 1));
        SpnEdad.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                SpnEdadStateChanged(evt);
            }
        });
        jPanel1.add(SpnEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 420, 100, 30));

        lblLogoMunicipio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/Logo.jpeg"))); // NOI18N
        jPanel1.add(lblLogoMunicipio, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, 200, 90));

        RegresarBtn.setBackground(new java.awt.Color(0, 134, 190));

        lblRegresar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblRegresar.setForeground(new java.awt.Color(255, 255, 255));
        lblRegresar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRegresar.setText("REGRESAR");
        lblRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblRegresar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblRegresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblRegresarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblRegresarMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                lblRegresarMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout RegresarBtnLayout = new javax.swing.GroupLayout(RegresarBtn);
        RegresarBtn.setLayout(RegresarBtnLayout);
        RegresarBtnLayout.setHorizontalGroup(
            RegresarBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RegresarBtnLayout.createSequentialGroup()
                .addComponent(lblRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        RegresarBtnLayout.setVerticalGroup(
            RegresarBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegresarBtnLayout.createSequentialGroup()
                .addComponent(lblRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel1.add(RegresarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 460, 110, 30));
        jPanel1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 340, 10));
        jPanel1.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, 340, 10));
        jPanel1.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, 340, 10));
        jPanel1.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, 340, 10));

        txtApellidos.setBorder(null);
        txtApellidos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtApellidosKeyTyped(evt);
            }
        });
        jPanel1.add(txtApellidos, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 340, -1));

        txtUsuario.setBorder(null);
        jPanel1.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 340, -1));

        txtNombres.setBorder(null);
        txtNombres.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombresKeyTyped(evt);
            }
        });
        jPanel1.add(txtNombres, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 340, -1));

        txtPCedula.setBorder(null);
        txtPCedula.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPCedulaKeyTyped(evt);
            }
        });
        jPanel1.add(txtPCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, 340, -1));

        lblCedula1.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 12)); // NOI18N
        lblCedula1.setText("Contraseña:");
        jPanel1.add(lblCedula1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, -1, -1));

        txtPassword1.setBorder(null);
        jPanel1.add(txtPassword1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 330, 340, -1));
        jPanel1.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 340, 10));

        RegistrarBtn.setBackground(new java.awt.Color(0, 134, 190));

        lblRegistrar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        lblRegistrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRegistrar.setText("REGISTRAR");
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
            .addGroup(RegistrarBtnLayout.createSequentialGroup()
                .addComponent(lblRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        RegistrarBtnLayout.setVerticalGroup(
            RegistrarBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistrarBtnLayout.createSequentialGroup()
                .addComponent(lblRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel1.add(RegistrarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 460, 110, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lblRegresarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegresarMouseEntered
        RegresarBtn.setBackground(new Color (0,156,223));
    }//GEN-LAST:event_lblRegresarMouseEntered

    private void lblRegresarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegresarMouseExited
        RegresarBtn.setBackground(new Color (0,134,190));
    }//GEN-LAST:event_lblRegresarMouseExited

    private void SpnEdadStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_SpnEdadStateChanged
        int edad = (Integer) SpnEdad.getValue(); 
        if (edad < 12) {
            SpnEdad.setValue(12);
            javax.swing.JOptionPane.showMessageDialog(this, "La edad mínima permitida es de 12 años.", "Restricción de Edad", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SpnEdadStateChanged

    private void lblRegresarMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegresarMouseReleased
        Login LoginFrame = new Login();
        LoginFrame.setVisible(true);
        LoginFrame.pack();
        LoginFrame.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_lblRegresarMouseReleased

    private void txtPCedulaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPCedulaKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();
        } 
        else if (txtPCedula.getText().length() >= 10 && c != '\b') {
            evt.consume();
        }
    }//GEN-LAST:event_txtPCedulaKeyTyped

    private void txtNombresKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombresKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && c != ' ' && c != '\b') {
            evt.consume();
        } 
        else if (txtNombres.getText().length() >= 25 && c != '\b') {
            evt.consume();
        }
    }//GEN-LAST:event_txtNombresKeyTyped

    private void txtApellidosKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtApellidosKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isLetter(c) && c != ' ' && c != '\b') {
            evt.consume();
        } 
        else if (txtApellidos.getText().length() >= 25 && c != '\b') {
            evt.consume();
        }
    }//GEN-LAST:event_txtApellidosKeyTyped

    private void lblRegistrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegistrarMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_lblRegistrarMouseEntered

    private void lblRegistrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegistrarMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_lblRegistrarMouseExited

    private void lblRegistrarMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegistrarMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_lblRegistrarMouseReleased

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel RegistrarBtn;
    private javax.swing.JPanel RegresarBtn;
    private javax.swing.JSpinner SpnEdad;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblCedula1;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblLogoMunicipio;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblRegistrar;
    private javax.swing.JLabel lblRegistro;
    private javax.swing.JLabel lblRegresar;
    private javax.swing.JLabel lblSistema;
    private javax.swing.JLabel lblSitu;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JPasswordField txtPCedula;
    private javax.swing.JPasswordField txtPassword1;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
