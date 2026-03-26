package ui;

import entities.Nota;
import entities.Professor;
import entities.Turma;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import service.NotaService;

public class PainelDeAlunosDaTurma extends javax.swing.JFrame {

    private Turma turma;
    private Professor professor;
    private DefaultTableModel model;
    private double valor;
    NotaService notaservice = new NotaService();

    public PainelDeAlunosDaTurma(Turma turma, Professor professor) {
        this.turma = turma;
        this.professor = professor;

        initComponents();

        inputTurma.setText(turma.toString());

        carregarNotas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        inputVoltar1 = new javax.swing.JButton();
        inputTurma = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableNotas = new javax.swing.JTable();
        inputVoltar2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        inputVoltar1.setText("Voltar");
        inputVoltar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputVoltar1ActionPerformed(evt);
            }
        });

        inputTurma.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        inputTurma.setText("Turma");

        tableNotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tableNotas);

        inputVoltar2.setText("Salvar");
        inputVoltar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputVoltar2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(inputTurma)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(inputVoltar1, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 220, Short.MAX_VALUE)
                        .addComponent(inputVoltar2, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(inputVoltar1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inputVoltar2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addComponent(inputTurma)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 334, Short.MAX_VALUE)
                .addContainerGap())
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

    private void inputVoltar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputVoltar2ActionPerformed
        if (tableNotas.isEditing()) {
            tableNotas.getCellEditor().stopCellEditing();
        }
        
        for (int i = 0; i < model.getRowCount(); i++) {

            int idNota = (int) model.getValueAt(i, 0);
            String texto = model.getValueAt(i, 3).toString().trim();

            if (texto.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "A nota não pode estar vazia. Linha: " + (i + 1));
                return;
            }

            try {
                valor = Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Nota inválida na linha " + (i + 1) + ". Digite apenas números.");
                return;
            }

            if (valor < 0 || valor > 10) {
                javax.swing.JOptionPane.showMessageDialog(this, "A nota deve estar entre 0 e 10.\nErro na linha: " + (i + 1));
                return;
            }

            boolean response = notaservice.atualizarNota(idNota, valor);
            if (!response) {
                JOptionPane.showMessageDialog(this, "Não foi possível atualizar a nota na linha: " + (i + 1));
                return;
            }
        }

        javax.swing.JOptionPane.showMessageDialog(this, "Notas salvas com sucesso!");
    }//GEN-LAST:event_inputVoltar2ActionPerformed

    private void carregarNotas() {
        String[] colunas = {
            "ID",
            "Aluno",
            "Disciplina",
            "Nota"
        };

        model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 3) {
                    return Double.class;
                }
                return String.class;
            }
        };
        
        List<Nota> notas = notaservice.buscarPorDisciplina(turma.getId(), professor.getId());
        for (Nota n : notas) {
            model.addRow(new Object[]{
                n.getId(),
                n.getAlunoNome(),
                n.getDisciplina(),
                n.getValor()
            });
        }
        tableNotas.setModel(model);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel inputTurma;
    private javax.swing.JButton inputVoltar1;
    private javax.swing.JButton inputVoltar2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableNotas;
    // End of variables declaration//GEN-END:variables
}
