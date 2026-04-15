package pt.ipleiria.taskmaster;

import pt.ipleiria.taskmaster.ui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {

    //--------------------------------------------------------
    // Ponto de entrada da aplicação
    // SwingUtilities.invokeLater garante que a janela é criada
    // na thread correta do Swing
    //--------------------------------------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

}