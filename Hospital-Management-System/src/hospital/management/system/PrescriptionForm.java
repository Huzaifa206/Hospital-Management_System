
package hospital.management.system;
import java.io.*;
import java.util.*;
import javax.swing.*;


public class PrescriptionForm extends javax.swing.JFrame {

    
    public PrescriptionForm() {
        initComponents();
        File dir = new File("appointments");

        if (dir.exists() && dir.isDirectory()) {
            Set<String> uniquePatientNames = new HashSet<>(); 

            for (File file : dir.listFiles()) {
                if (file.isFile() && file.getName().endsWith(".txt")) {
                    String fileName = file.getName();
                    String[] parts = fileName.split("_");
                    if (parts.length >= 2) {
                        String patientName = parts[0];
                        uniquePatientNames.add(patientName);
                    }
                }
            }

            for (String name : uniquePatientNames) {
                ComboBox.addItem(name); 
            }
        }

    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Submit = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TextArea = new javax.swing.JTextArea();
        ComboBox = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        CostFld = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Submit.setBackground(new java.awt.Color(153, 255, 153));
        Submit.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        Submit.setText("Submit");
        Submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SubmitActionPerformed(evt);
            }
        });

        TextArea.setColumns(20);
        TextArea.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        TextArea.setRows(5);
        jScrollPane1.setViewportView(TextArea);

        ComboBox.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        ComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
        ComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboBoxActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        jLabel1.setText("Patients");

        jLabel2.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        jLabel2.setText("Treatment");

        CostFld.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        CostFld.setText("1000");
        CostFld.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CostFldActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Cascadia Code", 0, 12)); // NOI18N
        jLabel3.setText("Enter Treatment Cost:");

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(34, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(CostFld, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Submit))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(BackBtn))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(41, 41, 41))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(BackBtn)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Submit)
                    .addComponent(CostFld, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboBoxActionPerformed

    private void SubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitActionPerformed
        String patientName = (String) ComboBox.getSelectedItem(); 
        String prescriptionText = TextArea.getText(); 
        String costText = CostFld.getText().trim();

        if (patientName == null || patientName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a patient name first.");
            return;
        }

        if (costText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the treatment cost.");
            return;
        }

        File prescriptionsDir = new File("prescriptions");
        if (!prescriptionsDir.exists()) prescriptionsDir.mkdir();

        File billingsDir = new File("billings");
        if (!billingsDir.exists()) billingsDir.mkdir();
        
        File patientBillingsDir = new File("patientbillings");
        if (!patientBillingsDir.exists()) patientBillingsDir.mkdir();


        int count = 1;
        File[] existingPrescriptions = prescriptionsDir.listFiles();
        if (existingPrescriptions != null) {
            for (File file : existingPrescriptions) {
                if (file.getName().startsWith(patientName + "_") && file.getName().endsWith(".txt")) {
                    count++;
                }
            }
        }

        String suffix = patientName + "_" + count + ".txt";
        File prescriptionFile = new File(prescriptionsDir, suffix);
        File patientBillingFile = new File(patientBillingsDir, suffix);
        File billingFile = new File(billingsDir, suffix);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(prescriptionFile))) {
            writer.write(prescriptionText);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save prescription: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(billingFile))) {
            writer.write(costText);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save billing info: " + e.getMessage());
            e.printStackTrace();
            return;
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(patientBillingFile))) {
            writer.write(costText);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save patient billing info: " + e.getMessage());
            e.printStackTrace();
            return;
        }


        JOptionPane.showMessageDialog(this, "Prescription and billing saved successfully as:\n" + suffix);
    }//GEN-LAST:event_SubmitActionPerformed

    private void CostFldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CostFldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CostFldActionPerformed

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PrescriptionForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackBtn;
    private javax.swing.JComboBox<String> ComboBox;
    private javax.swing.JTextField CostFld;
    private javax.swing.JButton Submit;
    private javax.swing.JTextArea TextArea;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
