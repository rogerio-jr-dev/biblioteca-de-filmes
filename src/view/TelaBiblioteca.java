package view;

import model.Filme;
import service.BibliotecaFilmes;
import exceptions.FilmNotFound;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;

public class TelaBiblioteca extends JFrame {

    private String path = "/home/gafanhoto/Documents/ws-2025/filmes.txt";

    private BibliotecaFilmes biblioteca = new BibliotecaFilmes();

    private JTextField txtTitulo = new JTextField(20);
    private JTextField txtDiretor = new JTextField(20);
    private JTextField txtAno = new JTextField(5);
    private JTextField txtGenero = new JTextField(15);
    private JTextField txtBuscarTitulo = new JTextField(20);
    private JTextField txtBuscarAno = new JTextField(5);
    private JTextArea areaResultado = new JTextArea(15, 50);

    public TelaBiblioteca() {
        super("Biblioteca de Filmes");
        setLayout(new BorderLayout());

        carregarFilmesDeArquivo(path);

        JPanel painelAdicionar = new JPanel(new GridBagLayout());
        painelAdicionar.setBorder(BorderFactory.createTitledBorder("Adicionar Filme"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.anchor = GridBagConstraints.WEST;


        gbc.gridx = 0; gbc.gridy = 0;
        painelAdicionar.add(new JLabel("Título:"), gbc);
        gbc.gridx = 1;
        painelAdicionar.add(txtTitulo, gbc);


        gbc.gridx = 0; gbc.gridy = 1;
        painelAdicionar.add(new JLabel("Diretor:"), gbc);
        gbc.gridx = 1;
        painelAdicionar.add(txtDiretor, gbc);


        gbc.gridx = 0; gbc.gridy = 2;
        painelAdicionar.add(new JLabel("Ano de Lançamento:"), gbc);
        gbc.gridx = 1;
        painelAdicionar.add(txtAno, gbc);


        gbc.gridx = 0; gbc.gridy = 3;
        painelAdicionar.add(new JLabel("Gênero:"), gbc);
        gbc.gridx = 1;
        painelAdicionar.add(txtGenero, gbc);


        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        JButton btnAdicionar = new JButton("Adicionar Filme");
        painelAdicionar.add(btnAdicionar, gbc);


        JPanel painelBusca = new JPanel(new GridBagLayout());
        painelBusca.setBorder(BorderFactory.createTitledBorder("Buscar Filme"));
        GridBagConstraints gbcBusca = new GridBagConstraints();
        gbcBusca.insets = new Insets(5,5,5,5);
        gbcBusca.anchor = GridBagConstraints.WEST;


        gbcBusca.gridx = 0; gbcBusca.gridy = 0;
        painelBusca.add(new JLabel("Buscar por Título:"), gbcBusca);
        gbcBusca.gridx = 1;
        painelBusca.add(txtBuscarTitulo, gbcBusca);
        gbcBusca.gridx = 2;
        JButton btnBuscarTitulo = new JButton("Buscar");
        painelBusca.add(btnBuscarTitulo, gbcBusca);


        gbcBusca.gridx = 0; gbcBusca.gridy = 1;
        painelBusca.add(new JLabel("Buscar por Ano:"), gbcBusca);
        gbcBusca.gridx = 1;
        painelBusca.add(txtBuscarAno, gbcBusca);
        gbcBusca.gridx = 2;
        JButton btnBuscarAno = new JButton("Buscar");
        painelBusca.add(btnBuscarAno, gbcBusca);


        JButton btnListarTodos = new JButton("Listar Todos os Filmes");


        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaResultado);


        JPanel painelTop = new JPanel(new BorderLayout());
        painelTop.add(painelAdicionar, BorderLayout.NORTH);
        painelTop.add(painelBusca, BorderLayout.SOUTH);

        add(painelTop, BorderLayout.NORTH);
        add(btnListarTodos, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);


        btnAdicionar.addActionListener(this::adicionarFilme);
        btnBuscarTitulo.addActionListener(this::buscarPorTitulo);
        btnBuscarAno.addActionListener(this::buscarPorAno);
        btnListarTodos.addActionListener(this::listarTodos);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void carregarFilmesDeArquivo(String caminho) {
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] dados = line.split(","); // separa por vírgula
                if (dados.length == 4) {
                    String titulo = dados[0].trim();
                    String diretor = dados[1].trim();
                    int ano = Integer.parseInt(dados[2].trim());
                    String genero = dados[3].trim();
                    biblioteca.addFilme(new Filme(titulo, diretor, ano, genero));
                }
            }
            areaResultado.setText("Filmes carregados do arquivo com sucesso.\n");
        } catch (Exception e) {
            areaResultado.setText("Erro ao carregar arquivo: " + e.getMessage());
        }
    }

    private void adicionarFilme(ActionEvent e) {
        try {
            String titulo = txtTitulo.getText().trim();
            String diretor = txtDiretor.getText().trim();
            int ano = Integer.parseInt(txtAno.getText().trim());
            String genero = txtGenero.getText().trim();

            Filme filme = new Filme(titulo, diretor, ano, genero);
            biblioteca.addFilme(filme);

            areaResultado.setText("Filme adicionado com sucesso:\n" + filme);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar filme: " + ex.getMessage());
        }
    }

    private void buscarPorTitulo(ActionEvent e) {
        String titulo = txtBuscarTitulo.getText().trim();
        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite um título para buscar.");
            return;
        }

        try {
            Filme filme = biblioteca.searchFilme(new Filme(titulo, "", 0, ""));
            areaResultado.setText(" " + filme);
        } catch (FilmNotFound ex) {
            areaResultado.setText(ex.getMessage());
        }
    }

    private void buscarPorAno(ActionEvent e) {
        String anoStr = txtBuscarAno.getText().trim();
        if (anoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite um ano para buscar.");
            return;
        }

        try {
            int ano = Integer.parseInt(anoStr);
            List<Filme> encontrados = biblioteca.getFilmes();
            StringBuilder sb = new StringBuilder();
            boolean achou = false;
            for (Filme f : encontrados) {
                if (f.getAnoLancamento() == ano) {
                    sb.append(f).append("\n");
                    achou = true;
                }
            }
            if (!achou) {
                sb.append("Nenhum filme encontrado para o ano: ").append(ano);
            }
            areaResultado.setText(sb.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ano inválido.");
        }
    }

    private void listarTodos(ActionEvent e) {
        List<Filme> todos = biblioteca.getFilmes();
        StringBuilder sb = new StringBuilder();
        if (todos.isEmpty()) {
            sb.append("Nenhum filme cadastrado.");
        } else {
            for (Filme f : todos) {
                sb.append(f).append("\n");
            }
        }
        areaResultado.setText(sb.toString());
    }
}
