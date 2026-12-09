
package br.com.consorciomotos;

import br.com.consorciomotos.config.Conexao;
import br.com.consorciomotos.view.TelaPrincipal;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception e) {
                e.printStackTrace();
            }

            Conexao.testarConexao();

            TelaPrincipal tela = new TelaPrincipal();
            tela.setVisible(true);
        });
    }
}
