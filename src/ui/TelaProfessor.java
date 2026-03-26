package ui;

import entities.Professor;
import javax.swing.JOptionPane;
import service.TurmaService;

public class TelaProfessor extends javax.swing.JFrame {
    private final Professor professor;
    TurmaService turmaService = new TurmaService();

    public TelaProfessor(Professor professor) {
        this.professor = professor;

        initComponents();
        popularProfessor();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        inputNotas = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        inputNome = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        inputEmail = new javax.swing.JLabel();
        inputTurmas = new javax.swing.JButton();

        inputNotas.setText("Atualizar Notas");
        inputNotas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputNotasActionPerformed(evt);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        inputNome.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        inputNome.setText("nome");

        jLabel2.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        jLabel2.setText("Sistema de Integração de Gestão Escolar");

        inputEmail.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        inputEmail.setText("email");

        inputTurmas.setText("Minhas Turmas");
        inputTurmas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputTurmasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(inputTurmas, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(inputNome)
                            .addComponent(inputEmail)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(228, 228, 228)
                        .addComponent(jLabel2)))
                .addContainerGap(227, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30)
                .addComponent(inputNome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inputEmail)
                .addGap(101, 101, 101)
                .addComponent(inputTurmas, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(157, 157, 157))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 8, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void inputTurmasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputTurmasActionPerformed

        var turmas = turmaService.buscarPorProfessor(professor.getId());
        if (turmas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Este Professor ainda não possui turmas cadastradas.");
            return;
        }

        new PainelTurmas(turmas, professor).setVisible(true);
    }//GEN-LAST:event_inputTurmasActionPerformed

    private void inputNotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputNotasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inputNotasActionPerformed

    private void popularProfessor() {
        inputNome.setText(professor.getNome());
        inputEmail.setText(professor.getEmail());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel inputEmail;
    private javax.swing.JLabel inputNome;
    private javax.swing.JButton inputNotas;
    private javax.swing.JButton inputTurmas;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
