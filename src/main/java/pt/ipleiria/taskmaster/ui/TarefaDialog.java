package pt.ipleiria.taskmaster.ui;

import pt.ipleiria.taskmaster.model.Estado;
import pt.ipleiria.taskmaster.model.Prioridade;
import pt.ipleiria.taskmaster.model.Tarefa;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TarefaDialog extends JDialog {

    //--------------------------------------------------------
    // Cores do protótipo
    //--------------------------------------------------------
    private static final Color COR_NAVY   = new Color(26,  58,  107);
    private static final Color COR_LARANJA= new Color(196, 78,  8);
    private static final Color COR_FUNDO  = new Color(247, 244, 239);
    private static final Color COR_TEXTO  = new Color(28,  23,  16);
    private static final Color COR_MUTED  = new Color(92,  82,  72);
    private static final Color COR_BORDA  = new Color(200, 190, 176);
    private static final Color COR_ERRO   = new Color(196, 78,  8);


    //--------------------------------------------------------
    // Atributos
    //--------------------------------------------------------
    private Tarefa resultado       = null;
    private Tarefa tarefaExistente;

    private JTextField campoTitulo;
    private JTextArea  campoDescricao;
    private JTextField campoPrazo;
    private JComboBox  campoCategoria;
    private JComboBox  campoPrioridade;
    private JComboBox  campoEstado;
    private JLabel     lblErroTitulo;


    //--------------------------------------------------------
    // Construtor para NOVA tarefa (campos vazios)
    //--------------------------------------------------------
    public TarefaDialog(Frame parent) {
        this(parent, null);
    }


    //--------------------------------------------------------
    // Construtor para EDITAR tarefa existente
    // Se existente for null os campos ficam vazios
    // Se existente não for null os campos são pré-preenchidos
    //--------------------------------------------------------
    public TarefaDialog(Frame parent, Tarefa existente) {
        super(parent, existente == null ? "Nova Tarefa" : "Editar Tarefa", true);
        this.tarefaExistente = existente;

        //--------------------------------------------------------
        // Inicializar campos
        //--------------------------------------------------------
        campoTitulo    = criarTextField(25);
        campoDescricao = new JTextArea(4, 25);
        campoPrazo     = criarTextField(10);
        campoCategoria  = criarComboBox();
        campoPrioridade = criarComboBox();
        campoEstado     = criarComboBox();
        lblErroTitulo   = new JLabel("O título é obrigatório.");

        campoDescricao.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        campoDescricao.setBackground(Color.WHITE);
        campoDescricao.setForeground(COR_TEXTO);
        campoDescricao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
        ));

        lblErroTitulo.setForeground(COR_ERRO);
        lblErroTitulo.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblErroTitulo.setVisible(false);

        //--------------------------------------------------------
        // Preencher opções dos combobox
        //--------------------------------------------------------
        campoCategoria.addItem("Estudo");
        campoCategoria.addItem("Trabalho");
        campoCategoria.addItem("Pessoal");

        campoPrioridade.addItem(Prioridade.ALTA);
        campoPrioridade.addItem(Prioridade.MEDIA);
        campoPrioridade.addItem(Prioridade.BAIXA);

        campoEstado.addItem(Estado.PENDENTE);
        campoEstado.addItem(Estado.EM_CURSO);
        campoEstado.addItem(Estado.CONCLUIDA);

        //--------------------------------------------------------
        // Se for edição pré-preencher com os dados da tarefa
        //--------------------------------------------------------
        if (existente != null) {
            campoTitulo.setText(existente.getTitulo());
            campoDescricao.setText(existente.getDescricao());
            campoPrazo.setText(existente.getPrazo());
            campoCategoria.setSelectedItem(existente.getCategoria());
            campoPrioridade.setSelectedItem(existente.getPrioridade());
            campoEstado.setSelectedItem(existente.getEstado());
        }

        //--------------------------------------------------------
        // Painel principal do formulário
        //--------------------------------------------------------
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createEmptyBorder(20, 22, 12, 22));

        // Título
        painel.add(criarLabel("Título *"));
        painel.add(Box.createVerticalStrut(4));
        painel.add(campoTitulo);
        painel.add(Box.createVerticalStrut(2));
        painel.add(lblErroTitulo);
        painel.add(Box.createVerticalStrut(12));

        // Descrição
        painel.add(criarLabel("Descrição"));
        painel.add(Box.createVerticalStrut(4));
        JScrollPane scrollDesc = new JScrollPane(campoDescricao);
        scrollDesc.setBorder(BorderFactory.createEmptyBorder());
        scrollDesc.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollDesc.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        painel.add(scrollDesc);
        painel.add(Box.createVerticalStrut(12));

        // Categoria + Prioridade lado a lado
        JPanel linha1 = new JPanel(new GridLayout(1, 2, 12, 0));
        linha1.setBackground(Color.WHITE);
        linha1.setAlignmentX(Component.LEFT_ALIGNMENT);
        linha1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        linha1.add(criarColunaCombo("Categoria",  campoCategoria));
        linha1.add(criarColunaCombo("Prioridade", campoPrioridade));
        painel.add(linha1);
        painel.add(Box.createVerticalStrut(12));

        // Prazo + Estado lado a lado
        JPanel linha2 = new JPanel(new GridLayout(1, 2, 12, 0));
        linha2.setBackground(Color.WHITE);
        linha2.setAlignmentX(Component.LEFT_ALIGNMENT);
        linha2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        linha2.add(criarColunaInput("Prazo (dd/MM/yyyy)", campoPrazo));
        linha2.add(criarColunaCombo("Estado", campoEstado));
        painel.add(linha2);

        //--------------------------------------------------------
        // Botões Guardar e Cancelar
        //--------------------------------------------------------
        JButton btnGuardar  = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.setBackground(COR_NAVY);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setOpaque(true);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setBorder(BorderFactory.createEmptyBorder(9, 24, 9, 24));

        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setForeground(COR_TEXTO);
        btnCancelar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setOpaque(true);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA, 1),
                BorderFactory.createEmptyBorder(8, 22, 8, 22)
        ));

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnGuardarActionPerformed(e);
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 12));
        painelBotoes.setBackground(COR_FUNDO);
        painelBotoes.setBorder(BorderFactory.createMatteBorder(
                1, 0, 0, 0, new Color(226, 218, 208)));
        painelBotoes.add(btnCancelar);
        painelBotoes.add(btnGuardar);

        //--------------------------------------------------------
        // Montar o diálogo
        //--------------------------------------------------------
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        add(painel,       BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
        pack();
        setMinimumSize(new Dimension(440, 0));
        setResizable(false);
        setLocationRelativeTo(parent);
    }


    //--------------------------------------------------------
    // Ação do botão Guardar
    // Valida o título e cria o objeto Tarefa em resultado
    //--------------------------------------------------------
    private void btnGuardarActionPerformed(ActionEvent e) {
        String titulo = campoTitulo.getText().trim();

        // Validar: título não pode estar vazio
        if (titulo.isEmpty()) {
            campoTitulo.setBackground(new Color(254, 240, 230));
            campoTitulo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COR_ERRO, 1),
                    BorderFactory.createEmptyBorder(7, 10, 7, 10)
            ));
            lblErroTitulo.setVisible(true);
            pack();
            return;
        }

        // Repor estilo normal
        campoTitulo.setBackground(Color.WHITE);
        campoTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
        ));
        lblErroTitulo.setVisible(false);

        // Determinar o id
        int idAtual = 0;
        if (tarefaExistente != null) {
            idAtual = tarefaExistente.getId();
        }

        // Criar a tarefa com os dados do formulário
        resultado = new Tarefa(
                idAtual,
                titulo,
                campoDescricao.getText().trim(),
                (String)     campoCategoria.getSelectedItem(),
                (Prioridade) campoPrioridade.getSelectedItem(),
                campoPrazo.getText().trim()
        );
        resultado.setEstado((Estado) campoEstado.getSelectedItem());

        dispose();
    }


    //--------------------------------------------------------
    // Métodos auxiliares para criar componentes estilizados
    //--------------------------------------------------------
    private JTextField criarTextField(int colunas) {
        JTextField tf = new JTextField(colunas);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tf.setBackground(Color.WHITE);
        tf.setForeground(COR_TEXTO);
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
        ));
        return tf;
    }

    private JComboBox criarComboBox() {
        JComboBox cb = new JComboBox();
        cb.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cb.setBackground(Color.WHITE);
        cb.setForeground(COR_TEXTO);
        cb.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return cb;
    }

    private JLabel criarLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        lbl.setForeground(COR_MUTED);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JPanel criarColunaCombo(String label, JComboBox combo) {
        JPanel col = new JPanel();
        col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
        col.setBackground(Color.WHITE);
        col.add(criarLabel(label));
        col.add(Box.createVerticalStrut(4));
        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
        col.add(combo);
        return col;
    }

    private JPanel criarColunaInput(String label, JTextField campo) {
        JPanel col = new JPanel();
        col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
        col.setBackground(Color.WHITE);
        col.add(criarLabel(label));
        col.add(Box.createVerticalStrut(4));
        col.add(campo);
        return col;
    }


    //--------------------------------------------------------
    // Getter do resultado
    // Devolve null se cancelado, ou a Tarefa se guardado
    //--------------------------------------------------------
    public Tarefa getResultado() {
        return resultado;
    }

}