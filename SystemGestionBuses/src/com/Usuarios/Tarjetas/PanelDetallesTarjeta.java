/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.Usuarios.Tarjetas;

import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 *
 * @author samue
 */
public class PanelDetallesTarjeta extends javax.swing.JPanel {

    public PanelDetallesTarjeta() {
        initComponents();
        agregarPlaceholderListeners();
        aplicarRestriccionesEntrada();
        
    }
    private void agregarPlaceholderListeners() {
        addPlaceholderBehavior(txtNumeroTarjeta, "Número de la Tarjeta");
        addPlaceholderBehavior(txtExpira, "Expira (MM/AA)");
        addPlaceholderBehavior(txtTitular, "Nombre del Titular");
        addPlaceholderBehavior(txtCVV, "CVV");
    }

    private void addPlaceholderBehavior(javax.swing.JTextField textField, String placeholderText) {
        
        textField.setForeground(Color.GRAY);
        
        textField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholderText)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK); 
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholderText);
                    textField.setForeground(Color.GRAY);
                }
            }
        });
    }
    
    private void aplicarRestriccionesEntrada() {
        addNumericRestriction(txtNumeroTarjeta, 16); 

        addExpiryDateRestriction(txtExpira);
        
        addTextRestriction(txtTitular);
        
        addNumericRestriction(txtCVV, 4);
    }
    
    private void addNumericRestriction(javax.swing.JTextField textField, int maxLength) {
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) || textField.getText().length() >= maxLength) {
                    e.consume();
                }
            }
        });
    }
    
    private void addTextRestriction(javax.swing.JTextField textField) {
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isLetter(c) || Character.isSpaceChar(c) || c == KeyEvent.VK_BACK_SPACE)) {
                    e.consume();
                }
            }
        });
    }
    
    private void addExpiryDateRestriction(javax.swing.JTextField textField) {
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String text = textField.getText();
                
                if (text.length() >= 5) {
                    e.consume();
                    return;
                }

                if (!Character.isDigit(c)) {
                    e.consume();
                    return;
                }

                if (text.length() == 1) {
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        String currentText = textField.getText();
                        if (currentText.length() == 2 && !currentText.contains("/")) {
                            try {
                                int mes = Integer.parseInt(currentText);
                                if (mes > 12) {
                                }
                            } catch (NumberFormatException ex) {
                            }
                            textField.setText(currentText + "/");
                        }
                    });
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtNumeroTarjeta = new javax.swing.JTextField();
        txtExpira = new javax.swing.JTextField();
        txtTitular = new javax.swing.JTextField();
        txtCVV = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));

        txtNumeroTarjeta.setBackground(new java.awt.Color(204, 204, 204));
        txtNumeroTarjeta.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtNumeroTarjeta.setText("Número de la Tarjeta");

        txtExpira.setBackground(new java.awt.Color(204, 204, 204));
        txtExpira.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtExpira.setText("Expira (MM/AA)");

        txtTitular.setBackground(new java.awt.Color(204, 204, 204));
        txtTitular.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtTitular.setText("Nombre del Titular");

        txtCVV.setBackground(new java.awt.Color(204, 204, 204));
        txtCVV.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtCVV.setText("CVV");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtExpira)
                    .addComponent(txtNumeroTarjeta, javax.swing.GroupLayout.DEFAULT_SIZE, 167, Short.MAX_VALUE)
                    .addComponent(txtTitular)
                    .addComponent(txtCVV))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(txtNumeroTarjeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtExpira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtTitular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtCVV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField txtCVV;
    private javax.swing.JTextField txtExpira;
    private javax.swing.JTextField txtNumeroTarjeta;
    private javax.swing.JTextField txtTitular;
    // End of variables declaration//GEN-END:variables
}
