
package br.com.consorciomotos.view.contratos;


import br.com.consorciomotos.dao.ClienteDAO;
import br.com.consorciomotos.dao.MotoDAO;
import br.com.consorciomotos.dao.ContratoDAO;
import br.com.consorciomotos.dao.ParcelaDAO;

import br.com.consorciomotos.model.Cliente;
import br.com.consorciomotos.model.Moto;
import br.com.consorciomotos.model.Contrato;
import br.com.consorciomotos.model.Parcela;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class TelaContratos extends JPanel {

    private JComboBox<Cliente> cbCliente;
    private JComboBox<Moto> cbMoto;

    private JTextField txtValor;
    private JTextField txtQuantidade;
    private JTextField txtDiaVencimento;

    private JLabel lblValorParcela;

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final MotoDAO motoDAO = new MotoDAO();
    private final ContratoDAO contratoDAO = new ContratoDAO();
    private final ParcelaDAO parcelaDAO = new ParcelaDAO();

    private final Color AZUL = new Color(37, 99, 235);
    private final Color FUNDO = new Color(245, 247, 250);

    public TelaContratos() {

        setLayout(new BorderLayout());
        setBackground(FUNDO);

        criarTela();
        carregarClientes();
        carregarMotos();
    }

    private void criarTela() {

        JPanel conteudo = new JPanel();
        conteudo.setBackground(FUNDO);

        conteudo.setLayout(new BoxLayout(
            conteudo, BoxLayout.Y_AXIS
        ));

        conteudo.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        JLabel titulo = new JLabel("Cadastro de Contratos");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel descricao = new JLabel(
            "Cadastre contratos e gere as parcelas automaticamente."
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 14));

        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(8));
        conteudo.add(descricao);
        conteudo.add(Box.createVerticalStrut(25));

        JPanel formulario = new JPanel(new GridLayout(0, 2, 15, 15));
        formulario.setBackground(Color.WHITE);

        formulario.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 238)
                ),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            )
        );

        cbCliente = new JComboBox<>();
        cbMoto = new JComboBox<>();

        txtValor = new JTextField();
        txtQuantidade = new JTextField();
        txtDiaVencimento = new JTextField();

        lblValorParcela = new JLabel("R$ 0,00");
        lblValorParcela.setFont(
            new Font("Arial", Font.BOLD, 18)
        );
        lblValorParcela.setForeground(AZUL);

        adicionarCampo(formulario, "Cliente:", cbCliente);
        adicionarCampo(formulario, "Moto:", cbMoto);

        adicionarCampo(formulario, "Valor total (R$):", txtValor);
        adicionarCampo(formulario, "Quantidade de parcelas:", txtQuantidade);

        adicionarCampo(formulario, "Dia de vencimento:", txtDiaVencimento);
        adicionarCampo(formulario, "Valor da parcela:", lblValorParcela);

        conteudo.add(formulario);
        conteudo.add(Box.createVerticalStrut(20));

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botoes.setBackground(FUNDO);

        JButton btnCalcular = new JButton("Calcular parcelas");
        JButton btnCadastrar = new JButton("Cadastrar contrato");
        JButton btnAtualizar = new JButton("Atualizar listas");

        btnCalcular.setBackground(new Color(230, 235, 245));
        btnCadastrar.setBackground(AZUL);

        btnCadastrar.setForeground(Color.WHITE);

        btnCalcular.addActionListener(e -> calcularParcelas());

        btnCadastrar.addActionListener(e -> cadastrarContrato());

        btnAtualizar.addActionListener(e -> {
            carregarClientes();
            carregarMotos();
        });

        botoes.add(btnCalcular);
        botoes.add(btnCadastrar);
        botoes.add(btnAtualizar);

        conteudo.add(botoes);

        JScrollPane scroll = new JScrollPane(conteudo);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    private void adicionarCampo(
        JPanel painel, String texto, JComponent campo) {

        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 13));

        campo.setFont(new Font("Arial", Font.PLAIN, 14));

        painel.add(label);
        painel.add(campo);
    }

    private void carregarClientes() {

        try {

            cbCliente.removeAllItems();

            List<Cliente> clientes = clienteDAO.listar();

            for (Cliente cliente : clientes) {
                cbCliente.addItem(cliente);
            }

            cbCliente.setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                    super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                    );

                    if (value instanceof Cliente cliente) {
                        setText(cliente.getNome() + " - " + cliente.getCpf());
                    }

                    return this;
                }
            });

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar clientes: " + e.getMessage()
            );
        }
    }

    private void carregarMotos() {

        try {

            cbMoto.removeAllItems();

            List<Moto> motos = motoDAO.listar();

            for (Moto moto : motos) {

                if (moto.isAtivo() && moto.getQuantidade() > 0) {
                    cbMoto.addItem(moto);
                }
            }

            cbMoto.setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                    super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                    );

                    if (value instanceof Moto moto) {
                        setText(
                            moto.getMarca() + " " +
                            moto.getModelo() + " - " +
                            moto.getAno()
                        );
                    }

                    return this;
                }
            });

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar motos: " + e.getMessage()
            );
        }
    }

    private void calcularParcelas() {

        try {

            BigDecimal valor = obterValor();
            int quantidade = Integer.parseInt(
                txtQuantidade.getText().trim()
            );

            if (quantidade <= 0) {
                throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero."
                );
            }

            BigDecimal parcela = valor.divide(
                BigDecimal.valueOf(quantidade),
                2,
                RoundingMode.HALF_UP
            );

            lblValorParcela.setText(
                "R$ " + parcela.toPlainString()
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Verifique o valor total e a quantidade de parcelas."
            );
        }
    }

    private BigDecimal obterValor() {

        String texto = txtValor.getText()
            .trim()
            .replace("R$", "")
            .replace(" ", "")
            .replace(".", "")
            .replace(",", ".");

        BigDecimal valor = new BigDecimal(texto);

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "O valor deve ser maior que zero."
            );
        }

        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    private void cadastrarContrato() {

        try {

            Cliente cliente = (Cliente) cbCliente.getSelectedItem();
            Moto moto = (Moto) cbMoto.getSelectedItem();

            if (cliente == null || moto == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Selecione um cliente e uma moto."
                );
                return;
            }

            BigDecimal valorTotal = obterValor();

            int quantidade = Integer.parseInt(
                txtQuantidade.getText().trim()
            );

            int diaVencimento = Integer.parseInt(
                txtDiaVencimento.getText().trim()
            );

            if (quantidade <= 0 || diaVencimento < 1 ||
                diaVencimento > 31) {

                throw new IllegalArgumentException(
                    "Quantidade ou dia de vencimento inválido."
                );
            }

            if (!moto.isAtivo() || moto.getQuantidade() <= 0) {
                throw new IllegalArgumentException(
                    "Moto indisponível."
                );
            }

            BigDecimal valorParcela = valorTotal.divide(
                BigDecimal.valueOf(quantidade),
                2,
                RoundingMode.HALF_UP
            );

            LocalDate dataContrato = LocalDate.now();

            Contrato contrato = new Contrato(
                cliente.getId(),
                moto.getId(),
                valorTotal,
                quantidade,
                valorParcela,
                dataContrato,
                diaVencimento
            );

            Long contratoId = contratoDAO.cadastrar(contrato);

            if (contratoId == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível cadastrar o contrato."
                );
                return;
            }

            BigDecimal somaParcelas = BigDecimal.ZERO;

            for (int i = 1; i <= quantidade; i++) {

                YearMonth mes = YearMonth.from(dataContrato)
                    .plusMonths(i);

                int dia = Math.min(
                    diaVencimento,
                    mes.lengthOfMonth()
                );

                LocalDate vencimento = mes.atDay(dia);

                BigDecimal valorAtual = valorParcela;

                // Ajusta a última parcela para fechar o valor total.
                if (i == quantidade) {
                    valorAtual = valorTotal.subtract(somaParcelas);
                }

                Parcela parcela = new Parcela(
                    contratoId,
                    i,
                    vencimento,
                    valorAtual,
                    "PENDENTE"
                );

                if (!parcelaDAO.cadastrar(parcela)) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Contrato criado, mas houve erro ao gerar as parcelas. " +
                        "Verifique o contrato " + contratoId
                    );

                    return;
                }

                somaParcelas = somaParcelas.add(valorAtual);
            }

            JOptionPane.showMessageDialog(
                this,
                "Contrato cadastrado com sucesso!\n\n" +
                "Número: " + contratoId +
                "\nCliente: " + cliente.getNome() +
                "\nMoto: " + moto.getModelo() +
                "\nParcelas geradas: " + quantidade,
                "Sucesso",
                JOptionPane.INFORMATION_MESSAGE
            );

            limparCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao cadastrar contrato: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {

        txtValor.setText("");
        txtQuantidade.setText("");
        txtDiaVencimento.setText("");

        lblValorParcela.setText("R$ 0,00");

        cbCliente.setSelectedIndex(-1);
        cbMoto.setSelectedIndex(-1);
    }
}
