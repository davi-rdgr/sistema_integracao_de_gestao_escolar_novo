package ui;

import entities.Aluno;
import entities.Nota;
import javax.swing.table.DefaultTableModel;
import service.AlunoService;
import utilities.TurmaDAO;
import utilities.NotaDAO;

public class TelaAluno extends javax.swing.JFrame {

    private final Aluno aluno;
    private final Aluno alunoInfo;
    AlunoService alunoService = new AlunoService();
    TurmaDAO turma = new TurmaDAO();
    NotaDAO nota = new NotaDAO();

    public TelaAluno(Aluno aluno) {
        this.aluno = aluno;
        this.alunoInfo = alunoService.carregarCompleto(aluno);

        initComponents();
        popularAluno(turma, nota);
    }

    private void popularAluno(TurmaDAO turma, NotaDAO nota) {
        labelNome.setText(aluno.getNome());
        labelEmail.setText(aluno.getEmail());
        labelTurma.setText(turma.buscarTurmaPorAlunoId(aluno.getId()));
        carregarNotasTabela(nota);
    }

    private void carregarNotasTabela(NotaDAO notaDAO) {
        String[] colunas = {"Disciplina", "Nota"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);
        
        for (Nota n : notaDAO.buscarPorAlunoId(aluno.getId())) {
            Object[] linha = {
                n.getDisciplina(),
                n.getValor()
            };
            model.addRow(linha);
        }
        tableNotas.setModel(model);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        labelNome = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        labelEmail = new javax.swing.JLabel();
        labelTurma = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableNotas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        labelNome.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        labelNome.setText("nome");

        jLabel2.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        jLabel2.setText("Sistema de Integração de Gestão Escolar");

        labelEmail.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        labelEmail.setText("email");

        labelTurma.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        labelTurma.setText("turma");

        tableNotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tableNotas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(233, 233, 233)
                                .addComponent(jLabel2))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelEmail)
                                    .addComponent(labelNome)
                                    .addComponent(labelTurma))))
                        .addGap(0, 216, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                .addGap(4, 4, 4)
                .addComponent(labelNome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelEmail)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelTurma)
                .addGap(35, 35, 35)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelEmail;
    private javax.swing.JLabel labelNome;
    private javax.swing.JLabel labelTurma;
    private javax.swing.JTable tableNotas;
    // End of variables declaration//GEN-END:variables
}
