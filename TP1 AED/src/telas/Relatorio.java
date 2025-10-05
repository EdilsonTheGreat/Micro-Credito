package telas;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import service.ClienteService;
import service.EmprestimoService;


public class Relatorio extends JPanel implements ActionListener {

    private final ClienteService clienteService;
    private final EmprestimoService emprestimoService;

    private JLabel jl_titulo,jl_filtro;
    private JPanel jpc, jp1, jp2;
    private JComboBox<String> coBox;
    private DefaultTableModel tabelaModelo;




    public Relatorio(ClienteService clienteService, EmprestimoService emprestimoService) {

        this.clienteService = clienteService;
        this.emprestimoService = emprestimoService;
        this.setLayout(new BorderLayout());
        this.setPreferredSize(new Dimension(600, 600));
        this.setMinimumSize(new Dimension(600, 600));
        this.setMaximumSize(new Dimension(600, 600));


        jl_titulo = new JLabel("Relatorio", SwingConstants.CENTER);
        jl_titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        jl_titulo.setForeground(Color.decode("#2C3E50"));
        jl_titulo.setBorder(
                BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(2, 0, 2, 0, Color.decode("#7d9af4")),
                        BorderFactory.createEmptyBorder(7, 0, 7, 0)));
        this.add("North", jl_titulo);

        jpc = new JPanel();
        jpc.setBackground(Color.decode("#F3F7EC"));
        jpc.setLayout(new BorderLayout());

        //ComboBOX
        String[] opcoes = {"Selecione uma opção", "Clientes", "Emprestimos"};
        coBox = new JComboBox<>(opcoes);
        coBox.addActionListener(this);

        // inicio bloco 1
        jp1 = new JPanel();
        jp1.setBackground(Color.decode("#F3F7EC"));
        jp1.setLayout(new GridLayout(1,5));
        jl_filtro = new JLabel("Filtro:");
        jl_filtro.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jp1.add(jl_filtro);
        TitledBorder titledBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#7d9af4"), 1), "Pesquisa");
        titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        jp1.setBorder(titledBorder);
        jp1.add(coBox);
        JLabel vazio = new JLabel("             ");
        jp1.add(vazio);
        jp1.add(vazio);
        // inicio bloco 2
        jp2 = new JPanel();
        jp2.setBackground(Color.decode("#F3F7EC"));
        jp2.setLayout(new BorderLayout());
        //painel1

        //painel2
        jpc.add("North",jp1);
        jpc.add("Center",jp2);

        this.add("Center",jpc);
        this.setVisible(true);


    }
    public void actionPerformed(ActionEvent e){
        String opcaoSelecionada = (String) coBox.getSelectedItem();
        switch(opcaoSelecionada) {
            case "Clientes":
                acaoOpcaoClientes();
                break;
            case "Emprestimos":
                acaoOpcaoEmprestimos();
                break;
            case null:
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + opcaoSelecionada);
        }
    }

    //JanelasParaCadaOpcao
    private void acaoOpcaoClientes() {
        RelatorioCliente relatorioCliente = new RelatorioCliente(clienteService);
        atualizarTela(relatorioCliente);
    }

    private void acaoOpcaoEmprestimos() {
        RelatorioEmprestimo relatorioEmprestimo = new RelatorioEmprestimo(clienteService, emprestimoService);
        atualizarTela(relatorioEmprestimo);
    }





    private void atualizarTela(JPanel painel) {
        // Limpa o painel principal
        jp2.removeAll();

        // Define o layout do jp2 como BorderLayout para melhor organização
        jp2.setLayout(new BorderLayout());

        // Adiciona o painel recebido como parâmetro
        jp2.add(painel, BorderLayout.CENTER);

        // Atualiza a interface
        jp2.revalidate();
        jp2.repaint();
    }
}