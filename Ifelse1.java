/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ifelse;
import javax.swing.*;
import java.awt.event.*;
/**
 *
 * @author Diogenes
 */


// Versão simples do programa usando if/else em Java Swing
// Versão simples do programa usando if/else em Java Swing
public class Ifelse extends JFrame {
    // Declaração dos componentes da interface gráfica
    JTextField txtA, txtB;           // Campos para entrada dos valores A e B
    JComboBox<String> comboOp;       // Caixa de seleção para operadores de comparação
    JLabel lblResultado;             // Label para mostrar o resultado da comparação

    public Ifelse() {
        setTitle("If/Else Simples");           // Título da janela
        setSize(300, 200);                      // Tamanho da janela
        setDefaultCloseOperation(EXIT_ON_CLOSE);  // Fecha o programa ao fechar a janela
        setLayout(null);                        // Layout absoluto (posição manual dos componentes)

        // Label e campo para Valor A
        JLabel lbl1 = new JLabel("Valor A:");
        lbl1.setBounds(10, 10, 80, 25);        // Define posição e tamanho
        add(lbl1);                             // Adiciona à janela
        
        txtA = new JTextField();
        txtA.setBounds(100, 10, 150, 25);      // Campo para digitar o valor A
        add(txtA);

        // Label e campo para Valor B
        JLabel lbl2 = new JLabel("Valor B:");
        lbl2.setBounds(10, 40, 80, 25);
        add(lbl2);
        
        txtB = new JTextField();
        txtB.setBounds(100, 40, 150, 25);      // Campo para digitar o valor B
        add(txtB);

        // ComboBox com operadores de comparação
        comboOp = new JComboBox<>(new String[]{"==", "!=", ">", "<", ">=", "<="});
        comboOp.setBounds(10, 70, 80, 25);
        add(comboOp);

        // Botão para executar o teste
        JButton btnTestar = new JButton("Testar");
        btnTestar.setBounds(100, 70, 150, 25);
        add(btnTestar);

        // Label para mostrar o resultado da comparação
        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(10, 110, 250, 25);
        add(lblResultado);

        // Adiciona ação ao botão para chamar o método testar() quando clicado
        btnTestar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                testar();  // Executa o método testar
            }
        });
    }

    // Método que realiza a comparação entre os valores A e B com o operador selecionado
    void testar() {
        try {
            // Converte os textos digitados para números do tipo double
            double a = Double.parseDouble(txtA.getText());
            double b = Double.parseDouble(txtB.getText());
            String op = (String) comboOp.getSelectedItem();  // Pega o operador selecionado
            boolean res = false;  // Variável para guardar o resultado da comparação

            // Verifica qual operador foi selecionado e realiza a comparação correspondente
            if (op.equals("==")) res = (a == b);
            else if (op.equals("!=")) res = (a != b);
            else if (op.equals(">")) res = (a > b);
            else if (op.equals("<")) res = (a < b);
            else if (op.equals(">=")) res = (a >= b);
            else if (op.equals("<=")) res = (a <= b);

            // Atualiza o label com o resultado da comparação
            lblResultado.setText("Resultado: " + res);
        } catch (NumberFormatException ex) {
            // Caso algum valor digitado não seja número, exibe mensagem de erro
            lblResultado.setText("Entrada inválida!");
        }
    }

    public static void main(String[] args) {
        // Cria a janela do programa e a torna visível
        new Ifelse().setVisible(true);
    }
}


    

