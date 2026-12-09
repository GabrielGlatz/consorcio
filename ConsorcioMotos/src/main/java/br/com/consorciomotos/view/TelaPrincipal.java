
package br.com.consorciomotos.view;

import br.com.consorciomotos.view.contratos.TelaContratos;
import br.com.consorciomotos.view.clientes.TelaClientes;
import br.com.consorciomotos.view.moto.TelaMoto;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private JPanel painelCentral;

    private final Color AZUL_ESCURO =
        new Color(25, 39, 58);

    private final Color AZUL =
        new Color(37, 99, 235);

    private final Color FUNDO =
        new Color(245, 247, 250);

    public TelaPrincipal() {

        setTitle("Consórcio de Motos - Sistema de Gestão");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        criarMenu();
        criarPainelCentral();
        mostrarInicio();
    }

    private void criarMenu() {

        JPanel menu = new JPanel();

        menu.setPreferredSize(new Dimension(220, 0));
        menu.setBackground(AZUL_ESCURO);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(
            BorderFactory.createEmptyBorder(20, 12, 20, 12)
        );

        JLabel titulo = new JLabel("CONSÓRCIO");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel subtitulo = new JLabel("GESTÃO DE MOTOS");
        subtitulo.setForeground(new Color(180, 190, 205));
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 11));

        menu.add(titulo);
        menu.add(Box.createVerticalStrut(5));
        menu.add(subtitulo);
        menu.add(Box.createVerticalStrut(35));

        adicionarBotao(menu, "Início", this::mostrarInicio);
        adicionarBotao(menu, "Clientes", this::abrirClientes);
        adicionarBotao(menu, "Motos", this::abrirMoto);
        adicionarBotao(menu, "Contratos", this::abrirContratos);
        adicionarBotao(menu, "Parcelas", () -> abrirTela("Parcelas"));
        adicionarBotao(menu, "Atrasos", () -> abrirTela("Atrasos"));
        adicionarBotao(menu, "Relatórios", () -> abrirTela("Relatórios"));

        add(menu, BorderLayout.WEST);
    }

    private void adicionarBotao(
        JPanel menu, String texto, Runnable acao) {

        JButton botao = new JButton(texto);

        botao.setMaximumSize(new Dimension(200, 45));
        botao.setAlignmentX(Component.LEFT_ALIGNMENT);
        botao.setForeground(Color.WHITE);
        botao.setBackground(AZUL_ESCURO);
        botao.setFont(new Font("Arial", Font.PLAIN, 15));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addActionListener(e -> acao.run());

        menu.add(botao);
        menu.add(Box.createVerticalStrut(8));
    }

    private void criarPainelCentral() {

        painelCentral = new JPanel(new BorderLayout());
        painelCentral.setBackground(FUNDO);

        add(painelCentral, BorderLayout.CENTER);
    }

    private void mostrarInicio() {

        painelCentral.removeAll();

        JPanel conteudo = new JPanel();
        conteudo.setBackground(FUNDO);
        conteudo.setLayout(new BoxLayout(
            conteudo, BoxLayout.Y_AXIS
        ));

        conteudo.setBorder(
            BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );

        JLabel titulo = new JLabel("Painel Principal");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel descricao = new JLabel(
            "Bem-vindo ao sistema de gerenciamento."
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 15));

        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(10));
        conteudo.add(descricao);
        conteudo.add(Box.createVerticalStrut(35));

        JPanel cards = new JPanel(new GridLayout(2, 2, 15, 15));
        cards.setBackground(FUNDO);

        cards.add(criarCard("Clientes cadastrados", "0"));
        cards.add(criarCard("Contratos ativos", "0"));
        cards.add(criarCard("Parcelas recebidas", "0"));
        cards.add(criarCard("Parcelas atrasadas", "0"));

        conteudo.add(cards);

        painelCentral.add(conteudo, BorderLayout.CENTER);

        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private JPanel criarCard(String titulo, String valor) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(225, 230, 238)
            ),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel texto = new JLabel(titulo);
        texto.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel numero = new JLabel(valor);
        numero.setFont(new Font("Arial", Font.BOLD, 30));
        numero.setForeground(AZUL);

        card.add(texto, BorderLayout.NORTH);
        card.add(numero, BorderLayout.CENTER);

        return card;
    }

    private void abrirTela(String nome) {

        painelCentral.removeAll();

        JLabel titulo = new JLabel(nome);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel conteudo = new JPanel(new BorderLayout());

        conteudo.setBackground(FUNDO);
        conteudo.setBorder(
            BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );

        conteudo.add(titulo, BorderLayout.NORTH);

        JLabel mensagem = new JLabel(
            "Módulo " + nome + " - Em desenvolvimento"
        );

        mensagem.setFont(new Font("Arial", Font.PLAIN, 16));

        conteudo.add(mensagem, BorderLayout.CENTER);

        painelCentral.add(conteudo);

        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private void abrirClientes() {

        painelCentral.removeAll();

        painelCentral.add(
            new TelaClientes(),
            BorderLayout.CENTER
        );

        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private void abrirMoto() {

        painelCentral.removeAll();

        painelCentral.add(
            new TelaMoto(),
            BorderLayout.CENTER
        );

        painelCentral.revalidate();
        painelCentral.repaint();
    }

    private void abrirContratos() {

    painelCentral.removeAll();

    painelCentral.add(
        new TelaContratos(),
        BorderLayout.CENTER
    );

    painelCentral.revalidate();
    painelCentral.repaint();
}
}
