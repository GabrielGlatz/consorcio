package br.com.consorciomotos.view.clientes;

import br.com.consorciomotos.dao.ClienteDAO;
import br.com.consorciomotos.model.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TelaClientes extends JPanel {

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtEndereco;
    private JTextField txtPesquisa;

    private JTable tabela;
    private DefaultTableModel modelo;

    private ClienteDAO clienteDAO;
    private Long idSelecionado = null;

    public TelaClientes() {

        clienteDAO = new ClienteDAO();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));

        setBorder(BorderFactory.createEmptyBorder(
            25, 25, 25, 25
        ));

        criarFormulario();
        criarTabela();
        carregarClientes();
    }

    private void criarFormulario() {

        JPanel painel = new JPanel(new GridLayout(0, 2, 10, 10));
        painel.setBackground(Color.WHITE);

        txtNome = new JTextField();
        txtCpf = new JTextField();
        txtTelefone = new JTextField();
        txtEmail = new JTextField();
        txtEndereco = new JTextField();

        adicionarCampo(painel, "Nome:", txtNome);
        adicionarCampo(painel, "CPF:", txtCpf);
        adicionarCampo(painel, "Telefone:", txtTelefone);
        adicionarCampo(painel, "E-mail:", txtEmail);
        adicionarCampo(painel, "Endereço:", txtEndereco);

        JButton btnSalvar = new JButton("Salvar cliente");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnNovo = new JButton("Novo / Limpar");
        JButton btnDesativar = new JButton("Desativar");

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.setBackground(Color.WHITE);

        botoes.add(btnSalvar);
        botoes.add(btnAtualizar);
        botoes.add(btnNovo);
        botoes.add(btnDesativar);

        btnSalvar.addActionListener(e -> salvarCliente());
        btnAtualizar.addActionListener(e -> atualizarCliente());
        btnNovo.addActionListener(e -> limparFormulario());
        btnDesativar.addActionListener(e -> desativarCliente());

        JPanel superior = new JPanel(new BorderLayout(5, 10));
        superior.setBackground(Color.WHITE);
        superior.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        superior.add(new JLabel("Cadastro de Clientes"), BorderLayout.NORTH);
        superior.add(painel, BorderLayout.CENTER);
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
                "ID", "Nome", "CPF", "Telefone", "E-mail", "Endereço"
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

        JPanel painelTabela = new JPanel(new BorderLayout(10, 10));
        painelTabela.setBackground(new Color(245, 247, 250));

        txtPesquisa = new JTextField();

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnListar = new JButton("Mostrar todos");

        JPanel pesquisa = new JPanel(new BorderLayout(10, 10));
        pesquisa.setBackground(new Color(245, 247, 250));

        pesquisa.add(txtPesquisa, BorderLayout.CENTER);

        JPanel botoesPesquisa = new JPanel();
        botoesPesquisa.add(btnPesquisar);
        botoesPesquisa.add(btnListar);

        pesquisa.add(botoesPesquisa, BorderLayout.EAST);

        btnPesquisar.addActionListener(e -> pesquisarClientes());
        btnListar.addActionListener(e -> carregarClientes());

        painelTabela.add(pesquisa, BorderLayout.NORTH);
        painelTabela.add(new JScrollPane(tabela), BorderLayout.CENTER);

        add(painelTabela, BorderLayout.CENTER);
    }

    private void carregarClientes() {

        try {
            preencherTabela(clienteDAO.listar());

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void preencherTabela(List<Cliente> clientes) {

        modelo.setRowCount(0);

        for (Cliente c : clientes) {

            modelo.addRow(new Object[]{
                c.getId(),
                c.getNome(),
                c.getCpf(),
                c.getTelefone(),
                c.getEmail(),
                c.getEndereco()
            });
        }
    }

    private void salvarCliente() {

        if (txtNome.getText().isBlank()
                || txtCpf.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                this,
                "Nome e CPF são obrigatórios."
            );

            return;
        }

        Cliente cliente = obterDadosFormulario();

        try {
            clienteDAO.salvar(cliente);

            JOptionPane.showMessageDialog(
                this, "Cliente cadastrado com sucesso!"
            );

            limparFormulario();
            carregarClientes();

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void atualizarCliente() {

        if (idSelecionado == null) {
            JOptionPane.showMessageDialog(
                this, "Selecione um cliente na tabela."
            );
            return;
        }

        Cliente cliente = obterDadosFormulario();
        cliente.setId(idSelecionado);

        try {
            clienteDAO.atualizar(cliente);

            JOptionPane.showMessageDialog(
                this, "Cliente atualizado com sucesso!"
            );

            limparFormulario();
            carregarClientes();

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void desativarCliente() {

        if (idSelecionado == null) {
            JOptionPane.showMessageDialog(
                this, "Selecione um cliente."
            );
            return;
        }

        int opcao = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente desativar este cliente?",
            "Confirmação",
            JOptionPane.YES_NO_OPTION
        );

        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            clienteDAO.desativar(idSelecionado);

            JOptionPane.showMessageDialog(
                this, "Cliente desativado!"
            );

            limparFormulario();
            carregarClientes();

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void pesquisarClientes() {

        String pesquisa = txtPesquisa.getText()
            .trim().toLowerCase();

        try {
            List<Cliente> clientes = clienteDAO.listar();

            List<Cliente> filtrados = clientes.stream()
                .filter(c ->
                    c.getNome().toLowerCase().contains(pesquisa)
                    || c.getCpf().contains(pesquisa)
                )
                .toList();

            preencherTabela(filtrados);

        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private Cliente obterDadosFormulario() {

        return new Cliente(
            txtNome.getText().trim(),
            txtCpf.getText().trim(),
            txtTelefone.getText().trim(),
            txtEmail.getText().trim(),
            txtEndereco.getText().trim()
        );
    }

    private void preencherFormulario() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) return;

        idSelecionado = Long.parseLong(
            modelo.getValueAt(linha, 0).toString()
        );

        txtNome.setText(modelo.getValueAt(linha, 1).toString());
        txtCpf.setText(modelo.getValueAt(linha, 2).toString());
        txtTelefone.setText(modelo.getValueAt(linha, 3).toString());
        txtEmail.setText(modelo.getValueAt(linha, 4).toString());
        txtEndereco.setText(modelo.getValueAt(linha, 5).toString());
    }

    private void limparFormulario() {

        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtEndereco.setText("");

        idSelecionado = null;
        tabela.clearSelection();
    }

    private void mostrarErro(Exception e) {

        JOptionPane.showMessageDialog(
            this,
            "Erro: " + e.getMessage(),
            "Erro no sistema",
            JOptionPane.ERROR_MESSAGE
        );
    }
}