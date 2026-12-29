/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.avaliaifal;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Duda e day
 */
public class MeuDesempenho extends JFrame {

    public MeuDesempenho() {
        setTitle("Meu Desempenho");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel raiz = new JPanel(new BorderLayout(0, 15));
        raiz.setBackground(new Color(240, 232, 219));
        raiz.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Meu Desempenho", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 30));
        titulo.setForeground(new Color(32, 53, 0));
        raiz.add(titulo, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Avaliação", "Acertos", "Total de questões", "Nota (0 a 10)", "Data"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(model);
        tabela.setRowHeight(28);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        raiz.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JButton voltar = new JButton("Voltar");
        voltar.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        voltar.addActionListener(e -> {
            new TelaAlun().setVisible(true);
            dispose();
        });
        JPanel rodape = new JPanel();
        rodape.setOpaque(false);
        rodape.add(voltar);
        raiz.add(rodape, BorderLayout.SOUTH);

        setContentPane(raiz);
        carregar(model);
        setSize(900, 550);
        setLocationRelativeTo(null);
    }

    private void carregar(DefaultTableModel model) {
        SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        List<Object[]> lista = new ResultadoDAO()
                .listarPorEstudante(UsuarioSessao.getIdEstudante());

        for (Object[] l : lista) {
            int acertos = (Integer) l[1];
            int total = (Integer) l[2];
            double nota = total > 0 ? acertos * 10.0 / total : 0;
            model.addRow(new Object[]{
                l[0], acertos, total,
                String.format("%.1f", nota),
                fmt.format((java.util.Date) l[3])
            });
        }
    }
}