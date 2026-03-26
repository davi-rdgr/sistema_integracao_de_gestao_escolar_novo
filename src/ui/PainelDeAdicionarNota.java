package ui;

import entities.Aluno;
import entities.Professor;
import entities.Turma;
import java.util.List;
import service.AlunoService;
import service.NotaService;

public class PainelDeAdicionarNota extends javax.swing.JFrame {

    private List<Aluno> alunos;
    private Turma turma;
    private Professor professor;
    private double valor;
    AlunoService alunoService = new AlunoService();
    NotaService notaService = new NotaService();

    public PainelDeAdicionarNota(Turma turma, Professor professor) {
        initComponents();

        this.turma = turma;
        this.professor = professor;

        carregarAlunos();
        carregarDisciplinas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        inputVoltar1 = new javax.swing.JButton();
        btnAbrir = new javax.swing.JButton();
        comboAlunos = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        comboDisciplina = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        inputNota = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        inputVoltar1.setText("Voltar");
        inputVoltar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputVoltar1ActionPerformed(evt);
            }
        });

        btnAbrir.setText("Salvar");
        btnAbrir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirActionPerformed(evt);
            }
        });

        comboAlunos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel1.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel1.setText("Aluno:");

        jLabel2.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel2.setText("Disciplina:");

        comboDisciplina.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel3.setText("Nota:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(inputNota, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboDisciplina, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(comboAlunos, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(inputVoltar1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 203, Short.MAX_VALUE)
                                .addComponent(btnAbrir, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(20, 20, 20))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAbrir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inputVoltar1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboAlunos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboDisciplina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inputNota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(184, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void inputVoltar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputVoltar1ActionPerformed
        this.dispose();
    }//GEN-LAST:event_inputVoltar1ActionPerformed

    private void btnAbrirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirActionPerformed
        String textoNota = inputNota.getText().trim();

        if (textoNota.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Digite uma nota.");
            return;
        }

        try {
            valor = Double.parseDouble(textoNota);
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "A nota deve ser numérica.");
            return;
        }

        if (valor < 0 || valor > 10) {
            javax.swing.JOptionPane.showMessageDialog(this, "A nota deve estar entre 0 e 10.");
            return;
        }

        salvarNota(valor);
    }//GEN-LAST:event_btnAbrirActionPerformed

    private void carregarAlunos() {
        alunos = alunoService.buscarPorTurma(turma.getId());

        comboAlunos.removeAllItems();
        for (Aluno a : alunos) {
            comboAlunos.addItem(a.getNome());
        }
    }

    private void carregarDisciplinas() {
        comboDisciplina.removeAllItems();
        comboDisciplina.addItem(professor.getEspecialidade());
    }

    private void salvarNota(double valor) {
        int index = comboAlunos.getSelectedIndex();
        boolean response = false;

        if (index == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um aluno.");
            return;
        }

        Aluno alunoSelecionado = alunos.get(index);

        try {
            response = notaService.inserirNota(alunoSelecionado.getId(), turma.getId(), professor.getEspecialidade(), valor);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Não foi possível salvar a nota! Tente novamente");
            System.out.println(e);
        }

        if (response) {
            javax.swing.JOptionPane.showMessageDialog(this, "Nota salva com sucesso!");
        }

        inputNota.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrir;
    private javax.swing.JComboBox<String> comboAlunos;
    private javax.swing.JComboBox<String> comboDisciplina;
    private javax.swing.JTextField inputNota;
    private javax.swing.JButton inputVoltar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
