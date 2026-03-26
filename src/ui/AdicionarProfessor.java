package ui;

import entities.Admin;
import entities.Disciplina;
import entities.Professor;
import entities.Turma;
import java.util.List;
import javax.swing.JOptionPane;
import service.DisciplinaService;
import service.ProfessorService;
import service.TurmaService;

public class AdicionarProfessor extends javax.swing.JFrame {

    private final Admin admin;
    private List<Turma> turmas;
    private List<Disciplina> disciplinas;
    ProfessorService professorService = new ProfessorService();
    TurmaService turmaService = new TurmaService();
    DisciplinaService disciplinaService = new DisciplinaService();

    public AdicionarProfessor(Admin admin) {
        this.admin = admin;

        initComponents();
        carregarTurmas();
        carregarDisciplinas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        inputTurma = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        inputSenha = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        inputLogin = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        inputEmail = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        inputNome = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        inputSalvar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        inputEspecialidade = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setText("Voltar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        inputTurma.setModel(new javax.swing.DefaultComboBoxModel<Turma>());

        jLabel7.setText("Turma:");

        jLabel6.setText("Senha:");

        jLabel5.setText("Login:");

        jLabel2.setText("Email:");

        jLabel1.setText("Nome:");

        inputSalvar.setText("Salvar");
        inputSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputSalvarActionPerformed(evt);
            }
        });

        jLabel8.setText("Especialidade:");

        inputEspecialidade.setModel(new javax.swing.DefaultComboBoxModel<>());

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel8)
                    .addComponent(inputTurma, 0, 396, Short.MAX_VALUE)
                    .addComponent(jLabel7)
                    .addComponent(inputSenha, javax.swing.GroupLayout.DEFAULT_SIZE, 396, Short.MAX_VALUE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel5)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(inputSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(inputLogin, javax.swing.GroupLayout.DEFAULT_SIZE, 396, Short.MAX_VALUE)
                    .addComponent(inputEspecialidade, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(14, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel1)
                        .addComponent(inputEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 396, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addComponent(inputNome))
                    .addContainerGap(15, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(inputSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(135, 135, 135)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inputLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inputSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inputEspecialidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(inputTurma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(77, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(84, 84, 84)
                    .addComponent(jLabel1)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(inputNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(jLabel2)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(inputEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(288, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void inputSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputSalvarActionPerformed
        if (validarCampos()) {
            Turma turmaSelecionada = (Turma) inputTurma.getSelectedItem();
            Disciplina disciplinaSelecionada = (Disciplina) inputEspecialidade.getSelectedItem();
            int turmaId = turmaSelecionada.getId();
            int disciplinaId = disciplinaSelecionada.getId();
            Professor professor = new Professor(inputNome.getText(), inputEmail.getText(), inputLogin.getText());

            boolean responseExistProf = professorService.existeProfessorMesmaEspecialidade(turmaId, disciplinaId);
            if (!responseExistProf) {
                boolean response = professorService.criarProfessor(professor, disciplinaId, inputSenha.getText(), turmaId);

                if (response) {
                    JOptionPane.showMessageDialog(this, "Usuário criado com sucesso!");
                    limparCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Ocorreu um erro ao cadastrar o professor.");
                }
                return;
            }
            JOptionPane.showMessageDialog(this, "Professor com disciplina " + disciplinaSelecionada.getNome() + " já cadastrado nessa turma."
            );
        }
    }//GEN-LAST:event_inputSalvarActionPerformed

    private Boolean validarCampos() {
        String nome = inputNome.getText().trim();
        String email = inputEmail.getText().trim();
        String login = inputLogin.getText().trim();
        String senha = new String(inputSenha.getPassword());

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Nome não pode estar vazio.");
            return false;
        }

        if (login.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Login não pode estar vazio.");
            return false;
        }

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Email não pode estar vazio.");
            return false;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(rootPane, "Email inválido.");
            return false;
        }

        if (senha.isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Senha não pode estar vazia.");
            return false;
        }

        if (senha.length() < 4) {
            JOptionPane.showMessageDialog(rootPane, "Senha deve ter pelo menos 4 caracteres.");
            return false;
        }

        return true;
    }

    private void carregarDisciplinas() {
        disciplinas = disciplinaService.buscarTodas();

        inputEspecialidade.removeAllItems();
        for (Disciplina d : disciplinas) {
            inputEspecialidade.addItem(d);
        }
    }

    private void carregarTurmas() {
        turmas = turmaService.buscarTodas();

        inputTurma.removeAllItems();
        for (Turma t : turmas) {
            inputTurma.addItem(t);
        }
    }

    private void limparCampos() {
        inputNome.setText("");
        inputEmail.setText("");
        inputLogin.setText("");
        inputSenha.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField inputEmail;
    private javax.swing.JComboBox<Disciplina> inputEspecialidade;
    private javax.swing.JTextField inputLogin;
    private javax.swing.JTextField inputNome;
    private javax.swing.JButton inputSalvar;
    private javax.swing.JPasswordField inputSenha;
    private javax.swing.JComboBox<Turma> inputTurma;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
