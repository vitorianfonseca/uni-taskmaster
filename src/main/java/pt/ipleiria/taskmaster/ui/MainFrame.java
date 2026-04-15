package pt.ipleiria.taskmaster.ui;

import pt.ipleiria.taskmaster.model.Estado;
import pt.ipleiria.taskmaster.model.Tarefa;
import pt.ipleiria.taskmaster.service.TarefaService;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    //--------------------------------------------------------
    // Cores do protótipo
    //--------------------------------------------------------
    private static final Color COR_NAVY        = new Color(26,  58,  107);
    private static final Color COR_NAVY2       = new Color(42,  82,  152);
    private static final Color COR_FUNDO       = new Color(247, 244, 239);
    private static final Color COR_LINHA_PAR   = new Color(243, 240, 235);
    private static final Color COR_SEL_FUNDO   = new Color(210, 225, 245); // seleção azul claro
    private static final Color COR_SEL_TEXTO   = new Color(26,  58,  107); // texto escuro na seleção
    private static final Color COR_TEXTO       = new Color(28,  23,  16);
    private static final Color COR_TEXTO_RISCADO = new Color(160, 150, 140); // texto riscado (concluída)
    private static final Color COR_MUTED       = new Color(92,  82,  72);
    private static final Color COR_BORDA       = new Color(226, 218, 208);


    //--------------------------------------------------------
    // Atributos
    //--------------------------------------------------------
    private TarefaService     service;
    private DefaultTableModel modelo;
    private JTable            tabela;
    private JLabel            lblStatus;

    // Botões — protected para os outros elementos adicionarem listeners
    protected JButton   btnNova;
    protected JButton   btnEditar;    // Elemento C adiciona o listener
    protected JButton   btnConcluir;  // Elemento B adiciona o listener
    protected JButton   btnApagar;
    protected JComboBox comboFiltro;  // Elemento B adiciona o listener


    //--------------------------------------------------------
    // Construtor
    //--------------------------------------------------------
    public MainFrame() {
        service = new TarefaService();

        setTitle("TaskMaster — Gestor de Tarefas");
        setSize(900, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);

        //--------------------------------------------------------
        // JMenuBar
        //--------------------------------------------------------
        JMenuBar  menuBar   = new JMenuBar();
        JMenu     mFicheiro = new JMenu("Ficheiro");
        JMenuItem miSair    = new JMenuItem("Sair");

        menuBar.setBackground(COR_NAVY2);
        menuBar.setBorder(BorderFactory.createEmptyBorder());
        mFicheiro.setForeground(new Color(255, 255, 255, 165));

        miSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        mFicheiro.add(miSair);
        JMenu mTarefas = new JMenu("Tarefas");
        mTarefas.setForeground(new Color(255, 255, 255, 165));
        JMenu mAjuda = new JMenu("Ajuda");
        mAjuda.setForeground(new Color(255, 255, 255, 165));
        menuBar.add(mFicheiro);
        menuBar.add(mTarefas);
        menuBar.add(mAjuda);
        setJMenuBar(menuBar);

        //--------------------------------------------------------
        // Criar os botões
        //--------------------------------------------------------
        btnNova     = criarBotaoPrimario("+ Nova Tarefa");
        btnEditar   = criarBotaoSecundario("\u270F  Editar");
        btnConcluir = criarBotaoSecundario("\u2714  Concluir");
        btnApagar   = criarBotaoSecundario("\uD83D\uDDD1  Apagar");

        comboFiltro = new JComboBox();
        comboFiltro.addItem("Todas");
        comboFiltro.addItem("Pendente");
        comboFiltro.addItem("Em Curso");
        comboFiltro.addItem("Concluída");
        comboFiltro.setBackground(Color.WHITE);
        comboFiltro.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboFiltro.setPreferredSize(new Dimension(130, 32));

        //--------------------------------------------------------
        // UC01 — Nova Tarefa (Líder)
        //--------------------------------------------------------
        btnNova.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnNovaActionPerformed(e);
            }
        });

        //--------------------------------------------------------
        // UC02 — Apagar Tarefa (Líder)
        //--------------------------------------------------------
        btnApagar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                btnApagarActionPerformed(e);
            }
        });

        // UC03 — listener do btnConcluir: Elemento B implementa
        // UC04 — listener do comboFiltro: Elemento B implementa
        // UC05/06 — listener do btnEditar: Elemento C implementa

        //--------------------------------------------------------
        // Montar toolbar
        //--------------------------------------------------------
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.setBackground(COR_FUNDO);
        toolbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, COR_BORDA));
        toolbar.add(btnNova);
        toolbar.add(btnEditar);
        toolbar.add(btnConcluir);
        toolbar.add(btnApagar);

        JLabel lblFiltrar = new JLabel("Filtrar:");
        lblFiltrar.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblFiltrar.setForeground(COR_MUTED);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(lblFiltrar);
        toolbar.add(comboFiltro);

        //--------------------------------------------------------
        // Criar a JTable
        // Coluna 0 = ID (escondida), coluna 1 = checkbox concluída
        //--------------------------------------------------------
        String[] colunas = {"ID", "", "Título", "Categoria", "Prioridade", "Prazo", "Estado"};

        modelo = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
            public Class getColumnClass(int col) {
                if (col == 1) return Boolean.class;
                return String.class;
            }
        };

        tabela = new JTable(modelo);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setRowHeight(44);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabela.setBackground(Color.WHITE);
        tabela.setForeground(COR_TEXTO);
        tabela.setSelectionBackground(COR_SEL_FUNDO);
        tabela.setSelectionForeground(COR_SEL_TEXTO);
        tabela.setShowHorizontalLines(true);
        tabela.setShowVerticalLines(false);
        tabela.setGridColor(COR_BORDA);
        tabela.setIntercellSpacing(new Dimension(0, 1));

        // Esconder coluna ID
        tabela.getColumnModel().getColumn(0).setMaxWidth(0);
        tabela.getColumnModel().getColumn(0).setMinWidth(0);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(0);

        // Coluna checkbox estreita
        tabela.getColumnModel().getColumn(1).setMaxWidth(40);
        tabela.getColumnModel().getColumn(1).setMinWidth(40);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(40);

        // Larguras das colunas
        tabela.getColumnModel().getColumn(2).setPreferredWidth(220);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(110);
        tabela.getColumnModel().getColumn(5).setPreferredWidth(100);
        tabela.getColumnModel().getColumn(6).setPreferredWidth(110);

        // Cabeçalho azul escuro
        JTableHeader header = tabela.getTableHeader();
        header.setBackground(COR_NAVY);
        header.setForeground(new Color(255, 255, 255, 204));
        header.setFont(new Font("SansSerif", Font.BOLD, 11));
        header.setPreferredSize(new Dimension(0, 38));
        header.setReorderingAllowed(false);

        //--------------------------------------------------------
        // Renderer personalizado para as células
        // - linhas alternadas
        // - badges pill para Prioridade e Estado
        // - texto riscado e acinzentado para tarefas concluídas
        //--------------------------------------------------------
        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {

                // Verificar se a tarefa desta linha está concluída
                // (coluna 1 é o Boolean da checkbox)
                Object checkVal = table.getModel().getValueAt(row, 1);
                boolean concluida = (checkVal instanceof Boolean) && (Boolean) checkVal;

                // Colunas Prioridade (4) e Estado (6) — badge pill
                if ((col == 4 || col == 6) && value != null) {
                    JPanel painelBadge = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
                    painelBadge.setOpaque(true);

                    if (isSelected) {
                        painelBadge.setBackground(COR_SEL_FUNDO);
                    } else if (row % 2 == 0) {
                        painelBadge.setBackground(Color.WHITE);
                    } else {
                        painelBadge.setBackground(COR_LINHA_PAR);
                    }

                    JLabel badge = criarBadge(value.toString(), col == 4, concluida);
                    painelBadge.add(badge);
                    return painelBadge;
                }

                super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, col);

                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

                if (isSelected) {
                    setBackground(COR_SEL_FUNDO);
                    setForeground(COR_SEL_TEXTO);
                } else {
                    setBackground(row % 2 == 0 ? Color.WHITE : COR_LINHA_PAR);
                    if (concluida) {
                        // Texto riscado e acinzentado para concluídas
                        setForeground(COR_TEXTO_RISCADO);
                        String texto = value == null ? "" : value.toString();
                        setText("<html><strike>" + texto + "</strike></html>");
                    } else {
                        setForeground(COR_TEXTO);
                    }
                }
                return this;
            }
        });

        // Renderer do cabeçalho
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, col);
                setBackground(COR_NAVY);
                setForeground(new Color(255, 255, 255, 200));
                setFont(new Font("SansSerif", Font.BOLD, 11));
                setText(value == null ? "" : value.toString().toUpperCase());
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                setHorizontalAlignment(SwingConstants.LEFT);
                return this;
            }
        });

        JScrollPane scrollTabela = new JScrollPane(tabela);
        scrollTabela.setBorder(BorderFactory.createEmptyBorder());
        scrollTabela.getViewport().setBackground(Color.WHITE);

        //--------------------------------------------------------
        // Barra de estado
        //--------------------------------------------------------
        lblStatus = new JLabel("  Total: 0 tarefas");
        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblStatus.setForeground(COR_MUTED);

        JPanel painelStatus = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelStatus.setBackground(COR_FUNDO);
        painelStatus.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, COR_BORDA));
        painelStatus.add(lblStatus);

        //--------------------------------------------------------
        // Montar a janela
        //--------------------------------------------------------
        JPanel painelCentral = new JPanel(new BorderLayout());
        painelCentral.setBackground(COR_FUNDO);
        painelCentral.add(toolbar,      BorderLayout.NORTH);
        painelCentral.add(scrollTabela, BorderLayout.CENTER);
        painelCentral.add(painelStatus, BorderLayout.SOUTH);
        add(painelCentral);

        atualizarTabela(service.listarTodas());
    }


    //--------------------------------------------------------
    // Método auxiliar: badge pill para Prioridade e Estado
    //--------------------------------------------------------
    private JLabel criarBadge(String texto, boolean isPrioridade, boolean concluida) {

        // Determinar cores
        final Color fundo;
        final Color cor;

        if (concluida) {
            fundo = new Color(230, 228, 224);
            cor   = new Color(150, 140, 130);
        } else if (isPrioridade) {
            if (texto.equals("ALTA")) {
                fundo = new Color(196, 78,  8);
                cor   = Color.WHITE;
            } else if (texto.equals("MEDIA")) {
                fundo = new Color(235, 242, 250);
                cor   = new Color(59,  110, 165);
            } else {
                fundo = new Color(240, 238, 234);
                cor   = new Color(100, 90,  80);
            }
        } else {
            if (texto.equals("CONCLUIDA")) {
                fundo = new Color(232, 245, 238);
                cor   = new Color(24,  98,  58);
            } else if (texto.equals("EM_CURSO")) {
                fundo = new Color(235, 242, 250);
                cor   = new Color(26,  58,  107);
            } else {
                fundo = new Color(254, 243, 220);
                cor   = new Color(122, 74,  0);
            }
        }

        // JLabel com fundo pill desenhado no paintComponent
        // Assim o texto aparece por cima do fundo arredondado
        JLabel badge = new JLabel(texto, SwingConstants.CENTER) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(fundo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };

        badge.setFont(new Font("SansSerif", Font.BOLD, 11));
        badge.setForeground(cor);
        badge.setOpaque(false);
        badge.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));

        return badge;
    }


    //--------------------------------------------------------
    // UC01 - Ação: Nova Tarefa (Líder)
    //--------------------------------------------------------
    private void btnNovaActionPerformed(ActionEvent e) {
        TarefaDialog dialogo = new TarefaDialog(this);
        dialogo.setVisible(true);

        Tarefa nova = dialogo.getResultado();
        if (nova != null) {
            service.adicionar(nova);
            atualizarTabela(service.listarTodas());
        }
    }


    //--------------------------------------------------------
    // UC02 - Ação: Apagar Tarefa (Líder)
    //--------------------------------------------------------
    private void btnApagarActionPerformed(ActionEvent e) {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa primeiro.");
            return;
        }

        String titulo = (String) modelo.getValueAt(linha, 2);

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Tem a certeza que quer apagar \"" + titulo + "\"?\nEsta ação não pode ser desfeita.",
                "Confirmar apagar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(modelo.getValueAt(linha, 0).toString());
            service.apagar(id);
            atualizarTabela(service.listarTodas());
        }
    }


    //--------------------------------------------------------
    // Método auxiliar: atualizar a JTable com a lista dada
    // Invocado após qualquer operação que altere a lista
    //--------------------------------------------------------
    public void atualizarTabela(ArrayList<Tarefa> lista) {
        modelo.setRowCount(0);

        for (int i = 0; i < lista.size(); i++) {
            Tarefa t = lista.get(i);
            Boolean concluida = t.getEstado() == Estado.CONCLUIDA;
            modelo.addRow(new Object[]{
                    t.getId(),
                    concluida,
                    t.getTitulo(),
                    t.getCategoria(),
                    t.getPrioridade().toString(),
                    t.getPrazo(),
                    t.getEstado().toString()
            });
        }

        long concluidas = 0;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getEstado() == Estado.CONCLUIDA) {
                concluidas++;
            }
        }

        long emCurso = 0;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getEstado() == Estado.EM_CURSO) {
                emCurso++;
            }
        }

        long pendentes = lista.size() - concluidas - emCurso;

        lblStatus.setText("  " + lista.size() + " tarefas  ·  "
                + concluidas + " concluída(s)  ·  "
                + emCurso + " em curso  ·  "
                + pendentes + " pendente(s)");
    }


    //--------------------------------------------------------
    // Getters para os outros elementos acederem ao contexto
    //--------------------------------------------------------
    public TarefaService getService() {
        return service;
    }

    public JTable getTabela() {
        return tabela;
    }

    public DefaultTableModel getModelo() {
        return modelo;
    }


    //--------------------------------------------------------
    // Métodos auxiliares: criar botões estilizados
    //--------------------------------------------------------
    private JButton criarBotaoPrimario(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(COR_NAVY);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        return btn;
    }

    private JButton criarBotaoSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(Color.WHITE);
        btn.setForeground(COR_TEXTO);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA, 1),
                BorderFactory.createEmptyBorder(7, 14, 7, 14)
        ));
        return btn;
    }

}