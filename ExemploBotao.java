package com.mycompany.exemplobotao;

import javax.swing.*;

public class ExemploBotao extends JFrame {

    JButton botaoTexto;
    JButton botaoImagem;
    JButton botaoTextoImagem;

    ImageIcon iconeAbrir;
    ImageIcon iconeSalvar;

    public ExemploBotao() {
        super("Exemplo com 3 JButton");

        setLayout(null);

       iconeAbrir = new ImageIcon("flag1_16x16.gif");
       iconeSalvar = new ImageIcon("Folder.gif");

        botaoTexto = new JButton("Procurar");
        botaoTexto.setBounds(40, 30, 120, 30);
        add(botaoTexto);

        botaoImagem = new JButton(iconeAbrir);
        botaoImagem.setBounds(40, 80, 120, 40);
        add(botaoImagem);

        botaoTextoImagem = new JButton("Abrir", iconeSalvar);
        botaoTextoImagem.setBounds(40, 140, 140, 40);
        add(botaoTextoImagem);

        setSize(300, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ExemploBotao();
    }
}