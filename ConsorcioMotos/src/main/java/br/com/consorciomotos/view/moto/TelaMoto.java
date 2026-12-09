
package br.com.consorciomotos.view.moto;

import br.com.consorciomotos.dao.MotoDAO;
import br.com.consorciomotos.model.Moto;
import br.com.consorciomotos.view.moto.TelaMoto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TelaMoto extends JPanel {

    private JTextField txtMarca;
    private JTextField txtModelo;
    private JTextField txtAno;
    private JTextField txtCor;
    private JTextField txtValor;
    private JTextField txtQuantidade;
    private JTextField txtPesquisa;

    private JCheckBox chkAtivo;

    private JTable tabela;
    private DefaultTableModel modelo;

    private MotoDAO motoDAO;
    private Long idSelecionado = null;

    private final NumberFormat moeda =
        NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public TelaMoto() {

        motoDAO = new MotoDAO();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));

        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        criarFormulario();
        criarTabela();
        carregarMotos();
    }

    private void criarFormulario() {

        JPanel campos = new JPanel(new GridLayout(0, 2, 12, 12));
        campos.setBackground(Color.WHITE);

        txtMarca = new JTextField();
        txtModelo = new JTextField();
        txtAno = new JTextField();
        txtCor = new JTextField();
        txtValor = new JTextField();
        txtQuantidade = new JTextField();

        chkAtivo = new JCheckBox("Motocicleta ativa", true);
        chkAtivo.setBackground(Color.WHITE);

        adicionarCampo(campos, "Marca:", txtMarca);
        adicionarCampo(campos, "Modelo:", txtModelo);
        adicionarCampo(campos, "Ano:", txtAno);
        adicionarCampo(campos, "Cor:", txtCor);
        adicionarCampo(campos, "Valor (R$):", txtValor);
        adicionarCampo(campos, "Quantidade:", txtQuantidade);

        campos.add(new JLabel("Situação:"));
        campos.add(chkAtivo);

        JButton btnSalvar = new JButton("Cadastrar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnNovo = new JButton("Limpar");
        JButton btnDesativar = new JButton("Desativar");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.setBackground(Color.WHITE);

        botoes.add(btnSalvar);
        botoes.add(btnAtualizar);
        botoes.add(btnNovo);
        botoes.add(btnDesativar);

        btnSalvar.addActionListener(e -> salvarMoto());
        btnAtualizar.addActionListener(e -> atualizarMoto());
        btnNovo.addActionListener(e -> limparFormulario());
        btnDesativar.addActionListener(e -> desativarMoto());

        JPanel superior = new JPanel(new BorderLayout(10, 15));
        superior.setBackground(Color.WHITE);
        superior.setBorder(
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        );

        JLabel titulo = new JLabel("Cadastro de Motocicletas");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(campos, BorderLayout.CENTER);
        superior.add(botoes, BorderLayout.SOUTH);

        add(superior, BorderLayout.NORTH);
    }

    private void adicionarCampo(
        JPanel painel, String titulo, JTextField campo) {

        painel.add(new JLabel(titulo));
        painel.add(campo);
    }

    private void criarTabela() {

        modelo = new DefaultTableModel(
            new String[]{
                "ID", "Marca", "Modelo", "Ano",
                "Cor", "Valor", "Quantidade", "Situação"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modelo);
        tabela.setRowHeight(28);
        tabela.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                preencherFormulario();
            }
        });

        txtPesquisa = new JTextField();

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnListar = new JButton("Mostrar todos");

        JPanel pesquisa = new JPanel(new BorderLayout(10, 10));
        pesquisa.setBackground(new Color(245, 247, 250));

        pesquisa.add(txtPesquisa, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setBackground(new Color(245, 247, 250));

        botoes.add(btnPesquisar);
        botoes.add(btnListar);

        pesquisa.add(botoes, BorderLayout.EAST);

        btnPesquisar.addActionListener(e -> pesquisarMotos());
        btnListar.addActionListener(e -> carregarMotos());

        JPanel painelTabela = new JPanel(new BorderLayout(10, 10));
        painelTabela.setBackground(new Color(245, 247, 250));

        JLabel titulo = new JLabel("Motocicletas cadastradas");
        titulo.setFont(new Font("Arial", Font.BOLD, 17));

        painelTabela.add(titulo, BorderLayout.NORTH);
        painelTabela.add(pesquisa, BorderLayout.CENTER);
        painelTabela.add(new JScrollPane(tabela), BorderLayout.SOUTH);

        // Organiza a pesquisa e a tabela verticalmente
        JPanel conteudo = new JPanel(new BorderLayout(10, 10));
        conteudo.setBackground(new Color(245, 247, 250));
        conteudo.add(titulo, BorderLayout.NORTH);
        conteudo.add(pesquisa, BorderLayout.CENTER);
        conteudo.add(new JScrollPane(tabela), BorderLayout.SOUTH);

        // Ajusta a distribuição do espaço
        conteudo.removeAll();
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));

        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        pesquisa.setAlignmentX(Component.LEFT_ALIGNMENT);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setPreferredSize(new Dimension(800, 300));

        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(10));
        conteudo.add(pesquisa);
        conteudo.add(Box.createVerticalStrut(10));
        conteudo.add(scroll);

        add(conteudo, BorderLayout.CENTER);
    }

    private void carregarMotos() {

        try {
            preencherTabela(motoDAO.listar());
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void preencherTabela(List<Moto> motos) {

        modelo.setRowCount(0);

        for (Moto moto : motos) {

            modelo.addRow(new Object[]{
                moto.getId(),
                moto.getMarca(),
                moto.getModelo(),
                moto.getAno(),
                moto.getCor(),
                moeda.format(moto.getValor()),
                moto.getQuantidade(),
                moto.isAtivo() ? "Ativa" : "Inativa"
            });
        }
    }

    private Moto obterDadosFormulario() {

        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String cor = txtCor.getText().trim();

        if (marca.isEmpty() || modelo.isEmpty()
                || txtAno.getText().trim().isEmpty()
                || cor.isEmpty()
                || txtValor.getText().trim().isEmpty()
                || txtQuantidade.getText().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Preencha todos os campos."
            );
        }

        int ano = Integer.parseInt(txtAno.getText().trim());

        int anoAtual = java.time.Year.now().getValue();

        if (ano < 1900 || ano > anoAtual + 1) {
            throw new IllegalArgumentException("Ano inválido.");
        }

        double valor = Double.parseDouble(
            txtValor.getText().trim()
                .replace(".", "")
                .replace(",", ".")
        );

        int quantidade = Integer.parseInt(
            txtQuantidade.getText().trim()
        );

        if (valor <= 0 || quantidade < 0) {
            throw new IllegalArgumentException(
                "Valor deve ser positivo e quantidade não pode ser negativa."
            );
        }

        return new Moto(
            marca,
            modelo,
            ano,
            cor,
            valor,
            quantidade,
            chkAtivo.isSelected()
        );
    }

    private void salvarMoto() {

        try {
            Moto moto = obterDadosFormulario();

            motoDAO.salvar(moto);

            JOptionPane.showMessageDialog(
                this, "Motocicleta cadastrada com sucesso!"
            );

            limparFormulario();
            carregarMotos();

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e);
        }
    }

    private void atualizarMoto() {

        if (idSelecionado == null) {
            JOptionPane.showMessageDialog(
                this, "Selecione uma motocicleta na tabela."
            );
            return;
        }

        try {
            Moto moto = obterDadosFormulario();
            moto.setId(idSelecionado);

            motoDAO.atualizar(moto);

            JOptionPane.showMessageDialog(
                this, "Motocicleta atualizada com sucesso!"
            );

            limparFormulario();
            carregarMotos();

        } catch (SQLException | IllegalArgumentException e) {
            mostrarErro(e);
        }
    }

    private void desativarMoto() {

        if (idSelecionado == null) {
            JOptionPane.showMessageDialog(
                this, "Selecione uma motocicleta."
            );
            return;
        }

        int opcao = JOptionPane.showConfirmDialog(
            this,
            "Deseja desativar esta motocicleta?",
            "Confirmação",
            JOptionPane.YES_NO_OPTION
        );

        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            motoDAO.desativar(idSelecionado);

            JOptionPane.showMessageDialog(
                this, "Motocicleta desativada!"
            );

            limparFormulario();
            carregarMotos();

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void pesquisarMotos() {

        String pesquisa = txtPesquisa.getText()
            .trim().toLowerCase();

        try {
            List<Moto> motos = motoDAO.listar();

            List<Moto> filtradas = motos.stream()
                .filter(m ->
                    m.getMarca().toLowerCase().contains(pesquisa)
                    || m.getModelo().toLowerCase().contains(pesquisa)
                )
                .toList();

            preencherTabela(filtradas);

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void preencherFormulario() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) return;

        idSelecionado = Long.valueOf(
            modelo.getValueAt(linha, 0).toString()
        );

        txtMarca.setText(
            modelo.getValueAt(linha, 1).toString()
        );

        txtModelo.setText(
            modelo.getValueAt(linha, 2).toString()
        );

        txtAno.setText(
            modelo.getValueAt(linha, 3).toString()
        );

        txtCor.setText(
            modelo.getValueAt(linha, 4).toString()
        );

        String valor = modelo.getValueAt(linha, 5).toString()
            .replace("R$", "")
            .replace(".", "")
            .replace(",", ".")
            .trim();

        txtValor.setText(valor);

        txtQuantidade.setText(
            modelo.getValueAt(linha, 6).toString()
        );

        chkAtivo.setSelected(
            modelo.getValueAt(linha, 7).toString().equals("Ativa")
        );
    }

    private void limparFormulario() {

        txtMarca.setText("");
        txtModelo.setText("");
        txtAno.setText("");
        txtCor.setText("");
        txtValor.setText("");
        txtQuantidade.setText("");

        chkAtivo.setSelected(true);

        idSelecionado = null;
        tabela.clearSelection();
    }

    private void mostrarErro(Exception e) {

        JOptionPane.showMessageDialog(
            this,
            e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
