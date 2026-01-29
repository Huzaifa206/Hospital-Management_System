
package hospital.management.system;
import java.io.*;
import java.util.*;
import javax.swing.*;


public class AccountForm extends javax.swing.JFrame {

   
    public AccountForm() {
        initComponents();
        loadBillings();
    }
    private void loadBillings() {
    File dir = new File("billings");
    if (!dir.exists() || !dir.isDirectory()) {
        JOptionPane.showMessageDialog(this, "No billings directory found.");
        return;
    }

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    int total = 0;
    File[] files = dir.listFiles();
    if (files != null) {
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".txt")) {
                try {
                    String content = new String(java.nio.file.Files.readAllBytes(file.toPath())).trim();
                    int amount = Integer.parseInt(content); // Assumes cost is the only content
                    total += amount;

                    JLabel label = new JLabel(file.getName() + ": $" + amount);
                    panel.add(label);

                } catch (IOException | NumberFormatException e) {
                    e.printStackTrace(); // Handle malformed files gracefully
                }
            }
        }
    }

    BalanceLbl.setText("Total: $" + total);
    ScrollPane.setViewportView(panel);
}

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BalanceLbl = new javax.swing.JLabel();
        ScrollPane = new javax.swing.JScrollPane();
        jLabel2 = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BalanceLbl.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        BalanceLbl.setForeground(new java.awt.Color(0, 204, 102));
        BalanceLbl.setText("Total: 1000$");

        jLabel2.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        jLabel2.setText("Billings:");

        BackBtn.setBackground(new java.awt.Color(255, 153, 153));
        BackBtn.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        BackBtn.setText("Back");
        BackBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(169, 169, 169)
                        .addComponent(jLabel2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(BackBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 64, Short.MAX_VALUE)
                .addComponent(BalanceLbl)
                .addGap(156, 156, 156))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BalanceLbl)
                    .addComponent(BackBtn))
                .addGap(28, 28, 28)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AccountForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackBtn;
    private javax.swing.JLabel BalanceLbl;
    private javax.swing.JScrollPane ScrollPane;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
